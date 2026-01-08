package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: PickedMonthSlotDrawer.kt */
/* loaded from: classes10.dex */
public class h6h extends BaseSlotDrawer {
    public final Context o;
    public final Lazy p = LazyKt.lazy(new a(this));
    public final Lazy q = LazyKt.lazy(new b(this));
    public final Lazy r = LazyKt.lazy(new m(this));
    public final Lazy s = LazyKt.lazy(o.INSTANCE);
    public final Lazy t = LazyKt.lazy(g.INSTANCE);
    public final Lazy u = LazyKt.lazy(new e(this));
    public final Lazy v = LazyKt.lazy(new l(this));
    public final Lazy w = LazyKt.lazy(new k(this));
    public final Lazy x = LazyKt.lazy(new f(this));
    public final Lazy y = LazyKt.lazy(new n(this));
    public final Lazy z = LazyKt.lazy(new j(this));
    public final Lazy A = LazyKt.lazy(new i(this));
    public final Lazy B = LazyKt.lazy(new h(this));
    public final v6h C = new v6h(-1);
    public final Lazy D = LazyKt.lazy(new d(this));
    public final Lazy E = LazyKt.lazy(new c(this));

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Drawable drawable = ContextCompat.getDrawable(this.this$0.o, R$drawable.base_ic_picked_month_view_more);
            Intrinsics.checkNotNull(drawable);
            return drawable;
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_title_overlay_padding));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<e68> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e68 invoke() {
            e68 e68 = new e68();
            h6h h6h = this.this$0;
            int dimensionPixelSize = h6h.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_slot_border_width_inside);
            int i = e68.b;
            Paint paint = e68.f3561a;
            if (i != dimensionPixelSize) {
                e68.b = dimensionPixelSize;
                paint.setStrokeWidth((float) dimensionPixelSize);
            }
            int color = h6h.o.getColor(R$color.common_round_drawable_frame_stroke_color_white);
            if (e68.c != color) {
                e68.c = color;
                paint.setColor(color);
            }
            return e68;
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            Drawable drawable = ContextCompat.getDrawable(this.this$0.o, R$drawable.base_album_picked_year_month_mask_repeat);
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null) {
                return bitmapDrawable.getBitmap();
            }
            return null;
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_subtitle_layout_padding_top));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.o.getResources().getDimension(R$dimen.base_timeline_picked_month_subtitle_text_size));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Typeface> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return (Typeface) c2n.d.getValue();
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_title_padding_end));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_title_padding_start));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_title_padding_top));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getColor(R$color.base_picked_year_month_text_shadow));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Float> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf((float) this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_title_text_shadow_dy));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.o.getColor(R$color.common_white));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Float> {
        final /* synthetic */ h6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(h6h h6h) {
            super(0);
            this.this$0 = h6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.o.getResources().getDimension(R$dimen.base_timeline_picked_month_node_title_text_size));
        }
    }

    /* compiled from: PickedMonthSlotDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Typeface> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.b();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h6h(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = context;
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public void o(Canvas canvas, vam vam, RectF rectF, BaseSlotDrawer.b bVar, kq1 kq1) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(bVar, "alphaInfo");
        if (vam != null) {
            int width = ((((int) rectF.width()) - t()) - s()) - q().getIntrinsicWidth();
            ExtraMap extraMap = vam.f;
            v6h v6h = null;
            String string$default = ExtraMap.getString$default(extraMap, "slotTitle", null, 2, null);
            String string$default2 = ExtraMap.getString$default(extraMap, "slotSubTitle", null, 2, null);
            com.oplus.gallery.business_lib.timeline.draw.a j2 = j(string$default, width, x(), (Typeface) this.s.getValue(), w());
            com.oplus.gallery.business_lib.timeline.draw.a j3 = j(string$default2, width, ((Number) this.x.getValue()).floatValue(), (Typeface) this.t.getValue(), w());
            if (kq1 instanceof v6h) {
                v6h = (v6h) kq1;
            }
            if (v6h == null) {
                v6h = this.C;
            }
            if (j2 != null) {
                Rect rect = v6h.d;
                boolean n2 = n();
                Lazy lazy = this.q;
                if (n2) {
                    int width2 = ((int) rectF.width()) - s();
                    rect.right = width2;
                    int b2 = width2 - j2.b();
                    rect.left = b2;
                    i3 = b2 - ((Number) lazy.getValue()).intValue();
                } else {
                    int t = t();
                    rect.left = t;
                    int b3 = j2.b() + t;
                    rect.right = b3;
                    i3 = ((Number) lazy.getValue()).intValue() + b3;
                }
                int u = u();
                rect.top = u;
                rect.bottom = j2.a() + u;
                i2 = (j2.a() / 2) + rect.top;
            } else {
                v6h.d.setEmpty();
                Unit unit = Unit.INSTANCE;
                i3 = 0;
                i2 = 0;
            }
            int intrinsicWidth = q().getIntrinsicWidth() / 2;
            if (n()) {
                v6h.e.set(i3 - q().getIntrinsicWidth(), i2 - intrinsicWidth, i3, i2 + intrinsicWidth);
            } else {
                v6h.e.set(i3, i2 - intrinsicWidth, q().getIntrinsicWidth() + i3, i2 + intrinsicWidth);
            }
            if (j3 != null) {
                Rect rect2 = v6h.f;
                if (n()) {
                    int width3 = ((int) rectF.width()) - s();
                    rect2.right = width3;
                    rect2.left = width3 - j3.b();
                } else {
                    int t2 = t();
                    rect2.left = t2;
                    rect2.right = j3.b() + t2;
                }
                int intValue = ((Number) this.u.getValue()).intValue() + v6h.d.bottom;
                rect2.top = intValue;
                rect2.bottom = j3.a() + intValue;
            } else {
                Lazy<ExecutorCoroutineDispatcher> lazy2 = BaseLayouter.Q;
                Rect rect3 = v6h.f;
                Intrinsics.checkNotNullParameter(rect3, "<this>");
                rect3.left = -10000000;
                rect3.top = -10000000;
                rect3.right = -10000000;
                rect3.bottom = -10000000;
                Unit unit2 = Unit.INSTANCE;
            }
            if (n()) {
                Rect rect4 = v6h.c;
                int i4 = v6h.e.left;
                Rect rect5 = v6h.d;
                rect4.set(i4, rect5.top, rect5.right, v6h.f.bottom);
            } else {
                Rect rect6 = v6h.c;
                Rect rect7 = v6h.d;
                rect6.set(rect7.left, rect7.top, v6h.e.right, v6h.f.bottom);
            }
            int i5 = (int) (bVar.f13641a * v6h.f6426a * ((float) 255));
            if (j2 != null) {
                j2.getBounds().set(v6h.d);
                j2.setAlpha(i5);
                float v = v();
                int r = r(j2.getAlpha());
                TextPaint textPaint = j2.f13648a;
                textPaint.setShadowLayer(10.0f, 0.0f, v, r);
                j2.draw(canvas);
                textPaint.clearShadowLayer();
            }
            q().getBounds().set(v6h.e);
            q().setAlpha(i5);
            if (n()) {
                Drawable q = q();
                Intrinsics.checkNotNullExpressionValue(q, "<get-arrowDrawable>(...)");
                Intrinsics.checkNotNullParameter(q, "<this>");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.save();
                canvas.translate((float) (q.getBounds().right + q.getBounds().left), 0.0f);
                canvas.scale(-1.0f, 1.0f);
                q.draw(canvas);
                canvas.restore();
            } else {
                q().draw(canvas);
            }
            if (j3 != null) {
                j3.getBounds().set(v6h.f);
                j3.setAlpha(i5);
                float v2 = v();
                int r2 = r(j3.getAlpha());
                TextPaint textPaint2 = j3.f13648a;
                textPaint2.setShadowLayer(10.0f, 0.0f, v2, r2);
                j3.draw(canvas);
                textPaint2.clearShadowLayer();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public final void p(Canvas canvas, zvk zvk, vam vam, RectF rectF, float f2, float f3) {
        ub5 ub5;
        int i2;
        ExtraMap extraMap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(zvk, "drawable");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Lazy lazy = this.d;
        ((TextPaint) lazy.getValue()).setAlpha((int) (f3 * ((float) 255)));
        if (zvk instanceof ub5) {
            ub5 = (ub5) zvk;
        } else {
            ub5 = null;
        }
        if (ub5 != null) {
            Bitmap bitmap = (Bitmap) this.D.getValue();
            if (!Intrinsics.areEqual(ub5.e, bitmap)) {
                ub5.e = bitmap;
                ub5.d();
            }
        }
        if (vam == null || (extraMap = vam.f) == null) {
            i2 = 0;
        } else {
            i2 = ExtraMap.getInt$default(extraMap, "thumbRotation", 0, 2, null);
        }
        zvk.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
        zvk.setAlpha(((TextPaint) lazy.getValue()).getAlpha());
        if (zvk.c != i2) {
            zvk.c = i2;
            zvk.b();
            zvk.invalidateSelf();
        }
        zvk.c(f2);
        zvk.draw(canvas);
        e68 e68 = (e68) this.E.getValue();
        e68.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
        e68.d = f2;
        e68.draw(canvas);
    }

    public final Drawable q() {
        return (Drawable) this.p.getValue();
    }

    @ColorInt
    public final int r(int i2) {
        Lazy lazy = this.w;
        return ColorUtils.setAlphaComponent(((Number) lazy.getValue()).intValue(), (Color.alpha(((Number) lazy.getValue()).intValue()) * i2) / 255);
    }

    public int s() {
        return ((Number) this.B.getValue()).intValue();
    }

    public int t() {
        return ((Number) this.A.getValue()).intValue();
    }

    public int u() {
        return ((Number) this.z.getValue()).intValue();
    }

    public final float v() {
        return ((Number) this.v.getValue()).floatValue();
    }

    public final int w() {
        return ((Number) this.r.getValue()).intValue();
    }

    public float x() {
        return ((Number) this.y.getValue()).floatValue();
    }
}
