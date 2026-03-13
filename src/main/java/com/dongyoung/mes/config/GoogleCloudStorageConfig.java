package com.dongyoung.mes.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;
import java.io.InputStream;

@Slf4j
@Configuration
@Getter
@RequiredArgsConstructor
public class GoogleCloudStorageConfig {


    // 개발용(배포할 때 주석처리 해야함)
    private final ResourceLoader resourceLoader;    // Create Date ) 11.20.

    @Value("${GCP_STORAGE_CREDENTIAL_LOCATIONS}")
    private String credentialPath;

    @Value("${GCP_PROJECT_ID}")
    private String projectId;

    @Value("${GCP_STORAGE_BUCKET_NAME}")
    private String bucketName;

    // 개발용(배포할 때 주석처리 해야함)
    @Bean
    public Storage storage() throws IOException {
        // classpath:, file:, 절대경로 모두 자동 인식
        Resource resource = resourceLoader.getResource(credentialPath);

        try (InputStream is = resource.getInputStream()) {
            GoogleCredentials credentials = GoogleCredentials.fromStream(is);

            return StorageOptions.newBuilder()
                    .setProjectId(projectId)
                    .setCredentials(credentials)
                    .build()
                    .getService();
        }
    }

// 배포용(개발할때 주석처리 필요)
    /*@Bean
    public Storage storage() throws IOException {
        GoogleCredentials credentials =
                GoogleCredentials.fromStream(new FileInputStream(credentialPath));

        return StorageOptions.newBuilder()
                .setProjectId(projectId)
                .setCredentials(credentials)
                .build()
                .getService();
    }*/
}