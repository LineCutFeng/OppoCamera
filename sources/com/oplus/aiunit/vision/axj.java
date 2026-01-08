package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorPickedEngine.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class axj extends FunctionReferenceImpl implements Function1<Context, fxj> {
    public static final axj INSTANCE = new axj();

    public axj() {
        super(1, fxj.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    public final fxj invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        return new fxj();
    }
}
