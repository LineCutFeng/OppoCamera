package com.oplus.aiunit.vision;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: Util.java */
/* loaded from: classes5.dex */
public final class k9n {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f6243a = Charset.forName("US-ASCII");

    static {
        Charset.forName("UTF-8");
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException(zv7.a("failed to delete file: ", file2));
                }
            }
            return;
        }
        throw new IOException(zv7.a("not a readable directory: ", file));
    }
}
