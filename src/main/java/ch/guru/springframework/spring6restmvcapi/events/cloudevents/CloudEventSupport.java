package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.cloudevents.CloudEvent;
import io.cloudevents.core.v1.CloudEventBuilder;

import java.io.IOException;
import java.net.URI;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Objects;
import java.util.UUID;

final class CloudEventSupport {

    static final String DATA_CONTENT_TYPE = "application/json";

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper().registerModule(new JavaTimeModule())
        .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

    private CloudEventSupport() {
    }

    static CloudEvent create(String type, Object data, URI source, String subject, String id, OffsetDateTime time) {
        Objects.requireNonNull(data, "data must not be null");
        Objects.requireNonNull(source, "source must not be null");
        CloudEventBuilder builder = new CloudEventBuilder().withId(id != null ? id : UUID.randomUUID().toString())
            .withSource(source)
            .withType(type)
            .withTime(time != null ? time : OffsetDateTime.now(ZoneOffset.UTC))
            .withData(DATA_CONTENT_TYPE, toBytes(data));
        if (subject != null && !subject.isBlank()) {
            builder.withSubject(subject);
        }
        return builder.build();
    }

    static <T> T data(CloudEvent event, String expectedType, Class<T> dataType) {
        Objects.requireNonNull(event, "event must not be null");
        if (!expectedType.equals(event.getType())) {
            throw new IllegalArgumentException(
                    "Unexpected CloudEvent type: expected " + expectedType + " but was " + event.getType());
        }
        if (event.getData() == null) {
            throw new IllegalArgumentException("CloudEvent data must not be null");
        }
        try {
            return OBJECT_MAPPER.readValue(event.getData().toBytes(), dataType);
        }
        catch (IOException ex) {
            throw new IllegalArgumentException("Failed to deserialize CloudEvent data", ex);
        }
    }

    private static byte[] toBytes(Object data) {
        try {
            return OBJECT_MAPPER.writeValueAsBytes(data);
        }
        catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize CloudEvent data", ex);
        }
    }

}
