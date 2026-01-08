package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DefaultImageStoringAdapter.kt */
/* loaded from: classes8.dex */
public final class ka5 extends Lambda implements Function1<ContentValues, Unit> {
    public static final ka5 INSTANCE = new ka5();

    public ka5() {
        super(1);
    }

    public final void invoke(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ContentValues contentValues) {
        invoke(contentValues);
        return Unit.INSTANCE;
    }
}
