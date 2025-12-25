package io.FormatterFactory;
import io.Formatter.*;

public class TxtFormatterFactory {
    public Formatter creatFormatter(){
        return new TxtFormatter();
    }
}
