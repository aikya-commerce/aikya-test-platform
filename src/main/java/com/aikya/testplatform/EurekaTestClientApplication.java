package com.aikya.testplatform;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EurekaTestClientApplication {

    private static final String SERVICE_ID = "AIKYA-TEST-SERVICE";

    public static void main(String[] args) {
        SpringApplication.run(EurekaTestClientApplication.class, args);
    }

    @Bean
    CommandLineRunner verifyEurekaRegistration(DiscoveryClient discoveryClient) {
        return args -> {
            System.out.println("\n=== AIKYA Eureka Registration Test ===");
            System.out.println("Waiting for this test client to appear in Eureka...");

            Instant deadline = Instant.now().plus(Duration.ofSeconds(60));

            while (Instant.now().isBefore(deadline)) {
                List<ServiceInstance> instances = discoveryClient.getInstances(SERVICE_ID);

                if (!instances.isEmpty()) {
                    System.out.println("PASS: Eureka returned service ID: " + SERVICE_ID);
                    instances.forEach(instance -> {
                        System.out.println("Instance ID : " + instance.getInstanceId());
                        System.out.println("Host        : " + instance.getHost());
                        System.out.println("Port        : " + instance.getPort());
                        System.out.println("Secure      : " + instance.isSecure());
                        System.out.println("URI         : " + instance.getUri());
                    });
                    System.out.println("Registration and discovery verification completed.");
                    System.out.println("Keep this process running while inspecting the Eureka dashboard.");
                    return;
                }

                Thread.sleep(2_000);
            }

            throw new IllegalStateException(
                    "FAIL: " + SERVICE_ID + " was not discovered from Eureka within 60 seconds. "
                    + "Check that Eureka Server is running at http://localhost:8761.");
        };
    }
}
