package com.oplus.aiunit.vision;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveDecode.kt */
/* loaded from: classes9.dex */
public interface wod {
    public static final /* synthetic */ int b = 0;

    /* compiled from: OLiveDecode.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static xod a(String str) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            return new xod(new tv7(str));
        }
    }

    @JvmStatic
    static xod g(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return new xod(new tv7(str));
    }

    boolean a();

    npd b();

    InputStream c();

    InputStream e();

    boolean f(File file);

    InputStream h();

    boolean j(OutputStream outputStream);
}
