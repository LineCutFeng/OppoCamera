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
public final class plh extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $result;
    final /* synthetic */ qlh this$0;

    /* compiled from: PreProcessHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $responseCode;
        final /* synthetic */ Bitmap $scaledBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, int i) {
            super(0);
            this.$scaledBitmap = bitmap;
            this.$responseCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("requestBitmapWithoutSpecialRecord, onBitmapReceive, bitmap:");
            sb.append(this.$scaledBitmap);
            sb.append(", width:");
            mqa.a(this.$scaledBitmap, sb, ", height:");
            rpb.a(this.$scaledBitmap, sb, ", responseCode:");
            sb.append(this.$responseCode);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public plh(Function1<? super Bitmap, Unit> function1, qlh qlh) {
        super(4);
        this.$result = function1;
        this.this$0 = qlh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap v = w52.v(bitmap, 1536, 1536);
        if (v != null) {
            bitmap = v;
        }
        kg8.c("AiCompositionProxy", 3, new a(bitmap, i3));
        this.$result.invoke(bitmap);
        qlh qlh = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = qlh.d;
        if (aVar != null) {
            qlh.f9049a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            qlh.d = null;
        }
    }
}
