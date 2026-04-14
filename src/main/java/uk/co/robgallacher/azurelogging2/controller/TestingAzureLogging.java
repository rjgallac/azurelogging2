package uk.co.robgallacher.azurelogging2.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microsoft.applicationinsights.TelemetryClient;
import com.microsoft.applicationinsights.telemetry.MetricTelemetry;
import com.microsoft.applicationinsights.telemetry.SeverityLevel;
import com.microsoft.applicationinsights.telemetry.TraceTelemetry;

import org.apache.commons.logging.Log;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/test-logging")
public class TestingAzureLogging {

    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(TestingAzureLogging.class);

    private final TelemetryClient telemetryClient;

    public TestingAzureLogging(TelemetryClient telemetryClient) {
        this.telemetryClient = telemetryClient;
    }

    @GetMapping
    public String getMethodName(@RequestParam String param) {
        
        LOGGER.info("This is an info log message with param: " + param);
        LOGGER.warn("This is a warn log message with param: " + param);
        LOGGER.error("This is an error log message with param: " + param);  
        TraceTelemetry traceTelemetry = new TraceTelemetry("This is a trace telemetry message with param: " + param);
        traceTelemetry.setSeverityLevel(SeverityLevel.Error);
        telemetryClient.trackTrace(traceTelemetry);
        telemetryClient.trackMetric(new MetricTelemetry("CustomMetric", 1.0));
        // Flush to help immediate delivery during testing; production doesn't usually need explicit flush.
        telemetryClient.flush();
        return new String("test");
    }
    

}
