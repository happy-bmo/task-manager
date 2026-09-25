package com.project.taskmanagerdemo.config;

import com.project.taskmanagerdemo.dto.response.ContributionResponse;
import com.project.taskmanagerdemo.dto.response.ProjectResponse;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.List;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public RedisCacheManager cacheManager(
            RedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper
    ) {

        // List<ProjectResponse>
        JavaType projectListType =
                objectMapper.getTypeFactory()
                        .constructCollectionType(
                                List.class,
                                ProjectResponse.class
                        );

        JacksonJsonRedisSerializer<List<ProjectResponse>>
                projectSerializer =
                new JacksonJsonRedisSerializer<>(
                        objectMapper,
                        projectListType
                );

        // ContributionResponse
        JacksonJsonRedisSerializer<ContributionResponse>
                contributionSerializer =
                new JacksonJsonRedisSerializer<>(
                        objectMapper,
                        ContributionResponse.class
                );

        // GitHub pinned projects
        RedisCacheConfiguration pinnedConfig =
                RedisCacheConfiguration.defaultCacheConfig()
                        .entryTtl(Duration.ofHours(6))
                        .disableCachingNullValues()
                        .serializeValuesWith(
                                RedisSerializationContext.SerializationPair
                                        .fromSerializer(projectSerializer)
                        );

        // GitHub contributions
        RedisCacheConfiguration contributionConfig =
                RedisCacheConfiguration.defaultCacheConfig()
                        .entryTtl(Duration.ofHours(1))
                        .disableCachingNullValues()
                        .serializeValuesWith(
                                RedisSerializationContext.SerializationPair
                                        .fromSerializer(contributionSerializer)
                        );

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(
                        RedisCacheConfiguration.defaultCacheConfig()
                )
                .withCacheConfiguration(
                        "github-pinned-projects",
                        pinnedConfig
                )
                .withCacheConfiguration(
                        "github-contributions",
                        contributionConfig
                )
                .build();
    }
}