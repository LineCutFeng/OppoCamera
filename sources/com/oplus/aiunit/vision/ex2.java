package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallbackReference.kt */
/* loaded from: classes4.dex */
public final class ex2 extends Lambda implements Function0<Handler> {
    public static final ex2 INSTANCE = new ex2();

    public ex2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
