package com.oplus.aiunit.vision;

import android.os.Trace;
import androidx.annotation.RequiresApi;

/* compiled from: TraceNative.java */
/* loaded from: classes7.dex */
public final class ukm {
    @RequiresApi(api = 29)
    public static void a(String str) {
        int i = kbn.f6254a;
        Trace.traceBegin(2, str);
    }

    @RequiresApi(api = 29)
    public static void b() {
        int i = kbn.f6254a;
        Trace.traceEnd(2);
    }
}
