package org.test.mdm.configuration;


import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;
import org.test.mdm.*;
import org.test.mdm.processor.OrderItemProcessor;
import org.test.mdm.ro.Order;

import javax.sql.DataSource;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Bean
    @StepScope
    public FlatFileItemReader reader(@Value("#{jobParameters['filename']}") String fileInput) {
        return new FlatFileItemReaderBuilder<Order>()
                .linesToSkip(1)
                .name("orderItemReader")
                .resource(new ClassPathResource(fileInput))
                .delimited()
                .names(new String[] {"order_id", "customer_name", "order_date", "amount"})
                .fieldSetMapper(new OrderSetMapper())
                .build();
    }


    @Bean
    public JdbcBatchItemWriter writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<>()
                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
                .sql("INSERT INTO orders VALUES (:orderId, :customerName, :orderDate, :amount, :vip)")
                .dataSource(dataSource)
                .build();
    }

    @Bean
    public Job importUserJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("importUserJob")
                .repository(jobRepository)
                .incrementer(new RunIdIncrementer())
                .flow(step1)
                .end()
                .build();
    }

    @Bean
    public Step step1(JdbcBatchItemWriter writer, JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      OrderItemProcessor processor) {
        return new StepBuilder("step1")
                .repository(jobRepository)
                .transactionManager(transactionManager)
                .<Order, Order>chunk(10)
                .reader(reader(""))
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skipPolicy(new OrderSkipPolicy())
                .build();

    }
}
