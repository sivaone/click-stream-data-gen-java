package com.github.sivaone.az;

import com.azure.messaging.eventhubs.EventData;
import com.azure.messaging.eventhubs.EventHubClientBuilder;
import com.azure.messaging.eventhubs.EventHubProducerClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.TimerTrigger;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Azure Functions with Timer trigger.
 */
public class DataGeneratorFunction {

    private static final ObjectMapper mapper = new ObjectMapper();

    @FunctionName("DataGeneratorFunction")
    public void run(
            @TimerTrigger(name = "timerInfo", schedule = "0 * * * * *") String timerInfo,
            final ExecutionContext context
    ) {
        context.getLogger().info("Java Timer trigger function executed at: " + LocalDateTime.now());

        int eventsPerMinute = Integer.parseInt(System.getenv("eventsPerMinute"));
        String ehConn = System.getenv("EVENTHUBCONNSTR_eventHubConnectionString");
        String eh = System.getenv("eventHubName");

        try (EventHubProducerClient producerClient = new EventHubClientBuilder()
                .connectionString(ehConn, eh)
                .buildProducerClient()) {

            List<EventData> events = IntStream.range(0, eventsPerMinute)
                    .mapToObj(i -> new ClickStreamEvent())
                    .map(traffic -> {
                        try {
                            return mapper.writeValueAsString(traffic);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .map(EventData::new)
                    .map(eventData -> eventData.setContentType("application/json"))
                    .map(eventData -> eventData.setMessageId(UUID.randomUUID().toString()))
                    .collect(Collectors.toList());

            producerClient.send(events);
            context.getLogger().info("Sent " + events.size() + " events to Event Hub.");
        } catch (Exception e) {
            context.getLogger().severe("Error sending events: " + e.getMessage());
        }
    }
}
