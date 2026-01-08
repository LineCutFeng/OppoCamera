package com.oplus.aiunit.vision;

import android.view.animation.AnimationUtils;
import com.oplus.aiunit.vision.mne;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class oz8 extends Lambda implements Function1<tx0, Unit> {
    final /* synthetic */ ky8 this$0;

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<Float, Float, Unit> {
        final /* synthetic */ tx0 $this_changeTransform;
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ky8 ky8, tx0 tx0) {
            super(2);
            this.this$0 = ky8;
            this.$this_changeTransform = tx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            ky8 ky8 = this.this$0;
            mne mne = ky8.v;
            long j = ky8.s;
            mne.getClass();
            mne.a aVar = mne.f7247a;
            aVar.f = false;
            aVar.f7248a = f;
            aVar.c = f + (f2 - f);
            aVar.d = AnimationUtils.currentAnimationTimeMillis();
            aVar.e = j;
            aVar.getClass();
            aVar.getClass();
            this.this$0.t.c(this.this$0.q, this.$this_changeTransform.h().c, this.$this_changeTransform.h().d, this.$this_changeTransform.c().c - this.$this_changeTransform.h().c, this.$this_changeTransform.c().d - this.$this_changeTransform.h().d);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oz8(ky8 ky8) {
        super(1);
        this.this$0 = ky8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }

    public final void invoke(tx0 tx0) {
        Pair pair;
        Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
        ky8 ky8 = this.this$0;
        float f = tx0.h().e;
        float f2 = tx0.c().e;
        a aVar = new a(this.this$0, tx0);
        ky8.getClass();
        Intrinsics.checkNotNullParameter(aVar, "onClamp");
        if (Math.abs(f2 - f) > 180.0f) {
            float f3 = ((f % 360.0f) + 360.0f) % 360.0f;
            float f4 = ((f2 % 360.0f) + 360.0f) % 360.0f;
            float f5 = f4 - f3;
            if (f5 > 180.0f) {
                if (n85.f7485a.f5563a) {
                    n85.g("AbsScrollerAnimControl", new uo(f3, f4));
                }
                pair = new Pair(Float.valueOf(f3), Float.valueOf(f4 - 360.0f));
            } else if (f5 < -180.0f) {
                if (n85.f7485a.f5563a) {
                    n85.g("AbsScrollerAnimControl", new vo(f3, f4));
                }
                pair = new Pair(Float.valueOf(f3 - 360.0f), Float.valueOf(f4));
            } else {
                pair = new Pair(Float.valueOf(f3), Float.valueOf(f4));
            }
            aVar.invoke((a) Float.valueOf(((Number) pair.component1()).floatValue()), Float.valueOf(((Number) pair.component2()).floatValue()));
            return;
        }
        aVar.invoke((a) Float.valueOf(f), Float.valueOf(f2));
    }
}
