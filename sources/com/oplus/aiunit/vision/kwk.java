package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.qo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class kwk extends Lambda implements Function1<tx0, Unit> {
    final /* synthetic */ ky8 $this_apply;
    final /* synthetic */ gwk this$0;

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAnimationEnd]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kwk(ky8 ky8, gwk gwk) {
        super(1);
        this.$this_apply = ky8;
        this.this$0 = gwk;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }

    public final void invoke(tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, Downloads.Impl.COLUMN_CONTROL);
        n85.b("SlotGesture", a.INSTANCE);
        ky8 ky8 = this.$this_apply;
        ky8.getClass();
        qo.a aVar = qo.y;
        ky8.v.b = new Interpolator() { // from class: com.oplus.aiunit.vision.jo
            {
                qo.a aVar2 = qo.y;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                qo.a aVar2 = qo.y;
                Intrinsics.checkNotNullParameter(aVar2, "$tmp0");
                return aVar2.invoke((qo.a) Float.valueOf(f)).floatValue();
            }
        };
        ky8.s = 250;
        ky8.t.c = new Interpolator() { // from class: com.oplus.aiunit.vision.ko
            {
                qo.a aVar2 = qo.y;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                qo.a aVar2 = qo.y;
                Intrinsics.checkNotNullParameter(aVar2, "$tmp0");
                return aVar2.invoke((qo.a) Float.valueOf(f)).floatValue();
            }
        };
        ky8.q = 250;
        ky8.u.c = new Interpolator() { // from class: com.oplus.aiunit.vision.lo
            {
                qo.a aVar2 = qo.y;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                qo.a aVar2 = qo.y;
                Intrinsics.checkNotNullParameter(aVar2, "$tmp0");
                return aVar2.invoke((qo.a) Float.valueOf(f)).floatValue();
            }
        };
        ky8.r = 250;
        gwk gwk = this.this$0;
        gwk.getClass();
        float f = tx0.c().e;
        if (!Float.isNaN(f)) {
            gwk.j(new rwk(gwk, f));
        }
    }
}
