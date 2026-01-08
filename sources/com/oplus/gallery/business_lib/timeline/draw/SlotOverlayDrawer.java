package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.state.DrawableStateProxy;
import com.oplus.aiunit.vision.exk;
import com.oplus.aiunit.vision.kq1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotOverlayDrawer.kt */
@SourceDebugExtension({"SMAP\nSlotOverlayDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotOverlayDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/SlotOverlayDrawer\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n117#2:347\n1#3:348\n*S KotlinDebug\n*F\n+ 1 SlotOverlayDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/SlotOverlayDrawer\n*L\n158#1:347\n*E\n"})
/* loaded from: classes8.dex */
public class SlotOverlayDrawer {
    public static final int[] N = {DrawableStateProxy.STATE_ENABLED, 16842912};
    public static final int[] O = {DrawableStateProxy.STATE_ENABLED, -16842912};
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final float E;
    public final float F;
    public final int G;
    public final Paint H;
    public final int I;
    public final Paint J;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13645a;
    public int b;
    public int c;
    public boolean d;
    public final Resources l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;
    public final Lazy e = LazyKt.lazy(new a(this));
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new c(this));
    public final Lazy h = LazyKt.lazy(new h(this));
    public final Lazy i = LazyKt.lazy(new g(this));
    public final Lazy j = LazyKt.lazy(new i(this));
    public final Lazy k = LazyKt.lazy(new f(this));
    public final Lazy K = LazyKt.lazy(new d(this));
    public final DrawableCache L = new DrawableCache(80, 20, new b(this));
    public final SlotOverlayDrawer$textDrawableMapCache$1 M = new SlotOverlayDrawer$textDrawableMapCache$1();

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            String[] strArr = exk.f3887a;
            return exk.b(1, this.this$0.f13645a);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Drawable drawable = ContextCompat.getDrawable(this.this$0.f13645a, R$drawable.base_shape_btn_check);
            if (drawable == null) {
                return null;
            }
            drawable.setState(SlotOverlayDrawer.O);
            return drawable;
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            String[] strArr = exk.f3887a;
            return exk.b(13, this.this$0.f13645a);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    @SourceDebugExtension({"SMAP\nSlotOverlayDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotOverlayDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/SlotOverlayDrawer$defaultMaskAlpha$2\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,346:1\n117#2:347\n*S KotlinDebug\n*F\n+ 1 SlotOverlayDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/SlotOverlayDrawer$defaultMaskAlpha$2\n*L\n89#1:347\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((this.this$0.I >> 24) & 255);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return ContextCompat.getDrawable(this.this$0.f13645a, R$drawable.base_icon_albumfavorite_small);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            String[] strArr = exk.f3887a;
            return exk.b(15, this.this$0.f13645a);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            String[] strArr = exk.f3887a;
            return exk.b(14, this.this$0.f13645a);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return ContextCompat.getDrawable(this.this$0.f13645a, R$drawable.base_icon_shared_file_check);
        }
    }

    /* compiled from: SlotOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Drawable> {
        final /* synthetic */ SlotOverlayDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SlotOverlayDrawer slotOverlayDrawer) {
            super(0);
            this.this$0 = slotOverlayDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return ContextCompat.getDrawable(this.this$0.f13645a, R$drawable.base_ic_zoom_in);
        }
    }

    public SlotOverlayDrawer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13645a = context;
        this.d = ResourceUtils.e(context);
        Resources resources = context.getResources();
        this.l = resources;
        int i2 = R$dimen.base_timeline_media_overlay_favorite_margin_end;
        this.m = resources.getDimensionPixelSize(i2);
        int i3 = R$dimen.base_timeline_media_overlay_favorite_margin_top;
        this.n = resources.getDimensionPixelSize(i3);
        this.o = resources.getDimensionPixelSize(i2);
        this.p = resources.getDimensionPixelSize(i3);
        this.q = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_duration_margin_start);
        this.r = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_duration_margin_end);
        this.s = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_icon_margin_horizontal);
        this.t = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_icon_margin_vertical);
        this.u = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_icon_wh);
        this.v = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_bg_width);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_bg_height);
        this.w = dimensionPixelSize;
        this.x = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_bg_margin_start);
        this.y = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_bg_margin_bottom);
        this.z = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_live_margin_start);
        this.A = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_live_margin_bottom);
        this.B = resources.getDimensionPixelSize(R$dimen.base_timeline_media_overlay_live_width);
        this.C = resources.getDimensionPixelOffset(R$dimen.base_timeline_media_overlay_checkbox_wh);
        this.D = resources.getDimensionPixelOffset(R$dimen.base_timeline_media_overlay_checkbox_margin);
        this.E = resources.getDimension(R$dimen.base_timeline_media_overlay_duration_text_size);
        this.F = ((float) dimensionPixelSize) / 2.0f;
        int color = context.getColor(R$color.base_list_item_view_tag_rect_color);
        this.G = color;
        Paint paint = new Paint(5);
        paint.setColor(color);
        this.H = paint;
        int color2 = context.getColor(com.oplus.gallery.framework.abilities.draganddrop.R$color.common_drag_item_selected_mask);
        this.I = color2;
        Paint paint2 = new Paint(5);
        paint2.setColor(color2);
        this.J = paint2;
    }

    public final void a(Canvas canvas, String str, boolean z, boolean z2, float f2) {
        int[] iArr;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(str, "id");
        Drawable a2 = this.L.a(str);
        if (a2 != null) {
            a2.setAlpha((int) (f2 * ((float) 255)));
            if (z) {
                iArr = N;
            } else {
                iArr = O;
            }
            a2.setState(iArr);
            if (!z2) {
                a2.jumpToCurrentState();
            }
            boolean z3 = this.d;
            int i3 = this.C;
            int i4 = this.D;
            if (z3) {
                i2 = i4;
            } else {
                i2 = (this.b - i3) - i4;
            }
            int i5 = (this.c - i3) - i4;
            a2.setBounds(i2, i5, i2 + i3, i3 + i5);
            a2.draw(canvas);
        }
    }

    public final void b(float f2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.J;
        paint.setAlpha((int) (f2 * ((float) ((Number) this.K.getValue()).intValue())));
        canvas.drawRect(0.0f, 0.0f, (float) this.b, (float) this.c, paint);
    }

    public final void c(Canvas canvas, float f2, RectF rectF, kq1 kq1) {
        Rect rect;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Drawable drawable = (Drawable) this.j.getValue();
        if (drawable != null) {
            drawable.setAlpha((int) (f2 * ((float) 255)));
            boolean z = this.d;
            int i2 = this.o;
            if (z) {
                i2 = (this.b - drawable.getIntrinsicWidth()) - i2;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.n;
            drawable.setBounds(i2, i3, drawable.getIntrinsicWidth() + i2, intrinsicHeight + i3);
            if (!(kq1 == null || (rect = kq1.b) == null)) {
                float f3 = rectF.left;
                rect.left = ((int) f3) + i2;
                rect.top = ((int) rectF.top) + i3;
                rect.right = drawable.getIntrinsicWidth() + ((int) f3) + i2;
                rect.bottom = drawable.getIntrinsicHeight() + ((int) rectF.top) + i3;
            }
            drawable.draw(canvas);
        }
    }
}
