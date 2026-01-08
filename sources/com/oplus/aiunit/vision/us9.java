package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.exif.raw.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrOliveTransformImpl.kt */
/* loaded from: classes6.dex */
public final class us9 extends Lambda implements Function1<b.c, Unit> {
    public static final us9 INSTANCE = new us9();

    public us9() {
        super(1);
    }

    public final void invoke(b.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }
}
