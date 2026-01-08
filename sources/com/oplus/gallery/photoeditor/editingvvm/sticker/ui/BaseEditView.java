package com.oplus.gallery.photoeditor.editingvvm.sticker.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.g9e;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.rv5;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: BaseEditView.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002ª\u0001J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\"\u0010%\u001a\u00020\u001e8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u001e8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\"\u0010-\u001a\u00020*8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u00020*8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u00107\u001a\u00020*8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\"\u0010>\u001a\u00020\b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020?8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\"\u0010R\u001a\u00020K8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\"\u0010e\u001a\u00020\u001e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bb\u0010 \u001a\u0004\bc\u0010\"\"\u0004\bd\u0010$R(\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00030f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010}\u001a\u0004\u0018\u00010v8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R)\u0010\u0001\u001a\u0004\u0018\u00010\u00038\u0004@\u0004X\u000e¢\u0006\u0016\n\u0004\b~\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R+\u0010\u0001\u001a\u0004\u0018\u00010\\8\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R2\u0010\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R,\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001¨\u0006«\u0001"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "Lcom/oplus/aiunit/vision/kge$a;", "Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep;", "Lcom/oplus/aiunit/vision/wk4;", "size", "", "setStrokeSize", "", "index", "setDrawableTypeIndex", "Landroid/graphics/drawable/Drawable;", "delIconDrawable", "setDelIcon", "rotateIconDrawable", "setRotateIcon", "stretchIconDrawable", "setStretchIcon", "d", "Landroid/graphics/drawable/Drawable;", "getDelIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setDelIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "e", "getRotateIconDrawable", "setRotateIconDrawable", "f", "getStretchIconDrawable", "setStretchIconDrawable", "", "g", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getDownX", "()F", "setDownX", "(F)V", "downX", "h", "getDownY", "setDownY", "downY", "", "i", "Z", "isClickEvent", "()Z", "setClickEvent", "(Z)V", "j", "isRotateScaleEvent", "setRotateScaleEvent", "k", "getShowCompareImage", "setShowCompareImage", "showCompareImage", "m", "I", "getTouchAreaWidth", "()I", "setTouchAreaWidth", "(I)V", "touchAreaWidth", "Landroid/graphics/PointF;", "o", "Landroid/graphics/PointF;", "getPreTouchPoint", "()Landroid/graphics/PointF;", "setPreTouchPoint", "(Landroid/graphics/PointF;)V", "preTouchPoint", "p", "getCurrTouchPoint", "setCurrTouchPoint", "currTouchPoint", "Landroid/graphics/Matrix;", "q", "Landroid/graphics/Matrix;", "getImageTransformMatrix", "()Landroid/graphics/Matrix;", "setImageTransformMatrix", "(Landroid/graphics/Matrix;)V", "imageTransformMatrix", "Landroid/graphics/RectF;", "r", "Landroid/graphics/RectF;", "getCurringDrawingImageOutBound", "()Landroid/graphics/RectF;", "setCurringDrawingImageOutBound", "(Landroid/graphics/RectF;)V", "curringDrawingImageOutBound", "Ljava/util/Stack;", "Lcom/oplus/gallery/photoeditor/common/drawable/EditableDrawable;", "t", "Ljava/util/Stack;", "getDrawableStack", "()Ljava/util/Stack;", "drawableStack", "v", "getOpIconWidth", "setOpIconWidth", "opIconWidth", "Lcom/oplus/aiunit/vision/kge;", "w", "Lcom/oplus/aiunit/vision/kge;", "getOpStack", "()Lcom/oplus/aiunit/vision/kge;", "setOpStack", "(Lcom/oplus/aiunit/vision/kge;)V", "opStack", "Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep$OperateType;", "x", "Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep$OperateType;", "getOpType", "()Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep$OperateType;", "setOpType", "(Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep$OperateType;)V", "opType", "Lcom/oplus/aiunit/vision/lbe;", "y", "Lcom/oplus/aiunit/vision/lbe;", "getStepChangeListener", "()Lcom/oplus/aiunit/vision/lbe;", "setStepChangeListener", "(Lcom/oplus/aiunit/vision/lbe;)V", "stepChangeListener", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep;", "getFocusDrawableOpStep", "()Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep;", "setFocusDrawableOpStep", "(Lcom/oplus/gallery/photoeditor/common/drawable/OperationStep;)V", "focusDrawableOpStep", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/gallery/photoeditor/common/drawable/EditableDrawable;", "getLastSelectedDrawable", "()Lcom/oplus/gallery/photoeditor/common/drawable/EditableDrawable;", "setLastSelectedDrawable", "(Lcom/oplus/gallery/photoeditor/common/drawable/EditableDrawable;)V", "lastSelectedDrawable", "Lcom/oplus/aiunit/vision/rv5;", "B", "Lcom/oplus/aiunit/vision/rv5;", "getDrawableBuff", "()Lcom/oplus/aiunit/vision/rv5;", "setDrawableBuff", "(Lcom/oplus/aiunit/vision/rv5;)V", "drawableBuff", "Lkotlin/Function0;", "C", "Lkotlin/jvm/functions/Function0;", "getOnInvalid", "()Lkotlin/jvm/functions/Function0;", "setOnInvalid", "(Lkotlin/jvm/functions/Function0;)V", "onInvalid", "Lcom/oplus/aiunit/vision/g9e;", "bufferChangeListener", "Lcom/oplus/aiunit/vision/g9e;", "getBufferChangeListener", "()Lcom/oplus/aiunit/vision/g9e;", "setBufferChangeListener", "(Lcom/oplus/aiunit/vision/g9e;)V", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView$a;", "onFocusStepChangeListener", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView$a;", "getOnFocusStepChangeListener", "()Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView$a;", "setOnFocusStepChangeListener", "(Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/BaseEditView$a;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class BaseEditView extends GestureRecognizerView2 implements kge.a<OperationStep> {
    public static final PointF D = new PointF(-1.0f, -1.0f);
    public EditableDrawable A;
    public rv5 B;
    public Function0<Unit> C;
    public Drawable d;
    public Drawable e;
    public Drawable f;
    public float g;
    public float h;
    public boolean j;
    public boolean k;
    public int m;
    public float v;
    public kge<OperationStep> w;
    public lbe y;
    public OperationStep z;
    public boolean i = true;
    public final int l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    public final AtomicInteger n = new AtomicInteger(0);
    public PointF o = new PointF();
    public PointF p = new PointF();
    public Matrix q = new Matrix();
    public RectF r = new RectF();
    public final Rect s = new Rect();
    public final Stack<EditableDrawable> t = new Stack<>();
    public EditableDrawable.DrawableType u = EditableDrawable.DrawableType.FREE_LINE;
    public OperationStep.OperateType x = OperationStep.OperateType.CREATE;

    /* compiled from: BaseEditView.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEditView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PointF pointF = D;
        this.g = pointF.x;
        this.h = pointF.y;
        kge<OperationStep> kge = new kge<>();
        this.w = kge;
        synchronized (kge) {
            kge.c = this;
        }
        this.m = getResources().getDimensionPixelOffset(R$dimen.picture3d_doodle_touch_area_width);
    }

    public final PointF A(float f, float f2) {
        PointF o = w90.o(this.q, f, f2);
        Intrinsics.checkNotNullExpressionValue(o, "unprojectionPoint(...)");
        return o;
    }

    public final void B() {
        RectF currentDrawingOutBound = getCurrentDrawingOutBound();
        int b = getAnimationProperties().b();
        int a2 = getAnimationProperties().a();
        boolean z = true;
        boolean z2 = !Intrinsics.areEqual(this.r, currentDrawingOutBound);
        Rect rect = this.s;
        if (rect.width() == b && rect.height() == a2) {
            z = false;
        }
        if (z || z2) {
            this.r.set(currentDrawingOutBound);
            rect.set(0, 0, b, a2);
            Matrix affine = getAnimationProperties().d.b().affine();
            if (affine == null) {
                affine = new Matrix();
            }
            this.q = affine;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r5, boolean r6, boolean r7) {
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
            r2 = 5
            com.oplus.aiunit.vision.al2.b(r0, r7, r1, r2)
            if (r5 != 0) goto L_0x0027
            java.lang.String r4 = "updateSelectedState, drawable is null!"
            com.oplus.aiunit.vision.kg8.G(r2, r1, r4)
            return
        L_0x0027:
            boolean r0 = r5.b
            if (r0 != r6) goto L_0x002c
            return
        L_0x002c:
            r5.x(r6)
            boolean r0 = r5.b
            r1 = 0
            r2 = 0
            if (r7 != 0) goto L_0x003f
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r7 = com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.DrawableType.FREE_LINE
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r3 = r5.h
            if (r3 == r7) goto L_0x003f
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable$DrawableType r7 = com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.DrawableType.PENCIL
            if (r3 != r7) goto L_0x006a
        L_0x003f:
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r7 = r4.A
            if (r7 == r5) goto L_0x005b
            if (r0 != 0) goto L_0x004e
            com.oplus.aiunit.vision.rv5 r7 = r4.B
            if (r7 == 0) goto L_0x006a
            boolean r7 = r7.a(r5)
            goto L_0x006b
        L_0x004e:
            r4.invalidate()
            com.oplus.aiunit.vision.rv5 r7 = r4.B
            if (r7 == 0) goto L_0x006a
            java.util.Stack<com.oplus.gallery.photoeditor.common.drawable.EditableDrawable> r0 = r4.t
            r7.b(r0, r2)
            goto L_0x006a
        L_0x005b:
            if (r0 != 0) goto L_0x006a
            com.oplus.aiunit.vision.rv5 r7 = r4.B
            if (r7 == 0) goto L_0x006a
            boolean r7 = r7.a(r5)
            r0 = 1
            if (r7 != r0) goto L_0x006a
            r7 = r0
            goto L_0x006b
        L_0x006a:
            r7 = r1
        L_0x006b:
            if (r7 == 0) goto L_0x0097
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r7 = r4.n     // Catch: all -> 0x0094
            int r7 = r7.get()     // Catch: all -> 0x0094
            if (r7 >= 0) goto L_0x007b
            java.util.concurrent.atomic.AtomicInteger r7 = r4.n     // Catch: all -> 0x0094
            r7.set(r1)     // Catch: all -> 0x0094
        L_0x007b:
            java.util.concurrent.atomic.AtomicInteger r7 = r4.n     // Catch: all -> 0x0094
            r7.getAndIncrement()     // Catch: all -> 0x0094
            monitor-exit(r4)
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r7 = r4.n     // Catch: all -> 0x0091
            int r7 = r7.get()     // Catch: all -> 0x0091
            if (r7 <= 0) goto L_0x008f
            java.util.concurrent.atomic.AtomicInteger r7 = r4.n     // Catch: all -> 0x0091
            r7.decrementAndGet()     // Catch: all -> 0x0091
        L_0x008f:
            monitor-exit(r4)
            goto L_0x0097
        L_0x0091:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L_0x0094:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L_0x0097:
            if (r6 == 0) goto L_0x009a
            goto L_0x009b
        L_0x009a:
            r5 = r2
        L_0x009b:
            r4.A = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView.C(com.oplus.gallery.photoeditor.common.drawable.EditableDrawable, boolean, boolean):void");
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (bi8.g0()) {
            kg8.b("BaseEditView", 5, "onScaleRotate, angle = " + f3 + ", scale = " + f6);
        }
        if (this.x == OperationStep.OperateType.INVALID) {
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
            Intrinsics.checkNotNullParameter(operationStep2, "step");
            int indexOf = this.t.indexOf(operationStep2.b);
            if (bi8.g0()) {
                kg8.b("BaseEditView", 5, "onOpStackChange, isForward = " + z + ", step = " + operationStep2 + ", index = " + indexOf);
            }
            if (indexOf >= 0) {
                v(operationStep2, z, indexOf);
            } else {
                this.t.push(operationStep2.b);
                if (operationStep2.b.p()) {
                    operationStep2.b.v(operationStep2);
                }
                EditableDrawable editableDrawable = operationStep2.b;
                if (!editableDrawable.b && (rv5 = this.B) != null) {
                    boolean z2 = true;
                    if (!rv5.a(editableDrawable)) {
                        z2 = false;
                    }
                    if (z2) {
                        synchronized (this) {
                            if (this.n.get() < 0) {
                                this.n.set(0);
                            }
                            this.n.getAndIncrement();
                            synchronized (this) {
                                if (this.n.get() > 0) {
                                    this.n.decrementAndGet();
                                }
                            }
                        }
                    }
                }
            }
            Function0<Unit> function0 = this.C;
            if (function0 != null) {
                function0.invoke();
            }
            lbe lbe = this.y;
            if (lbe != null) {
                lbe.b(this.w.b(), this.w.a());
            }
        }
    }

    public final g9e getBufferChangeListener() {
        return null;
    }

    public final PointF getCurrTouchPoint() {
        return this.p;
    }

    public final RectF getCurringDrawingImageOutBound() {
        return this.r;
    }

    public final Drawable getDelIconDrawable() {
        return this.d;
    }

    public final float getDownX() {
        return this.g;
    }

    public final float getDownY() {
        return this.h;
    }

    public final rv5 getDrawableBuff() {
        return this.B;
    }

    public final Stack<EditableDrawable> getDrawableStack() {
        return this.t;
    }

    public final OperationStep getFocusDrawableOpStep() {
        return this.z;
    }

    public final Matrix getImageTransformMatrix() {
        return this.q;
    }

    public final EditableDrawable getLastSelectedDrawable() {
        return this.A;
    }

    public final a getOnFocusStepChangeListener() {
        return null;
    }

    public final Function0<Unit> getOnInvalid() {
        return this.C;
    }

    public final float getOpIconWidth() {
        return this.v;
    }

    public final kge<OperationStep> getOpStack() {
        return this.w;
    }

    public final OperationStep.OperateType getOpType() {
        return this.x;
    }

    public final PointF getPreTouchPoint() {
        return this.o;
    }

    public final Drawable getRotateIconDrawable() {
        return this.e;
    }

    public final boolean getShowCompareImage() {
        return this.k;
    }

    public final lbe getStepChangeListener() {
        return this.y;
    }

    public final Drawable getStretchIconDrawable() {
        return this.f;
    }

    public final int getTouchAreaWidth() {
        return this.m;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public synchronized boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        EditableDrawable editableDrawable;
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (bi8.g0()) {
            kg8.b("BaseEditView", 5, "onScaleRotateBegin, angle = " + f3 + ", onScaleRotateBegin ContentScale = " + f6 + ", mIsClickEvent = " + this.i + ", mCurrTouchPoint = " + this.p + ", mPreTouchPoint = " + this.o + ", mFocusDrawableOpStep = " + this.z);
        }
        OperationStep.OperateType operateType = this.x;
        boolean z = true;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.j = true;
        OperationStep operationStep = this.z;
        if (operationStep != null) {
            operationStep.H(operateType, this.p, this.o, true);
            if (!this.i) {
                OperationStep.OperateType operateType2 = this.x;
                if (operateType2 == OperationStep.OperateType.CREATE) {
                    OperationStep operationStep2 = this.z;
                    if (operationStep2 != null) {
                        editableDrawable = operationStep2.b;
                    } else {
                        editableDrawable = null;
                    }
                    C(editableDrawable, true, false);
                } else if (operateType2 == OperationStep.OperateType.OUT_BOUNDS) {
                    t();
                    return true;
                }
                OperationStep operationStep3 = this.z;
                if (operationStep3 == null || !operationStep3.a()) {
                    z = false;
                }
                if (z) {
                    this.w.d(this.z);
                } else {
                    Function0<Unit> function0 = this.C;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                this.x = OperationStep.OperateType.MULTI_TOUCH;
            } else {
                t();
            }
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // android.view.View
    public final boolean isDirty() {
        return !this.t.empty();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        kg8.b("BaseEditView", 5, "onScaleRotateEnd, angle = " + f3 + ", scale = " + f6);
        if (this.x == OperationStep.OperateType.INVALID) {
            return true;
        }
        this.j = false;
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x006f, code lost:
        if (r1 == com.oplus.gallery.photoeditor.common.drawable.OperationStep.OperateType.STRETCH) goto L_0x0071;
     */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean n(android.view.MotionEvent r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: all -> 0x0092
            float r0 = r6.getX()     // Catch: all -> 0x0092
            float r1 = r6.getY()     // Catch: all -> 0x0092
            android.graphics.PointF r2 = r5.p     // Catch: all -> 0x0092
            android.graphics.PointF r3 = r5.A(r0, r1)     // Catch: all -> 0x0092
            r2.set(r3)     // Catch: all -> 0x0092
            boolean r2 = r5.i     // Catch: all -> 0x0092
            if (r2 == 0) goto L_0x001f
            r5.w(r0, r1)     // Catch: all -> 0x0092
            goto L_0x0022
        L_0x001f:
            r5.x()     // Catch: all -> 0x0092
        L_0x0022:
            android.graphics.PointF r0 = r5.p     // Catch: all -> 0x0092
            android.graphics.PointF r1 = com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView.D     // Catch: all -> 0x0092
            r0.set(r1)     // Catch: all -> 0x0092
            android.graphics.PointF r0 = r5.o     // Catch: all -> 0x0092
            r0.set(r1)     // Catch: all -> 0x0092
            com.oplus.gallery.photoeditor.common.drawable.OperationStep r0 = r5.z     // Catch: all -> 0x0092
            r1 = 0
            if (r0 == 0) goto L_0x0036
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r2 = r0.b     // Catch: all -> 0x0092
            goto L_0x0037
        L_0x0036:
            r2 = r1
        L_0x0037:
            r3 = 1
            if (r2 == 0) goto L_0x0078
            r2 = 0
            if (r0 == 0) goto L_0x0047
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r4 = r0.b     // Catch: all -> 0x0092
            if (r4 == 0) goto L_0x0047
            boolean r4 = r4.s     // Catch: all -> 0x0092
            if (r4 != r3) goto L_0x0047
            r4 = r3
            goto L_0x0048
        L_0x0047:
            r4 = r2
        L_0x0048:
            if (r4 == 0) goto L_0x0078
            if (r0 == 0) goto L_0x004f
            com.oplus.gallery.photoeditor.common.drawable.EditableDrawable r4 = r0.b     // Catch: all -> 0x0092
            goto L_0x0050
        L_0x004f:
            r4 = r1
        L_0x0050:
            if (r4 != 0) goto L_0x0053
            goto L_0x0055
        L_0x0053:
            r4.s = r2     // Catch: all -> 0x0092
        L_0x0055:
            if (r0 == 0) goto L_0x005a
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r2 = r0.f14682a     // Catch: all -> 0x0092
            goto L_0x005b
        L_0x005a:
            r2 = r1
        L_0x005b:
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r4 = com.oplus.gallery.photoeditor.common.drawable.OperationStep.OperateType.DELETE     // Catch: all -> 0x0092
            if (r2 == r4) goto L_0x0071
            if (r0 == 0) goto L_0x0064
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r2 = r0.f14682a     // Catch: all -> 0x0092
            goto L_0x0065
        L_0x0064:
            r2 = r1
        L_0x0065:
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r4 = com.oplus.gallery.photoeditor.common.drawable.OperationStep.OperateType.ROTATE     // Catch: all -> 0x0092
            if (r2 == r4) goto L_0x0071
            if (r0 == 0) goto L_0x006d
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r1 = r0.f14682a     // Catch: all -> 0x0092
        L_0x006d:
            com.oplus.gallery.photoeditor.common.drawable.OperationStep$OperateType r0 = com.oplus.gallery.photoeditor.common.drawable.OperationStep.OperateType.STRETCH     // Catch: all -> 0x0092
            if (r1 != r0) goto L_0x0078
        L_0x0071:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.C     // Catch: all -> 0x0092
            if (r0 == 0) goto L_0x0078
            r0.invoke()     // Catch: all -> 0x0092
        L_0x0078:
            monitor-enter(r5)     // Catch: all -> 0x0092
            java.util.concurrent.atomic.AtomicInteger r0 = r5.n     // Catch: all -> 0x008f
            int r0 = r0.get()     // Catch: all -> 0x008f
            if (r0 <= 0) goto L_0x0086
            java.util.concurrent.atomic.AtomicInteger r0 = r5.n     // Catch: all -> 0x008f
            r0.decrementAndGet()     // Catch: all -> 0x008f
        L_0x0086:
            monitor-exit(r5)     // Catch: all -> 0x0092
            r5.invalidate()     // Catch: all -> 0x0092
            super.n(r6)     // Catch: all -> 0x0092
            monitor-exit(r5)
            return r3
        L_0x008f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: all -> 0x0092
            throw r6     // Catch: all -> 0x0092
        L_0x0092:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.ui.BaseEditView.n(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2
    public final void r(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
        Intrinsics.checkNotNullParameter(mth, "properties");
        B();
        RectF a2 = mth.e.a();
        kg8.b("BaseEditView", 5, "onAnimationPropertySet rect = " + a2);
        if (a2.isEmpty()) {
            int b = mth.b();
            int a3 = mth.a();
            if (b == 0 && a3 == 0) {
                kg8.G(5, "BaseEditView", "setGestureAnimator, buffer size is (0, 0), reject and wait for next notify");
            } else if (this.B == null && b > 0 && a3 > 0) {
                this.B = new rv5(b, a3, getAnimationProperties().c.b());
            }
        } else {
            int width = (int) a2.width();
            int height = (int) a2.height();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "setGestureAnimator, use finalDrawingOutBound size(%d, %d) as drawable buffer size", Arrays.copyOf(new Object[]{Integer.valueOf(width), Integer.valueOf(height)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.b("BaseEditView", 5, format);
            if (this.B == null && width > 0 && height > 0) {
                this.B = new rv5(width, height, getAnimationProperties().c.b());
            }
        }
    }

    public final boolean s(float f, float f2, float f3, float f4) {
        float abs = (float) Math.abs((double) (f4 - f2));
        int i = this.l;
        if (((float) Math.abs((double) (f3 - f))) > ((float) i) || abs > ((float) i)) {
            return true;
        }
        return false;
    }

    public final void setClickEvent(boolean z) {
        this.i = z;
    }

    public final void setCurrTouchPoint(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.p = pointF;
    }

    public final void setCurringDrawingImageOutBound(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.r = rectF;
    }

    public final void setDelIcon(Drawable drawable) {
        this.d = drawable;
    }

    public final void setDelIconDrawable(Drawable drawable) {
        this.d = drawable;
    }

    public final void setDownX(float f) {
        this.g = f;
    }

    public final void setDownY(float f) {
        this.h = f;
    }

    public final void setDrawableBuff(rv5 rv5) {
        this.B = rv5;
    }

    public final void setDrawableTypeIndex(int i) {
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
        if (this.u != drawableType) {
            this.u = drawableType;
        }
    }

    public final void setFocusDrawableOpStep(OperationStep operationStep) {
        this.z = operationStep;
    }

    public final void setImageTransformMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.q = matrix;
    }

    public final void setLastSelectedDrawable(EditableDrawable editableDrawable) {
        this.A = editableDrawable;
    }

    public final void setOnInvalid(Function0<Unit> function0) {
        this.C = function0;
    }

    public final void setOpIconWidth(float f) {
        this.v = f;
    }

    public final void setOpStack(kge<OperationStep> kge) {
        Intrinsics.checkNotNullParameter(kge, "<set-?>");
        this.w = kge;
    }

    public final void setOpType(OperationStep.OperateType operateType) {
        Intrinsics.checkNotNullParameter(operateType, "<set-?>");
        this.x = operateType;
    }

    public final void setPreTouchPoint(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.o = pointF;
    }

    public final void setRotateIcon(Drawable drawable) {
        this.e = drawable;
    }

    public final void setRotateIconDrawable(Drawable drawable) {
        this.e = drawable;
    }

    public final void setRotateScaleEvent(boolean z) {
        this.j = z;
    }

    public final void setShowCompareImage(boolean z) {
        this.k = z;
    }

    public final void setStepChangeListener(lbe lbe) {
        this.y = lbe;
    }

    public final void setStretchIcon(Drawable drawable) {
        this.f = drawable;
    }

    public final void setStretchIconDrawable(Drawable drawable) {
        this.f = drawable;
    }

    public final synchronized void setStrokeSize(wk4 wk4) {
        EditableDrawable editableDrawable;
        if (u()) {
            OperationStep operationStep = this.z;
            if (!(operationStep == null || (editableDrawable = operationStep.b) == null)) {
                editableDrawable.y(wk4, this.q);
            }
            OperationStep operationStep2 = this.z;
            if (operationStep2 != null) {
                OperationStep.OperateType operateType = OperationStep.OperateType.UPDATE_STROKE_WIDTH;
                PointF pointF = D;
                operationStep2.H(operateType, pointF, pointF, false);
            }
            Function0<Unit> function0 = this.C;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setTouchAreaWidth(int i) {
        this.m = i;
    }

    public final void t() {
        EditableDrawable editableDrawable;
        OperationStep operationStep = this.z;
        if (operationStep != null) {
            if (operationStep != null) {
                editableDrawable = operationStep.b;
            } else {
                editableDrawable = null;
            }
            C(editableDrawable, false, true);
            this.A = null;
            this.z = null;
        }
    }

    public final boolean u() {
        OperationStep operationStep = this.z;
        if (operationStep == null || !operationStep.b.b) {
            return false;
        }
        return true;
    }

    public final void v(OperationStep operationStep, boolean z, int i) {
        Stack<EditableDrawable> stack = this.t;
        EditableDrawable editableDrawable = null;
        if (z) {
            OperationStep.OperateType operateType = operationStep.f14682a;
            if (operateType == OperationStep.OperateType.DELETE || operateType == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(i);
                OperationStep operationStep2 = this.z;
                if (operationStep2 != null) {
                    EditableDrawable editableDrawable2 = operationStep2.b;
                    if (editableDrawable2 != null) {
                        editableDrawable2.x(false);
                    }
                    this.z = null;
                }
                editableDrawable = operationStep.b;
            } else {
                stack.get(i).v(operationStep);
            }
        } else {
            OperationStep.OperateType operateType2 = operationStep.f14682a;
            if (operateType2 == OperationStep.OperateType.DELETE || operateType2 == OperationStep.OperateType.FORCE_DELETE) {
                stack.remove(i);
                OperationStep operationStep3 = this.z;
                if (operationStep3 != null) {
                    EditableDrawable editableDrawable3 = operationStep3.b;
                    if (editableDrawable3 != null) {
                        editableDrawable3.x(false);
                    }
                    this.z = null;
                }
            } else {
                EditableDrawable editableDrawable4 = stack.get(i);
                OperationStep t = editableDrawable4.t();
                if (t != null && Intrinsics.areEqual(t, this.z)) {
                    t();
                }
                if (editableDrawable4.p()) {
                    stack.remove(i);
                }
            }
            editableDrawable = operationStep.b;
        }
        if (!operationStep.b.b) {
            invalidate();
            rv5 rv5 = this.B;
            if (rv5 != null) {
                rv5.b(stack, editableDrawable);
            }
        }
    }

    public final void w(float f, float f2) {
        int search;
        EditableDrawable editableDrawable;
        OperationStep.OperateType operateType = this.x;
        if (operateType == OperationStep.OperateType.DELETE) {
            OperationStep operationStep = this.z;
            if (operationStep != null) {
                kge<OperationStep> kge = this.w;
                synchronized (kge) {
                    search = kge.f6302a.search(operationStep);
                }
                if (bi8.g0()) {
                    mq.b("onUp, search in mOpStack, result = ", search, "BaseEditView", 5);
                }
                OperationStep operationStep2 = this.z;
                EditableDrawable editableDrawable2 = null;
                if (operationStep2 != null) {
                    editableDrawable = operationStep2.b;
                } else {
                    editableDrawable = null;
                }
                OperationStep operationStep3 = new OperationStep(editableDrawable, this.x);
                if (operationStep3.a()) {
                    OperationStep operationStep4 = this.z;
                    if (operationStep4 != null) {
                        editableDrawable2 = operationStep4.b;
                    }
                    C(editableDrawable2, false, false);
                    this.w.c(operationStep3);
                    return;
                }
                t();
                Function0<Unit> function0 = this.C;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        } else if (operateType == OperationStep.OperateType.PRESELECTION) {
            OperationStep operationStep5 = this.z;
            if (operationStep5 != null) {
                C(operationStep5.b, true, true);
                Function0<Unit> function02 = this.C;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        } else if (operateType == OperationStep.OperateType.CREATE) {
            OperationStep operationStep6 = this.z;
            if (operationStep6 != null) {
                if (s(this.g, this.h, f, f2)) {
                    operationStep6.H(this.x, this.p, this.o, true);
                    C(operationStep6.b, true, false);
                    if (operationStep6.a()) {
                        this.w.d(operationStep6);
                        return;
                    }
                    Function0<Unit> function03 = this.C;
                    if (function03 != null) {
                        function03.invoke();
                        return;
                    }
                    return;
                }
                t();
                Function0<Unit> function04 = this.C;
                if (function04 != null) {
                    function04.invoke();
                }
            }
        } else if (operateType == OperationStep.OperateType.TRANSLATE) {
            OperationStep operationStep7 = this.z;
            if (operationStep7 != null) {
                C(operationStep7.b, true, false);
            }
        } else if (bi8.g0()) {
            kg8.b("BaseEditView", 5, "onUp, unHandle event, mOpType = " + this.x + ", mFocusDrawableOpStep = " + this.z);
        }
    }

    public final void x() {
        EditableDrawable.DrawableType drawableType;
        OperationStep.OperateType operateType = this.x;
        EditableDrawable editableDrawable = null;
        if (operateType == OperationStep.OperateType.PRESELECTION) {
            this.z = null;
            return;
        }
        OperationStep operationStep = this.z;
        if (operationStep != null) {
            if (operateType == OperationStep.OperateType.CREATE) {
                PointF pointF = this.p;
                EditableDrawable editableDrawable2 = operationStep.b;
                if (editableDrawable2 != null && ((drawableType = editableDrawable2.h) == EditableDrawable.DrawableType.FREE_LINE || drawableType == EditableDrawable.DrawableType.PENCIL)) {
                    operationStep.A(pointF);
                    editableDrawable2.B(operationStep.f14682a, operationStep.c, operationStep.k(), operationStep.f());
                }
                OperationStep operationStep2 = this.z;
                if (operationStep2 != null) {
                    editableDrawable = operationStep2.b;
                }
                C(editableDrawable, true, false);
            }
            OperationStep.OperateType operateType2 = this.x;
            if (operateType2 != OperationStep.OperateType.MULTI_TOUCH) {
                operationStep.H(operateType2, this.p, this.o, true);
                if (operationStep.a()) {
                    this.w.d(operationStep);
                    return;
                }
                Function0<Unit> function0 = this.C;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final Bitmap y(Bitmap bitmap) {
        Bitmap bitmap2;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (!bitmap.isMutable()) {
            bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            bitmap2 = bitmap;
        }
        Intrinsics.checkNotNull(bitmap2);
        Canvas canvas = new Canvas(bitmap2);
        canvas.save();
        Stack<EditableDrawable> stack = this.t;
        int size = stack.size();
        for (int i = 0; i < size; i++) {
            stack.get(i).d(canvas, false);
        }
        canvas.restore();
        if (!Intrinsics.areEqual(bitmap2, bitmap)) {
            bitmap.recycle();
        }
        return bitmap2;
    }

    public final EditableDrawable z(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "currPoint");
        Stack<EditableDrawable> stack = this.t;
        EditableDrawable editableDrawable = null;
        boolean z = false;
        for (int size = stack.size() - 1; -1 < size; size--) {
            EditableDrawable editableDrawable2 = stack.get(size);
            if (editableDrawable2 != null) {
                if (bi8.g0()) {
                    kg8.b("BaseEditView", 5, "touchOnEditableDrawableEdge, currPoint = " + pointF + ", found = " + z + ", editableDrawable = " + editableDrawable2.r());
                }
                if (!z && (z = editableDrawable2.s(pointF, editableDrawable2.m(), editableDrawable2.j()))) {
                    editableDrawable = editableDrawable2;
                }
            }
        }
        return editableDrawable;
    }

    public final void setBufferChangeListener(g9e g9e) {
    }

    public final void setOnFocusStepChangeListener(a aVar) {
    }
}
