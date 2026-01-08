package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.draw.c;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DayPresentation.kt */
@SourceDebugExtension({"SMAP\nDayPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/DayPresentation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,160:1\n215#2,2:161\n215#2,2:163\n*S KotlinDebug\n*F\n+ 1 DayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/DayPresentation\n*L\n84#1:161,2\n93#1:163,2\n*E\n"})
/* loaded from: classes10.dex */
public final class u65 extends fxk {
    public boolean T;

    /* compiled from: DayPresentation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends e72 {
        public a(glb glb, b bVar, CoroutineScope coroutineScope) {
            super(glb, bVar, coroutineScope, 8);
        }
    }

    /* compiled from: DayPresentation.kt */
    /* loaded from: classes10.dex */
    public static final class b implements bme {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u65 f10676a;

        public b(u65 u65) {
            this.f10676a = u65;
        }

        @Override // com.oplus.aiunit.vision.bme
        public final boolean a() {
            if (this.f10676a.n != null) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u65(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.fxk, com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        BaseLayouter i3 = jt1.i();
        if (i == -100 || i2 == -100) {
            return new pne((e72) i(), jt1.i(), o());
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"}).contains(jt1.i.f4628a)) {
            return new f4h(this, jt1, 0, false);
        }
        if (i3 instanceof e72) {
            return new i72((e72) i(), (e72) i3, o());
        }
        return new awk(i(), jt1.i());
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void E(boolean z) {
        super.E(z);
        this.T = z;
    }

    @Override // com.oplus.aiunit.vision.fxk, com.oplus.aiunit.vision.cw1
    public final int R(int i) {
        Level level;
        String str = this.i.f4628a;
        int hashCode = str.hashCode();
        if (hashCode == -304379175) {
            if (str.equals("DAY_MORE_COL")) {
                level = Level.DAY_MORE_COL;
            }
            level = Level.DAY;
        } else if (hashCode != 67452) {
            if (hashCode == 2004234013 && str.equals("DAY_LESS_COL")) {
                level = Level.DAY_LESS_COL;
            }
            level = Level.DAY;
        } else {
            if (str.equals("DAY")) {
                level = Level.DAY;
            }
            level = Level.DAY;
        }
        return bbm.e(level, o().getPaddingEnd() + o().getPaddingStart() + i);
    }

    @Override // com.oplus.aiunit.vision.fxk
    /* renamed from: c0 */
    public final e72 t() {
        return new a(this.i, new b(this), this.D);
    }

    @Override // com.oplus.aiunit.vision.fxk, com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        int i;
        int i2;
        float f;
        com.oplus.gallery.business_lib.timeline.draw.b bVar;
        u65 u65 = this;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = u65.n;
        Intrinsics.checkNotNull(qna, "null cannot be cast to non-null type com.oplus.gallery.business_lib.timeline.animation.BaseSwitchAnimation<*, *>");
        ow1 ow1 = (ow1) qna;
        int i3 = 0;
        V().m = false;
        canvas.save();
        for (Map.Entry<Integer, d95> entry : ow1.e.entrySet()) {
            int intValue = entry.getKey().intValue();
            d95 value = entry.getValue();
            gam g = n().g(intValue);
            if (!(g == null || (bVar = u65.S) == null)) {
                bVar.g(canvas, g, value);
            }
        }
        if ((ow1 instanceof i72) || (ow1 instanceof pne)) {
            for (Map.Entry<Integer, wii> entry2 : ow1.f.entrySet()) {
                int intValue2 = entry2.getKey().intValue();
                wii value2 = entry2.getValue();
                if (value2.b < 0.05f) {
                    break;
                }
                RectF rectF = value2.e;
                float height = rectF.height();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.oplus.gallery.timelinepage.animation.BlockAnimator");
                float e = height + ((float) ((i62) value2).e());
                int k0 = ((e72) i()).k0(intValue2);
                int g0 = ((e72) i()).g0(intValue2);
                int i4 = u65.i.b;
                if (k0 < i4) {
                    RectF rectF2 = new RectF();
                    boolean z = u65.T;
                    float f2 = rectF.left;
                    if (!z) {
                        f2 += ((float) k0) * e;
                    }
                    rectF2.left = f2;
                    if (z) {
                        f = rectF.right - (((float) (i4 - k0)) * e);
                    } else {
                        f = rectF.right;
                    }
                    rectF2.right = f;
                    float f3 = (float) 2;
                    rectF2.top = rectF.top - f3;
                    rectF2.bottom = rectF.bottom + f3;
                    c V = V();
                    float f4 = value2.b;
                    V.getClass();
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(rectF2, "rect");
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    RectF rectF3 = V.j;
                    rectF3.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                    Lazy lazy = V.d;
                    ((TextPaint) lazy.getValue()).setColor(((Number) V.f.getValue()).intValue());
                    ((TextPaint) lazy.getValue()).setAlpha((int) (f4 * ((float) 255)));
                    canvas.drawRect(rectF3, (TextPaint) lazy.getValue());
                    canvas.restore();
                }
                int i5 = i3;
                while (i5 < k0) {
                    if (u65.P) {
                        i = (k0 - 1) - i5;
                    } else {
                        i = i5;
                    }
                    vam p = u65.p(g0 + i);
                    if (u65.T) {
                        i2 = (i4 - 1) - i5;
                    } else {
                        i2 = i5;
                    }
                    RectF rectF4 = new RectF();
                    float f5 = (((float) i2) * e) + rectF.left;
                    rectF4.left = f5;
                    rectF4.top = rectF.top;
                    rectF4.right = (rectF.height() / RangesKt.coerceAtLeast(value2.f, 0.001f)) + f5;
                    rectF4.bottom = (rectF.height() / RangesKt.coerceAtLeast(value2.g, 0.001f)) + rectF4.top;
                    BaseSlotDrawer.g(V(), canvas, p, rectF4, u65.i.h, new BaseSlotDrawer.c(value2.f, value2.g, 12), new BaseSlotDrawer.b(value2.b, 6), null, 64);
                    i5++;
                    i4 = i4;
                    k0 = k0;
                    i3 = 0;
                    u65 = this;
                }
                u65 = this;
            }
        } else {
            u65.S(canvas, null);
        }
        canvas.restore();
    }
}
