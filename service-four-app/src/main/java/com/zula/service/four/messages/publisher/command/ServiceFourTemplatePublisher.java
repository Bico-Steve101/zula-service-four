package com.zula.service.four.messages.publisher.command;

import com.zula.service.four.messages.command.ServiceFourTemplateCommand;
import com.zula.queue.core.CommandPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Example publisher to mirror the admin-side publishing pattern.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceFourTemplatePublisher {

    private final CommandPublisher commandPublisher;

    public void publish(ServiceFourTemplateCommand command) {
        log.info("Publishing template command for service-four with sampleField={}", command.getSampleField());
        commandPublisher.sendCommand(command);
    }
}
