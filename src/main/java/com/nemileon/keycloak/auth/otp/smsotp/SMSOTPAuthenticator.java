package com.nemileon.keycloak.auth.otp.smsotp;


import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.AuthenticationFlowError;
import org.keycloak.authentication.Authenticator;
import org.keycloak.forms.login.LoginFormsProvider;
import org.keycloak.models.AuthenticatorConfigModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class SMSOTPAuthenticator implements Authenticator {
    private static final Logger logger = Logger.getLogger(SMSOTPAuthenticator.class.getName());

    @Override
    public void authenticate(AuthenticationFlowContext authFlowContext) {
        UserModel user = authFlowContext.getUser();
        logger.info(String.format("Email Address: %s", user.getEmail()));
        
        Map<String, String> configs = getConfigs(authFlowContext);
        String phoneAttr = configs.get(SMSOTPProperties.CONFIG_PROPERTY_PHONE_ATTR_NAME);
        logger.info(String.format("Phone number attribute: %s", phoneAttr));
        
        String phoneNumber = user.getFirstAttribute(phoneAttr);
        logger.info(String.format("Phone number: %s", phoneNumber));

        String authMethod = authFlowContext.getAuthenticationSession().getAuthNote("authMethod");
        logger.info(String.format("Auth method: %s", authMethod));

        logger.info(String.format("OTP SEND %d", 123456));

        authFlowContext.challenge(otpFormProvider(authFlowContext)
                .createForm(SMSOTPProperties.OTP_FORM));
    }

    @Override
    public void action(AuthenticationFlowContext authFlowContext) {
        Map<String, String> configs = getConfigs(authFlowContext);
        String otpValue = authFlowContext.getHttpRequest()
                .getDecodedFormParameters()
                .getFirst(SMSOTPProperties.OTP_FIELD);

        logger.info(String.format("OTP value: %s", otpValue));

        if(otpValue == null || otpValue.isEmpty()) {
            logger.info("OTP value is empty");
            authFlowContext.failureChallenge(AuthenticationFlowError.INVALID_USER,
                    otpFormProvider(authFlowContext)
                            .setError(SMSOTPProperties.OTP_VALIDATION_ERROR_MSG).createForm(SMSOTPProperties.OTP_FORM));
            return;
        }
        if(!otpValue.equals("123456")) {
            logger.info("Invalid OTP value");
            authFlowContext.failureChallenge(AuthenticationFlowError.INVALID_USER,
                    otpFormProvider(authFlowContext)
                            .setError(SMSOTPProperties.OTP_VALIDATION_ERROR_MSG).createForm(SMSOTPProperties.OTP_FORM));
            return;
        }

        logger.info("BEFORE AUTHN SUCCESS");
        authFlowContext.success();
    }

    /**
     * Additional method created to create and manage attributes in the form
     * */
    private LoginFormsProvider otpFormProvider(AuthenticationFlowContext authFlowContext) {
        Map<String, String> configs = getConfigs(authFlowContext);

        LoginFormsProvider otpForm = authFlowContext.form();
        otpForm.setAttribute(SMSOTPProperties.CONFIG_PROPERTY_LABELTEXT_NAME, configs.get(SMSOTPProperties.CONFIG_PROPERTY_LABELTEXT_NAME));
        otpForm.setAttribute(SMSOTPProperties.CONFIG_PROPERTY_BUTTONTEXT_NAME, configs.get(SMSOTPProperties.CONFIG_PROPERTY_BUTTONTEXT_NAME));

        return otpForm;
    }
    
    /**
     * Get Config Properties
     * */
    private Map<String, String> getConfigs(AuthenticationFlowContext authFlowContext) {
        Map<String, String> cfg = Optional.ofNullable(authFlowContext.getAuthenticatorConfig())
                .map(AuthenticatorConfigModel::getConfig)
                .orElse(Map.of());

        return SMSOTPProperties.DEFAULTS.keySet().stream()
                .collect(Collectors.toMap(
                        key -> key,
                        key -> Optional.ofNullable(cfg.get(key)).orElse(SMSOTPProperties.DEFAULTS.get(key))
                ));
    }

    @Override
    public boolean requiresUser() {
        return false;
    }

    @Override
    public boolean configuredFor(KeycloakSession keycloakSession, RealmModel realmModel, UserModel userModel) {
        return true;
    }

    @Override
    public void setRequiredActions(KeycloakSession keycloakSession, RealmModel realmModel, UserModel userModel) {

    }

    @Override
    public void close() {

    }
}
