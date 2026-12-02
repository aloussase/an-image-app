package net.frustrated_labs.an_image_app.domain;

public interface ImageService {
    /**
     * Save the image contained in the provided bytes argument.
     * @param imageBytes The image bytes.
     */
    void saveImage(byte[] imageBytes);
}
