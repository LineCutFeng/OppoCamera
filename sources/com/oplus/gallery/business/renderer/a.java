package com.oplus.gallery.business.renderer;

import com.oplus.aiunit.vision.p9e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SfImageRenderer.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function1<p9e, Unit> {
    public static final a INSTANCE = new a();

    public a() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(p9e p9e) {
        invoke(p9e);
        return Unit.INSTANCE;
    }

    public final void invoke(p9e p9e) {
        Intrinsics.checkNotNullParameter(p9e, "it");
        p9e.onContentChanged();
    }
}
