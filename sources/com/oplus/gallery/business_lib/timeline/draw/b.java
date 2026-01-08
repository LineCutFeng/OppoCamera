package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Size;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pools;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.n7l;
import com.oplus.aiunit.vision.ocm;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.s3c;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import com.support.appcompat.R$drawable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: TimelineDecorationDrawer.kt */
/* loaded from: classes8.dex */
public final class b extends BaseDecorationDrawer<ocm> {
    public static final int[] D;
    public static final int[] E;
    public final Lazy A;
    public final Paint B;
    public final Lazy C;
    public final Lazy k;
    public final Lazy l;
    public int m;
    public int n;
    public final Lazy o = LazyKt.lazy(m.INSTANCE);
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends s3c {
        public final /* synthetic */ b c;

        public a(b bVar) {
            this.c = bVar;
        }

        @Override // com.oplus.aiunit.vision.l7l
        public final void a() {
            DrawableCache drawableCache = (DrawableCache) this.c.C.getValue();
            drawableCache.e.clear();
            drawableCache.d = new Pools.SynchronizedPool<>(drawableCache.b);
        }

        @Override // com.oplus.aiunit.vision.l7l
        public final void e() {
            DrawableCache drawableCache = (DrawableCache) this.c.C.getValue();
            drawableCache.e.clear();
            drawableCache.d = new Pools.SynchronizedPool<>(drawableCache.b);
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.draw.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0676b extends Lambda implements Function0<DrawableCache> {
        final /* synthetic */ Context $context;

        /* compiled from: TimelineDecorationDrawer.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.draw.b$b$a */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Drawable> {
            final /* synthetic */ Context $context;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context) {
                super(0);
                this.$context = context;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Drawable invoke() {
                return ContextCompat.getDrawable(this.$context, R$drawable.coui_checkbox_state);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0676b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DrawableCache invoke() {
            return new DrawableCache(8, 2, new a(this.$context));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_checkbox_margin_end));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_checkbox_wh));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.$context, R$attr.baseTimelineTitleDotColor));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_dot_radius));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_dot_width));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.base_timeline_map_title_comma);
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.base_timeline_map_title_more);
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_time_text_region_padding_end));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIContextUtil.getAttrColor(this.$context, R$attr.gColorPrimaryNeutral));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.base_timeline_time_title_text_size));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Typeface> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.b();
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_bottom));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_end));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_start));
        }
    }

    /* compiled from: TimelineDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_top));
        }
    }

    static {
        int i2 = com.support.appcompat.R$attr.coui_state_allSelect;
        int i3 = -com.support.appcompat.R$attr.coui_state_partSelect;
        D = new int[]{DrawableStateProxy.STATE_ENABLED, i2, i3};
        E = new int[]{DrawableStateProxy.STATE_ENABLED, -i2, i3};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, glb glb) {
        super(context, glb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.k = LazyKt.lazy(new h(context));
        this.l = LazyKt.lazy(new i(context));
        this.p = LazyKt.lazy(new j(context));
        this.q = LazyKt.lazy(new l(context));
        this.r = LazyKt.lazy(new k(context));
        this.s = LazyKt.lazy(new p(context));
        this.t = LazyKt.lazy(new o(context));
        this.u = LazyKt.lazy(new q(context));
        this.v = LazyKt.lazy(new n(context));
        this.w = LazyKt.lazy(new d(context));
        this.x = LazyKt.lazy(new c(context));
        this.y = LazyKt.lazy(new g(context));
        this.z = LazyKt.lazy(new f(context));
        Lazy lazy = LazyKt.lazy(new e(context));
        this.A = lazy;
        Paint paint = new Paint();
        paint.setColor(((Number) lazy.getValue()).intValue());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.B = paint;
        this.C = LazyKt.lazy(new C0676b(context));
        this.c.f7475a = new a(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.is1] */
    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void n(gam gam, ocm ocm) {
        boolean z;
        boolean z2;
        ocm ocm2 = ocm;
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(ocm2, "nodeDecoration");
        if (ocm2.f || ocm2.g != m() || ConcurrentExtraMap.getString$default(gam.n, "timeTitle", null, 2, null) == null || ConcurrentExtraMap.getString$default(gam.n, "locationTitle", null, 2, null) == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ocm2.f = false;
            ocm2.g = m();
            Rect rect = ocm2.c;
            int width = rect.width();
            Lazy lazy = this.s;
            int intValue = (width - ((Number) lazy.getValue()).intValue()) - ((Number) this.t.getValue()).intValue();
            Lazy lazy2 = this.p;
            int intValue2 = intValue - ((Number) lazy2.getValue()).intValue();
            Lazy lazy3 = this.y;
            int intValue3 = intValue2 - ((Number) lazy3.getValue()).intValue();
            String p2 = p(gam.c);
            ConcurrentExtraMap concurrentExtraMap = gam.n;
            concurrentExtraMap.putString("timeTitle", p2);
            TextPaint l2 = l();
            Lazy lazy4 = this.o;
            l2.setTypeface((Typeface) lazy4.getValue());
            l().setTextSize(r());
            this.n = (int) (((float) intValue3) * 0.7f);
            List<String> list = gam.g;
            if (list == null || list.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Lazy lazy5 = this.x;
            if (z2) {
                this.n = ((intValue3 - q()) - ((Number) lazy5.getValue()).intValue()) - ((Number) lazy2.getValue()).intValue();
            }
            int i2 = ocm2.b.i;
            int width2 = rect.width();
            int intValue4 = ((((Number) this.u.getValue()).intValue() + i2) - ((Number) this.v.getValue()).intValue()) / 2;
            StringBuilder a2 = d61.a(p2, Soundex.SILENT_MARKER);
            a2.append(r());
            String sb = a2.toString();
            Intrinsics.checkNotNullParameter(sb, "key");
            Lazy<ConcurrentHashMap<String, Size>> lazy6 = BaseDecorationDrawer.j;
            Size size = lazy6.getValue().get(sb);
            if (size == null) {
                size = s(p2, sb);
            }
            int coerceAtMost = RangesKt.coerceAtMost(size.getWidth(), this.n);
            int height = size.getHeight() / 2;
            boolean z3 = ocm2.g;
            Rect rect2 = ocm2.d;
            if (z3) {
                int intValue5 = width2 - ((Number) lazy.getValue()).intValue();
                rect2.right = intValue5;
                rect2.left = intValue5 - coerceAtMost;
            } else {
                int intValue6 = ((Number) lazy.getValue()).intValue();
                rect2.left = intValue6;
                rect2.right = intValue6 + coerceAtMost;
            }
            rect2.top = intValue4 - height;
            rect2.bottom = height + intValue4;
            Pair pair = new Pair(Integer.valueOf(intValue4), Integer.valueOf(coerceAtMost));
            int intValue7 = ((Number) pair.component1()).intValue();
            int intValue8 = ((Number) pair.component2()).intValue();
            int height2 = rect2.height() / 2;
            boolean z4 = ocm2.g;
            Rect rect3 = ocm2.j;
            if (z4) {
                int i3 = rect2.left;
                rect3.right = i3;
                rect3.left = i3 - ((Number) lazy3.getValue()).intValue();
            } else {
                int i4 = rect2.right;
                rect3.left = i4;
                rect3.right = ((Number) lazy3.getValue()).intValue() + i4;
            }
            rect3.top = intValue7 - height2;
            rect3.bottom = height2 + intValue7;
            List<String> list2 = gam.g;
            String str = "";
            if (list2 != null) {
                l().setTypeface((Typeface) lazy4.getValue());
                l().setTextSize(r());
                this.m = intValue3 - intValue8;
                if (!list2.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder(list2.get(0));
                    int size2 = list2.size();
                    int i5 = 1;
                    if (size2 > 1) {
                        while (true) {
                            if (i5 >= size2) {
                                break;
                            }
                            String str2 = ((String) this.k.getValue()) + list2.get(i5);
                            TextPaint l3 = l();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(sb2.toString());
                            Lazy lazy7 = this.l;
                            sb3.append((String) lazy7.getValue());
                            sb3.append(str2);
                            if (l3.measureText(sb3.toString()) > ((float) this.m)) {
                                sb2.append((String) lazy7.getValue());
                                break;
                            } else {
                                sb2.append(str2);
                                i5++;
                            }
                        }
                    }
                    str = sb2.toString();
                    Intrinsics.checkNotNull(str);
                }
                concurrentExtraMap.putString("locationTitle", str);
                boolean isBlank = StringsKt.isBlank(str);
                Rect rect4 = ocm2.i;
                if (isBlank) {
                    rect4.setEmpty();
                } else {
                    StringBuilder a3 = d61.a(str, Soundex.SILENT_MARKER);
                    a3.append(r());
                    String sb4 = a3.toString();
                    Intrinsics.checkNotNullParameter(sb4, "key");
                    Size size3 = lazy6.getValue().get(sb4);
                    if (size3 == null) {
                        size3 = s(str, sb4);
                    }
                    int coerceAtMost2 = RangesKt.coerceAtMost(size3.getWidth(), this.m);
                    int height3 = size3.getHeight() / 2;
                    if (ocm2.g) {
                        int i6 = rect3.left;
                        rect4.right = i6;
                        rect4.left = i6 - coerceAtMost2;
                    } else {
                        int i7 = rect3.right;
                        rect4.left = i7;
                        rect4.right = i7 + coerceAtMost2;
                    }
                    rect4.top = intValue7 - height3;
                    rect4.bottom = height3 + intValue7;
                }
            } else if (!ConcurrentExtraMap.getBoolean$default(concurrentExtraMap, "locationTitleDirty", false, 2, null)) {
                concurrentExtraMap.putString("locationTitle", str);
            }
            boolean z5 = ocm2.g;
            Rect rect5 = ocm2.h;
            if (z5) {
                int intValue9 = ((Number) lazy5.getValue()).intValue();
                rect5.left = intValue9;
                rect5.right = q() + intValue9;
            } else {
                int intValue10 = width - ((Number) lazy5.getValue()).intValue();
                rect5.right = intValue10;
                rect5.left = intValue10 - q();
            }
            rect5.top = intValue7 - (q() / 2);
            rect5.bottom = (q() / 2) + intValue7;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.graphics.Canvas, com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.is1, float] */
    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void o(Canvas canvas, gam gam, ocm ocm, float f2) {
        int[] iArr;
        a aVar;
        ocm ocm2 = ocm;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(ocm2, "nodeDecoration");
        int i2 = rfm.b;
        Rect rect = ocm2.i;
        if (i2 != -1) {
            k().setStyle(Paint.Style.STROKE);
            k().setStrokeWidth(1.0f);
            Paint k2 = k();
            Rect rect2 = ocm2.c;
            canvas.drawRect(rect2, k2);
            Paint k3 = k();
            Rect rect3 = ocm2.d;
            canvas.drawRect(rect3, k3);
            canvas.drawRect(rect, k());
            k().setStyle(Paint.Style.FILL);
            canvas.drawText(String.valueOf(ocm2.f5616a), ((float) rect2.width()) / 2.0f, (float) rect3.bottom, k());
        }
        Rect rect4 = ocm2.d;
        String string$default = ConcurrentExtraMap.getString$default(gam.n, "timeTitle", null, 2, null);
        int i3 = this.n;
        float r = r();
        Lazy lazy = this.o;
        Typeface typeface = (Typeface) lazy.getValue();
        Lazy lazy2 = this.r;
        BaseDecorationDrawer.h(this, canvas, rect4, 0, i(string$default, i3, r, typeface, ((Number) lazy2.getValue()).intValue(), 1), f2, 12);
        ConcurrentExtraMap concurrentExtraMap = gam.n;
        String string$default2 = ConcurrentExtraMap.getString$default(concurrentExtraMap, "locationTitle", null, 2, null);
        if (!(string$default2 == null || (aVar = i(string$default2, this.m, r(), (Typeface) lazy.getValue(), ((Number) lazy2.getValue()).intValue(), 1)) == null)) {
            Rect rect5 = ocm2.j;
            float width = (((float) rect5.width()) / 2.0f) + ((float) rect5.left);
            float height = (((float) rect5.height()) / 2.0f) + ((float) rect5.top);
            Paint paint = this.B;
            paint.setAlpha((int) (((float) 255) * f2));
            canvas.drawCircle(width, height, (float) ((Number) this.z.getValue()).intValue(), paint);
            this.e.set(rect.left, rect.top, rect.right, rect.bottom);
            BaseDecorationDrawer.h(this, canvas, this.e, 0, aVar, f2, 12);
        }
        n7l n7l = this.c;
        n7l.getClass();
        KProperty<?>[] kPropertyArr = n7l.f;
        if (rmn.b(n7l.b.getValue(n7l, kPropertyArr[0]).intValue())) {
            n7l.getClass();
            if (rmn.a(n7l.b.getValue(n7l, kPropertyArr[0]).intValue())) {
                boolean boolean$default = ConcurrentExtraMap.getBoolean$default(concurrentExtraMap, "nodeSelection", false, 2, null);
                Drawable a2 = ((DrawableCache) this.C.getValue()).a(gam.f4497a);
                if (a2 != null) {
                    if (boolean$default) {
                        iArr = D;
                    } else {
                        iArr = E;
                    }
                    a2.setState(iArr);
                    n7l.getClass();
                    if (!n7l.c.getValue(n7l, kPropertyArr[1]).booleanValue()) {
                        a2.jumpToCurrentState();
                    }
                    a2.setBounds(ocm2.h);
                    a2.draw(canvas);
                }
            }
        }
    }

    public final int q() {
        return ((Number) this.w.getValue()).intValue();
    }

    public final float r() {
        return ((Number) this.q.getValue()).floatValue();
    }

    public final Size s(String str, String str2) {
        Size size = new Size((int) l().measureText(str), (int) (l().descent() - l().ascent()));
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(size, "size");
        BaseDecorationDrawer.j.getValue().put(str2, size);
        return size;
    }
}
