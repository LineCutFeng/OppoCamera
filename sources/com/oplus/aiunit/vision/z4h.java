package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PickedDayDecorationDrawer.kt */
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension({"SMAP\nPickedDayDecorationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayDecorationDrawer.kt\ncom/oplus/gallery/timelinepage/drawer/PickedDayDecorationDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n1#2:287\n*E\n"})
/* loaded from: classes10.dex */
public final class z4h extends BaseDecorationDrawer<f5h> {
    public int C;
    public UserProfileSettings.b D;
    public final Context k;
    public final Lazy l = LazyKt.lazy(new k(this));
    public final Lazy m = LazyKt.lazy(new j(this));
    public final Lazy n = LazyKt.lazy(new l(this));
    public final Lazy o = LazyKt.lazy(new i(this));
    public final Lazy p = LazyKt.lazy(new q(this));
    public final Lazy q = LazyKt.lazy(new p(this));
    public final Lazy r = LazyKt.lazy(new b(this));
    public final Lazy s = LazyKt.lazy(new e(this));
    public final Lazy t = LazyKt.lazy(new c(this));
    public final Lazy u = LazyKt.lazy(new d(this));
    public final Lazy v = LazyKt.lazy(new h(this));
    public final Lazy w = LazyKt.lazy(o.INSTANCE);
    public final Lazy x = LazyKt.lazy(new n(this));
    public final Lazy y = LazyKt.lazy(new m(this));
    public final Lazy z = LazyKt.lazy(new g(this));
    public final Lazy A = LazyKt.lazy(new f(this));
    public final Lazy B = LazyKt.lazy(new a(this));

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.k.getDrawable(R$drawable.base_ic_picked_month_view_more);
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_remain_height));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_remain_margin_bottom));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_remain_margin_end));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_remain_padding_start_end));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_sub_title_margin_top));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.k.getResources().getDimension(R$dimen.base_picked_day_sub_title_text_size));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Drawable> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.k.getDrawable(R$drawable.base_picked_day_title_mask_repeat);
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_bottom));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_title_region_padding_end));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_start));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_top));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getColor(R$color.base_white));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Float> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.k.getResources().getDimension(R$dimen.base_picked_day_title_text_size));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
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

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_toolbar_icon_padding_end));
        }
    }

    /* compiled from: PickedDayDecorationDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<Integer> {
        final /* synthetic */ z4h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(z4h z4h) {
            super(0);
            this.this$0 = z4h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.getResources().getDimensionPixelSize(R$dimen.base_picked_day_toolbar_icon_width));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4h(Context context, glb glb) {
        super(context, glb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.k = context;
    }

    public static String r(String str) {
        boolean z;
        String str2;
        if (str == null) {
            return str;
        }
        if ((StringsKt__StringsJVMKt.endsWith$default(str, "市", false, 2, null)) || (StringsKt__StringsJVMKt.endsWith$default(str, "省", false, 2, null))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str2 = str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return str;
        }
        String substring = str2.substring(0, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        if (substring == null) {
            return str;
        }
        return substring;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.graphics.Canvas, com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.is1, float] */
    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void o(Canvas canvas, gam gam, f5h f5h, float f2) {
        f5h f5h2 = f5h;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(f5h2, "nodeDecoration");
        int i2 = rfm.b;
        Rect rect = f5h2.c;
        if (i2 != -1) {
            k().setStyle(Paint.Style.STROKE);
            k().setStrokeWidth(1.0f);
            Paint k2 = k();
            Rect rect2 = f5h2.d;
            canvas.drawRect(rect2, k2);
            canvas.drawRect(f5h2.e, k());
            canvas.drawRect(f5h2.a(rect), k());
            k().setStyle(Paint.Style.FILL);
            canvas.drawText(String.valueOf(f5h2.f5616a), ((float) rect.width()) / 2.0f, (float) rect2.bottom, k());
        }
        float f3 = f5h2.l;
        int i3 = rect.left;
        Rect rect3 = this.e;
        rect3.left = i3;
        int i4 = 0;
        rect3.top = 0;
        rect3.right = rect.right;
        Lazy lazy = this.v;
        Drawable drawable = (Drawable) lazy.getValue();
        if (drawable != null) {
            i4 = drawable.getIntrinsicHeight();
        }
        rect3.bottom = i4;
        Drawable drawable2 = (Drawable) lazy.getValue();
        if (drawable2 != null) {
            drawable2.setAlpha((int) (f3 * ((float) 255)));
            drawable2.setBounds(rect3);
            drawable2.draw(canvas);
        }
        String string$default = ConcurrentExtraMap.getString$default(gam.n, "title", null, 2, null);
        int i5 = this.C;
        float floatValue = ((Number) this.x.getValue()).floatValue();
        Lazy lazy2 = this.w;
        Lazy lazy3 = this.y;
        BaseDecorationDrawer.h(this, canvas, f5h2.d, f5h2.j, i(string$default, i5, floatValue, (Typeface) lazy2.getValue(), ((Number) lazy3.getValue()).intValue(), 2), f2 * f5h2.k, 4);
        BaseDecorationDrawer.h(this, canvas, f5h2.e, f5h2.j, i(ConcurrentExtraMap.getString$default(gam.n, "subTitle", null, 2, null), this.C, ((Number) this.z.getValue()).floatValue(), (Typeface) lazy2.getValue(), ((Number) lazy3.getValue()).intValue(), 1), f2 * f5h2.k, 4);
    }

    public final void q(Canvas canvas, gam gam, f5h f5h, float f2) {
        Drawable drawable;
        n7l n7l = this.c;
        n7l.getClass();
        KProperty<?>[] kPropertyArr = n7l.f;
        if (rmn.b(n7l.b.getValue(n7l, kPropertyArr[0]).intValue())) {
            n7l.getClass();
            if (rmn.a(n7l.b.getValue(n7l, kPropertyArr[0]).intValue())) {
                return;
            }
        }
        if (gam.a() && (drawable = (Drawable) this.B.getValue()) != null) {
            drawable.getBounds().set(f5h.a(f5h.c));
            drawable.setAlpha((int) (f2 * ((float) 255)));
            if (m()) {
                Intrinsics.checkNotNullParameter(drawable, "<this>");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.save();
                canvas.translate((float) (drawable.getBounds().right + drawable.getBounds().left), 0.0f);
                canvas.scale(-1.0f, 1.0f);
                drawable.draw(canvas);
                canvas.restore();
                return;
            }
            drawable.draw(canvas);
        }
    }

    public final int s() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:86:0x015b, code lost:
        if (r8 != false) goto L_0x015f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01ca  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0222  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x023b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x02dd  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x02e5  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x02f1  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0329  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0334  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0178  */
    /* renamed from: t */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(com.oplus.aiunit.vision.gam r14, com.oplus.aiunit.vision.f5h r15) {
        /*
        // Method dump skipped, instructions count: 922
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z4h.n(com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.f5h):void");
    }
}
