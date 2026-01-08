package com.oplus.gallery.photoeditor.editingvvm.sticker.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pf5;
import com.oplus.aiunit.vision.rv5;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.w9l;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: StickerView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerView;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView;", "", "", "", "getAllTags", "", ExifInterface.LONGITUDE_EAST, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getDefaultStickerSize", "()F", "setDefaultStickerSize", "(F)V", "defaultStickerSize", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerView.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,465:1\n1#2:466\n766#3:467\n857#3,2:468\n1855#3,2:470\n*S KotlinDebug\n*F\n+ 1 StickerView.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerView\n*L\n420#1:467\n420#1:468,2\n422#1:470,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerView extends BaseEditView {
    public static final /* synthetic */ int G = 0;
    public float E;
    public float F;

    /* compiled from: StickerView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15034a;

        static {
            int[] iArr = new int[OperationStep.OperateType.values().length];
            try {
                iArr[OperationStep.OperateType.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationStep.OperateType.PRESELECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationStep.OperateType.CREATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OperationStep.OperateType.INVALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OperationStep.OperateType.MULTI_TOUCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f15034a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerView(Context context, float f) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.E = f;
    }

    public final void D() {
        this.F = this.E / 2.0f;
        float[] fArr = new float[9];
        getImageTransformMatrix().getValues(fArr);
        float f = fArr[0];
        if (Float.compare(f, 0.0f) == 0) {
            kg8.l("StickerView", 5, "calculateDefaultSize,scale is zero,please check.", null);
            return;
        }
        this.F *= ((float) 1) / f;
    }

    public final void E(Drawable drawable, String str, RectF rectF) {
        float f;
        float f2;
        EditableDrawable editableDrawable;
        boolean z;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        kg8.b("StickerView", 5, "createAndFocusStickerDrawable:" + getCurringDrawingImageOutBound());
        setOpType(OperationStep.OperateType.CREATE);
        w9l w9l = new w9l(getContext(), getImageTransformMatrix(), drawable, new wk4(((float) getResources().getInteger(R$integer.picture3d_pm_sticker_default_size_value)) / ((float) getResources().getInteger(R$integer.picture3d_pm_sticker_default_max_progress))));
        w9l.m = new pf5(this);
        w9l.t = getDelIconDrawable();
        w9l.u = getRotateIconDrawable();
        w9l.v = getStretchIconDrawable();
        w9l.x = str;
        RectF curringDrawingImageOutBound = getCurringDrawingImageOutBound();
        float centerX = curringDrawingImageOutBound.centerX();
        float centerY = curringDrawingImageOutBound.centerY();
        if (rectF != null && curringDrawingImageOutBound.height() > rectF.height()) {
            centerY = rectF.centerY();
        }
        B();
        D();
        PointF A = A(centerX, centerY);
        PointF A2 = A(curringDrawingImageOutBound.right, curringDrawingImageOutBound.bottom);
        if (getDrawableStack() != null && !getDrawableStack().isEmpty()) {
            float coerceAtMost = RangesKt.coerceAtMost(curringDrawingImageOutBound.right - centerX, curringDrawingImageOutBound.bottom - centerY) / ((float) 6);
            while (true) {
                float f3 = A.x;
                float f4 = this.E / 2.0f;
                if (f3 + f4 >= A2.x || f4 + A.y >= A2.y) {
                    break;
                }
                Stack<EditableDrawable> drawableStack = getDrawableStack();
                if (drawableStack != null) {
                    Iterator<EditableDrawable> it = drawableStack.iterator();
                    while (it.hasNext()) {
                        editableDrawable = it.next();
                        PointF m = editableDrawable.m();
                        PointF j = editableDrawable.j();
                        PointF pointF = new PointF((m.x + j.x) / 2.0f, (m.y + j.y) / 2.0f);
                        PointF G2 = editableDrawable.r().G(A.x, A.y);
                        Intrinsics.checkNotNullExpressionValue(G2, "unprojection(...)");
                        if (Math.abs(G2.x - pointF.x) >= 0.01f || Math.abs(G2.y - pointF.y) >= 0.01f) {
                            z = false;
                            continue;
                        } else {
                            z = true;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    }
                }
                editableDrawable = null;
                if (editableDrawable == null) {
                    break;
                }
                A.offset(coerceAtMost, coerceAtMost);
            }
        }
        w90.p((float) getTouchAreaWidth(), getImageTransformMatrix());
        PointF pointF2 = new PointF(A.x, A.y);
        if (drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            f = 1.0f;
        } else {
            f = ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight());
        }
        float f5 = this.F;
        if (drawable.getIntrinsicHeight() >= drawable.getIntrinsicWidth()) {
            f5 = this.F * f;
            f2 = f5;
        } else {
            f2 = this.F / f;
        }
        pointF2.offset(-f5, -f2);
        PointF pointF3 = new PointF(A.x, A.y);
        pointF3.offset(f5, f2);
        OperationStep r = w9l.r();
        r.x(f);
        r.C(pointF2);
        r.H(getOpType(), pointF3, pointF2, true);
        r.b.x(true);
        getOpStack().d(r);
        setFocusDrawableOpStep(r);
        Function0<Unit> onInvalid = getOnInvalid();
        if (onInvalid != null) {
            onInvalid.invoke();
        }
    }

    public final void F() {
        float f;
        EditableDrawable editableDrawable;
        if (getOpType() != OperationStep.OperateType.PRESELECTION && getFocusDrawableOpStep() != null) {
            OperationStep focusDrawableOpStep = getFocusDrawableOpStep();
            if (focusDrawableOpStep != null) {
                f = focusDrawableOpStep.s;
            } else {
                f = 0.0f;
            }
            OperationStep focusDrawableOpStep2 = getFocusDrawableOpStep();
            if (focusDrawableOpStep2 != null) {
                editableDrawable = focusDrawableOpStep2.b;
            } else {
                editableDrawable = null;
            }
            OperationStep operationStep = new OperationStep(editableDrawable, getOpType());
            operationStep.x(f);
            setFocusDrawableOpStep(operationStep);
            OperationStep focusDrawableOpStep3 = getFocusDrawableOpStep();
            if (focusDrawableOpStep3 != null) {
                focusDrawableOpStep3.x(f);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(kdj, "detector");
        int i = a.f15034a[getOpType().ordinal()];
        if (i == 4) {
            GestureRecognizerView2.a simpleGestureListener = getSimpleGestureListener();
            if (simpleGestureListener != null) {
                return simpleGestureListener.d(f, f2, f3, f6, kdj);
            }
            return false;
        } else if (i != 5) {
            return super.d(f, f2, f3, f4, f5, f6, kdj);
        } else {
            if (f3 == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (f6 == 1.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return false;
                }
            }
            setRotateScaleEvent(true);
            setClickEvent(false);
            F();
            OperationStep focusDrawableOpStep = getFocusDrawableOpStep();
            if (focusDrawableOpStep == null) {
                return false;
            }
            focusDrawableOpStep.w(f3, f6);
            Function0<Unit> onInvalid = getOnInvalid();
            if (onInvalid != null) {
                onInvalid.invoke();
            }
            return true;
        }
    }

    public final List<String> getAllTags() {
        boolean z;
        boolean z2;
        Stack<EditableDrawable> drawableStack = getDrawableStack();
        if (drawableStack == null || drawableStack.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            drawableStack = null;
        }
        if (drawableStack == null) {
            return null;
        }
        ArrayList<EditableDrawable> arrayList = new ArrayList();
        for (Object obj : drawableStack) {
            String str = ((EditableDrawable) obj).x;
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (EditableDrawable editableDrawable : arrayList) {
            String str2 = editableDrawable.x;
            Intrinsics.checkNotNullExpressionValue(str2, "getTag(...)");
            arrayList2.add(str2);
        }
        return arrayList2;
    }

    public final float getDefaultStickerSize() {
        return this.E;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (getOpType() == OperationStep.OperateType.INVALID) {
            GestureRecognizerView2.a simpleGestureListener = getSimpleGestureListener();
            if (simpleGestureListener != null) {
                return simpleGestureListener.f(f, f2, f3, f6);
            }
            return false;
        }
        if (u()) {
            setOpType(OperationStep.OperateType.MULTI_TOUCH);
            setClickEvent(false);
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        boolean z = false;
        if (getOpType() == OperationStep.OperateType.INVALID) {
            GestureRecognizerView2.a simpleGestureListener = getSimpleGestureListener();
            if (simpleGestureListener != null) {
                return simpleGestureListener.b(f, f2, f3, f6);
            }
            return false;
        }
        if (getOpType() == OperationStep.OperateType.MULTI_TOUCH && u()) {
            OperationStep focusDrawableOpStep = getFocusDrawableOpStep();
            if (focusDrawableOpStep != null && focusDrawableOpStep.a()) {
                z = true;
            }
            if (z) {
                getOpStack().d(getFocusDrawableOpStep());
            } else {
                Function0<Unit> onInvalid = getOnInvalid();
                if (onInvalid != null) {
                    onInvalid.invoke();
                }
            }
        }
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap;
        super.onDetachedFromWindow();
        rv5 drawableBuff = getDrawableBuff();
        if (drawableBuff != null && (bitmap = drawableBuff.f9644a) != null) {
            bitmap.recycle();
            drawableBuff.f9644a = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02b0, code lost:
        if (r0 == com.oplus.gallery.photoeditor.common.drawable.OperationStep.OperateType.STRETCH_SQUARE) goto L_0x02b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0200, code lost:
        if (r9 != null) goto L_0x021b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0219, code lost:
        if (r9 != null) goto L_0x021b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0222  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0240  */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onDown(android.view.MotionEvent r9) {
        /*
        // Method dump skipped, instructions count: 703
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView.onDown(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        EditableDrawable editableDrawable;
        EditableDrawable editableDrawable2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        B();
        canvas.clipRect(getCurringDrawingImageOutBound());
        if (!getShowCompareImage()) {
            canvas.save();
            canvas.concat(getImageTransformMatrix());
            int size = getDrawableStack().size();
            for (int i = 0; i < size; i++) {
                EditableDrawable editableDrawable3 = getDrawableStack().get(i);
                if (editableDrawable3 != null) {
                    if (getFocusDrawableOpStep() != null) {
                        OperationStep focusDrawableOpStep = getFocusDrawableOpStep();
                        if (focusDrawableOpStep != null) {
                            editableDrawable2 = focusDrawableOpStep.b;
                        } else {
                            editableDrawable2 = null;
                        }
                        if (Intrinsics.areEqual(editableDrawable3, editableDrawable2)) {
                        }
                    }
                    Matrix imageTransformMatrix = getImageTransformMatrix();
                    if (editableDrawable3.n) {
                        Stack<OperationStep> stack = editableDrawable3.k;
                        if (stack.size() > 0) {
                            editableDrawable3.b(canvas, imageTransformMatrix, stack.peek());
                        }
                    }
                }
            }
            OperationStep focusDrawableOpStep2 = getFocusDrawableOpStep();
            if (!(focusDrawableOpStep2 == null || (editableDrawable = focusDrawableOpStep2.b) == null)) {
                editableDrawable.b(canvas, getImageTransformMatrix(), getFocusDrawableOpStep());
            }
            canvas.restore();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        if (getOpType() == OperationStep.OperateType.INVALID) {
            super.onScroll(motionEvent, motionEvent2, f, f2);
            return true;
        } else if (getOpType() == OperationStep.OperateType.MULTI_TOUCH && u()) {
            return true;
        } else {
            getCurrTouchPoint().set(A(motionEvent2.getX(), motionEvent2.getY()));
            if (motionEvent2.getEventTime() - motionEvent2.getDownTime() > 100) {
                z = true;
            } else {
                z = false;
            }
            if (z && this.j) {
                super.onScroll(motionEvent, motionEvent2, f, f2);
            } else if (z && getFocusDrawableOpStep() == null) {
                super.onScroll(motionEvent, motionEvent2, f, f2);
            } else if (this.i) {
                if (z && s(getDownX(), getDownY(), motionEvent2.getX(), motionEvent2.getY())) {
                    setClickEvent(false);
                }
            } else if (getFocusDrawableOpStep() != null) {
                int i = a.f15034a[getOpType().ordinal()];
                if (i == 1) {
                    OperationStep.OperateType operateType = OperationStep.OperateType.TRANSLATE;
                    setOpType(operateType);
                    OperationStep focusDrawableOpStep = getFocusDrawableOpStep();
                    if (focusDrawableOpStep != null) {
                        focusDrawableOpStep.f14682a = operateType;
                    }
                } else if (i == 2) {
                    OperationStep.OperateType operateType2 = OperationStep.OperateType.TRANSLATE;
                    setOpType(operateType2);
                    OperationStep focusDrawableOpStep2 = getFocusDrawableOpStep();
                    if (focusDrawableOpStep2 != null) {
                        focusDrawableOpStep2.f14682a = operateType2;
                    }
                } else if (i != 3) {
                    kg8.b("StickerView", 5, "mOpType");
                } else {
                    int historySize = motionEvent2.getHistorySize();
                    for (int i2 = 0; i2 < historySize; i2++) {
                        getCurrTouchPoint().set(A(motionEvent2.getHistoricalX(i2), motionEvent2.getHistoricalY(i2)));
                        OperationStep focusDrawableOpStep3 = getFocusDrawableOpStep();
                        if (focusDrawableOpStep3 != null) {
                            focusDrawableOpStep3.H(getOpType(), getCurrTouchPoint(), getPreTouchPoint(), false);
                        }
                        getPreTouchPoint().set(A(motionEvent2.getHistoricalX(i2), motionEvent2.getHistoricalY(i2)));
                    }
                }
                getCurrTouchPoint().set(A(motionEvent2.getX(), motionEvent2.getY()));
                OperationStep focusDrawableOpStep4 = getFocusDrawableOpStep();
                if (focusDrawableOpStep4 != null) {
                    focusDrawableOpStep4.H(getOpType(), getCurrTouchPoint(), getPreTouchPoint(), false);
                }
                getPreTouchPoint().set(A(motionEvent2.getX(), motionEvent2.getY()));
                Function0<Unit> onInvalid = getOnInvalid();
                if (onInvalid != null) {
                    onInvalid.invoke();
                }
            }
            return true;
        }
    }

    public final void setDefaultStickerSize(float f) {
        this.E = f;
    }
}
