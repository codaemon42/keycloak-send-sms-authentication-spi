package com.nemileon.keycloak.auth.otp.smsotp;

import java.util.Map;

public class SMSOTPProperties {
    // SPI SPECIFIC TERMS
    public static final String PROVIDER_ID = "SMS OTP PROVIDER";
    public static final String CONFIG_DISPLAY_TYPE = "Send & Verify OTP via SMS";
    public static final String CONFIG_HELPER_TEXT = "Send to users on initiate & Verify OTP on submit";

    public static final String DEFAULT_PHONE_ATTR = "phoneNumber";
    public static final String CONFIG_PROPERTY_PHONE_ATTR_NAME = "phoneNumberAttr";

    // ADMIN CONFIG SPECIFIC TERMS
    public static final String DEFAULT_LABEL_TEXT = "ENTER OTP CODE";
    public static final String CONFIG_PROPERTY_LABELTEXT_NAME = "labelText";

    public static final String DEFAULT_BUTTON_TEXT = "VERIFY";
    public static final String CONFIG_PROPERTY_BUTTONTEXT_NAME = "buttonText";

    // TEMPLATE SPECIFIC TERMS
    public static final String OTP_FORM = "SMSOTPVerify.ftl";
    public static final String OTP_FIELD = "otp";
    public static final String OTP_VALIDATION_ERROR_MSG = "Invalid OTP";

    // === CENTRALIZED CONFIG DEFAULTS MAP ===
    public static final Map<String, String> DEFAULTS = Map.ofEntries(
        Map.entry(CONFIG_PROPERTY_LABELTEXT_NAME, DEFAULT_LABEL_TEXT),
        Map.entry(CONFIG_PROPERTY_BUTTONTEXT_NAME, DEFAULT_BUTTON_TEXT),
        Map.entry(CONFIG_PROPERTY_PHONE_ATTR_NAME, DEFAULT_PHONE_ATTR)
    );
}
