package org.kiedygramy.backend.model.boardgame;

import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class BoardGamePublicIdGenerator {

    private static final int VERSION = 1;

    static String generate() {
        final var randomDigits = IntStream.range(0, 6)
                                          .map(idx -> ThreadLocalRandom.current()
                                                                     .nextInt(10))
                                          .mapToObj(String::valueOf)
                                          .collect(Collectors.joining());
        final var timestamp = String.valueOf(System.currentTimeMillis());
        final var shortTimestamp = timestamp.substring(timestamp.length() - 6);

        return "BG" + VERSION + randomDigits + shortTimestamp;
    }
}
