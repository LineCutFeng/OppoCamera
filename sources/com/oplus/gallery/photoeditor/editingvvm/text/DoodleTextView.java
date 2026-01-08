package com.oplus.gallery.photoeditor.editingvvm.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.y3b;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.common.drawable.d;
import com.oplus.gallery.photoeditor.common.drawable.e;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: DoodleTextView.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001 B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0010\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/text/DoodleTextView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "Lcom/oplus/aiunit/vision/kge$a;", "Lcom/oplus/gallery/photoeditor/common/drawable/e;", "Lcom/oplus/gallery/photoeditor/common/drawable/d$a;", "Lcom/oplus/gallery/photoeditor/editingvvm/text/DoodleTextView$a;", "listener", "", "setOnFocusStepChangeListener", "Lcom/oplus/gallery/photoeditor/base/processor/entry/ColorSizeEntry$ColorEntry;", "colorEntry", "setColorEntry", "Lcom/oplus/gallery/photoeditor/base/processor/entry/ColorSizeEntry$BoldStateEntry;", "boldStateEntry", "setBoldTextState", "Lcom/oplus/aiunit/vision/lbe;", "setOnStepChangedListener", "", "opIconWidth", "setOpIconWidth", "Lkotlin/Function0;", "y", "Lkotlin/jvm/functions/Function0;", "getOnInvalid", "()Lkotlin/jvm/functions/Function0;", "setOnInvalid", "(Lkotlin/jvm/functions/Function0;)V", "onInvalid", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class DoodleTextView extends GestureRecognizerView2 implements kge.a<e>, d.a {
    public Drawable d;
    public Drawable e;
    public Drawable f;
    public float i;
    public boolean k;
    public final kge<OperationStep> s;
    public lbe u;
    public e w;
    public a x;
    public Function0<Unit> y;
    public static final boolean z = bi8.f2380a;
    public static final PointF A = new PointF(-1.0f, -1.0f);
    public float g = Float.NaN;
    public float h = Float.NaN;
    public boolean j = true;
    public final int l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    public ColorSizeEntry$ColorEntry m = ColorSizeEntry$ColorEntry.RED;
    public ColorSizeEntry$ColorEntry n = ColorSizeEntry$ColorEntry.TRANSPARENT;
    public ColorSizeEntry$BoldStateEntry o = ColorSizeEntry$BoldStateEntry.NORMAL;
    public final PointF p = new PointF();
    public final PointF q = new PointF();
    public final Stack<com.oplus.gallery.photoeditor.common.drawable.a> r = new Stack<>();
    public OperationStep.OperateType t = OperationStep.OperateType.CREATE;
    public final Matrix v = new Matrix();

    /* compiled from: DoodleTextView.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DoodleTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        kge<OperationStep> kge = new kge<>();
        this.s = kge;
        synchronized (kge) {
            kge.c = this;
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void b(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "opStep");
        if (!Intrinsics.areEqual(eVar, this.w)) {
            this.w = eVar;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (z) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "onScaleRotate, angle = %f, scale = %f", Arrays.copyOf(new Object[]{Float.valueOf(f3), Float.valueOf(f6)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.e("DoodleTextView", format, null);
        }
        if (this.t == OperationStep.OperateType.INVALID) {
            return true;
        }
        return super.d(f, f2, f3, f4, f5, f6, kdj);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.kge.a
    public final void f(e eVar, boolean z2) {
        e eVar2 = eVar;
        Intrinsics.checkNotNullParameter(eVar2, "step");
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.r;
        int indexOf = CollectionsKt.indexOf((List<? extends EditableDrawable>) stack, eVar2.b);
        if (z) {
            StringBuilder sb = new StringBuilder("onOpStackChange, isForward = ");
            sb.append(z2);
            sb.append(", step = ");
            sb.append(eVar2);
            sb.append(", index = ");
            d3c.a(sb, indexOf, "DoodleTextView", null);
        }
        if (indexOf < 0) {
            EditableDrawable editableDrawable = eVar2.b;
            Intrinsics.checkNotNull(editableDrawable, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.DoodleTextDrawable");
            stack.push((com.oplus.gallery.photoeditor.common.drawable.a) editableDrawable);
            if (editableDrawable.p()) {
                editableDrawable.v(eVar2);
            }
        } else if (z2) {
            OperationStep.OperateType operateType = eVar2.f14682a;
            if (operateType == OperationStep.OperateType.DELETE || operateType == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(indexOf);
                if (Intrinsics.areEqual(eVar2, this.w)) {
                    t();
                }
            } else {
                stack.get(indexOf).v(eVar2);
            }
        } else {
            OperationStep.OperateType operateType2 = eVar2.f14682a;
            if (operateType2 == OperationStep.OperateType.DELETE || operateType2 == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(indexOf);
                if (Intrinsics.areEqual(eVar2, this.w)) {
                    t();
                }
            } else {
                com.oplus.gallery.photoeditor.common.drawable.a aVar = stack.get(indexOf);
                Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
                com.oplus.gallery.photoeditor.common.drawable.a aVar2 = aVar;
                OperationStep t = aVar2.t();
                if (t != null && Intrinsics.areEqual(t, this.w)) {
                    t();
                }
                if (aVar2.p()) {
                    stack.remove(indexOf);
                }
            }
        }
        Function0<Unit> function0 = this.y;
        if (function0 != null) {
            function0.invoke();
        }
        lbe lbe = this.u;
        if (lbe != null) {
            kge<OperationStep> kge = this.s;
            lbe.b(kge.b(), kge.a());
        }
    }

    public final Function0<Unit> getOnInvalid() {
        return this.y;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void h() {
        Function0<Unit> function0 = this.y;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        PointF pointF = this.p;
        PointF pointF2 = this.q;
        EditableDrawable editableDrawable = null;
        if (z) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "onScaleRotateBegin, angle = %f, scale = %f, mIsClickEvent = %b, mCurrTouchPoint = %s, mPreTouchPoint = %s, mFocusOpStep = %s", Arrays.copyOf(new Object[]{Float.valueOf(f3), Float.valueOf(f6), Boolean.valueOf(this.j), pointF2, pointF, this.w}, 6));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.e("DoodleTextView", format, null);
        }
        OperationStep.OperateType operateType = this.t;
        boolean z2 = true;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.k = true;
        e eVar = this.w;
        if (eVar != null) {
            eVar.H(operateType, pointF2, pointF, true);
            if (!this.j) {
                if (this.t == OperationStep.OperateType.CREATE) {
                    e eVar2 = this.w;
                    if (eVar2 != null) {
                        editableDrawable = eVar2.b;
                    }
                    if (editableDrawable != null) {
                        editableDrawable.x(true);
                    }
                }
                e eVar3 = this.w;
                if (eVar3 == null || !eVar3.a()) {
                    z2 = false;
                }
                if (z2) {
                    this.s.d(this.w);
                } else {
                    Function0<Unit> function0 = this.y;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                this.t = OperationStep.OperateType.MULTI_TOUCH;
            } else {
                t();
            }
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final boolean isDirty() {
        return !this.r.empty();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (z) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "onScaleRotateEnd, angle = %f, scale = %f", Arrays.copyOf(new Object[]{Float.valueOf(f3), Float.valueOf(f6)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.e("DoodleTextView", format, null);
        }
        if (this.t == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.k = false;
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void l(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "opStep");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, com.oplus.gallery.photoeditor.common.drawable.e] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n(android.view.MotionEvent r17) {
        /*
        // Method dump skipped, instructions count: 495
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.text.DoodleTextView.n(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        EditableDrawable editableDrawable;
        e eVar;
        boolean z2;
        boolean z3;
        OperationStep.OperateType operateType;
        boolean z4;
        boolean z5;
        boolean z6;
        EditableDrawable editableDrawable2;
        EditableDrawable editableDrawable3;
        Object obj;
        EditableDrawable editableDrawable4;
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (getAnimationProperties().f.a()) {
            this.t = OperationStep.OperateType.INVALID;
            return true;
        }
        boolean contains = getCurrentDrawingOutBound().contains(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.p;
        PointF pointF2 = this.q;
        if (!contains) {
            PointF pointF3 = A;
            pointF2.set(pointF3);
            pointF.set(pointF3);
            this.t = OperationStep.OperateType.INVALID;
            return true;
        }
        boolean z7 = false;
        this.k = false;
        this.g = motionEvent.getX();
        float y = motionEvent.getY();
        this.h = y;
        pointF2.set(this.g, y);
        pointF.set(pointF2);
        this.j = true;
        e eVar2 = this.w;
        EditableDrawable editableDrawable5 = null;
        boolean z8 = z;
        if (eVar2 != null) {
            if (eVar2.s(pointF2.x, pointF2.y, this.i)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                operateType = OperationStep.OperateType.ROTATE;
            } else {
                e eVar3 = this.w;
                if (eVar3 == null || !eVar3.q(pointF2.x, pointF2.y, this.i)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    operateType = OperationStep.OperateType.DELETE;
                } else {
                    e eVar4 = this.w;
                    if (eVar4 == null || !eVar4.t(pointF2.x, pointF2.y, this.i)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        operateType = OperationStep.OperateType.STRETCH;
                    } else {
                        e eVar5 = this.w;
                        if (eVar5 == null || (editableDrawable4 = eVar5.b) == null || !editableDrawable4.o(pointF2)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (z6) {
                            operateType = OperationStep.OperateType.TRANSLATE;
                        } else {
                            com.oplus.gallery.photoeditor.common.drawable.a w = w(pointF2);
                            if (z8) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                Locale locale = Locale.ENGLISH;
                                Object[] objArr = new Object[2];
                                objArr[0] = pointF2;
                                if (w == null) {
                                    obj = "null";
                                } else {
                                    obj = w.r();
                                }
                                objArr[1] = obj;
                                String format = String.format(locale, "onDown, point = %s, touchedDrawable = %s", Arrays.copyOf(objArr, 2));
                                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                                kg8.e("DoodleTextView", format, null);
                            }
                            if (w != null) {
                                OperationStep r = w.r();
                                Intrinsics.checkNotNull(r, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
                                e eVar6 = (e) r;
                                if (!Intrinsics.areEqual(eVar6, this.w)) {
                                    e eVar7 = this.w;
                                    if (eVar7 != null) {
                                        editableDrawable3 = eVar7.b;
                                    } else {
                                        editableDrawable3 = null;
                                    }
                                    if (editableDrawable3 != null) {
                                        editableDrawable3.x(false);
                                    }
                                    this.w = eVar6;
                                    operateType = OperationStep.OperateType.PRESELECTION;
                                } else {
                                    operateType = OperationStep.OperateType.TRANSLATE;
                                }
                            } else {
                                e eVar8 = this.w;
                                if (eVar8 != null) {
                                    editableDrawable2 = eVar8.b;
                                } else {
                                    editableDrawable2 = null;
                                }
                                if (editableDrawable2 != null) {
                                    editableDrawable2.x(false);
                                }
                                operateType = OperationStep.OperateType.CREATE;
                            }
                        }
                    }
                }
            }
            this.t = operateType;
        } else {
            com.oplus.gallery.photoeditor.common.drawable.a w2 = w(pointF2);
            if (w2 != null) {
                this.t = OperationStep.OperateType.PRESELECTION;
                OperationStep r2 = w2.r();
                Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
                this.w = (e) r2;
            } else {
                this.t = OperationStep.OperateType.CREATE;
            }
        }
        if (z8) {
            kg8.e("DoodleTextView", "onDown, mOpType = " + this.t, null);
        }
        OperationStep.OperateType operateType2 = this.t;
        if (operateType2 == OperationStep.OperateType.CREATE) {
            if (this.w != null) {
                t();
                Function0<Unit> function0 = this.y;
                if (function0 != null) {
                    function0.invoke();
                }
                kg8.e("DoodleTextView", "onDown, focus step and created step both text drawable, only clear the selected state!", null);
                return true;
            }
            OperationStep r3 = u().r();
            Intrinsics.checkNotNull(r3, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
            e eVar9 = (e) r3;
            this.w = eVar9;
            if (eVar9 != null) {
                eVar9.C(pointF2);
            }
            e eVar10 = this.w;
            if (eVar10 != null) {
                eVar10.H(this.t, pointF2, pointF, true);
            }
            if (z8) {
                kg8.e("DoodleTextView", "onDown, created text drawable", null);
            }
        } else if (!(operateType2 == OperationStep.OperateType.PRESELECTION || (eVar = this.w) == null)) {
            EditableDrawable editableDrawable6 = eVar.b;
            if (editableDrawable6 != null) {
                if (editableDrawable6.l.size() <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z7 = true;
                }
            }
            if (z7) {
                e eVar11 = this.w;
                if (eVar11 != null) {
                    editableDrawable5 = eVar11.b;
                }
                this.w = new e(editableDrawable5, this.t);
            } else {
                kg8.e("DoodleTextView", "onDown, new TextOperationStep, updating temp operation.", null);
                e eVar12 = this.w;
                if (eVar12 != null) {
                    eVar12.M(this.t);
                }
            }
        }
        e eVar13 = this.w;
        if (!(eVar13 == null || (editableDrawable = eVar13.b) == null)) {
            if (editableDrawable != null) {
                editableDrawable.s = true;
            }
            s();
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        EditableDrawable editableDrawable;
        EditableDrawable editableDrawable2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(getCurrentDrawingOutBound());
        canvas.save();
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.r;
        int size = stack.size();
        for (int i = 0; i < size; i++) {
            com.oplus.gallery.photoeditor.common.drawable.a aVar = stack.get(i);
            if (aVar != null) {
                e eVar = this.w;
                if (eVar != null) {
                    if (eVar != null) {
                        editableDrawable2 = eVar.b;
                    } else {
                        editableDrawable2 = null;
                    }
                    if (Intrinsics.areEqual(aVar, editableDrawable2)) {
                    }
                }
                aVar.d(canvas, true);
            }
        }
        e eVar2 = this.w;
        if (!(eVar2 == null || (editableDrawable = eVar2.b) == null)) {
            editableDrawable.c(canvas, eVar2, true);
        }
        canvas.restore();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z2;
        EditableDrawable editableDrawable;
        boolean z3;
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        float x = motionEvent2.getX();
        float y = motionEvent2.getY();
        if (this.t == OperationStep.OperateType.INVALID) {
            return true;
        }
        PointF pointF = this.q;
        pointF.set(x, y);
        if (motionEvent2.getEventTime() - motionEvent2.getDownTime() > 100) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = z;
        if (z4) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "onScroll, scrollDetected = %b, downTime = %d, eventTime = %d", Arrays.copyOf(new Object[]{Boolean.valueOf(z2), Long.valueOf(motionEvent2.getDownTime()), Long.valueOf(motionEvent2.getEventTime())}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.e("DoodleTextView", format, null);
        }
        if (z2 && this.k) {
            super.onScroll(motionEvent, motionEvent2, f, f2);
        } else if (!this.j) {
            e eVar = this.w;
            if (eVar == null) {
                return true;
            }
            OperationStep.OperateType operateType = this.t;
            OperationStep.OperateType operateType2 = OperationStep.OperateType.DELETE;
            PointF pointF2 = this.p;
            if (operateType == operateType2) {
                OperationStep.OperateType operateType3 = OperationStep.OperateType.TRANSLATE;
                this.t = operateType3;
                eVar.f14682a = operateType3;
            } else if (operateType == OperationStep.OperateType.PRESELECTION) {
                OperationStep r = u().r();
                Intrinsics.checkNotNull(r, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
                e eVar2 = (e) r;
                this.w = eVar2;
                if (eVar2 != null) {
                    eVar2.C(pointF2);
                }
                this.t = OperationStep.OperateType.CREATE;
            } else if (operateType == OperationStep.OperateType.CREATE) {
                eVar.H(operateType, pointF, pointF2, true);
                e eVar3 = this.w;
                if (eVar3 != null) {
                    editableDrawable = eVar3.b;
                } else {
                    editableDrawable = null;
                }
                if (editableDrawable != null) {
                    editableDrawable.x(true);
                }
                if (z4) {
                    kg8.e("DoodleTextView", "onScroll, created text drawable", null);
                }
            }
            pointF.set(x, y);
            e eVar4 = this.w;
            if (eVar4 != null) {
                eVar4.H(this.t, pointF, pointF2, false);
            }
            pointF2.set(x, y);
            Function0<Unit> function0 = this.y;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (z2) {
            float f3 = this.g;
            float f4 = this.h;
            float abs = (float) Math.abs((double) (x - f3));
            float abs2 = (float) Math.abs((double) (y - f4));
            OperationStep.OperateType operateType4 = this.t;
            OperationStep.OperateType operateType5 = OperationStep.OperateType.CREATE;
            int i = this.l;
            if (operateType4 == operateType5) {
                i *= 3;
            }
            float f5 = (float) i;
            if (abs > f5 || abs2 > f5) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                this.j = false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kge.a
    public final void p() {
        lbe lbe = this.u;
        if (lbe != null && lbe != null) {
            lbe.k();
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void q(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "opStep");
        EditableDrawable editableDrawable = null;
        if (z) {
            kg8.e("DoodleTextView", "pushOpStepToStackForce, opStep = " + eVar, null);
        }
        this.w = eVar;
        OperationStep.OperateType operateType = eVar.f14682a;
        Intrinsics.checkNotNullExpressionValue(operateType, "mOpType");
        this.t = operateType;
        OperationStep.OperateType operateType2 = eVar.f14682a;
        OperationStep.OperateType operateType3 = OperationStep.OperateType.FORCE_DELETE;
        kge<OperationStep> kge = this.s;
        if (operateType2 == operateType3) {
            kge.d(eVar);
        } else if (operateType2 == OperationStep.OperateType.DELETE) {
            e eVar2 = this.w;
            if (eVar2 != null) {
                editableDrawable = eVar2.b;
            }
            e eVar3 = new e(editableDrawable, this.t);
            if (eVar3.a()) {
                kge.c(eVar3);
                t();
            } else {
                t();
                Function0<Unit> function0 = this.y;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.t = OperationStep.OperateType.INVALID;
        } else if (eVar.a()) {
            kge.d(eVar);
        } else {
            Function0<Unit> function02 = this.y;
            if (function02 != null) {
                function02.invoke();
            }
        }
    }

    public final void s() {
        OperationStep.OperateType operateType;
        OperationStep.OperateType operateType2;
        e eVar = this.w;
        OperationStep.OperateType operateType3 = null;
        if (eVar != null) {
            operateType = eVar.f14682a;
        } else {
            operateType = null;
        }
        if (operateType != OperationStep.OperateType.DELETE) {
            if (eVar != null) {
                operateType2 = eVar.f14682a;
            } else {
                operateType2 = null;
            }
            if (operateType2 != OperationStep.OperateType.ROTATE) {
                if (eVar != null) {
                    operateType3 = eVar.f14682a;
                }
                if (operateType3 != OperationStep.OperateType.STRETCH) {
                    return;
                }
            }
        }
        Function0<Unit> function0 = this.y;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setBoldTextState(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
        ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry2;
        if (colorSizeEntry$BoldStateEntry == null) {
            colorSizeEntry$BoldStateEntry2 = ColorSizeEntry$BoldStateEntry.NORMAL;
        } else {
            colorSizeEntry$BoldStateEntry2 = colorSizeEntry$BoldStateEntry;
        }
        this.o = colorSizeEntry$BoldStateEntry2;
        e eVar = this.w;
        if (eVar != null) {
            EditableDrawable editableDrawable = eVar.b;
            boolean z2 = true;
            if (!editableDrawable.b) {
                z2 = false;
            }
            if (z2) {
                editableDrawable.w(colorSizeEntry$BoldStateEntry);
                Function0<Unit> function0 = this.y;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void setColorEntry(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry) {
        v(colorSizeEntry$ColorEntry, null);
    }

    public final void setOnFocusStepChangeListener(a aVar) {
        this.x = aVar;
    }

    public final void setOnInvalid(Function0<Unit> function0) {
        this.y = function0;
    }

    public final void setOnStepChangedListener(lbe lbe) {
        this.u = lbe;
    }

    public final void setOpIconWidth(float f) {
        this.i = f;
    }

    public final void t() {
        EditableDrawable editableDrawable;
        e eVar = this.w;
        if (eVar != null) {
            if (eVar != null) {
                editableDrawable = eVar.b;
            } else {
                editableDrawable = null;
            }
            if (editableDrawable != null) {
                editableDrawable.x(false);
            }
        }
        this.w = null;
    }

    public final com.oplus.gallery.photoeditor.common.drawable.a u() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.oplus.gallery.photoeditor.common.drawable.a aVar = new com.oplus.gallery.photoeditor.common.drawable.a(context, this.m, this.n, EditableDrawable.DrawableType.TEXT, this.v);
        aVar.m = new y3b(this);
        aVar.M();
        aVar.c = true;
        aVar.W.L(aVar.D);
        aVar.t = this.d;
        aVar.u = this.e;
        aVar.v = this.f;
        aVar.w(this.o);
        aVar.E = this;
        return aVar;
    }

    public final void v(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry2) {
        ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry3;
        EditableDrawable editableDrawable;
        if (colorSizeEntry$ColorEntry == null) {
            colorSizeEntry$ColorEntry3 = ColorSizeEntry$ColorEntry.RED;
        } else {
            colorSizeEntry$ColorEntry3 = colorSizeEntry$ColorEntry;
        }
        this.m = colorSizeEntry$ColorEntry3;
        if (colorSizeEntry$ColorEntry2 == null) {
            colorSizeEntry$ColorEntry2 = ColorSizeEntry$ColorEntry.TRANSPARENT;
        }
        this.n = colorSizeEntry$ColorEntry2;
        e eVar = this.w;
        if (eVar != null) {
            EditableDrawable editableDrawable2 = eVar.b;
            boolean z2 = true;
            if (!editableDrawable2.b) {
                z2 = false;
            }
            if (z2) {
                if (!(editableDrawable2 == null || colorSizeEntry$ColorEntry == null)) {
                    editableDrawable2.j = colorSizeEntry$ColorEntry;
                    editableDrawable2.f.setColor(colorSizeEntry$ColorEntry.getColor());
                }
                e eVar2 = this.w;
                if (!(eVar2 == null || (editableDrawable = eVar2.b) == null)) {
                    editableDrawable.z(this.n);
                }
                Function0<Unit> function0 = this.y;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final com.oplus.gallery.photoeditor.common.drawable.a w(PointF pointF) {
        Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = this.r;
        boolean z2 = false;
        com.oplus.gallery.photoeditor.common.drawable.a aVar = null;
        for (int size = stack.size() - 1; -1 < size; size--) {
            com.oplus.gallery.photoeditor.common.drawable.a aVar2 = stack.get(size);
            if (aVar2 != null) {
                if (z) {
                    kg8.e("DoodleTextView", "touchOnDrawableEdge, currPoint = " + pointF + ", found = " + z2 + ", editableDrawable = " + aVar2.r(), null);
                }
                if (!z2) {
                    aVar2.m();
                    aVar2.j();
                    z2 = aVar2.o(pointF);
                    if (z2) {
                        aVar = aVar2;
                    }
                }
            }
        }
        return aVar;
    }
}
