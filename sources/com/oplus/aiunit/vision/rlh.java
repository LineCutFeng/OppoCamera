package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreProcessHelper.kt */
/* loaded from: classes10.dex */
public final class rlh extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ qlh this$0;

    /* compiled from: PreProcessHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $scaledBitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, long j) {
            super(0);
            this.$scaledBitmap = bitmap;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("requestStackTopBitmap, onBitmapReceive, bitmap[");
            zgl.a(this.$scaledBitmap, sb, 'x');
            rpb.a(this.$scaledBitmap, sb, "], cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rlh(Function1<? super Bitmap, Unit> function1, qlh qlh, long j) {
        super(4);
        this.$result = function1;
        this.this$0 = qlh;
        this.$startTime = j;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap v = w52.v(bitmap, 1536, 1536);
        if (v != null) {
            bitmap = v;
        }
        kg8.c("AiCompositionProxy.PreProcess", 3, new a(bitmap, this.$startTime));
        this.$result.invoke(bitmap);
        qlh qlh = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = qlh.c;
        if (aVar != null) {
            qlh.f9049a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            qlh.c = null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
