package com.mia_princz.aoc.common.day01.enterprise.adapter.in;

import com.mia_princz.aoc.common.day01.enterprise.application.event.IdentifierParsedEventPublisher;
import com.mia_princz.aoc.common.day01.enterprise.application.port.out.TokenizationStrategy;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.framework.config.EnterpriseConfigurationProperties;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

public class StreamingDigitSequenceTokenizationStrategyImpl implements TokenizationStrategy {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private EnterpriseConfigurationProperties configurationProperties;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private IdentifierParsedEventPublisher identifierParsedEventPublisher;

    @Override
    public void tokenizeAndPublish(InputStream inputStream) {
        try (inputStream) {
            byte[] buffer = new byte[configurationProperties.getInputBufferSizeInBytes()];
            int accumulator = 0;
            boolean insideDigitSequence = false;
            for (int bytesRead; (bytesRead = inputStream.read(buffer)) > 0; ){
                for (int i = 0; i < bytesRead; i++) {
                    int digit = buffer[i] - '0';
                    if (digit >= 0 && digit <= 9) {
                        accumulator = Math.addExact(Math.multiplyExact(accumulator, 10), digit);
                        insideDigitSequence = true;
                    } else if (insideDigitSequence) {
                        identifierParsedEventPublisher.publish(new ContainerIdentifierValueObject(accumulator));
                        accumulator = 0;
                        insideDigitSequence = false;
                    }
                }
            }
            if (insideDigitSequence) {
                identifierParsedEventPublisher.publish(new ContainerIdentifierValueObject(accumulator));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
