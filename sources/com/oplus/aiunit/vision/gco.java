package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

/* loaded from: classes3.dex */
public final class gco {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f4533a;

    static {
        boolean z;
        if (System.getProperty("org.tensorflow.NativeLibrary.DEBUG") != null) {
            z = true;
        } else {
            z = false;
        }
        f4533a = z;
    }

    /* JADX INFO: finally extract failed */
    public static String a(InputStream inputStream, String str, String str2) {
        File file = new File(str2, System.mapLibraryName(str));
        file.deleteOnExit();
        String file2 = file.toString();
        b("extracting native library to: " + file2);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[1048576];
            long j = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read >= 0) {
                    fileOutputStream.write(bArr, 0, read);
                    j += (long) read;
                } else {
                    fileOutputStream.close();
                    inputStream.close();
                    b(String.format("copied %d bytes to %s", Long.valueOf(j), file2));
                    return file2;
                }
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            inputStream.close();
            throw th;
        }
    }

    public static void b(String str) {
        if (f4533a) {
            PrintStream printStream = System.err;
            printStream.println("org.tensorflow.NativeLibrary: " + str);
        }
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder("org/tensorflow/native/");
        String d = d();
        String lowerCase = System.getProperty("os.arch").toLowerCase();
        if (lowerCase.equals("amd64")) {
            lowerCase = "x86_64";
        }
        sb.append(String.format("%s-%s/", d, lowerCase));
        sb.append(System.mapLibraryName(str));
        return sb.toString();
    }

    public static String d() {
        String lowerCase = System.getProperty("os.name").toLowerCase();
        if (lowerCase.contains("linux")) {
            return "linux";
        }
        if (lowerCase.contains("os x") || lowerCase.contains("darwin")) {
            return "darwin";
        }
        if (lowerCase.contains("windows")) {
            return "windows";
        }
        return lowerCase.replaceAll("\\s", "");
    }

    public static File e() {
        File file = new File(System.getProperty("java.io.tmpdir"));
        String str = "tensorflow_native_libraries-" + System.currentTimeMillis() + "-";
        for (int i = 0; i < 1000; i++) {
            File file2 = new File(file, str + i);
            if (file2.mkdir()) {
                return file2;
            }
        }
        throw new IllegalStateException(if3.a("Could not create a temporary directory (tried to make ", str, "*) to extract TensorFlow native libraries."));
    }
}
