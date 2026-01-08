package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AISceneryVM.kt */
/* loaded from: classes10.dex */
public final class wg extends Lambda implements Function3<Bitmap, Integer, Integer, Unit> {
    final /* synthetic */ pg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg(pg pgVar) {
        super(3);
        this.this$0 = pgVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2) {
        invoke(bitmap, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap D = w52.D(i, i2, bitmap);
        k8i<Bitmap> k8i = this.this$0.f;
        if (k8i != null) {
            Intrinsics.checkNotNull(D);
            k8i.a(D);
        }
        Bitmap D2 = w52.D(4096, 4096, bitmap);
        pg pgVar = this.this$0;
        Intrinsics.checkNotNull(D2);
        pgVar.getClass();
        pgVar.f9810a.B(new xr3(3, D2, pgVar));
    }
}
