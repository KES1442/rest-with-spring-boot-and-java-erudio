package com.github.kes1442.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String details) {}
