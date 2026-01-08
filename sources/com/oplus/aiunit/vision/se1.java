package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class se1 extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ le1 this$0;

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d4a d4a) {
            super(0);
            this.$it = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onEffectUsageChanged, effectUsage is " + this.$it.c().b();
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ le1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(le1 le1) {
            super(0);
            this.this$0 = le1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            le1 le1 = this.this$0;
            xpa xpa = le1.c;
            if (xpa != null) {
                xpa.h("OperatingVM/EffectUsage", le1.k);
            }
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ le1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(le1 le1) {
            super(1);
            this.this$0 = le1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            le1 le1 = this.this$0;
            le1.h.invoke((re1) le1.g, (gv) bitmap);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se1(le1 le1) {
        super(1);
        this.this$0 = le1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }

    public final void invoke(d4a d4a) {
        Intrinsics.checkNotNullParameter(d4a, "it");
        kg8.c("AiCompositionProxy.Adjustment", 3, new a(d4a));
        String b2 = d4a.c().b();
        AvEffect.c.f14096a.getClass();
        if (Intrinsics.areEqual(b2, AvEffect.c.b)) {
            fw4.a(y41.f12395a, new b(this.this$0));
            le1 le1 = this.this$0;
            if (le1.i != null) {
                c cVar = new c(le1);
                long currentTimeMillis = System.currentTimeMillis();
                int i = wp4.b.d;
                com.oplus.gallery.framework.abilities.editing.sink.a aVar = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new xe1(le1, cVar, currentTimeMillis));
                le1.f6725a.b.c(IAvSink.AvSinkType.BITMAP, aVar);
                le1.j = aVar;
            }
        }
    }
}
