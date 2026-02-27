package eu.rutolo.theily.theily_server.service;

import java.util.List;

import org.springframework.stereotype.Service;

import eu.rutolo.theily.theily_server.model.fedi.WebfingerResponse;

@Service
public class FediService {

    public WebfingerResponse handleWebfinger(String resource) {
        String username = "user";

        WebfingerResponse response = new WebfingerResponse(resource);
        response.setAliases(List.of(username));
        response.setLinks(List
                .of(response.new Link("self", "application/activity+json", "https://theily.rutolo.eu/" + username)));

        return response;
    }

}
