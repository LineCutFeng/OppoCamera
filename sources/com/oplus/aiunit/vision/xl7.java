package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.h16;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractCacheStack.kt */
/* loaded from: classes10.dex */
public abstract class xl7<T extends h16, S> extends op<T, T, S> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xl7(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cacheName");
    }

    public boolean k() {
        return false;
    }
}
