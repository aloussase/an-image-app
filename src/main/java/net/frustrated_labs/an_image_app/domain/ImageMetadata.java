package net.frustrated_labs.an_image_app.domain;

import java.util.Optional;

public record ImageMetadata(
        String id,
        Optional<String> title,
        Optional<String> description,
        String location
) {
}
