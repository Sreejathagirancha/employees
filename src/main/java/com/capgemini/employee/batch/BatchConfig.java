package com.capgemini.employee.batch;

import java.util.Collections;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.support.PassThroughItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;
import com.capgemini.employee.vo.EmployeeVO;
import com.capgemini.employee.repository.EmployeeRepository;
 
@Configuration
public class BatchConfig {
	private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final EmployeeRepository employeeRepository;
    public BatchConfig(JobRepository jobRepository, PlatformTransactionManager transactionManager, EmployeeRepository employeeRepository) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
        this.employeeRepository = employeeRepository;
    }
    // 1. Reader - RepositoryItemReader to fetch data from the database
    @Bean
    @Primary
    public RepositoryItemReader<EmployeeVO> reader() {
        RepositoryItemReader<EmployeeVO> reader = new RepositoryItemReader<>();
        reader.setRepository(employeeRepository);
        reader.setMethodName("findAll");
        reader.setPageSize(10);
        reader.setSort(Collections.singletonMap("empId", Sort.Direction.ASC));
        return reader;
    }
    // 2. Processor - PassThroughItemProcessor (no transformation in this case)
    @Bean
    @Primary
    public PassThroughItemProcessor<EmployeeVO> processor() {
        return new PassThroughItemProcessor<>();
    }
    // 3. Writer - FlatFileItemWriter to write data to a CSV file
    @Bean
    @Primary
    public FlatFileItemWriter<EmployeeVO> writer() {
        return new FlatFileItemWriterBuilder<EmployeeVO>()
                .name("csvWriter")
                .resource(new FileSystemResource("result/H2ToCsv.csv"))
                .delimited()
                .delimiter(",")
                .names("empId", "firstName","lastName","designation")
                .headerCallback(writer -> writer.write("empID,firstName,lastName,designation")) 
                .build();
    }
    // 4. Step - Defines a chunk-oriented step
    @Bean
    @Primary
    public Step step() {
        return new StepBuilder("step", jobRepository)
                .<EmployeeVO, EmployeeVO>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }
    // 5. Job - Assembles the step into a Job
    @Bean
    @Primary
    public Job job() {
        return new JobBuilder("H2ToCsvJob", jobRepository)
                .start(step())
                .build();
    }
}





















































































































































//import com.capgemini.employee.entity.Employee;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.launch.support.RunIdIncrementer;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.item.database.JdbcCursorItemReader;
//import org.springframework.batch.item.file.FlatFileItemWriter;
//import org.springframework.batch.item.file.transform.BeanWrapperFieldExtractor;
//import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.jdbc.datasource.DataSourceTransactionManager;
//
//import javax.sql.DataSource;
//
//@Configuration
//@EnableBatchProcessing
//public class BatchConfig {
//
//    @Bean
//    public JdbcCursorItemReader<Employee> reader(DataSource dataSource) {
//        JdbcCursorItemReader<Employee> reader = new JdbcCursorItemReader<>();
//        reader.setDataSource(dataSource);
//        reader.setSql("SELECT emp_id, first_name, last_name, designation FROM employee");
//        reader.setRowMapper(new BeanPropertyRowMapper<>(Employee.class));
//        return reader;
//    }
//
//    @Bean
//    public EmployeeItemProcessor processor() {
//        return new EmployeeItemProcessor();
//    }
//
//    @Bean
//    public FlatFileItemWriter<Employee> writer() {
//        FlatFileItemWriter<Employee> writer = new FlatFileItemWriter<>();
//        writer.setResource(new FileSystemResource("C:/Users/THSREEJA/Documents/employee/employees.csv"));
//        writer.setLineAggregator(new DelimitedLineAggregator<>() {{
//            setDelimiter(",");
//            setFieldExtractor(new BeanWrapperFieldExtractor<>() {{
//                setNames(new String[]{"empId", "firstName", "lastName", "designation"});
//            }});
//        }});
//        return writer;
//    }
//
//    @Bean
//    public PlatformTransactionManager transactionManager(DataSource dataSource) {
//        return new DataSourceTransactionManager(dataSource);
//    }
//
//    @Bean
//    public Step step(JobRepository jobRepository,
//                     PlatformTransactionManager transactionManager,
//                     DataSource dataSource) {
//        return new StepBuilder("step", jobRepository)
//                .<Employee, Employee>chunk(10, transactionManager)
//                .reader(reader(dataSource))
//                .processor(processor())
//                .writer(writer())
//                .build();
//    }
//
//    @Bean
//    public Job exportEmployeeJob(JobRepository jobRepository, Step step) {
//        return new JobBuilder("exportEmployeeJob", jobRepository)
//                .incrementer(new RunIdIncrementer())
//                .start(step)
//                .build();
//    }
//}