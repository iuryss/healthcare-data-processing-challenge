package com.intuitivecare.teste1.config;

import com.intuitivecare.teste1.exception.ProcessingException;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final String config_file = "config.properties";

    public AppConfig load(){
        Properties properties = new Properties();

        try(InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(config_file)){

            if(input == null){
                throw new ProcessingException("Arquivo config.properties não encontrado no classpath");
            }

            return new AppConfig(
                    properties.getProperty("ans.base.url"),
                    properties.getProperty("paths.download"),
                    properties.getProperty("paths.extract"),
                    properties.getProperty("paths.output")
            );

        } catch (Exception e){
            throw new ProcessingException( "Erro ao carregar configurações da aplicação", e);
        }
    }
}
