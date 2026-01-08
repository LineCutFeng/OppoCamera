package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Size;
import androidx.core.util.Pools;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.d95;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.is1;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m7l;
import com.oplus.aiunit.vision.n7l;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.draw.a;
import com.support.appcompat.R$attr;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: BaseDecorationDrawer.kt */
/* loaded from: classes8.dex */
public abstract class BaseDecorationDrawer<T extends is1> implements m7l {
    public static final Lazy<ConcurrentHashMap<String, Size>> j = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a */
    public final Context f13638a;
    public final glb b;
    public final /* synthetic */ n7l c = new n7l();
    public final Lazy d = LazyKt.lazy(new f(this));
    public final Rect e = new Rect();
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(d.INSTANCE);
    public final Lazy h = LazyKt.lazy(new c(this));
    public final BaseDecorationDrawer$textDrawableMapCache$1 i = new BaseDecorationDrawer$textDrawableMapCache$1();

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, Size>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, Size> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13639a;

        static {
            int[] iArr = new int[TimeNodeType.values().length];
            try {
                iArr[TimeNodeType.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeNodeType.PICKED_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeNodeType.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeNodeType.DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeNodeType.PICKED_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13639a = iArr;
        }
    }

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseDecorationDrawer<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseDecorationDrawer<T> baseDecorationDrawer) {
            super(0);
            this.this$0 = baseDecorationDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = this.this$0.f13638a;
            return Integer.valueOf(lm5.a(COUIThemeUtils.getThemeAttrColor(context, R$attr.couiColorBackgroundWithCard), context));
        }
    }

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<TextPaint> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextPaint invoke() {
            return new TextPaint(5);
        }
    }

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Paint> {
        final /* synthetic */ BaseDecorationDrawer<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseDecorationDrawer<T> baseDecorationDrawer) {
            super(0);
            this.this$0 = baseDecorationDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint();
            BaseDecorationDrawer<T> baseDecorationDrawer = this.this$0;
            paint.setColor(-65536);
            paint.setTextSize(baseDecorationDrawer.f13638a.getResources().getDimension(R$dimen.base_timeline_time_title_text_size));
            return paint;
        }
    }

    /* compiled from: BaseDecorationDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<TextPaint> {
        final /* synthetic */ BaseDecorationDrawer<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseDecorationDrawer<T> baseDecorationDrawer) {
            super(0);
            this.this$0 = baseDecorationDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextPaint invoke() {
            TextPaint textPaint = new TextPaint(5);
            textPaint.density = this.this$0.f13638a.getResources().getDisplayMetrics().density;
            return textPaint;
        }
    }

    public BaseDecorationDrawer(Context context, glb glb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.f13638a = context;
        this.b = glb;
    }

    public static void h(BaseDecorationDrawer baseDecorationDrawer, Canvas canvas, Rect rect, int i, a aVar, float f2, int i2) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            f2 = 1.0f;
        }
        baseDecorationDrawer.getClass();
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (aVar != null) {
            Rect rect2 = baseDecorationDrawer.e;
            if (rect != null) {
                rect2.set(rect);
            }
            rect2.offset(0, i);
            aVar.setBounds(rect2);
            aVar.setAlpha((int) (((float) aVar.getAlpha()) * f2));
            aVar.draw(canvas);
        }
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void a(int i) {
        this.c.a(i);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void b() {
        this.c.b();
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void c(boolean z) {
        this.c.c(z);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void d(boolean z) {
        this.c.d(z);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void e(boolean z) {
        this.c.e(z);
    }

    public final void f(Canvas canvas, gam gam, T t, float f2) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(t, "nodeDecoration");
        n(gam, t);
        canvas.save();
        Rect rect = t.c;
        canvas.translate((float) rect.left, (float) rect.top);
        o(canvas, gam, t, f2);
        canvas.restore();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer<T extends com.oplus.aiunit.vision.is1> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(Canvas canvas, gam gam, d95 d95) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(d95, "animator");
        is1 is1 = d95.k;
        Intrinsics.checkNotNull(is1, "null cannot be cast to non-null type T of com.oplus.gallery.business_lib.timeline.animation.DecorationAnimator.requireNodeDecoration");
        RectF rectF = d95.e;
        is1.c.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        n(gam, is1);
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        o(canvas, gam, is1, d95.b);
        canvas.restore();
    }

    public final a i(CharSequence charSequence, int i, float f2, Typeface typeface, int i2, int i3) {
        boolean z;
        if (charSequence == null || StringsKt.isBlank(charSequence)) {
            z = true;
        } else {
            z = false;
        }
        Integer num = null;
        if (z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) charSequence);
        sb.append(i);
        sb.append(f2);
        if (typeface != null) {
            num = Integer.valueOf(typeface.getStyle());
        }
        sb.append(num);
        String sb2 = sb.toString();
        BaseDecorationDrawer$textDrawableMapCache$1 baseDecorationDrawer$textDrawableMapCache$1 = this.i;
        a aVar = (a) baseDecorationDrawer$textDrawableMapCache$1.get((Object) sb2);
        if (aVar == null) {
            Pools.SynchronizedPool<a.C0674a> synchronizedPool = a.C0674a.k;
            a.C0674a a2 = a.C0674a.C0675a.a(charSequence, i);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            a2.f = alignment;
            a2.c = f2;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Intrinsics.checkNotNullParameter(truncateAt, "ellipsize");
            a2.i = truncateAt;
            a2.j = RangesKt.coerceAtLeast(i3, 0);
            a2.d = typeface;
            aVar = new a(a2);
            a.C0674a.k.release(a2);
            baseDecorationDrawer$textDrawableMapCache$1.put(sb2, aVar);
        }
        aVar.d(i2);
        Intrinsics.checkNotNullParameter(charSequence, "text");
        if (!Intrinsics.areEqual(aVar.c, charSequence)) {
            aVar.c = charSequence;
            aVar.c();
        }
        return aVar;
    }

    public final Paint k() {
        return (Paint) this.f.getValue();
    }

    public final TextPaint l() {
        return (TextPaint) this.d.getValue();
    }

    public final boolean m() {
        n7l n7l = this.c;
        n7l.getClass();
        return n7l.e.getValue(n7l, n7l.f[3]).booleanValue();
    }

    public abstract void n(gam gam, T t);

    public abstract void o(Canvas canvas, gam gam, T t, float f2);

    public final String p(long j2) {
        String str;
        int i = b.f13639a[this.b.e.ordinal()];
        boolean z = true;
        if (i == 1 || i == 2) {
            String w = uam.w(new Date(j2));
            Intrinsics.checkNotNullExpressionValue(w, "getYearDate(...)");
            return w;
        }
        Context context = this.f13638a;
        if (i == 3) {
            String k = uam.k(context, j2);
            Intrinsics.checkNotNullExpressionValue(k, "getFormatYMDate(...)");
            return k;
        } else if (i == 4 || i == 5) {
            if (j2 != uam.g(2522880000000L)) {
                z = false;
            }
            if (z) {
                str = "";
            } else if (DateUtils.isToday(j2)) {
                str = context.getResources().getString(R$string.base_today);
            } else if (uam.z(j2)) {
                str = context.getResources().getString(R$string.base_yesterday);
            } else {
                str = DateUtils.formatDateTime(context, new Date(j2).getTime(), 524288);
            }
            Intrinsics.checkNotNull(str);
            return str;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
