package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class xe1 extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ le1 this$0;

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, long j) {
            super(0);
            this.$bitmap = bitmap;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("requestStackTopBitmap, onBitmapReceive, bitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            rpb.a(this.$bitmap, sb, ", cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xe1(le1 le1, Function1<? super Bitmap, Unit> function1, long j) {
        super(4);
        this.this$0 = le1;
        this.$result = function1;
        this.$startTime = j;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("AiCompositionProxy.Adjustment", 3, new a(bitmap, this.$startTime));
        le1 le1 = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = le1.j;
        if (aVar != null) {
            le1.f6725a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            le1.j = null;
        }
        this.$result.invoke(bitmap);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
