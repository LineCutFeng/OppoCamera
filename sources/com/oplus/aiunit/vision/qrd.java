package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class qrd extends Lambda implements Function0<Handler> {
    public static final qrd INSTANCE = new qrd();

    public qrd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
