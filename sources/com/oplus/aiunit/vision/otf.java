package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalContent.kt */
/* loaded from: classes9.dex */
public final class otf extends Lambda implements Function1<View, Unit> {
    public static final otf INSTANCE = new otf();

    public otf() {
        super(1);
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "$this$null");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }
}
