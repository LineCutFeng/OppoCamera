package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class t7 extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Continuation<Bitmap> $it;
    final /* synthetic */ u6 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.coroutines.Continuation<? super android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7(u6 u6Var, Continuation<? super Bitmap> continuation) {
        super(4);
        this.this$0 = u6Var;
        this.$it = continuation;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        u6 u6Var = this.this$0;
        a aVar = u6Var.f;
        if (aVar != null) {
            u6Var.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            u6Var.f = null;
        }
        this.$it.resumeWith(Result.m99constructorimpl(bitmap));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
