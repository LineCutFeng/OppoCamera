package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageCacheRequest.kt */
/* loaded from: classes8.dex */
public final class sra extends Lambda implements Function1<fcb, Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ ColorSpace $bitmapColorSpace;
    final /* synthetic */ boolean $losslessCache;
    final /* synthetic */ pra this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sra(Bitmap bitmap, ColorSpace colorSpace, pra pra, boolean z) {
        super(1);
        this.$bitmap = bitmap;
        this.$bitmapColorSpace = colorSpace;
        this.this$0 = pra;
        this.$losslessCache = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fcb fcb) {
        invoke(fcb);
        return Unit.INSTANCE;
    }

    public final void invoke(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "it");
        Bitmap bitmap = this.$bitmap;
        Bitmap copy = bitmap.copy(a42.f(bitmap), true);
        ColorSpace colorSpace = this.$bitmapColorSpace;
        if (colorSpace == null) {
            mk4.f7211a.getClass();
            colorSpace = mk4.b;
        }
        copy.setColorSpace(colorSpace);
        pra pra = this.this$0;
        Intrinsics.checkNotNull(copy);
        pra.d(fcb, copy, this.this$0.g, this.$losslessCache);
        copy.recycle();
    }
}
