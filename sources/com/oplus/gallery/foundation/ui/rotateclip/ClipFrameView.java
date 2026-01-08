package com.oplus.gallery.foundation.ui.rotateclip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewParent;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.i3a;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l5j;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oya;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ClipFrameView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b0\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u001a\u0010\u001f\u001a\u00020\u001a8\u0004X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u00158\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020\u000b8\u0004X\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010.\u001a\u00020\u000b8\u0004X\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u001a\u0010\u0018\u001a\u00020\u000b8\u0004X\u0004¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u001a\u00103\u001a\u00020\u000b8\u0004X\u0004¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u001a\u00106\u001a\u00020\u000b8\u0004X\u0004¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010*R\u001b\u0010;\u001a\u00020\u00138DX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020\u00138DX\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\"\u0010B\u001a\u00020\u00158\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b?\u0010!\u001a\u0004\b@\u0010#\"\u0004\bA\u0010%R\"\u0010I\u001a\u00020\u000e8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/oplus/gallery/foundation/ui/rotateclip/ClipFrameView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView;", "Lcom/oplus/aiunit/vision/cy8$a;", "Lcom/oplus/aiunit/vision/cy8$b;", "Lcom/oplus/aiunit/vision/cy8;", "gestureAnimator", "", "setGestureAnimator", "Lcom/oplus/aiunit/vision/i3a;", "iAnimateListener", "setAnimateListener", "Landroid/graphics/RectF;", "rect", "setDisplayRect", "", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "setFrameRatio", "limitRect", "setGestureDisplayRect", "", "getClipHorizontalMargin", "", "enable", "setChangeMaskClip", "stencilRect", "setStencilRect", "Lcom/oplus/aiunit/vision/l5j;", "f", "Lcom/oplus/aiunit/vision/l5j;", IndexProtocol.METHOD_GET_CONFIG, "()Lcom/oplus/aiunit/vision/l5j;", "config", "g", "Z", "getGLogSwitch", "()Z", "setGLogSwitch", "(Z)V", "gLogSwitch", "h", "Landroid/graphics/RectF;", "getStencilClipRect", "()Landroid/graphics/RectF;", "stencilClipRect", "i", "getStencilClipMaskRect", "stencilClipMaskRect", "j", "getStencilRect", "k", "getTouchableRect", "touchableRect", "l", "getClipRect", "clipRect", "m", "Lkotlin/Lazy;", "getBackgroundMaskColor", "()I", "backgroundMaskColor", "n", "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "o", "getEnableChangeMaskClip", "setEnableChangeMaskClip", "enableChangeMaskClip", "p", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getClipRatio", "()F", "setClipRatio", "(F)V", "clipRatio", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nClipFrameView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipFrameView.kt\ncom/oplus/gallery/foundation/ui/rotateclip/ClipFrameView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n1#2:341\n*E\n"})
/* loaded from: classes9.dex */
public class ClipFrameView extends GestureRecognizerView implements cy8.b {
    public final l5j f;
    public boolean g;
    public final Lazy m;
    public final Lazy n;
    public boolean o;
    public float p;
    public i3a r;
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final RectF q = new RectF();

    /* compiled from: ClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getColor(R$color.common_editor_background_editable));
        }
    }

    /* compiled from: ClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getColor(R$color.common_rotate_clip_background_color));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClipFrameView(Context context, l5j l5j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l5j, "config");
        this.f = l5j;
        this.m = LazyKt.lazy(new b(context));
        this.n = LazyKt.lazy(new a(context));
    }

    private final void setStencilRect(RectF rectF) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RectF rectF2 = this.j;
        boolean z5 = true;
        if (rectF2.left == rectF.left) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (rectF2.top == rectF.top) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (rectF2.right == rectF.right) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (rectF2.bottom == rectF.bottom) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    }
                }
            }
        }
        if (z5) {
            rectF2.set(rectF);
            invalidate();
        }
    }

    public final int getBackgroundColor() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final int getBackgroundMaskColor() {
        return ((Number) this.m.getValue()).intValue();
    }

    public int getClipHorizontalMargin() {
        return 0;
    }

    public final float getClipRatio() {
        return this.p;
    }

    public final RectF getClipRect() {
        return this.l;
    }

    public final l5j getConfig() {
        return this.f;
    }

    public final boolean getEnableChangeMaskClip() {
        return this.o;
    }

    public final boolean getGLogSwitch() {
        return this.g;
    }

    public final RectF getStencilClipMaskRect() {
        return this.i;
    }

    public final RectF getStencilClipRect() {
        return this.h;
    }

    public final RectF getStencilRect() {
        return this.j;
    }

    public final RectF getTouchableRect() {
        return this.k;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public void m(int i) {
        if (!isInTouchMode()) {
            setChangeMaskClip(false);
        }
        i3a i3a = this.r;
        if (i3a != null) {
            i3a.a();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ogj.r(this);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int red = Color.red(getBackgroundColor());
        int green = Color.green(getBackgroundColor());
        int blue = Color.blue(getBackgroundColor());
        canvas.save();
        canvas.clipRect(this.j);
        canvas.drawARGB(255, red, green, blue);
        canvas.restore();
        boolean z = this.o;
        RectF rectF = this.h;
        RectF rectF2 = this.i;
        if (z) {
            rectF2.set(rectF);
        }
        canvas.save();
        canvas.clipRect(rectF2);
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.DST_OUT);
        canvas.restore();
        canvas.save();
        canvas.clipRect(rectF);
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.CLEAR);
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Rect rect;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ogj.s(this, i, i2, i3, i4);
        }
        float f = (float) i;
        float f2 = (float) i2;
        float f3 = (float) i3;
        setStencilRect(new RectF(f, f2, f3, (float) i4));
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.common_touchable_offset);
        int clipHorizontalMargin = getClipHorizontalMargin();
        l5j l5j = this.f;
        Function1<ViewParent, Rect> function1 = l5j.d;
        if (function1 == null || (rect = function1.invoke(getParent())) == null) {
            rect = new Rect();
        }
        Function1<Context, Boolean> function12 = l5j.e;
        if (function12 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            z2 = function12.invoke(context).booleanValue();
        } else {
            z2 = false;
        }
        RectF rectF = this.k;
        if (z2) {
            i6 = rect.left;
            i5 = rect.top;
            i8 = rect.right;
            int i9 = rect.bottom;
            i7 = i9 - dimensionPixelOffset;
            rectF.set(f, f2, (float) (dimensionPixelOffset + i8), (float) i9);
        } else {
            int i10 = rect.left + clipHorizontalMargin;
            int i11 = rect.top;
            int i12 = rect.bottom;
            rectF.set(f, f2, f3, (float) (dimensionPixelOffset + i12));
            i6 = i10;
            i8 = rect.right - clipHorizontalMargin;
            i5 = i11;
            i7 = i12;
        }
        RectF t = this.c.t();
        float f4 = (float) i6;
        if (Float.compare(f4, t.left) != 0 || Float.compare((float) i5, t.top) != 0 || Float.compare((float) i8, t.right) != 0 || Float.compare((float) i7, t.bottom) != 0) {
            float f5 = (float) i5;
            float f6 = (float) i8;
            float f7 = (float) i7;
            this.q.set(f4, f5, f6, f7);
            RectF rectF2 = new RectF(f4, f5, f6, f7);
            setGestureDisplayRect(rectF2);
            RectF rectF3 = this.l;
            if (rectF2.setIntersect(rectF2, cy8.J(rectF3, this.c.t()))) {
                w(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                setFrameRatio(this.p);
                u(rectF3);
            }
        }
    }

    public final void setAnimateListener(i3a i3a) {
        this.r = i3a;
    }

    public final void setChangeMaskClip(boolean z) {
        this.o = z;
    }

    public final void setClipRatio(float f) {
        this.p = f;
    }

    public final void setDisplayRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        this.q.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void setEnableChangeMaskClip(boolean z) {
        this.o = z;
    }

    public final void setFrameRatio(float f) {
        float f2;
        float f3;
        kg8.e("ClipFrameView", "[setFrameRatio] ratio is " + f, null);
        this.p = f;
        if (Float.compare(f, 0.0f) != 0) {
            RectF u = this.c.u();
            float width = u.width();
            RectF rectF = this.q;
            float coerceAtMost = RangesKt.coerceAtMost(width, rectF.width());
            float coerceAtMost2 = RangesKt.coerceAtMost(u.height(), rectF.height());
            RectF rectF2 = this.l;
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            if (f < rectF2.width() / rectF2.height()) {
                f3 = rectF2.width();
                f2 = f3 / f;
            } else {
                float height = rectF2.height();
                f3 = f * height;
                f2 = height;
            }
            float j = oya.j(f3, f2, coerceAtMost, coerceAtMost2, 2);
            if (j > 1.0f) {
                j = 1.0f;
            }
            float f4 = f3 * j;
            float f5 = f2 * j;
            float f6 = this.p;
            float f7 = this.f.f6627a;
            float f8 = f6 * f7;
            if (f4 < f8 || f5 < f7) {
                f4 = f8;
                f5 = f7;
            }
            float f9 = f4 / 2.0f;
            float f10 = f5 / 2.0f;
            float f11 = centerX - f9;
            float f12 = centerX + f9;
            float f13 = centerY - f10;
            float f14 = centerY + f10;
            RectF rectF3 = new RectF(rectF2);
            if (!t()) {
                rectF3.set(jz9.e(rectF, new RectF(f11, f13, f12, f14)));
            }
            cy8 cy8 = this.c;
            cy8.getClass();
            cy8.h(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
            this.c.a0(rectF3);
            this.c.K();
            this.c.N();
            setChangeMaskClip(true);
        }
    }

    public final void setGLogSwitch(boolean z) {
        this.g = z;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView
    public void setGestureAnimator(cy8 cy8) {
        Intrinsics.checkNotNullParameter(cy8, "gestureAnimator");
        super.setGestureAnimator(cy8);
        RectF t = cy8.t();
        Intrinsics.checkNotNullExpressionValue(t, "getDisplayRect(...)");
        setDisplayRect(t);
        RectF u = cy8.u();
        Intrinsics.checkNotNullExpressionValue(u, "getFinalDrawingOutBound(...)");
        RectF u2 = cy8.u();
        Intrinsics.checkNotNullExpressionValue(u2, "getFinalDrawingOutBound(...)");
        x(0, 255, u, u2);
        this.c.d(this);
        cy8 cy82 = this.c;
        cy82.getClass();
        kg8.d("GestureAnimator", "[setOnClipRectAnimatedListener] listener = " + this);
        cy82.C = this;
    }

    public void setGestureDisplayRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "limitRect");
    }

    public boolean t() {
        return false;
    }

    public void u(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
    }

    public void v(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
    }

    public final void w(float f, float f2, float f3, float f4) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RectF rectF = this.l;
        boolean z5 = true;
        if (rectF.left == f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (rectF.top == f2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (rectF.right == f3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (rectF.bottom == f4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    }
                }
            }
        }
        if (!t() && z5) {
            rectF.set(jz9.e(this.q, new RectF(f, f2, f3, f4)));
            this.h.set(rectF);
            this.i.set(rectF);
            v(rectF);
        }
        postInvalidateOnAnimation();
    }

    public final void x(int i, int i2, RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(rectF2, "maxStencilClipRect");
        boolean z = this.g;
        RectF rectF3 = this.q;
        RectF rectF4 = this.l;
        if (z) {
            StringBuilder sb = new StringBuilder("setClipFrameRect, clipRect = ");
            sb.append(rectF);
            sb.append(", mClipRect = ");
            sb.append(rectF4);
            sb.append(", displayRect = ");
            sb.append(rectF3);
            sb.append(", gridAlpha = ");
            sb.append(i);
            sb.append(", clipRectAlpha = ");
            d3c.a(sb, i2, "ClipFrameView", null);
        }
        if (!t() && !Intrinsics.areEqual(rectF4, rectF)) {
            rectF4.set(jz9.e(rectF, rectF3));
            v(rectF4);
        }
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "rect");
        this.h.set(new RectF(RangesKt.coerceAtMost(rectF.left, rectF2.left), RangesKt.coerceAtMost(rectF.top, rectF2.top), RangesKt.coerceAtLeast(rectF.right, rectF2.right), RangesKt.coerceAtLeast(rectF.bottom, rectF2.bottom)));
        z(i2);
        postInvalidateOnAnimation();
    }

    public final void y(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "drawingOutBound");
        w(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public void z(int i) {
    }

    @Override // com.oplus.aiunit.vision.cy8.b
    public void k(int i, int i2, RectF rectF, RectF rectF2) {
    }
}
