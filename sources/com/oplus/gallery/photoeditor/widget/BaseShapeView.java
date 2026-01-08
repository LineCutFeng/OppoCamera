package com.oplus.gallery.photoeditor.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.nu5;
import com.oplus.aiunit.vision.w90;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShapeView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0004R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8DX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R*\u0010.\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@DX\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00102\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@DX\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u00106\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@DX\u000e¢\u0006\u0012\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R\"\u0010:\u001a\u00020&8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b7\u0010)\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R\"\u0010A\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006G"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BaseShapeView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "", "enable", "", "setGestureEnable", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "getImageDrawingBound", "()Landroid/graphics/RectF;", "imageDrawingBound", "", "e", "I", "getShowDuration", "()I", "setShowDuration", "(I)V", "showDuration", "f", "getHideDuration", "setHideDuration", "hideDuration", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "getShowHideValueAnimator", "()Landroid/animation/ValueAnimator;", "setShowHideValueAnimator", "(Landroid/animation/ValueAnimator;)V", "showHideValueAnimator", "Landroid/os/Handler;", "i", "Lkotlin/Lazy;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler", "", "<set-?>", "j", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getCenterX", "()F", "setCenterX", "(F)V", "centerX", "k", "getCenterY", "setCenterY", "centerY", "l", "getRotatedAngle", "setRotatedAngle", "rotatedAngle", "m", "getRotatingAngle", "setRotatingAngle", "rotatingAngle", "n", "Z", "getDrawInBound", "()Z", "setDrawInBound", "(Z)V", "drawInBound", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseShapeView extends GestureRecognizerView2 {
    public static final /* synthetic */ int q = 0;
    public int e;
    public int f;
    public ValueAnimator g;
    @JvmField
    public float h;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public final RectF d = new RectF();
    public final Lazy i = LazyKt.lazy(new b(this));
    public boolean o = true;
    public nu5 p = new nu5(this, 1);

    /* compiled from: BaseShapeView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<BaseShapeView> f15142a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseShapeView baseShapeView) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(baseShapeView, "baseShapeView");
            this.f15142a = new WeakReference<>(baseShapeView);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            BaseShapeView baseShapeView = this.f15142a.get();
            if (baseShapeView != null) {
                int i = message.what;
                if (i == 1) {
                    baseShapeView.v();
                } else if (i == 2) {
                    baseShapeView.y(true);
                }
            }
        }
    }

    /* compiled from: BaseShapeView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ BaseShapeView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseShapeView baseShapeView) {
            super(0);
            this.this$0 = baseShapeView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseShapeView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static ValueAnimator t(float f, float f2, int i) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) i);
        duration.setInterpolator(new DecelerateInterpolator());
        Intrinsics.checkNotNull(duration);
        return duration;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (!this.o) {
            return false;
        }
        this.m = f3;
        invalidate();
        return true;
    }

    public final float getCenterX() {
        return this.j;
    }

    public final float getCenterY() {
        return this.k;
    }

    public final boolean getDrawInBound() {
        return this.n;
    }

    public final int getHideDuration() {
        return this.f;
    }

    public final RectF getImageDrawingBound() {
        return this.d;
    }

    public final Handler getMainHandler() {
        return (Handler) this.i.getValue();
    }

    public final float getRotatedAngle() {
        return this.l;
    }

    public final float getRotatingAngle() {
        return this.m;
    }

    public final int getShowDuration() {
        return this.e;
    }

    public final ValueAnimator getShowHideValueAnimator() {
        return this.g;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (!this.o) {
            return false;
        }
        this.m = 0.0f;
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (!this.o) {
            return false;
        }
        this.l += this.m;
        this.m = 0.0f;
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!this.o) {
            return false;
        }
        super.onDown(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.n) {
            z();
            canvas.clipRect(this.d);
            s();
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            z = valueAnimator.isRunning();
        } else {
            z = false;
        }
        u(canvas);
        if (z) {
            invalidate();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        if (!this.o) {
            return false;
        }
        if (getAnimationProperties() == null) {
            kg8.K("BaseShapeView", "onScroll() mGestureAnimator, is null", null);
            return true;
        }
        RectF rectF = this.d;
        float width = rectF.width();
        float height = rectF.height();
        float f3 = this.j - (f / width);
        this.j = f3;
        this.k -= f2 / height;
        this.j = w90.b(f3, 0.0f, 1.0f);
        this.k = w90.b(this.k, 0.0f, 1.0f);
        invalidate();
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2
    public final void r(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
        Intrinsics.checkNotNullParameter(mth, "properties");
        this.n = true;
        z();
        x(mth);
    }

    public void s() {
        this.j = w90.b(this.j, 0.0f, 1.0f);
        this.k = w90.b(this.k, 0.0f, 1.0f);
    }

    public final void setCenterX(float f) {
        this.j = f;
    }

    public final void setCenterY(float f) {
        this.k = f;
    }

    public final void setDrawInBound(boolean z) {
        this.n = z;
    }

    public final void setGestureEnable(boolean z) {
        this.o = z;
    }

    public final void setHideDuration(int i) {
        this.f = i;
    }

    public final void setRotatedAngle(float f) {
        this.l = f;
    }

    public final void setRotatingAngle(float f) {
        this.m = f;
    }

    public final void setShowDuration(int i) {
        this.e = i;
    }

    public final void setShowHideValueAnimator(ValueAnimator valueAnimator) {
        this.g = valueAnimator;
    }

    public void u(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v() {
        /*
            r3 = this;
            android.animation.ValueAnimator r0 = r3.g
            if (r0 == 0) goto L_0x002c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L_0x002c
            android.animation.ValueAnimator r0 = r3.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getAnimatedValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r3.h = r0
            android.animation.ValueAnimator r0 = r3.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.cancel()
            goto L_0x0030
        L_0x002c:
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.h = r0
        L_0x0030:
            android.animation.ValueAnimator r0 = r3.g
            if (r0 == 0) goto L_0x003c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.oplus.aiunit.vision.nu5 r1 = r3.p
            r0.removeUpdateListener(r1)
        L_0x003c:
            float r0 = r3.h
            int r1 = r3.f
            r2 = 0
            android.animation.ValueAnimator r0 = t(r0, r2, r1)
            r3.g = r0
            com.oplus.aiunit.vision.nu5 r1 = r3.p
            if (r1 == 0) goto L_0x005b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.oplus.aiunit.vision.nu5 r1 = r3.p
            r0.addUpdateListener(r1)
            android.animation.ValueAnimator r3 = r3.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r3.start()
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.BaseShapeView.v():void");
    }

    public final void w() {
        getMainHandler().sendEmptyMessage(1);
    }

    public void x(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
        RectF b2 = mth.e.b();
        if (b2.isEmpty()) {
            kg8.K("BaseShapeView", "initBlurParameter, imageSize is empty!", null);
            return;
        }
        this.d.set(b2);
        this.j = (b2.centerX() - b2.left) / b2.width();
        this.k = (b2.centerY() - b2.top) / b2.height();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y(boolean r3) {
        /*
            r2 = this;
            android.animation.ValueAnimator r0 = r2.g
            if (r0 == 0) goto L_0x002c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L_0x002c
            android.animation.ValueAnimator r0 = r2.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getAnimatedValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r2.h = r0
            android.animation.ValueAnimator r0 = r2.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.cancel()
            goto L_0x002f
        L_0x002c:
            r0 = 0
            r2.h = r0
        L_0x002f:
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L_0x005e
            android.animation.ValueAnimator r3 = r2.g
            if (r3 == 0) goto L_0x003f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.oplus.aiunit.vision.nu5 r1 = r2.p
            r3.removeUpdateListener(r1)
        L_0x003f:
            float r3 = r2.h
            int r1 = r2.e
            android.animation.ValueAnimator r3 = t(r3, r0, r1)
            r2.g = r3
            com.oplus.aiunit.vision.nu5 r0 = r2.p
            if (r0 == 0) goto L_0x0060
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.oplus.aiunit.vision.nu5 r0 = r2.p
            r3.addUpdateListener(r0)
            android.animation.ValueAnimator r2 = r2.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r2.start()
            goto L_0x0060
        L_0x005e:
            r2.h = r0
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.BaseShapeView.y(boolean):void");
    }

    public final void z() {
        RectF currentDrawingOutBound = getCurrentDrawingOutBound();
        RectF rectF = this.d;
        if (!Intrinsics.areEqual(rectF, currentDrawingOutBound)) {
            kg8.e("BaseShapeView", "updateDrawingOutBound, newBound = " + currentDrawingOutBound + ", oldBound = " + rectF, null);
            rectF.set(currentDrawingOutBound);
        }
    }
}
