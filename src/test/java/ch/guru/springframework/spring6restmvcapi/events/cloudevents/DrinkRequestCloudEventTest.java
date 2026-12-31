package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import ch.guru.springframework.spring6restmvcapi.dto.BeerDTO;
import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderLineDTO;
import ch.guru.springframework.spring6restmvcapi.dto.BeerStyle;
import io.cloudevents.CloudEvent;
import io.cloudevents.SpecVersion;
import io.cloudevents.jackson.JsonFormat;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.net.URI;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DrinkRequestCloudEventTest {

    private static final URI SOURCE = URI.create("/spring-6-rest-mvc");

    @Test
    void createPopulatesAttributesAndDtoPayload() {
        BeerOrderLineDTO line = line();

        CloudEvent event = DrinkRequestCloudEvent.create(line, SOURCE);

        assertEquals(SpecVersion.V1, event.getSpecVersion());
        assertEquals(DrinkRequestCloudEvent.TYPE, event.getType());
        assertEquals(SOURCE, event.getSource());
        assertNotNull(event.getId());
        assertNotNull(event.getTime());
        assertEquals(ZoneOffset.UTC, event.getTime().getOffset());
        assertEquals("application/json", event.getDataContentType());
        assertEquals(line.getId().toString(), event.getSubject());
        assertEquals(line, DrinkRequestCloudEvent.data(event));
    }

    @Test
    void createUsesProvidedIdAndTime() {
        BeerOrderLineDTO line = line();
        OffsetDateTime time = OffsetDateTime.of(2026, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC);

        CloudEvent event = DrinkRequestCloudEvent.create(line, SOURCE, "event-id", time);

        assertEquals("event-id", event.getId());
        assertEquals(time, event.getTime());
    }

    @Test
    void createOmitsSubjectWhenLineIdIsMissing() {
        CloudEvent event = DrinkRequestCloudEvent.create(BeerOrderLineDTO.builder().orderQuantity(1).build(), SOURCE);

        assertNull(event.getSubject());
    }

    @Test
    void dataRejectsWrongCloudEventType() {
        CloudEvent event = DrinkPreparedCloudEvent.create(line(), SOURCE);

        assertThrows(IllegalArgumentException.class, () -> DrinkRequestCloudEvent.data(event));
    }

    @Test
    void jsonFormatRoundTripKeepsPayload() {
        BeerOrderLineDTO line = line();
        CloudEvent event = DrinkRequestCloudEvent.create(line, SOURCE);
        JsonFormat format = new JsonFormat();

        CloudEvent decoded = format.deserialize(format.serialize(event));

        assertEquals(DrinkRequestCloudEvent.TYPE, decoded.getType());
        assertEquals(line, DrinkRequestCloudEvent.data(decoded));
    }

    private static BeerOrderLineDTO line() {
        BeerDTO beer = BeerDTO.builder()
            .id(UUID.randomUUID())
            .beerName("Test Beer")
            .beerStyle(BeerStyle.LAGER)
            .upc("654321")
            .price(new BigDecimal("8.5"))
            .build();
        return BeerOrderLineDTO.builder().id(UUID.randomUUID()).orderQuantity(3).beer(beer).build();
    }

}
