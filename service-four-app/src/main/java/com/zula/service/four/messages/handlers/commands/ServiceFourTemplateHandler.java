package com.zula.service.four.messages.handlers.commands;

import com.zula.service.four.messages.command.ServiceFourTemplateCommand;
import com.zula.queue.core.BaseCommandHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Template handler showing how to connect the generated command to your business logic.
 */
@Slf4j
@Component
public class ServiceFourTemplateHandler extends BaseCommandHandler<ServiceFourTemplateCommand> {

    @Override
    public void processMessage(ServiceFourTemplateCommand command) {
        log.info("Handling template command for service-four: {}", command);
        // TODO: add your domain logic here
    }
}
