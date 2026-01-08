package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.core.util.Pools;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.j6j;
import com.oplus.aiunit.vision.kq1;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m7l;
import com.oplus.aiunit.vision.n7l;
import com.oplus.aiunit.vision.s3c;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zvk;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.timeline.draw.a;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: BaseSlotDrawer.kt */
@SourceDebugExtension({"SMAP\nBaseSlotDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlotDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/BaseSlotDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseSlotDrawer implements m7l {

    /* renamed from: a */
    public final Context f13640a;
    public final /* synthetic */ n7l b;
    public TimelineView.k l;
    public final Lazy c = LazyKt.lazy(new j(this));
    public final Lazy d = LazyKt.lazy(h.INSTANCE);
    public final Lazy e = LazyKt.lazy(i.INSTANCE);
    public final Lazy f = LazyKt.lazy(new g(this));
    public final Lazy g = LazyKt.lazy(new f(this));
    public final Lazy h = LazyKt.lazy(new d(this));
    public final BaseSlotDrawer$textDrawableMapCache$1 i = new BaseSlotDrawer$textDrawableMapCache$1();
    public final RectF j = new RectF();
    public RectF k = new RectF();
    public boolean m = true;
    public final Paint n = new Paint(5);

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends s3c {
        public final /* synthetic */ BaseSlotDrawer c;

        public a(BaseSlotDrawer baseSlotDrawer) {
            this.c = baseSlotDrawer;
        }

        @Override // com.oplus.aiunit.vision.l7l
        public final void a() {
            DrawableCache drawableCache = this.c.m().L;
            drawableCache.e.clear();
            drawableCache.d = new Pools.SynchronizedPool<>(drawableCache.b);
        }

        @Override // com.oplus.aiunit.vision.s3c, com.oplus.aiunit.vision.l7l
        public final void b(boolean z) {
            this.c.m().d = z;
        }

        @Override // com.oplus.aiunit.vision.l7l
        public final void e() {
            DrawableCache drawableCache = this.c.m().L;
            drawableCache.e.clear();
            drawableCache.d = new Pools.SynchronizedPool<>(drawableCache.b);
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a */
        public final float f13641a;
        public final float b;
        public final boolean c;

        public b() {
            this(0.0f, 7);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Float.compare(this.f13641a, bVar.f13641a) == 0 && Float.compare(this.b, bVar.b) == 0 && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + ym4.a(this.b, Float.hashCode(this.f13641a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlphaInfo(contentAlpha=");
            sb.append(this.f13641a);
            sb.append(", selectionAlpha=");
            sb.append(this.b);
            sb.append(", shouldApplySelectionAlpha=");
            return lg2.c(sb, this.c, ')');
        }

        public b(float f, float f2, boolean z) {
            this.f13641a = f;
            this.b = f2;
            this.c = z;
        }

        public /* synthetic */ b(float f, int i) {
            this((i & 1) != 0 ? 1.0f : f, (i & 2) == 0 ? 0.0f : 1.0f, false);
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a */
        public final float f13642a;
        public final float b;
        public final float c;
        public final float d;

        public c() {
            this(0.0f, 0.0f, 15);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Float.compare(this.f13642a, cVar.f13642a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.c, cVar.c) == 0 && Float.compare(this.d, cVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f13642a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ScaleInfo(scaleX=");
            sb.append(this.f13642a);
            sb.append(", scaleY=");
            sb.append(this.b);
            sb.append(", pivotX=");
            sb.append(this.c);
            sb.append(", pivotY=");
            return tue.b(sb, this.d, ')');
        }

        public c(float f, float f2, float f3, float f4) {
            this.f13642a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public /* synthetic */ c(float f, float f2, int i) {
            this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1.0f : f2, 0.0f, 0.0f);
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseSlotDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseSlotDrawer baseSlotDrawer) {
            super(0);
            this.this$0 = baseSlotDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.f13640a, R$attr.couiColorBackgroundWithCard));
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ float $contentAlpha;
        final /* synthetic */ float $radius;
        final /* synthetic */ float $thumbnailAlpha;
        final /* synthetic */ BaseSlotDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseSlotDrawer baseSlotDrawer, Canvas canvas, float f, float f2, float f3) {
            super(0);
            this.this$0 = baseSlotDrawer;
            this.$canvas = canvas;
            this.$contentAlpha = f;
            this.$thumbnailAlpha = f2;
            this.$radius = f3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseSlotDrawer baseSlotDrawer = this.this$0;
            if (baseSlotDrawer.m) {
                baseSlotDrawer.h(this.$canvas, ((Number) baseSlotDrawer.g.getValue()).intValue(), this.this$0.j, this.$contentAlpha * this.$thumbnailAlpha, this.$radius);
            }
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseSlotDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseSlotDrawer baseSlotDrawer) {
            super(0);
            this.this$0 = baseSlotDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f13640a.getColor(R$color.base_timeline_gray_placeholder_color));
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseSlotDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseSlotDrawer baseSlotDrawer) {
            super(0);
            this.this$0 = baseSlotDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = this.this$0.f13640a;
            return Integer.valueOf(lm5.a(COUIThemeUtils.getThemeAttrColor(context, R$attr.couiColorBackgroundWithCard), context));
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<TextPaint> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextPaint invoke() {
            return new TextPaint(5);
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<TextPaint> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextPaint invoke() {
            TextPaint textPaint = new TextPaint(5);
            textPaint.setColor(-65536);
            return textPaint;
        }
    }

    /* compiled from: BaseSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<SlotOverlayDrawer> {
        final /* synthetic */ BaseSlotDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseSlotDrawer baseSlotDrawer) {
            super(0);
            this.this$0 = baseSlotDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SlotOverlayDrawer invoke() {
            return new SlotOverlayDrawer(this.this$0.f13640a);
        }
    }

    public BaseSlotDrawer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13640a = context;
        n7l n7l = new n7l();
        this.b = n7l;
        n7l.f7475a = new a(this);
    }

    public static /* synthetic */ void g(BaseSlotDrawer baseSlotDrawer, Canvas canvas, vam vam, RectF rectF, float f2, c cVar, b bVar, kq1 kq1, int i2) {
        c cVar2;
        b bVar2;
        kq1 kq12;
        if ((i2 & 16) != 0) {
            cVar2 = new c(0.0f, 0.0f, 15);
        } else {
            cVar2 = cVar;
        }
        if ((i2 & 32) != 0) {
            bVar2 = new b(0.0f, 7);
        } else {
            bVar2 = bVar;
        }
        if ((i2 & 64) != 0) {
            kq12 = null;
        } else {
            kq12 = kq1;
        }
        baseSlotDrawer.f(canvas, vam, rectF, f2, cVar2, bVar2, kq12);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void a(int i2) {
        this.b.a(i2);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void b() {
        this.b.b();
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void c(boolean z) {
        this.b.c(z);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void d(boolean z) {
        this.b.d(z);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void e(boolean z) {
        this.b.e(z);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x01da: INVOKE  (r4v1 int A[REMOVE]) = (r17v1 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getWidth():int), (' ' char), (wrap: int : 0x01e6: INVOKE  (r5v1 int A[REMOVE]) = (r17v1 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getHeight():int)] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x015e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.graphics.Canvas r22, com.oplus.aiunit.vision.vam r23, android.graphics.RectF r24, float r25, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer.c r26, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer.b r27, com.oplus.aiunit.vision.kq1 r28) {
        /*
        // Method dump skipped, instructions count: 643
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer.f(android.graphics.Canvas, com.oplus.aiunit.vision.vam, android.graphics.RectF, float, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer$c, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer$b, com.oplus.aiunit.vision.kq1):void");
    }

    public final void h(Canvas canvas, @ColorInt int i2, RectF rectF, float f2, float f3) {
        Paint paint = this.n;
        paint.setColor(i2);
        paint.setAlpha((int) (f2 * ((float) 255)));
        if (f3 > 0.0f) {
            canvas.drawPath(j6j.a(rectF, f3, true, true, true, true), paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x02bc  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0309  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x030c  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x031f  */
    /* JADX WARNING: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0217  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.aiunit.vision.vam r34, android.graphics.Canvas r35, float r36, boolean r37) {
        /*
        // Method dump skipped, instructions count: 862
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer.i(com.oplus.aiunit.vision.vam, android.graphics.Canvas, float, boolean):void");
    }

    public final a j(String str, int i2, float f2, Typeface typeface, int i3) {
        boolean z;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        Integer num = null;
        if (z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i2);
        sb.append(f2);
        if (typeface != null) {
            num = Integer.valueOf(typeface.getStyle());
        }
        sb.append(num);
        String sb2 = sb.toString();
        BaseSlotDrawer$textDrawableMapCache$1 baseSlotDrawer$textDrawableMapCache$1 = this.i;
        a aVar = (a) baseSlotDrawer$textDrawableMapCache$1.get((Object) sb2);
        if (aVar == null) {
            Pools.SynchronizedPool<a.C0674a> synchronizedPool = a.C0674a.k;
            a.C0674a a2 = a.C0674a.C0675a.a(str, i2);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            a2.f = alignment;
            a2.c = f2;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Intrinsics.checkNotNullParameter(truncateAt, "ellipsize");
            a2.i = truncateAt;
            a2.j = RangesKt.coerceAtLeast(1, 0);
            a2.d = typeface;
            aVar = new a(a2);
            a.C0674a.k.release(a2);
            baseSlotDrawer$textDrawableMapCache$1.put(sb2, aVar);
        }
        aVar.d(i3);
        return aVar;
    }

    public final TextPaint k() {
        return (TextPaint) this.e.getValue();
    }

    public final int l() {
        n7l n7l = this.b;
        n7l.getClass();
        return n7l.b.getValue(n7l, n7l.f[0]).intValue();
    }

    public SlotOverlayDrawer m() {
        return (SlotOverlayDrawer) this.c.getValue();
    }

    public final boolean n() {
        n7l n7l = this.b;
        n7l.getClass();
        return n7l.e.getValue(n7l, n7l.f[3]).booleanValue();
    }

    public abstract void o(Canvas canvas, vam vam, RectF rectF, b bVar, kq1 kq1);

    public abstract void p(Canvas canvas, zvk zvk, vam vam, RectF rectF, float f2, float f3);
}
