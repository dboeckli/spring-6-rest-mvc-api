package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderLineDTO;
import io.cloudevents.CloudEvent;
import io.cloudevents.SpecVersion;
import io.cloudevents.jackson.JsonFormat;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DrinkPreparedCloudEventTest {

    private static final URI SOURCE = URI.create("/spring-6-icecold-micro-service");

    @Test
    void createPopulatesAttributesAndDtoPayload() {
        BeerOrderLineDTO line = line();

        CloudEvent event = DrinkPreparedCloudEvent.create(line, SOURCE);

        assertEquals(SpecVersion.V1, event.getSpecVersion());
        assertEquals(DrinkPreparedCloudEvent.TYPE, event.getType());
        assertEquals(SOURCE, event.getSource());
        assertNotNull(event.getId());
        assertNotNull(event.getTime());
        assertEquals(ZoneOffset.UTC, event.getTime().getOffset());
        assertEquals("application/json", event.getDataContentType());
        assertEquals(line.getId().toString(), event.getSubject());
        assertEquals(line, DrinkPreparedCloudEvent.data(event));
    }

    @Test
    void createUsesProvidedIdAndTime() {
        BeerOrderLineDTO line = line();
        OffsetDateTime time = OffsetDateTime.of(2026, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC);

        CloudEvent event = DrinkPreparedCloudEvent.create(line, SOURCE, "event-id", time);

        assertEquals("event-id", event.getId());
        assertEquals(time, event.getTime());
    }

    @Test
    void createOmitsSubjectWhenLineIdIsMissing() {
        CloudEvent event = DrinkPreparedCloudEvent.create(BeerOrderLineDTO.builder().orderQuantity(1).build(), SOURCE);

        assertNull(event.getSubject());
    }

    @Test
    void dataRejectsWrongCloudEventType() {
        CloudEvent event = DrinkRequestCloudEvent.create(line(), SOURCE);

        assertThrows(IllegalArgumentException.class, () -> DrinkPreparedCloudEvent.data(event));
    }

    @Test
    void jsonFormatRoundTripKeepsPayload() {
        BeerOrderLineDTO line = line();
        CloudEvent event = DrinkPreparedCloudEvent.create(line, SOURCE);
        JsonFormat format = new JsonFormat();

        CloudEvent decoded = format.deserialize(format.serialize(event));

        assertEquals(DrinkPreparedCloudEvent.TYPE, decoded.getType());
        assertEquals(line, DrinkPreparedCloudEvent.data(decoded));
    }

    private static BeerOrderLineDTO line() {
        return BeerOrderLineDTO.builder().id(UUID.randomUUID()).orderQuantity(1).build();
    }

}
