package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CustomPictureManagerFragment.kt */
/* loaded from: classes11.dex */
public final class h15 extends Lambda implements Function1<Intent, Unit> {
    public static final h15 INSTANCE = new h15();

    public h15() {
        super(1);
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "it");
        intent.addFlags(32768);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
