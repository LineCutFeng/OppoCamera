package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class unh extends Lambda implements Function1<PresentationContentViewModel.g, Unit> {
    final /* synthetic */ snh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public unh(snh snh) {
        super(1);
        this.this$0 = snh;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$4(snh snh, PresentationContentViewModel.h hVar, Drawable drawable) {
        Unit unit;
        int i;
        Intrinsics.checkNotNullParameter(snh, "this$0");
        Intrinsics.checkNotNullParameter(hVar, "$latestViewData");
        int i2 = -1;
        if (drawable != null) {
            Integer value = snh.c.z.f13742a.getValue();
            if (value == null) {
                i = -1;
            } else {
                i = value.intValue();
            }
            if (i == hVar.getPosition()) {
                snh.m.setValue(drawable);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ColorDrawable colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
            Function1<Integer, qlc> function1 = snh.d;
            Integer value2 = snh.c.z.f13742a.getValue();
            if (value2 != null) {
                i2 = value2.intValue();
            }
            qlc invoke = function1.invoke(Integer.valueOf(i2));
            if (invoke != null) {
                colorDrawable.getBounds().set(0, 0, invoke.R(), invoke.y());
            }
            snh.m.setValue(colorDrawable);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PresentationContentViewModel.g gVar) {
        invoke(gVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000f, code lost:
        if ((r1 != null ? r1.needUpdateUI(r4.f13747a) : true) == false) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.g r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0012
            r0 = 1
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r1 = r4.b
            if (r1 == 0) goto L_0x000e
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r2 = r4.f13747a
            boolean r1 = r1.needUpdateUI(r2)
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            if (r1 != 0) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            if (r0 == 0) goto L_0x0016
            return
        L_0x0016:
            if (r4 == 0) goto L_0x002f
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r4 = r4.b
            if (r4 != 0) goto L_0x001d
            goto L_0x002f
        L_0x001d:
            com.oplus.aiunit.vision.snh r0 = r3.this$0
            com.oplus.aiunit.vision.etk$b r1 = new com.oplus.aiunit.vision.etk$b
            r2 = 3
            r1.<init>(r2)
            com.oplus.aiunit.vision.snh r3 = r3.this$0
            com.oplus.aiunit.vision.tnh r2 = new com.oplus.aiunit.vision.tnh
            r2.<init>(r4)
            r0.g(r4, r1, r2)
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.unh.invoke(com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$g):void");
    }
}
