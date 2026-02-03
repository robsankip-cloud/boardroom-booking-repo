package com.example.boardroombooking.common.exception;

import java.time.Instant;

public record ErrorDetails(Instant timestamp, String message) {
}
