package net.nikdo53.neobackports.extensions;

public interface IScreenBlurExtension {
    default boolean useBackgroundBlur() {
        return false;
    }
}
