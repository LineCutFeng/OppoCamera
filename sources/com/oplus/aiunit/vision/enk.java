package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimilarFeatureScanner.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class enk extends FunctionReferenceImpl implements Function1<Context, fnk> {
    public static final enk INSTANCE = new enk();

    public enk() {
        super(1, fnk.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    public final fnk invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        return new fnk(context);
    }
}
