package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.draw.SlotOverlayDrawer;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDaySlotDrawer.kt */
/* loaded from: classes10.dex */
public final class q5h extends BaseSlotDrawer {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q5h(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public final void o(Canvas canvas, vam vam, RectF rectF, BaseSlotDrawer.b bVar, kq1 kq1) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(bVar, "alphaInfo");
        if (vam != null) {
            m().b = (int) rectF.width();
            m().c = (int) rectF.height();
            boolean z4 = true;
            i(vam, canvas, bVar.f13641a, true);
            float f = bVar.b;
            if (!rmn.b(l()) || !rmn.a(l())) {
                z = false;
            } else {
                z = true;
            }
            boolean z5 = bVar.c;
            if (z || z5) {
                ExtraMap extraMap = vam.f;
                if (extraMap != null) {
                    z3 = extraMap.getBoolean("isSelected", false);
                } else {
                    z3 = false;
                }
                n7l n7l = this.b;
                if ((z3 && n7l.d.getValue(n7l, n7l.f[2]).booleanValue()) || !c95.h(vam)) {
                    m().b(f, canvas);
                }
                SlotOverlayDrawer m = m();
                String id = vam.getId();
                n7l.getClass();
                m.a(canvas, id, z3, n7l.c.getValue(n7l, n7l.f[1]).booleanValue(), f);
            }
            if ((l() & 983040) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || !rmn.b(l())) {
                z4 = false;
            }
            if (z4 || z5) {
                m().c(canvas, f, this.k, kq1);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public final void p(Canvas canvas, zvk zvk, vam vam, RectF rectF, float f, float f2) {
        int i;
        ExtraMap extraMap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(zvk, "drawable");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        if (vam == null || (extraMap = vam.f) == null) {
            i = 0;
        } else {
            i = ExtraMap.getInt$default(extraMap, "thumbRotation", 0, 2, null);
        }
        zvk.setAlpha((int) (f2 * ((float) 255)));
        if (zvk.c != i) {
            zvk.c = i;
            zvk.b();
            zvk.invalidateSelf();
        }
        zvk.c(f);
        zvk.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
        zvk.draw(canvas);
    }
}
