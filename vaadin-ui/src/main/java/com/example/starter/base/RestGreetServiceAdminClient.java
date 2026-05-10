package com.example.starter.base;

import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/hello-admin")
@RegisterRestClient
/* This annotation from quarkus-oidc-token-propagation
 * takes the current users access token and adds
 * "Authorization: Bearer token" header to the REST calls.
 */
@AccessToken
public interface RestGreetServiceAdminClient {

        @GET
        String hello();

}
