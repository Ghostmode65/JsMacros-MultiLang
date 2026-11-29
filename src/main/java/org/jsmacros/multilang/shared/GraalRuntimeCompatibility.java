package org.jsmacros.multilang.shared;

public final class GraalRuntimeCompatibility {
    private GraalRuntimeCompatibility() {}

    public static void initialize() {
        if (System.getProperty("truffle.UseFallbackRuntime") != null
            || !System.getProperty("java.vendor.version", "").contains("GraalVM")) return;
        try {
            Class.forName("jdk.vm.ci.services.Services", false, ClassLoader.getPlatformClassLoader())
                .getDeclaredField("IS_BUILDING_NATIVE_IMAGE");
        } catch (ClassNotFoundException | NoSuchFieldException | LinkageError e) {
            // Graal 24's optimizing runtime expects this JVMCI field.
            System.setProperty("truffle.UseFallbackRuntime", "true");
        }
    }
}
