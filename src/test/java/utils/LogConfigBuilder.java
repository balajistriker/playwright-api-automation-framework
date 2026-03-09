package utils;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.builder.api.*;
import org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration;

public class LogConfigBuilder {

    public static void configureLogging() {

        ConfigurationBuilder<BuiltConfiguration> builder =
                ConfigurationBuilderFactory.newConfigurationBuilder();

        builder.setStatusLevel(Level.WARN);
        builder.setConfigurationName("AutomationLogger");

        // Pattern Layout
        LayoutComponentBuilder layout = builder.newLayout("PatternLayout")
                .addAttribute("pattern",
                        "%d{yyyy-MM-dd HH:mm:ss} [%t] %-5level %logger{36} - %msg%n");

        // Console Appender
        AppenderComponentBuilder consoleAppender =
                builder.newAppender("Console", "CONSOLE")
                        .add(layout);

        builder.add(consoleAppender);

        // Rolling File Appender
        AppenderComponentBuilder rollingFileAppender =
                builder.newAppender("RollingFile", "RollingFile")
                        .addAttribute("fileName", "logs/automation.log")
                        .addAttribute("filePattern",
                                "logs/automation-%d{yyyy-MM-dd}-%i.log.gz")
                        .add(layout)
                        .addComponent(
                                builder.newComponent("Policies")
                                        .addComponent(
                                                builder.newComponent("TimeBasedTriggeringPolicy")
                                                        .addAttribute("interval", "1"))
                                        .addComponent(
                                                builder.newComponent("SizeBasedTriggeringPolicy")
                                                        .addAttribute("size", "5MB"))
                        )
                        .addComponent(
                                builder.newComponent("DefaultRolloverStrategy")
                                        .addAttribute("max", "10")
                        );

        builder.add(rollingFileAppender);

        // Root Logger
        builder.add(builder.newRootLogger(Level.INFO)
                .add(builder.newAppenderRef("Console"))
                .add(builder.newAppenderRef("RollingFile")));

        LoggerContext context =
                (LoggerContext) org.apache.logging.log4j.LogManager.getContext(false);

        context.start(builder.build());
    }
}
