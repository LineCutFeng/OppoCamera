package com.oplus.gallery.photoeditor.common.drawable;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Display;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.w90;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class OperationStep {
    public static final PointF t = new PointF(-1.0f, -1.0f);

    /* renamed from: a  reason: collision with root package name */
    public OperateType f14682a;
    public final EditableDrawable b;
    public final Path c;
    public final Path d;
    public final PointF e;
    public final PointF f;
    public final PointF g;
    public final PointF h;
    public final PointF i;
    public float j;
    public float k;
    public float l;
    public final PointF m;
    public final Matrix n;
    public final Matrix o;
    public final Matrix p;
    public final ArrayList q;
    public final ArrayList r;
    public float s;

    /* loaded from: classes10.dex */
    public enum OperateType {
        CREATE,
        PRESELECTION,
        TRANSLATE,
        ROTATE,
        STRETCH,
        STRETCH_SQUARE,
        DELETE,
        FORCE_DELETE,
        TEXT_CHANGE,
        UPDATE_STROKE_WIDTH,
        MULTI_TOUCH,
        INVALID,
        OUT_BOUNDS
    }

    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14683a;

        static {
            int[] iArr = new int[OperateType.values().length];
            f14683a = iArr;
            try {
                iArr[OperateType.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14683a[OperateType.ROTATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14683a[OperateType.STRETCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14683a[OperateType.STRETCH_SQUARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14683a[OperateType.TEXT_CHANGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14683a[OperateType.CREATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14683a[OperateType.DELETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14683a[OperateType.UPDATE_STROKE_WIDTH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public OperationStep(c cVar) {
        this.f14682a = OperateType.CREATE;
        this.c = new Path();
        this.d = new Path();
        this.e = new PointF(-1.0f, -1.0f);
        this.f = new PointF(-1.0f, -1.0f);
        this.g = new PointF(-1.0f, -1.0f);
        this.h = new PointF(-1.0f, -1.0f);
        this.i = new PointF(-1.0f, -1.0f);
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = new PointF(-1.0f, -1.0f);
        this.n = new Matrix();
        this.o = new Matrix();
        this.p = new Matrix();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = 1.0f;
        this.b = cVar;
        b(cVar.r());
    }

    public static boolean r(float f, float f2, PointF pointF, float f3) {
        if (pointF == null || t.equals(pointF)) {
            return false;
        }
        float f4 = pointF.x;
        float f5 = f3 / 2.0f;
        if (f < f4 - f5 || f > f4 + f5) {
            return false;
        }
        float f6 = pointF.y;
        if (f2 < f6 - f5 || f2 > f6 + f5) {
            return false;
        }
        return true;
    }

    public void A(PointF pointF) {
        this.f.set(pointF.x, pointF.y);
    }

    public void B(PointF pointF) {
        this.h.set(pointF.x, pointF.y);
    }

    public void C(PointF pointF) {
        this.e.set(pointF.x, pointF.y);
    }

    public void D(PointF pointF) {
        this.i.set(pointF.x, pointF.y);
    }

    public void E(PointF pointF, PointF pointF2) {
        this.k = (pointF.x - pointF2.x) + this.k;
    }

    public void F(PointF pointF, PointF pointF2) {
        this.l = (pointF.y - pointF2.y) + this.l;
    }

    public final PointF G(float f, float f2) {
        return w90.o(this.n, f, f2);
    }

    public void H(OperateType operateType, PointF pointF, PointF pointF2, boolean z) {
        int i = a.f14683a[operateType.ordinal()];
        Matrix matrix = this.o;
        switch (i) {
            case 1:
                E(pointF, pointF2);
                F(pointF, pointF2);
                matrix.reset();
                matrix.setTranslate(m(), n());
                break;
            case 2:
                PointF k = w90.k(this.n, (k().x + f().x) / 2.0f, (k().y + f().y) / 2.0f);
                y(k);
                float degrees = (float) Math.toDegrees(Math.atan2((double) (pointF2.y - k.y), (double) (pointF2.x - k.x)));
                float degrees2 = (((float) Math.toDegrees(Math.atan2((double) (pointF.y - k.y), (double) (pointF.x - k.x)))) - degrees) + this.j;
                this.j = degrees2;
                matrix.reset();
                matrix.setRotate(degrees2, k.x, k.y);
                break;
            case 3:
            case 4:
            case 5:
                PointF G = G(pointF.x, pointF.y);
                PointF G2 = G(pointF2.x, pointF2.y);
                p(G.x - G2.x, G.y - G2.y);
                if (operateType == OperateType.STRETCH_SQUARE) {
                    u(pointF, pointF2, 1.0f);
                } else if (operateType == OperateType.STRETCH) {
                    u(pointF, pointF2, this.s);
                }
                v();
                break;
            case 6:
                A(pointF);
                v();
                break;
            case 7:
                break;
            case 8:
                PointF[] k2 = this.b.k(k(), f());
                I(k2);
                J(this.d, k2);
                break;
            default:
                return;
        }
        if (z) {
            o(operateType);
        }
    }

    public final void I(PointF[] pointFArr) {
        EditableDrawable editableDrawable = this.b;
        if (pointFArr == null || editableDrawable == null) {
            kg8.I("OperationStep", "updateOpIconPosition, parameter has null! mParent = " + editableDrawable);
        } else if (editableDrawable.h != EditableDrawable.DrawableType.FREE_LINE) {
            PointF c = c();
            PointF j = j();
            PointF l = l();
            editableDrawable.A(pointFArr, c, j, l);
            z(c);
            B(j);
            D(l);
        }
    }

    public final void J(Path path, PointF[] pointFArr) {
        EditableDrawable editableDrawable = this.b;
        if (path == null || pointFArr == null || editableDrawable == null) {
            kg8.K("OperationStep", "updateOuterRectPath, parameter has null!  mParent = " + editableDrawable + ", path = " + path, null);
            return;
        }
        path.reset();
        PointF pointF = pointFArr[0];
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = pointFArr[1];
        path.lineTo(pointF2.x, pointF2.y);
        PointF pointF3 = pointFArr[2];
        path.lineTo(pointF3.x, pointF3.y);
        PointF pointF4 = pointFArr[3];
        path.lineTo(pointF4.x, pointF4.y);
        path.close();
    }

    public boolean a() {
        return !this.e.equals(this.f);
    }

    public void b(OperationStep operationStep) {
        ArrayList arrayList;
        if (operationStep != null) {
            this.f14682a = operationStep.f14682a;
            PointF pointF = operationStep.e;
            this.e.set(pointF.x, pointF.y);
            PointF pointF2 = operationStep.f;
            this.f.set(pointF2.x, pointF2.y);
            this.n.set(operationStep.n);
            ArrayList arrayList2 = this.r;
            if (!(arrayList2 == null || (arrayList = this.q) == null)) {
                ArrayList arrayList3 = new ArrayList(operationStep.r);
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                arrayList2.addAll(operationStep.q);
                arrayList.clear();
            }
            Path path = operationStep.c;
            if (path != null) {
                this.c.set(path);
            }
            Path path2 = operationStep.d;
            if (path2 != null) {
                this.d.set(path2);
            }
            PointF pointF3 = operationStep.g;
            this.g.set(pointF3.x, pointF3.y);
            PointF pointF4 = operationStep.h;
            this.h.set(pointF4.x, pointF4.y);
            PointF pointF5 = operationStep.i;
            this.i.set(pointF5.x, pointF5.y);
            return;
        }
        kg8.K("OperationStep", "copyOpStep ,ERROR, use a null OperationStep", null);
    }

    public PointF c() {
        return this.g;
    }

    public final Matrix d() {
        Matrix matrix = this.p;
        matrix.reset();
        matrix.postConcat(g());
        matrix.postConcat(this.o);
        return matrix;
    }

    public final RectF e() {
        RectF rectF;
        Point point;
        EditableDrawable editableDrawable = this.b;
        EditableDrawable.a aVar = editableDrawable.m;
        if (aVar != null) {
            rectF = aVar.f();
        } else {
            rectF = null;
        }
        if (rectF != null) {
            return rectF;
        }
        Context context = editableDrawable.f14681a;
        if (context instanceof Activity) {
            point = ogj.f((Activity) context);
        } else {
            Rect rect = ogj.f8043a;
            Intrinsics.checkNotNullParameter(context, "context");
            Point point2 = new Point();
            Display display = context.getDisplay();
            if (display != null) {
                display.getRealSize(point2);
            }
            point = point2;
        }
        return new RectF(0.0f, 0.0f, (float) point.x, (float) point.y);
    }

    public PointF f() {
        return this.f;
    }

    public Matrix g() {
        return this.n;
    }

    public Path h() {
        return this.d;
    }

    public Path i() {
        return this.c;
    }

    public PointF j() {
        return this.h;
    }

    public PointF k() {
        return this.e;
    }

    public PointF l() {
        return this.i;
    }

    public float m() {
        return this.k;
    }

    public float n() {
        return this.l;
    }

    public final void o(OperateType operateType) {
        EditableDrawable.DrawableType drawableType;
        if ((operateType == OperateType.STRETCH || operateType == OperateType.STRETCH_SQUARE || operateType == OperateType.CREATE) && ((drawableType = this.b.h) == EditableDrawable.DrawableType.RECTANGLE || drawableType == EditableDrawable.DrawableType.OVAL)) {
            PointF pointF = this.e;
            PointF pointF2 = new PointF(pointF.x, pointF.y);
            PointF pointF3 = this.f;
            PointF pointF4 = new PointF(pointF3.x, pointF3.y);
            pointF.set(Math.min(pointF2.x, pointF4.x), Math.min(pointF2.y, pointF4.y));
            pointF3.set(Math.max(pointF2.x, pointF4.x), Math.max(pointF2.y, pointF4.y));
        }
        Matrix matrix = this.n;
        Matrix matrix2 = this.o;
        matrix.postConcat(matrix2);
        matrix2.reset();
    }

    public void p(float f, float f2) {
        this.f.offset(f, f2);
    }

    public final boolean q(float f, float f2, float f3) {
        PointF G = G(f, f2);
        return r(G.x, G.y, c(), f3);
    }

    public final boolean s(float f, float f2, float f3) {
        PointF G = G(f, f2);
        return r(G.x, G.y, j(), f3);
    }

    public final boolean t(float f, float f2, float f3) {
        PointF G = G(f, f2);
        return r(G.x, G.y, l(), f3);
    }

    public final String toString() {
        return "[type: " + this.b + ", start: " + this.e + ", end: " + this.f + ", opType: " + this.f14682a + ", matrix: " + this.n + "]";
    }

    public final void u(PointF pointF, PointF pointF2, float f) {
        PointF k = k();
        PointF f2 = f();
        float abs = Math.abs(pointF.x - pointF2.x);
        float abs2 = Math.abs(pointF.y - pointF2.y);
        if (f == 0.0f) {
            f = 1.0f;
        }
        if (abs >= abs2) {
            f2.y = ((f2.x - k.x) / f) + k.y;
        } else {
            f2.x = ((f2.y - k.y) * f) + k.x;
        }
    }

    public final void v() {
        OperateType operateType = this.f14682a;
        Path path = this.c;
        PointF k = k();
        PointF f = f();
        EditableDrawable editableDrawable = this.b;
        editableDrawable.B(operateType, path, k, f);
        PointF[] k2 = editableDrawable.k(k(), f());
        I(k2);
        J(this.d, k2);
    }

    public final void w(float f, float f2) {
        PointF pointF = this.f;
        float f3 = pointF.x;
        PointF pointF2 = this.e;
        PointF pointF3 = this.m;
        pointF3.set((f3 + pointF2.x) / 2.0f, (pointF.y + pointF2.y) / 2.0f);
        float abs = (Math.abs(pointF.x - pointF2.x) * f2) / 2.0f;
        float abs2 = (Math.abs(pointF.y - pointF2.y) * f2) / 2.0f;
        pointF2.set(pointF3.x - abs, pointF3.y - abs2);
        pointF.set(pointF3.x + abs, pointF3.y + abs2);
        v();
        float f4 = this.j + f;
        this.j = f4;
        PointF k = w90.k(this.n, pointF3.x, pointF3.y);
        Matrix matrix = this.o;
        matrix.reset();
        matrix.setRotate(f4, k.x, k.y);
        o(OperateType.MULTI_TOUCH);
    }

    public final void x(float f) {
        if (f != 0.0f) {
            this.s = f;
        }
    }

    public void y(PointF pointF) {
        this.m.set(pointF.x, pointF.y);
    }

    public void z(PointF pointF) {
        this.g.set(pointF.x, pointF.y);
    }

    public OperationStep(EditableDrawable editableDrawable, OperateType operateType) {
        this.f14682a = OperateType.CREATE;
        this.c = new Path();
        this.d = new Path();
        this.e = new PointF(-1.0f, -1.0f);
        this.f = new PointF(-1.0f, -1.0f);
        this.g = new PointF(-1.0f, -1.0f);
        this.h = new PointF(-1.0f, -1.0f);
        this.i = new PointF(-1.0f, -1.0f);
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = new PointF(-1.0f, -1.0f);
        this.n = new Matrix();
        this.o = new Matrix();
        this.p = new Matrix();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = 1.0f;
        if (editableDrawable != null) {
            this.b = editableDrawable;
            b(editableDrawable.r());
            this.f14682a = operateType;
            return;
        }
        kg8.K("OperationStep", "ERROR, use a null editableDrawable", null);
    }
}
