package org.tensorflow;

import com.oplus.aiunit.vision.gco;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class TensorFlow {
    static {
        a();
    }

    public static void a() {
        boolean z;
        boolean z2 = gco.f4533a;
        boolean z3 = true;
        try {
            version();
            gco.b("isLoaded: true");
            z = true;
        } catch (UnsatisfiedLinkError unused) {
            z = false;
        }
        if (!z) {
            try {
                System.loadLibrary("tensorflow_jni");
            } catch (UnsatisfiedLinkError e) {
                gco.b("tryLoadLibraryFailed: " + e.getMessage());
                z3 = false;
            }
            if (!z3) {
                String c = gco.c("tensorflow_jni");
                gco.b("jniResourceName: " + c);
                InputStream resourceAsStream = gco.class.getClassLoader().getResourceAsStream(c);
                String c2 = gco.c("tensorflow_framework");
                gco.b("frameworkResourceName: " + c2);
                InputStream resourceAsStream2 = gco.class.getClassLoader().getResourceAsStream(c2);
                if (resourceAsStream != null) {
                    try {
                        File e2 = gco.e();
                        e2.deleteOnExit();
                        String file = e2.toString();
                        if (resourceAsStream2 != null) {
                            gco.a(resourceAsStream2, "tensorflow_framework", file);
                        } else {
                            gco.b(c2 + " not found. This is fine assuming " + c + " is not built to depend on it.");
                        }
                        System.load(gco.a(resourceAsStream, "tensorflow_jni", file));
                    } catch (IOException e3) {
                        throw new UnsatisfiedLinkError(String.format("Unable to extract native library into a temporary file (%s)", e3.toString()));
                    }
                } else {
                    String d = gco.d();
                    String lowerCase = System.getProperty("os.arch").toLowerCase();
                    if (lowerCase.equals("amd64")) {
                        lowerCase = "x86_64";
                    }
                    throw new UnsatisfiedLinkError(String.format("Cannot find TensorFlow native library for OS: %s, architecture: %s. See https://github.com/tensorflow/tensorflow/tree/master/tensorflow/java/README.md for possible solutions (such as building the library from source). Additional information on attempts to find the native library can be obtained by adding org.tensorflow.NativeLibrary.DEBUG=1 to the system properties of the JVM.", d, lowerCase));
                }
            }
        }
    }

    public static native String version();
}
