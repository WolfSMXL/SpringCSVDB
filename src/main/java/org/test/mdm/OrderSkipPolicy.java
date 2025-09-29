package org.test.mdm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.step.skip.SkipLimitExceededException;
import org.springframework.batch.core.step.skip.SkipPolicy;
import java.io.FileWriter;
import java.time.LocalDateTime;

public class OrderSkipPolicy implements SkipPolicy {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderSkipPolicy.class);
    private final String LOGFILE = "log.txt";

    @Override
    public boolean shouldSkip(Throwable throwable, int i) throws SkipLimitExceededException {
        if (throwable instanceof Exception) {
            String skippedInfo = "Got exception: "+throwable.getMessage()+", skipping " + i;
            LOGGER.info(skippedInfo);
            try {
                FileWriter writer = new FileWriter(LOGFILE, true);
                writer.write(LocalDateTime.now()+" "+skippedInfo+"\n");
                writer.close();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return true;
        }
        return false;
    }
}
