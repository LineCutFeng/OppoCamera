package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasePhotoPageTransitionAdapter.kt */
/* loaded from: classes8.dex */
public final class zs1 extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ o6f $adapter;
    final /* synthetic */ wy4 $cropRect;
    final /* synthetic */ at1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(o6f o6f, wy4 wy4, at1 at1) {
        super(1);
        this.$adapter = o6f;
        this.$cropRect = wy4;
        this.this$0 = at1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.$adapter.b(drawable, this.$cropRect, this.this$0.B());
    }
}
