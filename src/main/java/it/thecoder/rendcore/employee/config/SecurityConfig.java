package it.thecoder.rendcore.employee.config;

import io.smallrye.config.ConfigMapping;

@ConfigMapping(prefix = "security")
public interface SecurityConfig {


    String hmacSecret();


}
