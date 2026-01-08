package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class rn2 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ mn2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rn2(mn2 mn2) {
        super(1);
        this.this$0 = mn2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        vbb vbb;
        mn2 mn2 = this.this$0;
        Lazy<Integer> lazy = mn2.l;
        ls4 f = mn2.f();
        hn2 hn2 = f instanceof hn2 ? (hn2) f : null;
        if (hn2 != null) {
            mn2 mn22 = this.this$0;
            if (bitmap != null && !bitmap.isRecycled() && (vbb = (vbb) mn22.c.A.b(0)) != null) {
                f5m a2 = mn2.a(mn22, bitmap, 1);
                if (a2 != null) {
                    hn2.k(hn2, a2, vbb.getId(), 1);
                }
                f5m a3 = mn2.a(mn22, bitmap, 3);
                if (a3 != null) {
                    hn2.k(hn2, a3, vbb.getId(), 3);
                }
            }
        }
    }
}
