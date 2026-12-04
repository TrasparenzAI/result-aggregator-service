/*
 * Copyright (C) 2024 Consiglio Nazionale delle Ricerche
 *
 *     This program is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU Affero General Public License as
 *     published by the Free Software Foundation, either version 3 of the
 *     License, or (at your option) any later version.
 *
 *     This program is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU Affero General Public License for more details.
 *
 *     You should have received a copy of the GNU Affero General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package it.cnr.anac.transparency.resultaggregator;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.info.BuildProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configurazione dei parametri generali della documentazione tramite OpenAPI.
 * La versione del servizio è letta dalle informazioni di build (META-INF/build-info.properties).
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(title = "Transparency Results Aggregator Service", 
    description = "Transparency Results Aggregator Service si occupa di aggregare i risultati delle verifiche di conformità "
        + "completandoli con informazioni prelevate da altri servizi."),
    servers = {
        @Server(url = "/result-aggregator-service", description = "Transparency Results Aggregator Service URL"),
        @Server(url = "/", description = "Transparency Results Aggregator Service URL")}
    )
@SecuritySchemes(value = {
    @SecurityScheme(
        name = "bearer_authentication",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer")
})
public class OpenApiConfiguration {

  /**
   * Imposta nella documentazione OpenAPI la versione del servizio presa dalle informazioni
   * di build generate dal goal build-info dello spring-boot-maven-plugin.
   */
  @Bean
  OpenApiCustomizer buildVersionOpenApiCustomizer(ObjectProvider<BuildProperties> buildProperties) {
    return openApi -> buildProperties.ifAvailable(
        build -> openApi.getInfo().setVersion(build.getVersion()));
  }
}