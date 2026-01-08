package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.draw.a;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedYearSlotDrawer.kt */
@SourceDebugExtension({"SMAP\nPickedYearSlotDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearSlotDrawer.kt\ncom/oplus/gallery/timelinepage/drawer/PickedYearSlotDrawer\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n32#2:189\n95#2,14:190\n1#3:204\n*S KotlinDebug\n*F\n+ 1 PickedYearSlotDrawer.kt\ncom/oplus/gallery/timelinepage/drawer/PickedYearSlotDrawer\n*L\n98#1:189\n98#1:190,14\n*E\n"})
/* loaded from: classes10.dex */
public final class k7h extends h6h {
    public final View F;
    public final Lazy G = LazyKt.lazy(new j7h(this));
    public final Lazy H = LazyKt.lazy(new i7h(this));
    public final Lazy I = LazyKt.lazy(new h7h(this));
    public final Lazy J = LazyKt.lazy(new g7h(this));
    public int K = -1;
    public ValueAnimator L;
    public float M;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k7h(com.oplus.gallery.business_lib.timeline.view.TimelineView r3) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.<init>(r0)
            r2.F = r3
            com.oplus.aiunit.vision.j7h r3 = new com.oplus.aiunit.vision.j7h
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.G = r3
            com.oplus.aiunit.vision.i7h r3 = new com.oplus.aiunit.vision.i7h
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.H = r3
            com.oplus.aiunit.vision.h7h r3 = new com.oplus.aiunit.vision.h7h
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.I = r3
            com.oplus.aiunit.vision.g7h r3 = new com.oplus.aiunit.vision.g7h
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.J = r3
            r3 = -1
            r2.K = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7h.<init>(com.oplus.gallery.business_lib.timeline.view.TimelineView):void");
    }

    @Override // com.oplus.aiunit.vision.h6h, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public final void o(Canvas canvas, vam vam, RectF rectF, BaseSlotDrawer.b bVar, kq1 kq1) {
        v6h v6h;
        boolean z;
        Object obj;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(bVar, "alphaInfo");
        if (vam != null) {
            int width = (((int) rectF.width()) - t()) - s();
            float f2 = bVar.f13641a;
            ExtraMap extraMap = vam.f;
            Float f3 = null;
            String string$default = ExtraMap.getString$default(extraMap, "slotTitle", null, 2, null);
            String string$default2 = ExtraMap.getString$default(extraMap, "slotSubTitle", null, 2, null);
            a j = j(string$default, width, x(), (Typeface) this.s.getValue(), w());
            a j2 = j(string$default2, width, ((Number) this.x.getValue()).floatValue(), (Typeface) this.t.getValue(), w());
            if (kq1 instanceof v6h) {
                v6h = (v6h) kq1;
            } else {
                v6h = null;
            }
            if (v6h == null) {
                v6h = this.C;
            }
            if (j != null) {
                Rect rect = v6h.d;
                if (n()) {
                    int width2 = ((int) rectF.width()) - s();
                    rect.right = width2;
                    rect.left = width2 - j.b();
                } else {
                    int t = t();
                    rect.left = t;
                    rect.right = j.b() + t;
                }
                int u = u();
                rect.top = u;
                rect.bottom = j.a() + u;
            } else {
                v6h.d.setEmpty();
                Unit unit = Unit.INSTANCE;
            }
            if (j2 != null) {
                Rect rect2 = v6h.f;
                if (n()) {
                    int width3 = ((int) rectF.width()) - s();
                    rect2.right = width3;
                    rect2.left = width3 - j2.b();
                } else {
                    int t2 = t();
                    rect2.left = t2;
                    rect2.right = j2.b() + t2;
                }
                int intValue = ((Number) this.u.getValue()).intValue() + v6h.d.bottom;
                rect2.top = intValue;
                rect2.bottom = j2.a() + intValue;
            } else {
                v6h.f.setEmpty();
                Unit unit2 = Unit.INSTANCE;
            }
            if (j != null) {
                j.getBounds().set(v6h.d);
                j.setAlpha((int) (v6h.f6426a * f2 * ((float) 255)));
                float v = v();
                int r = r(j.getAlpha());
                TextPaint textPaint = j.f13648a;
                textPaint.setShadowLayer(10.0f, 0.0f, v, r);
                j.draw(canvas);
                textPaint.clearShadowLayer();
            }
            if (j2 != null) {
                if (this.K == vam.getPosition()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    j2 = null;
                }
                if (j2 != null) {
                    ValueAnimator valueAnimator = this.L;
                    if (valueAnimator != null) {
                        obj = valueAnimator.getAnimatedValue();
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Float) {
                        f3 = (Float) obj;
                    }
                    if (f3 != null) {
                        f = f3.floatValue();
                    } else {
                        f = 1.0f;
                    }
                    j2.getBounds().set(v6h.f);
                    j2.setAlpha((int) (f2 * v6h.f6426a * f * ((float) 255)));
                    float v2 = v();
                    int r2 = r(j2.getAlpha());
                    TextPaint textPaint2 = j2.f13648a;
                    textPaint2.setShadowLayer(10.0f, 0.0f, v2, r2);
                    j2.draw(canvas);
                    textPaint2.clearShadowLayer();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.h6h
    public final int s() {
        return ((Number) this.J.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.h6h
    public final int t() {
        return ((Number) this.I.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.h6h
    public final int u() {
        return ((Number) this.H.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.h6h
    public final float x() {
        return ((Number) this.G.getValue()).floatValue();
    }
}
