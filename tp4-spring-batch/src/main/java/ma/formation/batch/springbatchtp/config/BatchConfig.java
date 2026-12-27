package ma.formation.batch.springbatchtp.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Pas de @EnableBatchProcessing (difference avec le document) : cette annotation desactive
 * l'auto-configuration de Spring Boot, donc la creation des tables et le lancement du job au demarrage.
 */
@Configuration
public class BatchConfig {
    @Bean
    public Job clientJob(JobRepository jobRepository, Step importClientStep, Step statisticsStep, Step pdfReportStep) {
        return new JobBuilder("clientJob", jobRepository)
                .start(importClientStep)
                .next(statisticsStep)
                .next(pdfReportStep)
                .build();
    }
}
