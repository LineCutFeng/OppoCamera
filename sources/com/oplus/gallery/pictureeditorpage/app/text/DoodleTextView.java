package com.oplus.gallery.pictureeditorpage.app.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.h40;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.m58;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.v0m;
import com.oplus.aiunit.vision.vij;
import com.oplus.aiunit.vision.y3b;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.common.drawable.d;
import com.oplus.gallery.photoeditor.common.drawable.e;
import java.util.Locale;
import java.util.Stack;

/* loaded from: classes10.dex */
public class DoodleTextView extends GestureRecognizerView implements kge.a<e>, d.a {
    public static final boolean C = bi8.f2380a;
    public static final PointF D = new PointF(-1.0f, -1.0f);
    public b A;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public float k;
    public ColorSizeEntry$ColorEntry p;
    public ColorSizeEntry$ColorEntry q;
    public ColorSizeEntry$BoldStateEntry r;
    public final kge<OperationStep> v;
    public lbe x;
    public e z;
    public float i = Float.NaN;
    public float j = Float.NaN;
    public boolean l = true;
    public boolean m = false;
    public boolean n = false;
    public final PointF s = new PointF();
    public final PointF t = new PointF();
    public final Stack<com.oplus.gallery.photoeditor.common.drawable.a> u = new Stack<>();
    public OperationStep.OperateType w = OperationStep.OperateType.CREATE;
    public final Matrix y = new Matrix();
    public a B = null;
    public final int o = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* loaded from: classes10.dex */
    public interface a {
    }

    /* loaded from: classes10.dex */
    public interface b {
    }

    public DoodleTextView(Context context) {
        super(context);
        kge<OperationStep> kge = new kge<>();
        this.v = kge;
        synchronized (kge) {
            kge.c = this;
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void b(e eVar) {
        if (eVar != null && !eVar.equals(this.z)) {
            this.z = eVar;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        if (C) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onScaleRotate, angle = %f, scale = %f", Float.valueOf(f3), Float.valueOf(f6)), null);
        }
        if (this.w == OperationStep.OperateType.INVALID) {
            return true;
        }
        return super.d(f, f2, f3, f4, f5, f6, kdj);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.kge.a
    public final void f(e eVar, boolean z) {
        e eVar2 = eVar;
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.u;
        int indexOf = stack.indexOf(eVar2.b);
        if (C) {
            StringBuilder sb = new StringBuilder("onOpStackChange, isForward = ");
            sb.append(z);
            sb.append(", step = ");
            sb.append(eVar2);
            sb.append(", index = ");
            d3c.a(sb, indexOf, "DoodleTextView", null);
        }
        if (indexOf < 0) {
            EditableDrawable editableDrawable = eVar2.b;
            stack.push((com.oplus.gallery.photoeditor.common.drawable.a) editableDrawable);
            if (editableDrawable.p()) {
                editableDrawable.v(eVar2);
            }
        } else if (z) {
            OperationStep.OperateType operateType = eVar2.f14682a;
            if (operateType == OperationStep.OperateType.DELETE || operateType == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(indexOf);
                if (eVar2.equals(this.z)) {
                    t();
                }
            } else {
                stack.get(indexOf).v(eVar2);
            }
        } else {
            OperationStep.OperateType operateType2 = eVar2.f14682a;
            if (operateType2 == OperationStep.OperateType.DELETE || operateType2 == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(indexOf);
                if (eVar2.equals(this.z)) {
                    t();
                }
            } else {
                com.oplus.gallery.photoeditor.common.drawable.a aVar = stack.get(indexOf);
                OperationStep t = aVar.t();
                if (t != null && t.equals(this.z)) {
                    t();
                }
                if (aVar.p()) {
                    stack.remove(indexOf);
                }
            }
        }
        r();
        lbe lbe = this.x;
        if (lbe != null) {
            kge<OperationStep> kge = this.v;
            lbe.b(kge.b(), kge.a());
        }
    }

    public int getTextLength() {
        String str;
        e eVar = this.z;
        if (eVar == null || (str = eVar.u) == null) {
            return 0;
        }
        return str.length();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        PointF pointF = this.s;
        PointF pointF2 = this.t;
        if (C) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onScaleRotateBegin, angle = %f, scale = %f, mIsClickEvent = %b, mCurrTouchPoint = %s, mPreTouchPoint = %s, mFocusOpStep = %s", Float.valueOf(f3), Float.valueOf(f6), Boolean.valueOf(this.l), pointF2, pointF, this.z), null);
        }
        OperationStep.OperateType operateType = this.w;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.m = true;
        e eVar = this.z;
        if (eVar != null) {
            eVar.H(operateType, pointF2, pointF, true);
            if (!this.l) {
                if (this.w == OperationStep.OperateType.CREATE) {
                    this.z.b.x(true);
                }
                if (this.z.a()) {
                    this.v.d(this.z);
                } else {
                    r();
                }
                this.w = OperationStep.OperateType.MULTI_TOUCH;
            } else {
                t();
            }
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final boolean isDirty() {
        return !this.u.empty();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        if (C) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onScaleRotateEnd, angle = %f, scale = %f", Float.valueOf(f3), Float.valueOf(f6)), null);
        }
        if (this.w == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.m = false;
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        this.n = false;
        a aVar = this.B;
        if (aVar != null) {
            a aVar2 = (a) ((m58) aVar).f7049a;
            aVar2.getClass();
            v0m.b(new h40(aVar2, 3));
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        e eVar;
        boolean z;
        boolean z2;
        EditableDrawable editableDrawable;
        e eVar2;
        int search;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        PointF pointF = this.t;
        pointF.set(x, y);
        PointF pointF2 = this.s;
        boolean z3 = C;
        if (z3) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onUp, mOpType = %s, mIsClickEvent = %b, eventX = %f, eventY = %f, currPoint = %s, prePoint = %s, mFocusOpStep = %s", this.w, Boolean.valueOf(this.l), Float.valueOf(x), Float.valueOf(y), pointF, pointF2, this.z), null);
        }
        boolean z4 = this.l;
        kge<OperationStep> kge = this.v;
        if (!z4 || (eVar2 = this.z) == null) {
            OperationStep.OperateType operateType = this.w;
            if (operateType != OperationStep.OperateType.PRESELECTION || this.z == null) {
                e eVar3 = this.z;
                if (eVar3 != null) {
                    if (operateType == OperationStep.OperateType.CREATE) {
                        eVar3.b.x(true);
                    }
                    OperationStep.OperateType operateType2 = this.w;
                    if (operateType2 != OperationStep.OperateType.MULTI_TOUCH) {
                        eVar3.H(operateType2, pointF, pointF2, true);
                        if (eVar3.a()) {
                            kge.d(eVar3);
                        } else {
                            e eVar4 = this.z;
                            eVar4.b.l.push(eVar4);
                            r();
                        }
                    }
                }
            } else {
                this.z = null;
            }
        } else {
            OperationStep.OperateType operateType3 = this.w;
            if (operateType3 == OperationStep.OperateType.DELETE) {
                synchronized (kge) {
                    search = kge.f6302a.search(eVar2);
                }
                if (z3) {
                    sum.a("onUp, search in mOpStack, result = ", search, "DoodleTextView", null);
                }
                e eVar5 = new e(this.z.b, this.w);
                if (eVar5.a()) {
                    kge.c(eVar5);
                    t();
                } else {
                    this.z.b.u();
                    t();
                    r();
                }
            } else if (operateType3 == OperationStep.OperateType.PRESELECTION) {
                eVar2.b.x(true);
                r();
            } else if (operateType3 == OperationStep.OperateType.CREATE) {
                eVar2.b.x(true);
                if (eVar2.a()) {
                    kge.d(eVar2);
                } else {
                    r();
                }
            } else if (operateType3 == OperationStep.OperateType.TRANSLATE) {
                eVar2.b.x(true);
            } else {
                if (!eVar2.a()) {
                    e eVar6 = this.z;
                    eVar6.b.l.push(eVar6);
                }
                if (z3) {
                    kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onUp, unHandle event, mOpType = %s, mFocusOpStep = %s", this.w, this.z), null);
                }
            }
        }
        if (z3) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onUp, end. mOpType = %s, mFocusOpStep = %s", this.w, this.z), null);
        }
        PointF pointF3 = D;
        pointF.set(pointF3);
        pointF2.set(pointF3);
        e eVar7 = this.z;
        if (!(eVar7 == null || (editableDrawable = eVar7.b) == null || !editableDrawable.s)) {
            editableDrawable.s = false;
            OperationStep.OperateType operateType4 = eVar7.f14682a;
            if (operateType4 == OperationStep.OperateType.DELETE || operateType4 == OperationStep.OperateType.ROTATE || operateType4 == OperationStep.OperateType.STRETCH) {
                r();
            }
        }
        b bVar = this.A;
        if (!(bVar == null || (eVar = this.z) == null)) {
            a aVar = (a) ((y3b) bVar).f12386a;
            aVar.getClass();
            EditableDrawable editableDrawable2 = eVar.b;
            if (editableDrawable2 != null) {
                aVar.B = editableDrawable2.j;
                ColorSizeEntry$ColorEntry h = editableDrawable2.h();
                aVar.D = h;
                if (h != ColorSizeEntry$ColorEntry.TRANSPARENT) {
                    z = true;
                } else {
                    z = false;
                }
                if (((sl6) aVar.H.c.get(1)).isSelected() != z) {
                    aVar.H.L(1);
                }
                ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = ((d) eVar.b).b0;
                aVar.C = colorSizeEntry$BoldStateEntry;
                if (colorSizeEntry$BoldStateEntry == ColorSizeEntry$BoldStateEntry.BOLD) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (((sl6) aVar.H.c.get(0)).isSelected() != z2) {
                    aVar.H.L(0);
                }
                aVar.A.v(aVar.B, aVar.D);
                aVar.A.setBoldTextState(aVar.C);
            }
        }
        super.n(motionEvent);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
        this.n = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        EditableDrawable editableDrawable;
        e eVar;
        OperationStep.OperateType operateType;
        Object obj;
        if (this.n) {
            this.w = OperationStep.OperateType.INVALID;
            return true;
        }
        RectF rectF = this.b;
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.s;
        PointF pointF2 = this.t;
        if (!contains) {
            PointF pointF3 = D;
            pointF2.set(pointF3);
            pointF.set(pointF3);
            this.w = OperationStep.OperateType.INVALID;
            kg8.e("DoodleTextView", "onDown, out of image outBound. x = " + motionEvent.getX() + ", y = " + motionEvent.getY() + ", outBound = " + rectF, null);
            return true;
        }
        boolean z = false;
        this.m = false;
        this.i = motionEvent.getX();
        float y = motionEvent.getY();
        this.j = y;
        pointF2.set(this.i, y);
        pointF.set(pointF2);
        this.l = true;
        boolean z2 = C;
        if (z2) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onDown, mDownX = %f, mDownY = %f, point = %s, mFocusOpStep = %s.", Float.valueOf(this.i), Float.valueOf(this.j), pointF2, this.z), null);
        }
        e eVar2 = this.z;
        if (eVar2 == null) {
            com.oplus.gallery.photoeditor.common.drawable.a w = w(pointF2);
            if (w != null) {
                this.w = OperationStep.OperateType.PRESELECTION;
                this.z = (e) w.r();
            } else {
                this.w = OperationStep.OperateType.CREATE;
            }
        } else if (eVar2.s(pointF2.x, pointF2.y, this.k)) {
            this.w = OperationStep.OperateType.ROTATE;
        } else if (this.z.q(pointF2.x, pointF2.y, this.k)) {
            this.w = OperationStep.OperateType.DELETE;
        } else if (this.z.t(pointF2.x, pointF2.y, this.k)) {
            this.w = OperationStep.OperateType.STRETCH;
        } else if (this.z.b.o(pointF2)) {
            this.w = OperationStep.OperateType.TRANSLATE;
        } else {
            com.oplus.gallery.photoeditor.common.drawable.a w2 = w(pointF2);
            if (z2) {
                Locale locale = Locale.ENGLISH;
                Object[] objArr = new Object[2];
                objArr[0] = pointF2;
                if (w2 == null) {
                    obj = "null";
                } else {
                    obj = w2.r();
                }
                objArr[1] = obj;
                kg8.e("DoodleTextView", String.format(locale, "onDown, point = %s, touchedDrawable = %s", objArr), null);
            }
            if (w2 != null) {
                e eVar3 = (e) w2.r();
                if (!eVar3.equals(this.z)) {
                    this.z.b.x(false);
                    this.z = eVar3;
                    operateType = OperationStep.OperateType.PRESELECTION;
                } else {
                    operateType = OperationStep.OperateType.TRANSLATE;
                }
            } else {
                this.z.b.x(false);
                operateType = OperationStep.OperateType.CREATE;
            }
            this.w = operateType;
        }
        if (z2) {
            kg8.e("DoodleTextView", "onDown, mOpType = " + this.w, null);
        }
        OperationStep.OperateType operateType2 = this.w;
        if (operateType2 == OperationStep.OperateType.CREATE) {
            if (this.z != null) {
                t();
                r();
                kg8.e("DoodleTextView", "onDown, focus step and created step both text drawable, only clear the selected state!", null);
                return true;
            }
            e eVar4 = (e) u().r();
            this.z = eVar4;
            eVar4.C(pointF2);
            this.z.H(this.w, pointF2, pointF, true);
            if (z2) {
                kg8.e("DoodleTextView", "onDown, created text drawable", null);
            }
        } else if (!(operateType2 == OperationStep.OperateType.PRESELECTION || (eVar = this.z) == null)) {
            if (eVar.b.l.size() <= 0) {
                z = true;
            }
            if (z) {
                this.z = new e(this.z.b, this.w);
            } else {
                kg8.e("DoodleTextView", "onDown, new TextOperationStep, updating temp operation.", null);
                this.z.M(this.w);
            }
        }
        if (z2) {
            kg8.e("DoodleTextView", String.format(Locale.ENGLISH, "onDown end, mOpType = %s, mFocusOpStep = %s", this.w, this.z), null);
        }
        e eVar5 = this.z;
        if (!(eVar5 == null || (editableDrawable = eVar5.b) == null)) {
            editableDrawable.s = true;
            OperationStep.OperateType operateType3 = eVar5.f14682a;
            if (operateType3 == OperationStep.OperateType.DELETE || operateType3 == OperationStep.OperateType.ROTATE || operateType3 == OperationStep.OperateType.STRETCH) {
                r();
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
        e eVar;
        s();
        canvas.clipRect(this.b);
        canvas.save();
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.u;
        int size = stack.size();
        for (int i = 0; i < size; i++) {
            com.oplus.gallery.photoeditor.common.drawable.a aVar = stack.get(i);
            if (aVar != null && ((eVar = this.z) == null || !aVar.equals(eVar.b))) {
                aVar.d(canvas, true);
            }
        }
        e eVar2 = this.z;
        if (eVar2 != null) {
            eVar2.b.c(canvas, eVar2, true);
        }
        canvas.restore();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        boolean z2;
        float x = motionEvent2.getX();
        float y = motionEvent2.getY();
        boolean z3 = C;
        if (z3) {
            kg8.d("DoodleTextView", String.format(Locale.ENGLISH, "onScroll enter, e2.getX() = %f, e2.getY() = %f, distanceX = %f, distanceY = %f, mIsClickEvent = %b, mOpType = %s, mFocusOpStep = %s", Float.valueOf(x), Float.valueOf(y), Float.valueOf(f), Float.valueOf(f2), Boolean.valueOf(this.l), this.w, this.z));
        }
        if (this.w == OperationStep.OperateType.INVALID) {
            return true;
        }
        PointF pointF = this.t;
        pointF.set(x, y);
        if (motionEvent2.getEventTime() - motionEvent2.getDownTime() > 100) {
            z = true;
        } else {
            z = false;
        }
        if (z3) {
            kg8.d("DoodleTextView", String.format(Locale.ENGLISH, "onScroll, scrollDetected = %b, downTime = %d, eventTime = %d", Boolean.valueOf(z), Long.valueOf(motionEvent2.getDownTime()), Long.valueOf(motionEvent2.getEventTime())));
        }
        if (z && this.m) {
            super.onScroll(motionEvent, motionEvent2, f, f2);
        } else if (!this.l) {
            PointF pointF2 = this.s;
            if (z3) {
                kg8.d("DoodleTextView", String.format(Locale.ENGLISH, "onScroll, mOpType = %s, currPoint = %s, prePoint = %s, mFocusOpStep = %s", this.w, pointF, pointF2, this.z));
            }
            e eVar = this.z;
            if (eVar == null) {
                return true;
            }
            OperationStep.OperateType operateType = this.w;
            if (operateType == OperationStep.OperateType.DELETE) {
                OperationStep.OperateType operateType2 = OperationStep.OperateType.TRANSLATE;
                this.w = operateType2;
                eVar.f14682a = operateType2;
            } else if (operateType == OperationStep.OperateType.PRESELECTION) {
                e eVar2 = (e) u().r();
                this.z = eVar2;
                eVar2.C(pointF2);
                this.w = OperationStep.OperateType.CREATE;
            } else if (operateType == OperationStep.OperateType.CREATE) {
                eVar.H(operateType, pointF, pointF2, true);
                this.z.b.x(true);
                if (z3) {
                    kg8.d("DoodleTextView", "onScroll, created text drawable");
                }
            }
            pointF.set(x, y);
            this.z.H(this.w, pointF, pointF2, false);
            pointF2.set(x, y);
            r();
        } else if (z) {
            float f3 = this.i;
            float f4 = this.j;
            float abs = Math.abs(x - f3);
            float abs2 = Math.abs(y - f4);
            OperationStep.OperateType operateType3 = this.w;
            OperationStep.OperateType operateType4 = OperationStep.OperateType.CREATE;
            int i = this.o;
            if (operateType3 == operateType4) {
                i *= 3;
            }
            float f5 = (float) i;
            if (abs > f5 || abs2 > f5) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.l = false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kge.a
    public final void p() {
        lbe lbe = this.x;
        if (lbe != null) {
            lbe.k();
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void q(e eVar) {
        if (eVar != null) {
            if (C) {
                kg8.e("DoodleTextView", "pushOpStepToStackForce, opStep = " + eVar, null);
            }
            this.z = eVar;
            OperationStep.OperateType operateType = eVar.f14682a;
            this.w = operateType;
            OperationStep.OperateType operateType2 = OperationStep.OperateType.FORCE_DELETE;
            kge<OperationStep> kge = this.v;
            if (operateType == operateType2) {
                kge.d(eVar);
            } else if (operateType == OperationStep.OperateType.DELETE) {
                e eVar2 = new e(this.z.b, this.w);
                if (eVar2.a()) {
                    kge.c(eVar2);
                    t();
                } else {
                    t();
                    r();
                }
                this.w = OperationStep.OperateType.INVALID;
            } else if (eVar.a()) {
                kge.d(eVar);
            } else {
                r();
            }
        }
    }

    public void setAnimationEndListener(a aVar) {
        this.B = aVar;
    }

    public void setBoldTextState(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
        this.r = colorSizeEntry$BoldStateEntry;
        e eVar = this.z;
        if (eVar != null) {
            EditableDrawable editableDrawable = eVar.b;
            if (editableDrawable.b) {
                editableDrawable.w(colorSizeEntry$BoldStateEntry);
                r();
            }
        }
    }

    public void setColorEntry(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry) {
        v(colorSizeEntry$ColorEntry, null);
    }

    public void setOnFocusStepChangeListener(b bVar) {
        this.A = bVar;
    }

    public void setOnStepChangedListener(lbe lbe) {
        this.x = lbe;
    }

    public void setOpIconWidth(float f) {
        this.k = f;
    }

    public final void t() {
        e eVar = this.z;
        if (eVar != null) {
            eVar.b.x(false);
        }
        this.z = null;
    }

    public final com.oplus.gallery.photoeditor.common.drawable.a u() {
        com.oplus.gallery.photoeditor.common.drawable.a aVar = new com.oplus.gallery.photoeditor.common.drawable.a(getContext(), this.p, this.q, EditableDrawable.DrawableType.TEXT, this.y);
        aVar.M();
        aVar.m = new vij(this);
        aVar.W.L(aVar.D);
        aVar.t = this.f;
        aVar.u = this.g;
        aVar.v = this.h;
        aVar.w(this.r);
        aVar.E = this;
        return aVar;
    }

    public final void v(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry2) {
        this.p = colorSizeEntry$ColorEntry;
        if (colorSizeEntry$ColorEntry2 == null) {
            this.q = ColorSizeEntry$ColorEntry.TRANSPARENT;
        } else {
            this.q = colorSizeEntry$ColorEntry2;
        }
        e eVar = this.z;
        if (eVar != null) {
            EditableDrawable editableDrawable = eVar.b;
            if (editableDrawable.b) {
                if (colorSizeEntry$ColorEntry != null) {
                    editableDrawable.j = colorSizeEntry$ColorEntry;
                    editableDrawable.f.setColor(colorSizeEntry$ColorEntry.getColor());
                }
                this.z.b.z(this.q);
                r();
            }
        }
    }

    public final com.oplus.gallery.photoeditor.common.drawable.a w(PointF pointF) {
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.u;
        com.oplus.gallery.photoeditor.common.drawable.a aVar = null;
        boolean z = false;
        for (int size = stack.size() - 1; size >= 0; size--) {
            com.oplus.gallery.photoeditor.common.drawable.a aVar2 = stack.get(size);
            if (aVar2 != null) {
                if (C) {
                    kg8.d("DoodleTextView", "touchOnDrawableEdge, currPoint = " + pointF + ", found = " + z + ", editableDrawable = " + aVar2.r());
                }
                if (!z) {
                    aVar2.m();
                    aVar2.j();
                    z = aVar2.o(pointF);
                    if (z) {
                        aVar = aVar2;
                    }
                }
            }
        }
        return aVar;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void l(e eVar) {
    }
}
