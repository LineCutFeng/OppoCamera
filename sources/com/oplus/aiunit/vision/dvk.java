package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingWindowManager.kt */
/* loaded from: classes8.dex */
public final class dvk extends Lambda implements Function1<a, Unit> {
    public static final dvk INSTANCE = new dvk();

    public dvk() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        if (!aVar.p) {
            aVar.p = true;
            String s = aVar.s();
            kg8.b(s, 3, "onStart. " + aVar.v);
        }
    }
}
