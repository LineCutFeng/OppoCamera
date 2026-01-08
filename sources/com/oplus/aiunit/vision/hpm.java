package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import android.view.Choreographer;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.IdentityMatrix;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: TransformAnimator.kt */
/* loaded from: classes9.dex */
public abstract class hpm<T> {

    /* renamed from: a  reason: collision with root package name */
    public final vpm f5173a;
    public final CompoundMatrixProxy c;
    public final CompoundMatrixProxy d;
    public final xan h;
    public final l38 i;
    public final l38 j;
    public float l;
    public float m;
    public Function0<Unit> p;
    public Function0<Unit> q;
    public Function1<? super T, Unit> r;
    public Function0<Unit> s;
    public Function1<? super T, Unit> t;
    public Function1<? super T, Unit> u;
    public boolean v;
    public final CompoundMatrixProxy b = new CompoundMatrixProxy();
    public final Pose e = new Pose();
    public final Pose f = new Pose();
    public final Pose g = new Pose();
    public final Choreographer k = Choreographer.getInstance();
    public final RectF n = new RectF();
    public final xed o = new xed(0);
    public final fpm w = new fpm(this);

    public hpm(vpm vpm) {
        Intrinsics.checkNotNullParameter(vpm, "constraint");
        this.f5173a = vpm;
        CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
        compoundMatrixProxy.reset();
        compoundMatrixProxy.setAxisAngleTransform(new AxisAngleTransform(new Vector(0.0f, 0.0f, 1.0f, 1), 0.0f));
        this.c = compoundMatrixProxy;
        CompoundMatrixProxy compoundMatrixProxy2 = new CompoundMatrixProxy();
        compoundMatrixProxy2.reset();
        compoundMatrixProxy2.setAxisAngleTransform(new AxisAngleTransform(new Vector(0.0f, 0.0f, 1.0f, 1), 0.0f));
        this.d = compoundMatrixProxy2;
        new RectF();
        PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        this.h = new xan(pathInterpolator);
        this.i = new l38(pathInterpolator);
        this.j = new l38(pathInterpolator);
    }

    public final RectF a() {
        float f;
        float f2;
        vpm vpm = this.f5173a;
        RectF b = vpm.b();
        Size contentSize = vpm.getContentSize();
        if (b.isEmpty() || contentSize.getWidth() <= 0 || contentSize.getHeight() <= 0) {
            return new RectF();
        }
        RectF a2 = vpm.a();
        if (a2 != null) {
            f = a2.width();
        } else {
            f = (float) contentSize.getWidth();
        }
        RectF a3 = vpm.a();
        if (a3 != null) {
            f2 = a3.height();
        } else {
            f2 = (float) contentSize.getHeight();
        }
        float min = Math.min(b.width() / f, b.height() / f2);
        float coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(f * min, this.l), b.width());
        float coerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(f2 * min, this.m), b.height());
        float f3 = (float) 2;
        float width = ((b.width() - coerceAtMost) / f3) + b.left;
        float height = ((b.height() - coerceAtMost2) / f3) + b.top;
        RectF rectF = new RectF(width, height, coerceAtMost + width, coerceAtMost2 + height);
        String g = g();
        kg8.b(g, 5, "[calculateDefaultDrawingRect] Rect:" + rectF + '}');
        return rectF;
    }

    public abstract T b(CompoundMatrixProxy compoundMatrixProxy);

    public final void c() {
        Size size = this.o.b;
        RectF rectF = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
        vpm vpm = this.f5173a;
        Size contentSize = vpm.getContentSize();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) contentSize.getWidth(), (float) contentSize.getHeight());
        if (rectF.isEmpty() || rectF2.isEmpty() || Intrinsics.areEqual(rectF, rectF2)) {
            kg8.c(g(), 3, new gpm(rectF, rectF2));
            return;
        }
        float j = oya.j(rectF.width(), rectF.height(), vpm.b().width(), vpm.b().height(), 2);
        float j2 = oya.j(rectF2.width(), rectF2.height(), vpm.b().width(), vpm.b().height(), 2);
        float f = j2 / j;
        String g = g();
        StringBuilder sb = new StringBuilder("[evoluteContentSizeChange] ");
        sb.append(rectF);
        sb.append(" -> ");
        sb.append(rectF2);
        sb.append(", scale(");
        zl2.a(sb, j, " -> ", j2, "), evoluteScale:");
        sb.append(f);
        kg8.b(g, 5, sb.toString());
        CompoundMatrixProxy compoundMatrixProxy = this.b;
        compoundMatrixProxy.reset();
        compoundMatrixProxy.scale(f, f, f);
        this.d.preConcat(compoundMatrixProxy);
        j();
    }

    public final void d() {
        Pose pose = this.f;
        pose.set(this.g);
        float e = e();
        float f = f();
        CompoundMatrixProxy compoundMatrixProxy = this.c;
        pose.affine(compoundMatrixProxy, e, f);
        compoundMatrixProxy.set(this.d);
        l();
        Function1<? super T, Unit> function1 = this.t;
        if (function1 != null) {
            function1.invoke(b(compoundMatrixProxy));
        }
        this.i.d = false;
        this.h.d = false;
        this.j.d = false;
    }

    public final float e() {
        return this.f5173a.b().centerX();
    }

    public final float f() {
        return this.f5173a.b().centerY();
    }

    public abstract String g();

    public final boolean h() {
        Pose pose = this.g;
        AxisAngleTransform compositeRotate = pose.getCompositeRotate();
        TiltTransform tiltTransform = pose.getTiltTransform();
        if (pose.equalsRzTSTransform(this.e)) {
            Matrix allPastTransform = compositeRotate.getAllPastTransform();
            IdentityMatrix identityMatrix = IdentityMatrix.INSTANCE;
            if (allPastTransform.equalsTransform(identityMatrix) && Float.compare(compositeRotate.getFormatAngle(), 0.0f) == 0 && tiltTransform.getTransform().equalsTransform(identityMatrix) && Float.compare(tiltTransform.getRotateX(), 0.0f) == 0 && Float.compare(tiltTransform.getRotateY(), 0.0f) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void i() {
        RectF rectF = this.n;
        vpm vpm = this.f5173a;
        rectF.set(0.0f, 0.0f, (float) vpm.getContentSize().getWidth(), (float) vpm.getContentSize().getHeight());
        t();
        k();
    }

    public final void j() {
        float f;
        Pose pose = this.g;
        CompoundMatrixProxy compoundMatrixProxy = this.d;
        pose.apply(compoundMatrixProxy);
        float f2 = compoundMatrixProxy.getMatrix()[0];
        float f3 = compoundMatrixProxy.getMatrix()[5];
        float f4 = compoundMatrixProxy.getMatrix()[10];
        if (Float.compare(Math.abs(f2), 1.0E10f) > 0) {
            compoundMatrixProxy.getMatrix()[0] = Math.signum(f2) * 1.0E10f;
        }
        if (Float.compare(Math.abs(f3), 1.0E10f) > 0) {
            compoundMatrixProxy.getMatrix()[5] = Math.signum(f3) * 1.0E10f;
        }
        if (Float.compare(Math.abs(f4), 1.0E10f) > 0) {
            compoundMatrixProxy.getMatrix()[10] = Math.signum(f4) * 1.0E10f;
        }
        compoundMatrixProxy.makeFinalMatrix(e(), f());
        if (!this.f.equalsAxisAngleTransform(pose)) {
            Vector axis = compoundMatrixProxy.getAxisAngleTransform().getAxis();
            CompoundMatrixProxy compoundMatrixProxy2 = this.c;
            if (Intrinsics.areEqual(axis, compoundMatrixProxy2.getAxisAngleTransform().getAxis())) {
                f = compoundMatrixProxy2.getAxisAngleTransform().getAngle();
            } else {
                f = 0.0f;
            }
            float angle = compoundMatrixProxy.getAxisAngleTransform().getAngle();
            l38 l38 = this.i;
            l38.h = f;
            l38.i = angle;
            l38.e = false;
            l38.d = true;
            l38.c = System.currentTimeMillis();
            l38.e = false;
        }
        this.h.c();
        Choreographer choreographer = this.k;
        fpm fpm = this.w;
        choreographer.removeFrameCallback(fpm);
        choreographer.postFrameCallback(fpm);
        Function1<? super T, Unit> function1 = this.u;
        if (function1 != null) {
            function1.invoke(b(compoundMatrixProxy));
        }
        m();
    }

    public final void n() {
        Pose pose = this.e;
        CompoundMatrixProxy compoundMatrixProxy = this.d;
        pose.affine(compoundMatrixProxy);
        CompoundMatrixProxy compoundMatrixProxy2 = this.c;
        Vector axis = compoundMatrixProxy2.getAxisAngleTransform().getAxis();
        float formatAngle = compoundMatrixProxy2.getAxisAngleTransform().getFormatAngle();
        float rotateX = compoundMatrixProxy2.getTiltTransform().getRotateX();
        float rotateY = compoundMatrixProxy2.getTiltTransform().getRotateY();
        float imageWidth = compoundMatrixProxy2.getTiltTransform().getImageWidth();
        float imageHeight = compoundMatrixProxy2.getTiltTransform().getImageHeight();
        AxisAngleTransform axisAngleTransform = compoundMatrixProxy2.getAxisAngleTransform();
        axisAngleTransform.apply(new AxisAngleTransform(axisAngleTransform.getAxis(), -axisAngleTransform.getAngle()));
        Vector clone = axis.clone();
        Intrinsics.checkNotNullExpressionValue(clone, "clone(...)");
        compoundMatrixProxy2.setAxisAngleTransform(new AxisAngleTransform(clone, formatAngle));
        compoundMatrixProxy2.setTiltTransform(new TiltTransform(rotateX, rotateY, imageWidth, imageHeight, false, 16, null));
        compoundMatrixProxy2.makeFinalMatrix(e(), f());
        Pose pose2 = this.f;
        pose2.apply(compoundMatrixProxy2);
        pose2.affine(compoundMatrixProxy2, e(), f());
        Pose pose3 = this.g;
        pose3.set(pose);
        pose3.affine(compoundMatrixProxy, e(), f());
        Vector clone2 = axis.clone();
        Intrinsics.checkNotNullExpressionValue(clone2, "clone(...)");
        compoundMatrixProxy.setAxisAngleTransform(new AxisAngleTransform(clone2, 0.0f));
        compoundMatrixProxy.setTiltTransform(new TiltTransform(0.0f, 0.0f, imageWidth, imageHeight, false, 16, null));
        pose3.apply(compoundMatrixProxy);
        pose3.affine(compoundMatrixProxy, e(), f());
        j();
    }

    public final void o(Vector vector, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(vector, "axis");
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CompoundMatrixProxy compoundMatrixProxy = this.b;
            compoundMatrixProxy.reset();
            Vector clone = vector.clone();
            Intrinsics.checkNotNullExpressionValue(clone, "clone(...)");
            compoundMatrixProxy.setAxisAngleTransform(new AxisAngleTransform(clone, f));
            this.d.applyAxisAngleTransform(compoundMatrixProxy);
            j();
        }
    }

    public final void p() {
        Unit unit;
        xed xed = this.o;
        xed.getClass();
        vpm vpm = this.f5173a;
        Intrinsics.checkNotNullParameter(vpm, "sourceConstraint");
        xed.f12078a.set(vpm.b());
        Size contentSize = vpm.getContentSize();
        Intrinsics.checkNotNullParameter(contentSize, "<set-?>");
        xed.b = contentSize;
        RectF a2 = vpm.a();
        RectF rectF = xed.c;
        if (a2 != null) {
            rectF.set(a2);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            rectF.setEmpty();
        }
    }

    public final void q(float f, float f2, float f3, float f4, float f5) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f2 == 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (f3 != 1.0f) {
                    z3 = false;
                }
                if (z3) {
                    return;
                }
            }
        }
        CompoundMatrixProxy compoundMatrixProxy = this.b;
        compoundMatrixProxy.reset();
        this.b.scale(f, f2, f3, f4, f5);
        this.d.postConcat(compoundMatrixProxy);
        j();
    }

    public final void r(Matrix matrix) {
        CompoundMatrixProxy compoundMatrixProxy;
        AxisAngleTransform axisAngleTransform;
        TiltTransform tiltTransform;
        Intrinsics.checkNotNullParameter(matrix, "transformMatrix");
        CompoundMatrixProxy compoundMatrixProxy2 = this.d;
        compoundMatrixProxy2.reset();
        compoundMatrixProxy2.postConcat(matrix);
        boolean z = matrix instanceof CompoundMatrixProxy;
        CompoundMatrixProxy compoundMatrixProxy3 = null;
        if (z) {
            compoundMatrixProxy = (CompoundMatrixProxy) matrix;
        } else {
            compoundMatrixProxy = null;
        }
        if (compoundMatrixProxy == null || (axisAngleTransform = compoundMatrixProxy.getAxisAngleTransform()) == null) {
            axisAngleTransform = AxisAngleTransform.Empty.INSTANCE;
        }
        compoundMatrixProxy2.setAxisAngleTransform(axisAngleTransform);
        if (z) {
            compoundMatrixProxy3 = (CompoundMatrixProxy) matrix;
        }
        if (compoundMatrixProxy3 == null || (tiltTransform = compoundMatrixProxy3.getTiltTransform()) == null) {
            tiltTransform = TiltTransform.InitTransform.INSTANCE;
        }
        compoundMatrixProxy2.setTiltTransform(tiltTransform);
        j();
    }

    public final void s(float f, float f2, float f3) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f2 == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (f3 != 0.0f) {
                    z3 = false;
                }
                if (z3) {
                    return;
                }
            }
        }
        CompoundMatrixProxy compoundMatrixProxy = this.b;
        compoundMatrixProxy.reset();
        compoundMatrixProxy.translate(f, f2, f3);
        this.d.postConcat(compoundMatrixProxy);
        j();
    }

    public void t() {
        RectF a2 = a();
        vpm vpm = this.f5173a;
        Size contentSize = vpm.getContentSize();
        if (a2.isEmpty() || contentSize.getWidth() <= 0 || contentSize.getHeight() <= 0) {
            kg8.b(g(), 3, "[updateDefaultPose] can't update default pose because constraint is invalid");
            return;
        }
        RectF a3 = vpm.a();
        if (a3 == null) {
            a3 = new RectF(0.0f, 0.0f, (float) contentSize.getWidth(), (float) contentSize.getHeight());
        }
        float f = a2.left - a3.left;
        float f2 = a2.top - a3.top;
        float j = oya.j(a3.width(), a3.height(), a2.width(), a2.height(), 1);
        CompoundMatrixProxy compoundMatrixProxy = this.b;
        compoundMatrixProxy.reset();
        compoundMatrixProxy.translate(f, f2);
        compoundMatrixProxy.scale(j, j, j);
        Pose pose = this.e;
        pose.apply(compoundMatrixProxy);
        String g = g();
        kg8.b(g, 5, "[updateDefaultPose] defaultPose:" + pose);
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }
}
