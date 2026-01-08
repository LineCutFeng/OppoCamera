package com.oplus.gallery.pictureeditorpage.app.sticker.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nok;
import com.oplus.aiunit.vision.rv5;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.w9l;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: StickerView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/sticker/ui/StickerView;", "Lcom/oplus/gallery/pictureeditorpage/app/sticker/ui/BaseEditView;", "", "Lcom/oplus/gallery/photoeditor/common/drawable/EditableDrawable$DrawableType;", "getCurrentSelectedItemType", "", "", "getAllTags", "", ExifInterface.LONGITUDE_EAST, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getDefaultStickerSize", "()F", "setDefaultStickerSize", "(F)V", "defaultStickerSize", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerView.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/ui/StickerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,505:1\n1#2:506\n766#3:507\n857#3,2:508\n1855#3,2:510\n*S KotlinDebug\n*F\n+ 1 StickerView.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/ui/StickerView\n*L\n456#1:507\n456#1:508,2\n458#1:510,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerView extends BaseEditView {
    public static final /* synthetic */ int G = 0;
    public float E;
    public float F;

    /* compiled from: StickerView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15316a;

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
            f15316a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerView(Context context, float f) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.E = f;
    }

    public final void B() {
        this.F = this.E / 2.0f;
        float[] fArr = new float[9];
        this.s.getValues(fArr);
        float f = fArr[0];
        if (Float.compare(f, 0.0f) == 0) {
            kg8.o("StickerView", "calculateDefaultSize,scale is zero,please check.", null);
            return;
        }
        this.F *= ((float) 1) / f;
    }

    public final void C(Drawable drawable, String str, RectF rectF) {
        float f;
        float f2;
        EditableDrawable editableDrawable;
        boolean z;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        StringBuilder sb = new StringBuilder("createAndFocusStickerDrawable:");
        RectF rectF2 = this.t;
        sb.append(rectF2);
        kg8.e("StickerView", sb.toString(), null);
        this.y = OperationStep.OperateType.CREATE;
        Context context = getContext();
        wk4 wk4 = new wk4(((float) getResources().getInteger(R$integer.picture3d_pm_sticker_default_size_value)) / ((float) getResources().getInteger(R$integer.picture3d_pm_sticker_default_max_progress)));
        Matrix matrix = this.s;
        w9l w9l = new w9l(context, matrix, drawable, wk4);
        w9l.m = new nok(this);
        w9l.t = this.f;
        w9l.u = this.g;
        w9l.v = this.h;
        w9l.x = str;
        Intrinsics.checkNotNullExpressionValue(rectF2, "mCurringDrawingImageOutBound");
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        if (rectF != null && rectF2.height() > rectF.height()) {
            centerY = rectF.centerY();
        }
        z();
        B();
        PointF y = y(centerX, centerY);
        PointF y2 = y(rectF2.right, rectF2.bottom);
        Stack<EditableDrawable> stack = this.v;
        if (stack != null && !stack.isEmpty()) {
            float coerceAtMost = RangesKt.coerceAtMost(rectF2.right - centerX, rectF2.bottom - centerY) / ((float) 6);
            while (true) {
                float f3 = y.x;
                float f4 = this.E / 2.0f;
                if (f3 + f4 >= y2.x || f4 + y.y >= y2.y) {
                    break;
                }
                Intrinsics.checkNotNull(y);
                Iterator<EditableDrawable> it = stack.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        editableDrawable = null;
                        break;
                    }
                    editableDrawable = it.next();
                    PointF m = editableDrawable.m();
                    PointF j = editableDrawable.j();
                    PointF pointF = new PointF((m.x + j.x) / 2.0f, (m.y + j.y) / 2.0f);
                    PointF G2 = editableDrawable.r().G(y.x, y.y);
                    Intrinsics.checkNotNullExpressionValue(G2, "unprojection(...)");
                    if (Math.abs(G2.x - pointF.x) >= 0.01f || Math.abs(G2.y - pointF.y) >= 0.01f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        break;
                    }
                }
                if (editableDrawable == null) {
                    break;
                }
                y.offset(coerceAtMost, coerceAtMost);
            }
        }
        Intrinsics.checkNotNull(y);
        w90.p((float) this.o, matrix);
        PointF pointF2 = new PointF(y.x, y.y);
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
        PointF pointF3 = new PointF(y.x, y.y);
        pointF3.offset(f5, f2);
        OperationStep r = w9l.r();
        this.A = r;
        r.x(f);
        this.A.C(pointF2);
        this.A.H(this.y, pointF3, pointF2, true);
        this.A.b.x(true);
        this.x.d(this.A);
        r();
    }

    public final void D() {
        OperationStep operationStep;
        if (this.y != OperationStep.OperateType.PRESELECTION && (operationStep = this.A) != null) {
            float f = operationStep.s;
            OperationStep operationStep2 = new OperationStep(this.A.b, this.y);
            operationStep2.x(f);
            this.A = operationStep2;
            operationStep2.x(f);
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        int i;
        boolean z;
        boolean z2;
        OperationStep.OperateType operateType = this.y;
        if (operateType == null) {
            i = -1;
        } else {
            i = a.f15316a[operateType.ordinal()];
        }
        if (i == 4) {
            GestureRecognizerView.b bVar = this.d;
            if (bVar != null) {
                return bVar.b(f, f2, f3, f6, kdj);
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
            this.m = true;
            this.l = false;
            D();
            OperationStep operationStep = this.A;
            if (operationStep == null) {
                return false;
            }
            operationStep.w(f3, f6);
            r();
            return true;
        }
    }

    public final List<String> getAllTags() {
        boolean z;
        boolean z2;
        Stack<EditableDrawable> stack = this.v;
        if (stack == null || stack.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            stack = null;
        }
        if (stack == null) {
            return null;
        }
        ArrayList<EditableDrawable> arrayList = new ArrayList();
        for (Object obj : stack) {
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

    @Override // com.oplus.gallery.pictureeditorpage.app.sticker.ui.BaseEditView
    public EditableDrawable.DrawableType getCurrentSelectedItemType() {
        return this.w;
    }

    public final float getDefaultStickerSize() {
        return this.E;
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        boolean z;
        if (this.y == OperationStep.OperateType.INVALID) {
            GestureRecognizerView.b bVar = this.d;
            if (bVar != null) {
                return bVar.f(f, f2, f3, f6);
            }
            return false;
        }
        OperationStep operationStep = this.A;
        if (operationStep == null || !operationStep.b.b) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.y = OperationStep.OperateType.MULTI_TOUCH;
            this.l = false;
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.sticker.ui.BaseEditView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        boolean z;
        OperationStep.OperateType operateType = this.y;
        boolean z2 = false;
        if (operateType == OperationStep.OperateType.INVALID) {
            GestureRecognizerView.b bVar = this.d;
            if (bVar != null) {
                return bVar.a();
            }
            return false;
        }
        if (operateType == OperationStep.OperateType.MULTI_TOUCH) {
            OperationStep operationStep = this.A;
            if (operationStep == null || !operationStep.b.b) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (operationStep != null && operationStep.a()) {
                    z2 = true;
                }
                if (z2) {
                    this.x.d(this.A);
                } else {
                    r();
                }
            }
        }
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap;
        super.onDetachedFromWindow();
        rv5 rv5 = this.C;
        if (rv5 != null && (bitmap = rv5.f9644a) != null) {
            bitmap.recycle();
            rv5.f9644a = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ec  */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onDown(android.view.MotionEvent r9) {
        /*
        // Method dump skipped, instructions count: 474
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView.onDown(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
        OperationStep operationStep;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        z();
        canvas.clipRect(this.t);
        canvas.save();
        Matrix matrix = this.s;
        canvas.concat(matrix);
        Stack<EditableDrawable> stack = this.v;
        int size = stack.size();
        for (int i = 0; i < size; i++) {
            EditableDrawable editableDrawable = stack.get(i);
            if (editableDrawable != null && (((operationStep = this.A) == null || !Intrinsics.areEqual(editableDrawable, operationStep.b)) && editableDrawable.n)) {
                Stack<OperationStep> stack2 = editableDrawable.k;
                if (stack2.size() > 0) {
                    editableDrawable.b(canvas, matrix, stack2.peek());
                }
            }
        }
        OperationStep operationStep2 = this.A;
        if (operationStep2 != null) {
            operationStep2.b.b(canvas, matrix, operationStep2);
        }
        canvas.restore();
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0116 A[Catch: all -> 0x01dd, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x001f, B:8:0x006f, B:10:0x0076, B:13:0x007b, B:15:0x0080, B:17:0x0084, B:24:0x0091, B:28:0x00ac, B:30:0x00b2, B:32:0x00dd, B:34:0x00e1, B:36:0x00e8, B:38:0x00ec, B:39:0x00f1, B:42:0x00f7, B:50:0x0116, B:51:0x011a, B:53:0x011e, B:55:0x0124, B:56:0x0155, B:59:0x015b, B:65:0x016b, B:66:0x0173, B:68:0x017a, B:69:0x01aa, B:70:0x01b3, B:71:0x01bb), top: B:76:0x000b }] */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean onScroll(android.view.MotionEvent r18, android.view.MotionEvent r19, float r20, float r21) {
        /*
        // Method dump skipped, instructions count: 480
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    public final void setDefaultStickerSize(float f) {
        this.E = f;
    }
}
