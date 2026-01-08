package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.asset.b;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public interface xi7 {
    Function1<Float, Unit> a();

    void c(j94 j94);

    void cancel();

    void e(i94 i94);

    void f(k94 k94);

    qi7 getOptions();

    float getProgress();

    Function1<b, Map<String, Object>> h();

    boolean isCancelled();

    boolean isCompleted();
}
