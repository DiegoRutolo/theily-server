package eu.rutolo.theily.theily_server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import eu.rutolo.theily.theily_server.model.fedi.WebfingerResponse;
import eu.rutolo.theily.theily_server.service.FediService;


/**
 * Controller for handling Fediverse-related endpoints.
 */
@RestController
public class FediController {

    @Autowired
    private FediService fediService;

    @GetMapping("/.well-known/webfinger")
    public WebfingerResponse getMethodName(@RequestParam String resource) {
        return fediService.handleWebfinger(resource);
    }
    
}
