package com.nemileon.keycloak.auth.otp.smssender;


import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.Authenticator;
import org.keycloak.models.AuthenticatorConfigModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;

import java.util.Map;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class SMSSenderAuthenticator implements Authenticator {
    private static final Logger logger = Logger.getLogger(SMSSenderAuthenticator.class.getName());

    @Override
    public void authenticate(AuthenticationFlowContext authFlowContext) {
        authFlowContext.success();
    }

    @Override
    public void action(AuthenticationFlowContext authFlowContext) {
        authFlowContext.success();
    }

    /**
     * Get Config Properties
     * */
    private Map<String, String> getConfigs(AuthenticationFlowContext authFlowContext) {
        Map<String, String> cfg = Optional.ofNullable(authFlowContext.getAuthenticatorConfig())
                .map(AuthenticatorConfigModel::getConfig)
                .orElse(Map.of());

        return SMSSenderProperties.DEFAULTS.keySet().stream()
                .collect(Collectors.toMap(
                        key -> key,
                        key -> Optional.ofNullable(cfg.get(key)).orElse(SMSSenderProperties.DEFAULTS.get(key))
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
