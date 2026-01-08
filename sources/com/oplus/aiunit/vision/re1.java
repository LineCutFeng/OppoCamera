package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class re1 extends Lambda implements Function2<gv, Bitmap, Unit> {
    final /* synthetic */ le1 this$0;

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gv $emitRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gv gvVar) {
            super(0);
            this.$emitRecord = gvVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("cachedInnerDoneListener, done, record = ");
            gv gvVar = this.$emitRecord;
            sb.append(gvVar != null ? gvVar.e() : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public re1(le1 le1) {
        super(2);
        this.this$0 = le1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(gv gvVar, Bitmap bitmap) {
        invoke(gvVar, bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(gv gvVar, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("AiCompositionProxy.Adjustment", 3, new a(gvVar));
        le1 le1 = this.this$0;
        Function2<? super gv, ? super Bitmap, Unit> function2 = le1.i;
        if (function2 != null) {
            le1.i = null;
            function2.invoke(gvVar, bitmap);
        }
    }
}
