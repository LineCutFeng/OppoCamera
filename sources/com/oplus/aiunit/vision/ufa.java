package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: IOUtil.java */
/* loaded from: classes12.dex */
public final class ufa {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10787a = e93.b("IOUtil");

    public static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                cj0.f(f10787a, "[closeSafely]: exception:" + e.getMessage(), null);
            }
        }
    }
}
