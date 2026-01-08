package com.oplus.gallery.foundation.ui.gesture;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ey0;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.jy8;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.l9e;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureRecognizerView2.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\"B\u0011\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148DX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148DX\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148TX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00148DX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016¨\u0006#"}, d2 = {"Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/l9e;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;", "b", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;", "getSimpleGestureListener", "()Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;", "setSimpleGestureListener", "(Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;)V", "simpleGestureListener", "Lcom/oplus/aiunit/vision/mth;", "value", "c", "Lcom/oplus/aiunit/vision/mth;", "getAnimationProperties", "()Lcom/oplus/aiunit/vision/mth;", "setAnimationProperties", "(Lcom/oplus/aiunit/vision/mth;)V", "animationProperties", "Landroid/graphics/RectF;", "getCurrentDrawingOutBound", "()Landroid/graphics/RectF;", "currentDrawingOutBound", "getFinalDrawingBound", "finalDrawingBound", "getClipRect", "clipRect", "getDisplayRect", "displayRect", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class GestureRecognizerView2 extends View implements l9e {

    /* renamed from: a  reason: collision with root package name */
    public final jy8 f14003a;
    public a b;
    public mth c;

    /* compiled from: GestureRecognizerView2.kt */
    /* loaded from: classes9.dex */
    public interface a {
        boolean a(float f, float f2);

        boolean b(float f, float f2, float f3, float f4);

        boolean c(float f, float f2);

        boolean d(float f, float f2, float f3, float f4, kdj kdj);

        boolean e(float f, float f2);

        boolean f(float f, float f2, float f3, float f4);

        boolean onDoubleTap();

        boolean onLongPress(MotionEvent motionEvent);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GestureRecognizerView2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14003a = new jy8(context, this);
        RectF rectF = new RectF();
        Matrix matrix = new Matrix();
        Pose pose = new Pose();
        ey0 ey0 = new ey0(matrix, matrix, matrix);
        ey0 ey02 = new ey0(pose, pose, pose);
        ey0 ey03 = new ey0(rectF, rectF, rectF);
        this.c = new mth(ey0, ey02, ey0, ey02, ey03, new iy0(zw0.g.h), ey03, rectF, rectF, rectF);
    }

    public static PointF m(float f, float f2, RectF rectF) {
        PointF pointF = new PointF();
        if (rectF != null) {
            float width = rectF.width();
            float height = rectF.height();
            if (Float.compare(width, 0.0f) == 0 || Float.compare(height, 0.0f) == 0) {
                pointF.set(0.0f, 0.0f);
            } else {
                float f3 = 1.0f / height;
                float f4 = rectF.left;
                float f5 = rectF.top;
                pointF.x = (f - f4) * (1.0f / width);
                pointF.y = (f2 - f5) * f3;
            }
        }
        return pointF;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.d(f, f2, f3, f6, kdj);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return false;
    }

    public final mth getAnimationProperties() {
        return this.c;
    }

    public RectF getClipRect() {
        return this.c.g.b();
    }

    public final RectF getCurrentDrawingOutBound() {
        return this.c.e.b();
    }

    public final RectF getDisplayRect() {
        return this.c.i;
    }

    public final RectF getFinalDrawingBound() {
        return this.c.e.a();
    }

    public final a getSimpleGestureListener() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.f(f, f2, f3, f6);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.b(f, f2, f3, f6);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public boolean n(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        a aVar = this.b;
        if (aVar == null) {
            return true;
        }
        aVar.e(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.onDoubleTap();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.a(motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        a aVar = this.b;
        if (aVar != null) {
            aVar.onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        a aVar = this.b;
        if (aVar != null) {
            return aVar.c(f, f2);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f14003a.a(motionEvent);
    }

    public void r(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
    }

    public final void setAnimationProperties(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "value");
        this.c = mth;
        r(mth);
    }

    public final void setSimpleGestureListener(a aVar) {
        this.b = aVar;
    }
}
