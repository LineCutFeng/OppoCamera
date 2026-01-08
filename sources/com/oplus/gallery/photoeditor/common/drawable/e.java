package com.oplus.gallery.photoeditor.common.drawable;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ahc;
import com.oplus.aiunit.vision.bhc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.zgc;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TextOperationStep.java */
/* loaded from: classes10.dex */
public final class e extends OperationStep {
    public String u;
    public float v;

    /* compiled from: TextOperationStep.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14684a;

        static {
            int[] iArr = new int[OperationStep.OperateType.values().length];
            f14684a = iArr;
            try {
                iArr[OperationStep.OperateType.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14684a[OperationStep.OperateType.TRANSLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14684a[OperationStep.OperateType.ROTATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14684a[OperationStep.OperateType.STRETCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14684a[OperationStep.OperateType.TEXT_CHANGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public e(c cVar) {
        super(cVar);
        ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = ColorSizeEntry$BoldStateEntry.NORMAL;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void A(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.f.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void B(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.h.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void C(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.e.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void D(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.i.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void E(PointF pointF, PointF pointF2) {
        RectF e = e();
        if (e.width() != 0.0f) {
            this.k = ((pointF.x - pointF2.x) / e.width()) + this.k;
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void F(PointF pointF, PointF pointF2) {
        RectF e = e();
        if (e.height() != 0.0f) {
            this.l = ((pointF.y - pointF2.y) / e.height()) + this.l;
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void H(OperationStep.OperateType operateType, PointF pointF, PointF pointF2, boolean z) {
        EditableDrawable editableDrawable = this.b;
        if (!(editableDrawable instanceof d)) {
            kg8.K("TextOperationStep", "mParent must instance of TextDrawable!", null);
            return;
        }
        int i = a.f14684a[operateType.ordinal()];
        Matrix matrix = this.n;
        Path path = this.d;
        if (i != 1) {
            ArrayList arrayList = this.q;
            if (i == 2) {
                super.H(operateType, pointF, pointF2, z);
                if (z) {
                    arrayList.add(new bhc(this.k, this.l));
                    return;
                }
                return;
            } else if (i != 3) {
                Path path2 = this.c;
                if (i == 4) {
                    PointF o = w90.o(matrix, pointF.x, pointF.y);
                    PointF o2 = w90.o(matrix, pointF2.x, pointF2.y);
                    float f = o.x - o2.x;
                    float f2 = o.y - o2.y;
                    PointF pointF3 = new PointF(f().x, f().y);
                    pointF3.offset(f, f2);
                    float f3 = pointF3.x - k().x;
                    float f4 = pointF3.y - k().y;
                    if (Math.abs(f3) >= 2.0f || Math.abs(f4) >= 2.0f) {
                        d dVar = (d) editableDrawable;
                        if (f3 <= ((float) dVar.z)) {
                            f = 0.0f;
                        } else {
                            int i2 = dVar.T;
                            if (f3 >= ((float) i2)) {
                                f = ((float) i2) - (f().x - k().x);
                            }
                        }
                        if (f4 <= ((float) dVar.A)) {
                            f2 = 0.0f;
                        } else {
                            int i3 = dVar.U;
                            if (f4 >= ((float) i3)) {
                                f2 = ((float) i3) - (f().y - k().y);
                            }
                        }
                        if (!(Float.compare(f, 0.0f) == 0 && Float.compare(f2, 0.0f) == 0)) {
                            p(f, f2);
                            editableDrawable.B(this.f14682a, path2, k(), f());
                            L(((d) editableDrawable).D);
                            PointF[] k = editableDrawable.k(k(), f());
                            I(k);
                            J(path, k);
                        }
                    }
                } else if (i != 5) {
                    super.H(operateType, pointF, pointF2, z);
                    return;
                } else {
                    float f5 = pointF.x - pointF2.x;
                    float f6 = pointF.y - pointF2.y;
                    PointF pointF4 = new PointF(f().x, f().y);
                    pointF4.offset(f5, f6);
                    float f7 = pointF4.x - k().x;
                    float f8 = pointF4.y - k().y;
                    d dVar2 = (d) editableDrawable;
                    if (f7 <= ((float) dVar2.z)) {
                        f5 = 0.0f;
                    } else {
                        int i4 = dVar2.T;
                        if (f7 >= ((float) i4)) {
                            f5 = ((float) i4) - (f().x - k().x);
                        }
                    }
                    if (f8 <= ((float) dVar2.A)) {
                        f6 = 0.0f;
                    } else {
                        int i5 = dVar2.U;
                        if (f8 >= ((float) i5)) {
                            f6 = ((float) i5) - (f().y - k().y);
                        }
                    }
                    if (!(Float.compare(f5, 0.0f) == 0 && Float.compare(f6, 0.0f) == 0)) {
                        p(f5, f6);
                        editableDrawable.B(this.f14682a, path2, k(), f());
                        L(((d) editableDrawable).D);
                        PointF[] k2 = editableDrawable.k(k(), f());
                        I(k2);
                        J(path, k2);
                    }
                }
            } else {
                super.H(operateType, pointF, pointF2, z);
                if (z) {
                    arrayList.add(new zgc(this.m, this.j));
                    return;
                }
                return;
            }
        } else {
            d dVar3 = (d) editableDrawable;
            int i6 = dVar3.G;
            int i7 = dVar3.H;
            float f9 = k().x + ((float) i6);
            float f10 = k().y + ((float) i7);
            RectF e = e();
            if (!(e.width() == 0.0f || e.height() == 0.0f)) {
                this.f.set((f9 - e.left) / e.width(), (f10 - e.top) / e.height());
            }
            PointF[] k3 = editableDrawable.k(k(), f());
            I(k3);
            J(path, k3);
        }
        if (z) {
            Matrix matrix2 = this.o;
            matrix.postConcat(matrix2);
            matrix2.reset();
        }
    }

    public final void K(RectF rectF, ArrayList arrayList) {
        Matrix matrix = new Matrix();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ahc ahc = (ahc) it.next();
            if (ahc instanceof zgc) {
                zgc zgc = (zgc) ahc;
                boolean z = zgc.c;
                float f = zgc.b;
                PointF pointF = zgc.f12989a;
                if (z) {
                    matrix.setRotate(f, (rectF.width() * pointF.x) + rectF.left, (rectF.height() * pointF.y) + rectF.top);
                } else {
                    matrix.setRotate(f, pointF.x, pointF.y);
                }
            } else if (ahc instanceof bhc) {
                bhc bhc = (bhc) ahc;
                boolean z2 = bhc.c;
                float f2 = bhc.b;
                float f3 = bhc.f2368a;
                if (z2) {
                    matrix.setTranslate(rectF.width() * f3, rectF.height() * f2);
                } else {
                    matrix.setTranslate(f3, f2);
                }
            }
            this.n.postConcat(matrix);
            matrix.reset();
        }
    }

    public final void L(float f) {
        RectF e = e();
        if (e.width() != 0.0f) {
            this.v = f / e.width();
        }
    }

    public final void M(OperationStep.OperateType operateType) {
        b(this.b.u());
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.f14682a = operateType;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final boolean a() {
        if (TextUtils.isEmpty(this.u) || TextUtils.isEmpty(this.u.trim())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void b(OperationStep operationStep) {
        super.b(operationStep);
        if (operationStep instanceof e) {
            e eVar = (e) operationStep;
            this.u = eVar.u;
            this.v = eVar.v;
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final PointF c() {
        RectF e = e();
        PointF pointF = this.g;
        return new PointF((e.width() * pointF.x) + e.left, (e.height() * pointF.y) + e.top);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final PointF f() {
        RectF e = e();
        PointF pointF = this.f;
        return new PointF((e.width() * pointF.x) + e.left, (e.height() * pointF.y) + e.top);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final Matrix g() {
        Matrix matrix = this.n;
        matrix.reset();
        RectF e = e();
        K(e, this.r);
        K(e, this.q);
        return matrix;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final Path h() {
        PointF[] k = this.b.k(k(), f());
        I(k);
        Path path = this.d;
        J(path, k);
        return path;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final Path i() {
        OperationStep.OperateType operateType = OperationStep.OperateType.UPDATE_STROKE_WIDTH;
        Path path = this.c;
        this.b.B(operateType, path, k(), f());
        return path;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final PointF j() {
        RectF e = e();
        PointF pointF = this.h;
        return new PointF((e.width() * pointF.x) + e.left, (e.height() * pointF.y) + e.top);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final PointF k() {
        RectF e = e();
        PointF pointF = this.e;
        return new PointF((e.width() * pointF.x) + e.left, (e.height() * pointF.y) + e.top);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final PointF l() {
        RectF e = e();
        PointF pointF = this.i;
        return new PointF((e.width() * pointF.x) + e.left, (e.height() * pointF.y) + e.top);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final float m() {
        RectF e = e();
        return e.width() * this.k;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final float n() {
        RectF e = e();
        return e.height() * this.l;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void p(float f, float f2) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.f.offset(f / e.width(), f2 / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void y(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.m.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.OperationStep
    public final void z(PointF pointF) {
        RectF e = e();
        if (e.width() != 0.0f && e.height() != 0.0f) {
            this.g.set((pointF.x - e.left) / e.width(), (pointF.y - e.top) / e.height());
        }
    }

    public e(EditableDrawable editableDrawable, OperationStep.OperateType operateType) {
        super(editableDrawable, operateType);
        ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = ColorSizeEntry$BoldStateEntry.NORMAL;
    }
}
