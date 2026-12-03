
package org.example;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import org.springframework.jdbc.core.JdbcTemplate;
import com.mysql.cj.jdbc.MysqlDataSource;

@Configuration
@ComponentScan
public class JdbcConfig  {

	@Bean
	DataSource getDataSource() {
		String dbUrl = "jdbc:mysql://mysql:3306/mydb";
        String dbUser = "admin";
        String dbPassword = "admin";

        MysqlDataSource mysqlDS = new MysqlDataSource();

        mysqlDS.setURL(dbUrl);
        mysqlDS.setUser(dbUser);
        mysqlDS.setPassword(dbPassword);

        return mysqlDS;
	}

    @Bean
    JdbcTemplate jdbcTemplate(DataSource ds) {
        return new JdbcTemplate(ds);
    }

}
