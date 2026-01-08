package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqaQualityScanner.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class wab extends FunctionReferenceImpl implements Function1<Context, xab> {
    public static final wab INSTANCE = new wab();

    public wab() {
        super(1, xab.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    public final xab invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        return new xab(context);
    }
}
