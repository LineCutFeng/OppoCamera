package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: PickedMonthDecorationDrawer.kt */
/* loaded from: classes10.dex */
public final class b6h extends BaseDecorationDrawer<is1> {
    public final Lazy k = LazyKt.lazy(c.INSTANCE);
    public final Lazy l;
    public final Lazy m;
    public int n;

    /* compiled from: PickedMonthDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIContextUtil.getAttrColor(this.$context, R$attr.gColorPrimaryNeutral));
        }
    }

    /* compiled from: PickedMonthDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.base_timeline_picked_month_node_title_text_size));
        }
    }

    /* compiled from: PickedMonthDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Typeface> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.b();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b6h(Context context, glb glb) {
        super(context, glb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.l = LazyKt.lazy(new b(context));
        this.m = LazyKt.lazy(new a(context));
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void n(gam gam, is1 is1) {
        boolean z;
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
        if (is1.f || is1.g != m() || ConcurrentExtraMap.getString$default(gam.n, "timeTitle", null, 2, null) == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            is1.f = false;
            is1.g = m();
            l().setTypeface((Typeface) this.k.getValue());
            l().setTextSize(((Number) this.l.getValue()).floatValue());
            int width = is1.c.width();
            int i = is1.b.i;
            this.n = width;
            String p = p(gam.c);
            gam.n.putString("timeTitle", p);
            int i2 = i / 2;
            int coerceAtMost = RangesKt.coerceAtMost((int) l().measureText(p), this.n);
            int descent = ((int) (l().descent() - l().ascent())) / 2;
            boolean z2 = is1.g;
            Rect rect = is1.d;
            if (z2) {
                rect.right = width;
                rect.left = width - coerceAtMost;
            } else {
                rect.left = 0;
                rect.right = coerceAtMost + 0;
            }
            rect.top = i2 - descent;
            rect.bottom = i2 + descent;
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void o(Canvas canvas, gam gam, is1 is1, float f) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
        if (rfm.b != -1) {
            k().setStyle(Paint.Style.STROKE);
            k().setStrokeWidth(1.0f);
            Rect rect = is1.c;
            int i = rect.top;
            int width = rect.width();
            int i2 = rect.top + is1.b.i;
            Rect rect2 = this.e;
            rect2.set(0, i, width, i2);
            canvas.drawRect(rect2, k());
            Paint k = k();
            Rect rect3 = is1.d;
            canvas.drawRect(rect3, k);
            k().setStyle(Paint.Style.FILL);
            canvas.drawText(String.valueOf(is1.f5616a), ((float) rect.width()) / 2.0f, (float) rect3.bottom, k());
        }
        BaseDecorationDrawer.h(this, canvas, is1.d, 0, i(ConcurrentExtraMap.getString$default(gam.n, "timeTitle", null, 2, null), this.n, ((Number) this.l.getValue()).floatValue(), (Typeface) this.k.getValue(), ((Number) this.m.getValue()).intValue(), 1), f, 12);
    }
}
