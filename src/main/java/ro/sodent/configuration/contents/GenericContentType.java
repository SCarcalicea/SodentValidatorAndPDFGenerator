package ro.sodent.configuration.contents;

import java.io.IOException;

public interface GenericContentType {

    public void generateContentBox(float x, float y, float width, float height) throws IOException;
}
