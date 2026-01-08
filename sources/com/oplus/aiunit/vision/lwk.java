package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.photopager.SlotContainerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class lwk extends Lambda implements Function1<tx0, Unit> {
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lwk(gwk gwk) {
        super(1);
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
        lwk lwk = this;
        Intrinsics.checkNotNullParameter(tx0, Downloads.Impl.COLUMN_CONTROL);
        gwk gwk = lwk.this$0;
        SlotContainerView slotContainerView = gwk.b;
        if (slotContainerView != null) {
            hkh h = tx0.h();
            float f = h.e;
            float f2 = h.f5123a;
            float f3 = h.b;
            float f4 = h.c;
            float f5 = h.d;
            if (!Float.isNaN(f) && !Float.isNaN(0.0f) && !Float.isNaN(0.0f) && !Float.isNaN(f2) && !Float.isNaN(f3) && !Float.isNaN(f4)) {
                if (!Float.isNaN(f5)) {
                    slotContainerView.setPivotX(0.0f);
                    slotContainerView.setPivotY(0.0f);
                    slotContainerView.setScaleX(f2);
                    slotContainerView.setScaleY(f3);
                    slotContainerView.setRotation(f);
                    slotContainerView.setTranslationX(f4);
                    slotContainerView.setTranslationY(f5);
                    if (gwk.f4821a && (tx0 instanceof ky8)) {
                        ky8 ky8 = (ky8) tx0;
                        qza qza = ky8.g;
                        float f6 = (float) qza.f9220a;
                        float f7 = (float) qza.b;
                        float f8 = (float) qza.c;
                        float f9 = (float) qza.d;
                        float[] fArr = {f6, f7, f8, f7, f6, f9, f8, f9};
                        ygc k = ygc.k();
                        ygc ygc = ky8.l;
                        ygc.getClass();
                        Matrix.invertM(k.b, 0, ygc.b, 0);
                        k.a(fArr, fArr, 8, 2);
                        k.n();
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        float f12 = fArr[2];
                        float f13 = fArr[3];
                        float f14 = fArr[4];
                        float f15 = fArr[5];
                        float f16 = fArr[6];
                        float f17 = fArr[7];
                        double d = (double) 2;
                        float sqrt = (float) Math.sqrt((double) (((float) Math.pow((double) (f10 - f12), d)) + ((float) Math.pow((double) (f11 - f13), d))));
                        float sqrt2 = (float) Math.sqrt((double) (((float) Math.pow((double) (f14 - f16), d)) + ((float) Math.pow((double) (f15 - f17), d))));
                        float sqrt3 = (float) Math.sqrt((double) (((float) Math.pow((double) (f10 - f14), d)) + ((float) Math.pow((double) (f11 - f15), d))));
                        n85.b("SlotGesture", new mwk(gwk, ky8, f10, f11, f12, f13, f14, f15, f16, f17, kw5.a(sqrt2, sqrt, 0.5f, sqrt), kw5.a((float) Math.sqrt((double) (((float) Math.pow((double) (f12 - f16), d)) + ((float) Math.pow((double) (f13 - f17), d)))), sqrt3, 0.5f, sqrt3)));
                    }
                }
                lwk.this$0.f.invoke(tx0);
                lwk.this$0.h();
            }
        }
        lwk = this;
        lwk.this$0.f.invoke(tx0);
        lwk.this$0.h();
    }
}
