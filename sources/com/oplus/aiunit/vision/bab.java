package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuBeautyProcessor.kt */
/* loaded from: classes10.dex */
public final class bab extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ s9b this$0;

    /* compiled from: IpuBeautyProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Bitmap $receiveBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, Bitmap bitmap2) {
            super(0);
            this.$receiveBitmap = bitmap;
            this.$bitmap = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createBitmapAssertAndSink onBitmapReceive , receiveBitmap = " + this.$receiveBitmap + " , bitmap = " + this.$bitmap;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bab(s9b s9b, Bitmap bitmap) {
        super(4);
        this.this$0 = s9b;
        this.$bitmap = bitmap;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "receiveBitmap");
        kg8.c("IpuBeautyProcessor", 3, new a(bitmap, this.$bitmap));
        s9b s9b = this.this$0;
        Function2<? super Bitmap, ? super Boolean, Unit> function2 = s9b.r;
        if (function2 != null) {
            function2.invoke(bitmap, Boolean.valueOf(!s9b.p));
        }
        if (this.this$0.p) {
            bitmap.recycle();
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
