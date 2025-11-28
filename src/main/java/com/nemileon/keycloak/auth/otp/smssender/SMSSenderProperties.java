package com.nemileon.keycloak.auth.otp.smssender;

import java.util.Map;

public class SMSSenderProperties {
    // SPI SPECIFIC TERMS
    public static final String PROVIDER_ID = "send-otp-sms";
    public static final String CONFIG_DISPLAY_TYPE = "Send OTP via sms";
    public static final String CONFIG_HELPER_TEXT = "Send OTP to users";

    public static final String DEFAULT_PHONE_ATTR = "phoneNumber";
    public static final String CONFIG_PROPERTY_PHONE_ATTR_NAME = "phoneNumberAttr";

    // === CENTRALIZED CONFIG DEFAULTS MAP ===
    public static final Map<String, String> DEFAULTS = Map.ofEntries(
        Map.entry(CONFIG_PROPERTY_PHONE_ATTR_NAME, DEFAULT_PHONE_ATTR)
    );
}
