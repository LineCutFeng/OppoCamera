package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SsaQualityScanner.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class z5l extends FunctionReferenceImpl implements Function1<Context, a6l> {
    public static final z5l INSTANCE = new z5l();

    public z5l() {
        super(1, a6l.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    public final a6l invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        return new a6l(context);
    }
}
