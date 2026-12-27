package ma.formation.batch.springbatchtp.writer;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class Writer {
    @Bean
    public JdbcBatchItemWriter<Client> clientWriter(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Client>()
                .dataSource(dataSource)
                .sql("INSERT INTO CLIENTS (nom, prenom, email) VALUES (:nom, :prenom, :email)")
                .beanMapped()
                .build();
    }
}
