package com.aditya.demo;

import org.apache.coyote.http11.filters.SavedRequestInputFilter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RetryScheduler {
    private final EventService eventService;
    private final EventQueue eventQueue;
    private final JdbcTemplate jdbcTemplate;
    public RetryScheduler(EventQueue eventQueue, JdbcTemplate jdbcTemplate, EventService eventService){
        this.eventQueue=eventQueue;
        this.jdbcTemplate=jdbcTemplate;
        this.eventService= eventService;
    }
    @Scheduled(fixedDelay = 1000)
    public void CheckForRetries(){
        System.out.println("RETRY SCHEDULER RUNNING");
        List<EventRequest> events= eventService.getRetryableEvents
                ();
        for (EventRequest event: events){
            System.out.printf("RETRY READY"+ event.getEventId());
            eventQueue.enqueue(event);
        }






    }
}