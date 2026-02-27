package eu.rutolo.theily.theily_server.model.fedi;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
public class WebfingerResponse {

    @NonNull
    private String subject;
    private List<String> aliases;
    private List<Link> links;

    @Data
    @AllArgsConstructor
    public class Link {
        private String rel;
        private String type;
        private String href;
    }
}
