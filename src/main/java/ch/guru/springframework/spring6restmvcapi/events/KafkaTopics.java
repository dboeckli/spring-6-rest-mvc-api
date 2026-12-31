package ch.guru.springframework.spring6restmvcapi.events;

/**
 * Kafka topic names shared by the drink saga services.
 * <p>
 * These names are part of the wire contract and stay unchanged during the CloudEvents
 * migration.
 */
public final class KafkaTopics {

    public static final String ORDER_PLACED_TOPIC = "order.placed";

    public static final String DRINK_REQUEST_ICE_COLD_TOPIC = "drink.request.icecold";

    public static final String DRINK_REQUEST_COLD_TOPIC = "drink.request.cold";

    public static final String DRINK_REQUEST_COOL_TOPIC = "drink.request.cool";

    public static final String DRINK_PREPARED_TOPIC = "drink.prepared";

    private KafkaTopics() {
    }

}
