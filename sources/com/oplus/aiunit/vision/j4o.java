package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowLoadingStrategy.kt */
/* loaded from: classes10.dex */
public final class j4o extends Lambda implements Function0<Handler> {
    public static final j4o INSTANCE = new j4o();

    public j4o() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
