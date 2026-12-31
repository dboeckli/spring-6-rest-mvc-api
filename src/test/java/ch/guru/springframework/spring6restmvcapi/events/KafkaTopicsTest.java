package ch.guru.springframework.spring6restmvcapi.events;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KafkaTopicsTest {

    @Test
    void topicNamesStayUnchanged() {
        assertEquals("order.placed", KafkaTopics.ORDER_PLACED_TOPIC);
        assertEquals("drink.request.icecold", KafkaTopics.DRINK_REQUEST_ICE_COLD_TOPIC);
        assertEquals("drink.request.cold", KafkaTopics.DRINK_REQUEST_COLD_TOPIC);
        assertEquals("drink.request.cool", KafkaTopics.DRINK_REQUEST_COOL_TOPIC);
        assertEquals("drink.prepared", KafkaTopics.DRINK_PREPARED_TOPIC);
    }

    @Test
    void topicNamesAreUnique() {
        Set<String> topics = Set.of(KafkaTopics.ORDER_PLACED_TOPIC, KafkaTopics.DRINK_REQUEST_ICE_COLD_TOPIC,
                KafkaTopics.DRINK_REQUEST_COLD_TOPIC, KafkaTopics.DRINK_REQUEST_COOL_TOPIC,
                KafkaTopics.DRINK_PREPARED_TOPIC);

        assertEquals(5, topics.size());
    }

}
