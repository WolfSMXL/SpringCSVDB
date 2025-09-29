package org.test.mdm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.test.mdm.ro.Order;


public class JobCompletionNotificationListener implements JobExecutionListener {
    @Autowired
    JdbcTemplate jdbcTemplate;

    private static final Logger LOGGER = LoggerFactory.getLogger(JobCompletionNotificationListener.class);

    @Override
    public void beforeJob(JobExecution jobExecution) {

    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        if (jobExecution.getStatus() == BatchStatus.COMPLETED) {
            String query = "SELECT * FROM orders";
            jdbcTemplate.query(query, (rs, row) -> new Order(rs.getInt(1),
                    rs.getString(2), rs.getDate(3), rs.getInt(4),
                    rs.getBoolean(5)))
                    .forEach(order -> LOGGER.info("Found < {} > in the database.", order));
        }
    }
}
