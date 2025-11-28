package com.nemileon.keycloak.auth.otp.smssender;

import org.keycloak.Config;
import org.keycloak.authentication.Authenticator;
import org.keycloak.authentication.AuthenticatorFactory;
import org.keycloak.models.AuthenticationExecutionModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.provider.ProviderConfigProperty;

import java.util.ArrayList;
import java.util.List;

public class SMSSenderAuthenticatorFactory implements AuthenticatorFactory {

    @Override
    public String getDisplayType() {
        return SMSSenderProperties.CONFIG_DISPLAY_TYPE;
    }

    @Override
    public String getReferenceCategory() {
        return SMSSenderProperties.CONFIG_DISPLAY_TYPE;
    }

    @Override
    public boolean isConfigurable() {
        return true;
    }

    @Override
    public AuthenticationExecutionModel.Requirement[] getRequirementChoices() {
        return new AuthenticationExecutionModel.Requirement[]{
                AuthenticationExecutionModel.Requirement.REQUIRED,
                AuthenticationExecutionModel.Requirement.ALTERNATIVE,
                AuthenticationExecutionModel.Requirement.DISABLED
        };
    }

    @Override
    public boolean isUserSetupAllowed() {
        return false;
    }

    @Override
    public String getHelpText() {
        return SMSSenderProperties.CONFIG_HELPER_TEXT;
    }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        List<ProviderConfigProperty> configProperties = new ArrayList<>();

        ProviderConfigProperty phoneNumberProperty = new ProviderConfigProperty();
        phoneNumberProperty.setName(SMSSenderProperties.CONFIG_PROPERTY_PHONE_ATTR_NAME);
        phoneNumberProperty.setLabel("Phone Number Attribute");
        phoneNumberProperty.setHelpText("The name of the user-attribute that holds the phone number");
        phoneNumberProperty.setType(ProviderConfigProperty.STRING_TYPE);
        phoneNumberProperty.setDefaultValue(SMSSenderProperties.DEFAULT_PHONE_ATTR);

        configProperties.add(phoneNumberProperty);
        return configProperties;
    }

    @Override
    public Authenticator create(KeycloakSession keycloakSession) {
        return new SMSSenderAuthenticator();
    }

    @Override
    public void init(Config.Scope scope) {

    }

    @Override
    public void postInit(KeycloakSessionFactory keycloakSessionFactory) {

    }

    @Override
    public void close() {

    }

    @Override
    public String getId() {
        return SMSSenderProperties.PROVIDER_ID;
    }
}
