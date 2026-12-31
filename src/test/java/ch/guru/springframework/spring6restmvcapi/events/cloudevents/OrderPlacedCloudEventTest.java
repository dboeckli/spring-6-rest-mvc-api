package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import ch.guru.springframework.spring6restmvcapi.dto.BeerDTO;
import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderDTO;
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
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderPlacedCloudEventTest {

    private static final URI SOURCE = URI.create("/spring-6-rest-mvc");

    @Test
    void createPopulatesAttributesAndDtoPayload() {
        BeerOrderDTO order = order();

        CloudEvent event = OrderPlacedCloudEvent.create(order, SOURCE);

        assertEquals(SpecVersion.V1, event.getSpecVersion());
        assertEquals(OrderPlacedCloudEvent.TYPE, event.getType());
        assertEquals(SOURCE, event.getSource());
        assertNotNull(event.getId());
        assertNotNull(event.getTime());
        assertEquals(ZoneOffset.UTC, event.getTime().getOffset());
        assertEquals("application/json", event.getDataContentType());
        assertEquals(order.getId().toString(), event.getSubject());
        assertEquals(order, OrderPlacedCloudEvent.data(event));
    }

    @Test
    void createUsesProvidedIdAndTime() {
        BeerOrderDTO order = order();
        OffsetDateTime time = OffsetDateTime.of(2026, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC);

        CloudEvent event = OrderPlacedCloudEvent.create(order, SOURCE, "event-id", time);

        assertEquals("event-id", event.getId());
        assertEquals(time, event.getTime());
    }

    @Test
    void createOmitsSubjectWhenOrderIdIsMissing() {
        CloudEvent event = OrderPlacedCloudEvent.create(BeerOrderDTO.builder().customerRef("ref").build(), SOURCE);

        assertNull(event.getSubject());
    }

    @Test
    void createRejectsMissingDataOrSource() {
        assertThrows(NullPointerException.class, () -> OrderPlacedCloudEvent.create(null, SOURCE));
        assertThrows(NullPointerException.class, () -> OrderPlacedCloudEvent.create(order(), null));
    }

    @Test
    void dataRejectsWrongCloudEventType() {
        CloudEvent event = DrinkRequestCloudEvent.create(line(), SOURCE);

        assertThrows(IllegalArgumentException.class, () -> OrderPlacedCloudEvent.data(event));
    }

    @Test
    void jsonFormatRoundTripKeepsPayload() {
        BeerOrderDTO order = order();
        CloudEvent event = OrderPlacedCloudEvent.create(order, SOURCE);
        JsonFormat format = new JsonFormat();

        CloudEvent decoded = format.deserialize(format.serialize(event));

        assertEquals(OrderPlacedCloudEvent.TYPE, decoded.getType());
        assertEquals(order, OrderPlacedCloudEvent.data(decoded));
    }

    private static BeerOrderDTO order() {
        BeerDTO beer = BeerDTO.builder()
            .id(UUID.randomUUID())
            .beerName("Test Beer")
            .beerStyle(BeerStyle.ALE)
            .upc("123456")
            .price(new BigDecimal("9.99"))
            .build();
        BeerOrderLineDTO line = BeerOrderLineDTO.builder().id(UUID.randomUUID()).beer(beer).orderQuantity(2).build();
        return BeerOrderDTO.builder()
            .id(UUID.randomUUID())
            .customerRef("customer-ref")
            .paymentAmount(new BigDecimal("19.98"))
            .beerOrderLines(Set.of(line))
            .build();
    }

    private static BeerOrderLineDTO line() {
        return BeerOrderLineDTO.builder().id(UUID.randomUUID()).orderQuantity(1).build();
    }

}
