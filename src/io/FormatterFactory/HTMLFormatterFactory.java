package io.FormatterFactory;
import io.Formatter.*;

public class HTMLFormatterFactory extends FormatterFactory{

    @Override
    public Formatter createFormatter() {
        return new HTMLFormatter();
    }
    
}
