package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkVM.kt */
/* loaded from: classes10.dex */
public final class e1o extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ z0o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1o(z0o z0o) {
        super(1);
        this.this$0 = z0o;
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
        z0o.o(this.this$0, mp6, WatermarkCode.REMOVE_WATERMARK);
    }
}
