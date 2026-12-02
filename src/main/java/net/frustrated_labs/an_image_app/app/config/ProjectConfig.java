package net.frustrated_labs.an_image_app.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

import javax.sql.DataSource;
import java.util.HashMap;

@Configuration
public class ProjectConfig {
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Profile("local")
    @Bean
    public PasswordEncoder localPasswordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Profile("!local")
    @Bean
    public PasswordEncoder passwordEncoder() {
        final var ecs = new HashMap<String, PasswordEncoder>();
        ecs.put("bcrypt", new BCryptPasswordEncoder());
        return new DelegatingPasswordEncoder("bcrypt", ecs);
    }
}
