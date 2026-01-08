package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b4a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class c0k extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ a4a $clip;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ d4a $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0k(b4a b4a, a4a a4a, d4a d4a) {
        super(1);
        this.$editor = b4a;
        this.$clip = a4a;
        this.$this_apply = d4a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "it");
        b4a.a.e(this.$editor, this.$clip, this.$this_apply, true, false, 8);
    }
}
