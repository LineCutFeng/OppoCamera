package com.oplus.gallery.pictureeditorpage.app.sticker.ui;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.mce;
import com.oplus.aiunit.vision.rv5;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public abstract class BaseEditView extends GestureRecognizerView implements kge.a<OperationStep> {
    public static final PointF D = new PointF(-1.0f, -1.0f);
    public OperationStep A;
    public EditableDrawable B;
    public rv5 C;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public float i;
    public float j;
    public float k;
    public final int o;
    public final kge<OperationStep> x;
    public lbe z;
    public boolean l = true;
    public boolean m = false;
    public final AtomicInteger p = new AtomicInteger(0);
    public final PointF q = new PointF();
    public PointF r = new PointF();
    public final Matrix s = new Matrix();
    public final RectF t = new RectF();
    public final Rect u = new Rect();
    public final Stack<EditableDrawable> v = new Stack<>();
    public EditableDrawable.DrawableType w = EditableDrawable.DrawableType.FREE_LINE;
    public OperationStep.OperateType y = OperationStep.OperateType.CREATE;
    public final int n = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* loaded from: classes10.dex */
    public interface a {
    }

    public BaseEditView(Context context) {
        super(context);
        PointF pointF = D;
        this.i = pointF.x;
        this.j = pointF.y;
        kge<OperationStep> kge = new kge<>();
        this.x = kge;
        synchronized (kge) {
            kge.c = this;
        }
        this.o = getResources().getDimensionPixelOffset(R$dimen.picture3d_doodle_touch_area_width);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateSelectedState, drawable = "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ", isSelected = "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", b = "
            r0.append(r1)
            java.lang.String r1 = "BaseEditView"
            r2 = 0
            com.oplus.aiunit.vision.k3c.a(r0, r7, r1, r2)
            if (r5 != 0) goto L_0x0027
            java.lang.String r4 = "updateSelectedState, drawable is null!"
            com.oplus.aiunit.vision.kg8.K(r1, r4, r2)
            return
        L_0x0027:
            boolean r0 = r5.b
            if (r0 != r6) goto L_0x002c
            return
        L_0x002c:
            r5.x(r6)
            boolean r0 = r5.b
            r1 = 0
            if (r7 != 0) goto L_0x003e
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r7 = com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.DrawableType.FREE_LINE
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r3 = r5.h
            if (r3 == r7) goto L_0x003e
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r7 = com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.DrawableType.PENCIL
            if (r3 != r7) goto L_0x0065
        L_0x003e:
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r7 = r4.B
            if (r7 == r5) goto L_0x005a
            if (r0 != 0) goto L_0x004d
            com.oplus.aiunit.vision.rv5 r7 = r4.C
            if (r7 == 0) goto L_0x0065
            boolean r7 = r7.a(r5)
            goto L_0x0066
        L_0x004d:
            r4.invalidate()
            com.oplus.aiunit.vision.rv5 r7 = r4.C
            if (r7 == 0) goto L_0x0065
            java.util.Stack<com.oplus.gallery.photoeditor.common.drawable.EditableDrawable> r0 = r4.v
            r7.b(r0, r2)
            goto L_0x0065
        L_0x005a:
            if (r0 != 0) goto L_0x0065
            com.oplus.aiunit.vision.rv5 r7 = r4.C
            if (r7 == 0) goto L_0x0065
            boolean r7 = r7.a(r5)
            goto L_0x0066
        L_0x0065:
            r7 = r1
        L_0x0066:
            if (r7 == 0) goto L_0x0092
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r7 = r4.p     // Catch: all -> 0x008f
            int r7 = r7.get()     // Catch: all -> 0x008f
            if (r7 >= 0) goto L_0x0076
            java.util.concurrent.atomic.AtomicInteger r7 = r4.p     // Catch: all -> 0x008f
            r7.set(r1)     // Catch: all -> 0x008f
        L_0x0076:
            java.util.concurrent.atomic.AtomicInteger r7 = r4.p     // Catch: all -> 0x008f
            r7.getAndIncrement()     // Catch: all -> 0x008f
            monitor-exit(r4)
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r7 = r4.p     // Catch: all -> 0x008c
            int r7 = r7.get()     // Catch: all -> 0x008c
            if (r7 <= 0) goto L_0x008a
            java.util.concurrent.atomic.AtomicInteger r7 = r4.p     // Catch: all -> 0x008c
            r7.decrementAndGet()     // Catch: all -> 0x008c
        L_0x008a:
            monitor-exit(r4)
            goto L_0x0092
        L_0x008c:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L_0x008f:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L_0x0092:
            if (r6 == 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r5 = r2
        L_0x0096:
            r4.B = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.sticker.ui.BaseEditView.A(com.oplus.gallery.photoeditor.common.drawable.EditableDrawable, boolean, boolean):void");
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        if (bi8.g0()) {
            kg8.e("BaseEditView", "onScaleRotate, angle = " + f3 + ", scale = " + f6, null);
        }
        if (this.y == OperationStep.OperateType.INVALID) {
            return true;
        }
        return super.d(f, f2, f3, f4, f5, f6, kdj);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.kge.a
    public final void f(OperationStep operationStep, boolean z) {
        rv5 rv5;
        OperationStep operationStep2 = operationStep;
        synchronized (this) {
            int indexOf = this.v.indexOf(operationStep2.b);
            if (bi8.g0()) {
                kg8.e("BaseEditView", "onOpStackChange, isForward = " + z + ", step = " + operationStep2 + ", index = " + indexOf, null);
            }
            if (indexOf >= 0) {
                u(operationStep2, z, indexOf);
            } else {
                this.v.push(operationStep2.b);
                if (operationStep2.b.p()) {
                    operationStep2.b.v(operationStep2);
                }
                EditableDrawable editableDrawable = operationStep2.b;
                if (!editableDrawable.b && (rv5 = this.C) != null && rv5.a(editableDrawable)) {
                    synchronized (this) {
                        if (this.p.get() < 0) {
                            this.p.set(0);
                        }
                        this.p.getAndIncrement();
                        synchronized (this) {
                            if (this.p.get() > 0) {
                                this.p.decrementAndGet();
                            }
                        }
                    }
                }
            }
            r();
            lbe lbe = this.z;
            if (lbe != null) {
                kge<OperationStep> kge = this.x;
                lbe.b(kge.b(), kge.a());
            }
        }
    }

    public EditableDrawable.DrawableType getCurrentSelectedItemType() {
        return this.w;
    }

    public Stack<EditableDrawable> getDrawableStack() {
        return this.v;
    }

    public EditableDrawable.DrawableType getSelectedDrawableType() {
        return this.w;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public synchronized boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        if (bi8.g0()) {
            kg8.e("BaseEditView", "onScaleRotateBegin, angle = " + f3 + ", onScaleRotateBegin ContentScale = " + f6 + ", mIsClickEvent = " + this.l + ", mCurrTouchPoint = " + this.r + ", mPreTouchPoint = " + this.q + ", mFocusDrawableOpStep = " + this.A, null);
        }
        OperationStep.OperateType operateType = this.y;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.m = true;
        OperationStep operationStep = this.A;
        if (operationStep != null) {
            operationStep.H(operateType, this.r, this.q, true);
            if (!this.l) {
                OperationStep.OperateType operateType2 = this.y;
                if (operateType2 == OperationStep.OperateType.CREATE) {
                    A(this.A.b, true, false);
                } else if (operateType2 == OperationStep.OperateType.OUT_BOUNDS) {
                    t();
                    return true;
                }
                if (this.A.a()) {
                    this.x.d(this.A);
                } else {
                    r();
                }
                this.y = OperationStep.OperateType.MULTI_TOUCH;
            } else {
                t();
            }
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final boolean isDirty() {
        return !this.v.empty();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        kg8.e("BaseEditView", "onScaleRotateEnd, angle = " + f3 + ", scale = " + f6, null);
        if (this.y == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.m = false;
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.t5n.a
    public final synchronized boolean n(MotionEvent motionEvent) {
        EditableDrawable editableDrawable;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.r.set(y(x, y));
        if (bi8.g0()) {
            kg8.e("BaseEditView", "onUp, mOpType = " + this.y + ", mIsClickEvent = " + this.l + ", eventX = " + x + ", eventY = " + y, null);
            StringBuilder sb = new StringBuilder("onUp, currPoint = ");
            sb.append(this.r);
            sb.append(", prePoint = ");
            sb.append(this.q);
            sb.append(",onUp mFocusDrawableOpStep = ");
            sb.append(this.A);
            kg8.e("BaseEditView", sb.toString(), null);
        }
        if (this.l) {
            v(x, y);
        } else {
            w();
        }
        if (bi8.g0()) {
            kg8.e("BaseEditView", "onUp, end. mOpType = " + this.y + ",onUp mFocusDrawableOpStep = " + this.A, null);
        }
        PointF pointF = this.r;
        PointF pointF2 = D;
        pointF.set(pointF2);
        this.q.set(pointF2);
        OperationStep operationStep = this.A;
        if (!(operationStep == null || (editableDrawable = operationStep.b) == null || !editableDrawable.s)) {
            editableDrawable.s = false;
            OperationStep.OperateType operateType = operationStep.f14682a;
            if (operateType == OperationStep.OperateType.DELETE || operateType == OperationStep.OperateType.ROTATE || operateType == OperationStep.OperateType.STRETCH) {
                r();
            }
        }
        synchronized (this) {
            if (this.p.get() > 0) {
                this.p.decrementAndGet();
            }
        }
        return true;
        invalidate();
        super.n(motionEvent);
        return true;
    }

    public void setDelIcon(Drawable drawable) {
        this.f = drawable;
    }

    public void setDrawableTypeIndex(int i) {
        EditableDrawable.DrawableType drawableType = EditableDrawable.DrawableType.FREE_LINE;
        if (i != drawableType.ordinal()) {
            drawableType = EditableDrawable.DrawableType.PENCIL;
            if (i != drawableType.ordinal()) {
                drawableType = EditableDrawable.DrawableType.LINE;
                if (i != drawableType.ordinal()) {
                    drawableType = EditableDrawable.DrawableType.RECTANGLE;
                    if (i != drawableType.ordinal()) {
                        drawableType = EditableDrawable.DrawableType.OVAL;
                        if (i != drawableType.ordinal()) {
                            drawableType = EditableDrawable.DrawableType.ARROW;
                            if (i != drawableType.ordinal()) {
                                throw new IllegalArgumentException(bic.a("setDrawableTypeIndex, can not support this type, index = ", i));
                            }
                        }
                    }
                }
            }
        }
        if (this.w != drawableType) {
            this.w = drawableType;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView
    public void setGestureAnimator(cy8 cy8) {
        super.setGestureAnimator(cy8);
        z();
        RectF u = cy8.u();
        kg8.e("BaseEditView", "setGestureAnimator rect = " + u, null);
        if (u.isEmpty()) {
            int b = (int) cy8.b();
            int a2 = (int) cy8.a();
            kg8.K("BaseEditView", String.format(Locale.ENGLISH, "setGestureAnimator, finalDrawingOutBound is empty! use image size(%d, %d) instead", Integer.valueOf(b), Integer.valueOf(a2)), null);
            if (b == 0 && a2 == 0) {
                kg8.K("BaseEditView", "setGestureAnimator, buffer size is (0, 0), reject and wait for next notify", null);
            } else if (this.C == null && b > 0 && a2 > 0) {
                this.C = new rv5(b, a2, this.c.c());
            }
        } else {
            int width = (int) u.width();
            int height = (int) u.height();
            kg8.e("BaseEditView", String.format(Locale.ENGLISH, "setGestureAnimator, use finalDrawingOutBound size(%d, %d) as drawable buffer size", Integer.valueOf(width), Integer.valueOf(height)), null);
            if (this.C == null && width > 0 && height > 0) {
                this.C = new rv5(width, height, this.c.c());
            }
        }
    }

    public synchronized void setOnFocusStepChangeListener(a aVar) {
    }

    public void setOnStepChangedListener(lbe lbe) {
        this.z = lbe;
    }

    public void setOpIconWidth(float f) {
        this.k = f;
    }

    public void setRotateIcon(Drawable drawable) {
        this.g = drawable;
    }

    public void setStretchIcon(Drawable drawable) {
        this.h = drawable;
    }

    public synchronized void setStrokeSize(wk4 wk4) {
        OperationStep operationStep = this.A;
        if (operationStep != null) {
            EditableDrawable editableDrawable = operationStep.b;
            if (editableDrawable.b) {
                editableDrawable.y(wk4, this.s);
                OperationStep operationStep2 = this.A;
                OperationStep.OperateType operateType = OperationStep.OperateType.UPDATE_STROKE_WIDTH;
                PointF pointF = D;
                operationStep2.H(operateType, pointF, pointF, false);
                r();
            }
        }
    }

    public final void t() {
        OperationStep operationStep = this.A;
        if (operationStep != null) {
            A(operationStep.b, false, true);
            this.B = null;
            this.A = null;
        }
    }

    public final void u(OperationStep operationStep, boolean z, int i) {
        Stack<EditableDrawable> stack = this.v;
        EditableDrawable editableDrawable = null;
        if (z) {
            OperationStep.OperateType operateType = operationStep.f14682a;
            if (operateType == OperationStep.OperateType.DELETE || operateType == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(i);
                OperationStep operationStep2 = this.A;
                if (operationStep2 != null) {
                    operationStep2.b.x(false);
                    this.A = null;
                }
                editableDrawable = operationStep.b;
            } else {
                stack.get(i).v(operationStep);
            }
        } else {
            OperationStep.OperateType operateType2 = operationStep.f14682a;
            if (operateType2 == OperationStep.OperateType.DELETE || operateType2 == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(i);
                OperationStep operationStep3 = this.A;
                if (operationStep3 != null) {
                    operationStep3.b.x(false);
                    this.A = null;
                }
            } else {
                EditableDrawable editableDrawable2 = stack.get(i);
                OperationStep t = editableDrawable2.t();
                if (t != null && t.equals(this.A)) {
                    t();
                }
                if (editableDrawable2.p()) {
                    stack.remove(i);
                }
            }
            editableDrawable = operationStep.b;
        }
        if (!operationStep.b.b) {
            invalidate();
            rv5 rv5 = this.C;
            if (rv5 != null) {
                rv5.b(stack, editableDrawable);
            }
        }
    }

    public final void v(float f, float f2) {
        boolean z;
        int search;
        OperationStep.OperateType operateType = this.y;
        OperationStep.OperateType operateType2 = OperationStep.OperateType.DELETE;
        kge<OperationStep> kge = this.x;
        if (operateType == operateType2) {
            OperationStep operationStep = this.A;
            if (operationStep != null) {
                synchronized (kge) {
                    search = kge.f6302a.search(operationStep);
                }
                if (bi8.g0()) {
                    sum.a("onUp, search in mOpStack, result = ", search, "BaseEditView", null);
                }
                OperationStep operationStep2 = new OperationStep(this.A.b, this.y);
                if (operationStep2.a()) {
                    A(this.A.b, false, false);
                    kge.c(operationStep2);
                    return;
                }
                t();
                r();
            }
        } else if (operateType == OperationStep.OperateType.PRESELECTION) {
            OperationStep operationStep3 = this.A;
            if (operationStep3 != null) {
                A(operationStep3.b, true, true);
                r();
            }
        } else if (operateType == OperationStep.OperateType.CREATE) {
            OperationStep operationStep4 = this.A;
            if (operationStep4 != null) {
                float f3 = this.i;
                float f4 = this.j;
                float abs = Math.abs(f - f3);
                float abs2 = Math.abs(f2 - f4);
                float f5 = (float) this.n;
                if (abs > f5 || abs2 > f5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    operationStep4.H(this.y, this.r, this.q, true);
                    A(operationStep4.b, true, false);
                    if (operationStep4.a()) {
                        kge.d(operationStep4);
                    } else {
                        r();
                    }
                } else {
                    t();
                    r();
                }
            }
        } else if (operateType == OperationStep.OperateType.TRANSLATE) {
            OperationStep operationStep5 = this.A;
            if (operationStep5 != null) {
                A(operationStep5.b, true, false);
            }
        } else if (bi8.g0()) {
            kg8.e("BaseEditView", "onUp, unHandle event, mOpType = " + this.y + ", mFocusDrawableOpStep = " + this.A, null);
        }
    }

    public final void w() {
        EditableDrawable.DrawableType drawableType;
        OperationStep.OperateType operateType = this.y;
        if (operateType == OperationStep.OperateType.PRESELECTION) {
            this.A = null;
            return;
        }
        OperationStep operationStep = this.A;
        if (operationStep != null) {
            if (operateType == OperationStep.OperateType.CREATE) {
                PointF pointF = this.r;
                EditableDrawable editableDrawable = operationStep.b;
                if (editableDrawable != null && ((drawableType = editableDrawable.h) == EditableDrawable.DrawableType.FREE_LINE || drawableType == EditableDrawable.DrawableType.PENCIL)) {
                    operationStep.A(pointF);
                    editableDrawable.B(operationStep.f14682a, operationStep.c, operationStep.k(), operationStep.f());
                }
                A(this.A.b, true, false);
            }
            OperationStep.OperateType operateType2 = this.y;
            if (operateType2 != OperationStep.OperateType.MULTI_TOUCH) {
                operationStep.H(operateType2, this.r, this.q, true);
                if (operationStep.a()) {
                    this.x.d(operationStep);
                } else {
                    r();
                }
            }
        }
    }

    public final EditableDrawable x(PointF pointF) {
        Stack<EditableDrawable> stack = this.v;
        EditableDrawable editableDrawable = null;
        boolean z = false;
        for (int size = stack.size() - 1; size >= 0; size--) {
            EditableDrawable editableDrawable2 = stack.get(size);
            if (editableDrawable2 != null) {
                if (bi8.g0()) {
                    kg8.d("BaseEditView", "touchOnEditableDrawableEdge, currPoint = " + pointF + ", found = " + z + ", editableDrawable = " + editableDrawable2.r());
                }
                if (!z && (z = editableDrawable2.s(pointF, editableDrawable2.m(), editableDrawable2.j()))) {
                    editableDrawable = editableDrawable2;
                }
            }
        }
        return editableDrawable;
    }

    public final PointF y(float f, float f2) {
        return w90.o(this.s, f, f2);
    }

    public final void z() {
        RectF q = this.c.q();
        int b = (int) this.c.b();
        int a2 = (int) this.c.a();
        RectF rectF = this.t;
        boolean z = true;
        boolean z2 = !rectF.equals(q);
        Rect rect = this.u;
        if (rect.width() == b && rect.height() == a2) {
            z = false;
        }
        if (z || z2) {
            rectF.set(q);
            rect.set(0, 0, b, a2);
            mce.d(this.s, this.c.c());
        }
    }
}
