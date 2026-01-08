package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxTextureWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class pk9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $source;
    final /* synthetic */ nk9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pk9(Bitmap bitmap, nk9 nk9) {
        super(0);
        this.$source = bitmap;
        this.this$0 = nk9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Bitmap bitmap = this.$source;
        a aVar = new Function3<vyl, Bitmap, Integer, Boolean>(this.this$0.c) { // from class: com.oplus.aiunit.vision.pk9.a
            public final Boolean invoke(vyl vyl, Bitmap bitmap2, int i) {
                Intrinsics.checkNotNullParameter(vyl, "p0");
                Intrinsics.checkNotNullParameter(bitmap2, "p1");
                ((qzl) this.receiver).getClass();
                return Boolean.valueOf(qzl.a(vyl, bitmap2, i));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(vyl vyl, Bitmap bitmap2, Integer num) {
                return invoke(vyl, bitmap2, num.intValue());
            }
        };
        return "[createGainmap] failed to update gainmap for " + bitmap + ", check error in " + aVar;
    }
}
