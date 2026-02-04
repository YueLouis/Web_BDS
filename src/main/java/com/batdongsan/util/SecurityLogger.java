package com.batdongsan.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A09: Security Logging & Monitoring
 * Centralized security event logging
 */
public class SecurityLogger {

    private static final Logger logger = LoggerFactory.getLogger("SecurityLogger");

    public static void logInfo(String message) {
        logger.info("[SECURITY] " + message);
    }

    public static void logWarning(String message) {
        logger.warn("[SECURITY-WARNING] " + message);
    }

    public static void logError(String message, Exception e) {
        logger.error("[SECURITY-ERROR] " + message, e);
    }

    public static void logCritical(String message) {
        logger.error("[SECURITY-CRITICAL] " + message);
    }
}
