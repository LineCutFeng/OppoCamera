package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OrigDownloadTask.kt */
/* loaded from: classes8.dex */
public final class vje extends Lambda implements Function0<Handler> {
    public static final vje INSTANCE = new vje();

    public vje() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
