package com.capgemini.employee.tasklet;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.capgemini.employee.vo.EmployeeVO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;

@Configuration
public class CsvToH2Tasklet {
    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    @PersistenceContext
    private EntityManager entityManager;

    public CsvToH2Tasklet(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
    }

    // Shared data storage for steps
    private static final List<EmployeeVO> employeeData = new ArrayList<>();

    @Bean
    public Tasklet itemReaderTasklet() {
        return (contribution, chunkContext) -> {
            Files.lines(Paths.get("employeetasklet.csv"))
                .skip(1)
                .forEach(line -> {
                    try {
                        String[] fields = line.trim().split("\\t");

                        if (fields.length < 4) {
                            System.err.println("Skipping malformed line (expected 4 fields): " + line);
                            return;
                        }

                        EmployeeVO employee = new EmployeeVO();
                        employee.setEmpId(Integer.parseInt(fields[0].trim()));
                        employee.setFirstName(fields[1].trim());
                        employee.setLastName(fields[2].trim());
                        employee.setDesignation(fields[3].trim());

                        employeeData.add(employee);
                    } catch (Exception e) {
                        System.err.println("Error parsing line: " + line);
                        e.printStackTrace();
                    }
                });

            System.out.println("Read Data: " + employeeData);
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Tasklet itemProcessorTasklet() {
        return (contribution, chunkContext) -> {
            employeeData.forEach(employee -> {
                employee.setFirstName(employee.getFirstName().toUpperCase());
            });
            System.out.println("Processed Data: " + employeeData);
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Tasklet itemWriterTasklet() {
        return (contribution, chunkContext) -> {
            for (EmployeeVO employee : employeeData) {
                try {
                    entityManager.merge(employee); // ✅ Fix: use merge instead of persist
                    System.out.println("Upserted employee: " + employee.getEmpId());
                } catch (Exception e) {
                    System.err.println("Error writing employee: " + employee.getEmpId());
                    e.printStackTrace();
                }
            }
            System.out.println("Writer Step: Completed writing to H2 DB");
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Step readerStep() {
        return new StepBuilder("readerStep", jobRepository).tasklet(itemReaderTasklet(), transactionManager).build();
    }

    @Bean
    public Step processorStep() {
        return new StepBuilder("processorStep", jobRepository).tasklet(itemProcessorTasklet(), transactionManager).build();
    }

    @Bean
    public Step writerStep() {
        return new StepBuilder("writerStep", jobRepository).tasklet(itemWriterTasklet(), transactionManager).build();
    }

    @Bean
    public Job csvToH2TaskletJob() {
        return new JobBuilder("csvToH2TaskletJob", jobRepository)
                .start(readerStep())
                .next(processorStep())
                .next(writerStep())
                .build();
    }
}
