package com.oplus.gallery.photoeditor.editingvvm.border.caption;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h92;
import com.oplus.aiunit.vision.hqk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.r43;
import com.oplus.aiunit.vision.vp1;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.common.drawable.d;
import com.oplus.gallery.photoeditor.common.drawable.e;
import com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionTextView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00052\u00020\u0006J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/border/caption/CaptionTextView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "Lcom/oplus/aiunit/vision/kge$a;", "Lcom/oplus/gallery/photoeditor/common/drawable/e;", "Lcom/oplus/gallery/photoeditor/common/drawable/d$a;", "", "Lcom/oplus/aiunit/vision/hqk$a;", "Landroid/graphics/drawable/Drawable;", "icon", "", "setIcons", "", "size", "setOpIconSize", "Lkotlin/Function0;", "s", "Lkotlin/jvm/functions/Function0;", "getOnInvalid", "()Lkotlin/jvm/functions/Function0;", "setOnInvalid", "(Lkotlin/jvm/functions/Function0;)V", "onInvalid", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCaptionTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionTextView.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/caption/CaptionTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,327:1\n1#2:328\n30#3,7:329\n30#3,7:336\n30#3,7:343\n*S KotlinDebug\n*F\n+ 1 CaptionTextView.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/caption/CaptionTextView\n*L\n162#1:329,7\n262#1:336,7\n279#1:343,7\n*E\n"})
/* loaded from: classes10.dex */
public final class CaptionTextView extends GestureRecognizerView2 implements kge.a<e>, d.a, hqk.a {
    public static final /* synthetic */ int t;
    public final h92 d;
    public e g;
    public e h;
    public Drawable j;
    public r43 n;
    public float o;
    public Function0<Unit> s;
    public boolean e = true;
    public OperationStep.OperateType f = OperationStep.OperateType.CREATE;
    public final Matrix i = new Matrix();
    public final PointF k = new PointF();
    public final PointF l = new PointF();
    public final PointF m = new PointF();
    public final PointF p = new PointF(-1.0f, -1.0f);
    public String q = "";
    public float r = Float.NaN;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionTextView(BaseActivity baseActivity, h92 h92) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(h92, "captionConfig");
        this.d = h92;
    }

    public static /* synthetic */ void t(CaptionTextView captionTextView, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        captionTextView.s(null, z);
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public final void e(String str) {
        if (str == null) {
            str = "";
        }
        this.q = str;
        t(this, false, 3);
    }

    @Override // com.oplus.aiunit.vision.kge.a
    public final /* bridge */ /* synthetic */ void f(e eVar, boolean z) {
    }

    public final Function0<Unit> getOnInvalid() {
        return this.s;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void h() {
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void l(e eVar) {
        EditableDrawable editableDrawable;
        e eVar2 = this.g;
        if (eVar2 != null) {
            eVar2.u = "";
        }
        if (eVar2 != null) {
            editableDrawable = eVar2.b;
        } else {
            editableDrawable = null;
        }
        if (editableDrawable != null) {
            editableDrawable.x(false);
        }
        this.g = null;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        EditableDrawable editableDrawable;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        OperationStep.OperateType operateType = this.f;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        if (operateType == OperationStep.OperateType.TRANSLATE) {
            e eVar = this.g;
            if (eVar != null) {
                editableDrawable = eVar.b;
            } else {
                editableDrawable = null;
            }
            if (editableDrawable != null) {
                editableDrawable.x(true);
            }
        }
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        OperationStep.OperateType operateType;
        EditableDrawable editableDrawable;
        EditableDrawable editableDrawable2;
        EditableDrawable editableDrawable3;
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (getAnimationProperties().f.a()) {
            this.f = OperationStep.OperateType.INVALID;
            return true;
        }
        boolean contains = getCurrentDrawingOutBound().contains(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.l;
        PointF pointF2 = this.k;
        EditableDrawable editableDrawable4 = null;
        if (!contains) {
            PointF pointF3 = this.p;
            pointF2.set(pointF3);
            pointF.set(pointF3);
            this.f = OperationStep.OperateType.INVALID;
            kg8.e("CaptionTextView", "[onDown], out of image outBound. x = " + motionEvent.getX() + ", y = " + motionEvent.getY() + ", outBound = " + getCurrentDrawingOutBound(), null);
            return true;
        }
        this.r = motionEvent.getX();
        pointF2.set(this.r, motionEvent.getY());
        pointF.set(pointF2);
        e eVar = this.g;
        if (eVar == null) {
            operateType = OperationStep.OperateType.CREATE;
        } else if (eVar.q(pointF2.x, pointF2.y, this.o)) {
            operateType = OperationStep.OperateType.DELETE;
        } else if (eVar.b.o(pointF2)) {
            operateType = OperationStep.OperateType.TRANSLATE;
        } else {
            operateType = OperationStep.OperateType.OUT_BOUNDS;
        }
        this.f = operateType;
        boolean z = false;
        if (operateType == OperationStep.OperateType.CREATE) {
            if (this.h == null) {
                t(this, false, 3);
            } else {
                e eVar2 = this.g;
                if (eVar2 != null) {
                    editableDrawable4 = eVar2.b;
                }
                if (editableDrawable4 != null) {
                    editableDrawable4.x(true);
                }
            }
            this.g = this.h;
        } else if (operateType == OperationStep.OperateType.OUT_BOUNDS) {
            e eVar3 = this.g;
            if (eVar3 != null) {
                editableDrawable3 = eVar3.b;
            } else {
                editableDrawable3 = null;
            }
            if (editableDrawable3 != null) {
                editableDrawable3.x(false);
            }
            e eVar4 = this.g;
            if (eVar4 != null && !eVar4.a()) {
                z = true;
            }
            if (z) {
                this.g = null;
            }
        } else if (operateType == OperationStep.OperateType.DELETE) {
            e eVar5 = this.g;
            if (eVar5 != null) {
                eVar5.u = "";
            }
            this.q = "";
            if (eVar5 != null) {
                editableDrawable = eVar5.b;
            } else {
                editableDrawable = null;
            }
            Intrinsics.checkNotNull(editableDrawable, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextDrawable");
            d dVar = (d) editableDrawable;
            dVar.X = null;
            dVar.S = "";
            e eVar6 = this.g;
            if (eVar6 != null) {
                editableDrawable2 = eVar6.b;
            } else {
                editableDrawable2 = null;
            }
            if (editableDrawable2 != null) {
                editableDrawable2.x(false);
            }
            this.g = null;
            this.h = null;
        }
        e eVar7 = this.g;
        if (eVar7 != null) {
            eVar7.M(this.f);
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        EditableDrawable editableDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(getCurrentDrawingOutBound());
        int save = canvas.save();
        try {
            if (this.e) {
                r43 r43 = this.n;
                Intrinsics.checkNotNull(r43, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextDrawable");
                r43.R(canvas);
            }
            e eVar = this.g;
            if (!(eVar == null || (editableDrawable = eVar.b) == null)) {
                editableDrawable.c(canvas, eVar, true);
            }
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void q(e eVar) {
        EditableDrawable editableDrawable;
        if (eVar != null) {
            e eVar2 = this.g;
            if (eVar2 != null) {
                editableDrawable = eVar2.b;
            } else {
                editableDrawable = null;
            }
            if (editableDrawable != null) {
                editableDrawable.x(false);
            }
            Function0<Unit> function0 = this.s;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void s(RectF rectF, boolean z) {
        RectF rectF2;
        OperationStep operationStep;
        boolean z2;
        Function0<Unit> function0;
        this.f = OperationStep.OperateType.CREATE;
        if (rectF == null) {
            rectF2 = getCurrentDrawingOutBound();
        } else {
            rectF2 = rectF;
        }
        float f = rectF2.left;
        float a2 = vp1.a(rectF2.right, f, 2.0f, f);
        float width = rectF2.width();
        h92 h92 = this.d;
        float f2 = width / ((float) h92.b);
        h92.d = f2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        r43 r43 = new r43(context, EditableDrawable.DrawableType.TEXT, this.i, this.q, this.d);
        r43.M();
        r43.m = new EditableDrawable.a(rectF, this) { // from class: com.oplus.aiunit.vision.x43

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ RectF f11963a;
            public final /* synthetic */ CaptionTextView b;

            {
                this.f11963a = r1;
                this.b = r2;
            }

            @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
            public final RectF f() {
                int i = CaptionTextView.t;
                CaptionTextView captionTextView = this.b;
                Intrinsics.checkNotNullParameter(captionTextView, "this$0");
                RectF rectF3 = this.f11963a;
                if (rectF3 == null) {
                    return captionTextView.getCurrentDrawingOutBound();
                }
                return rectF3;
            }
        };
        r43.W.L(r43.D);
        r43.t = this.j;
        r43.E = this;
        Intrinsics.checkNotNullParameter(this, "listener");
        r43.g0 = this;
        this.n = r43;
        float f3 = a2 - (((float) r43.G) / 2.0f);
        float f4 = rectF2.bottom;
        float f5 = h92.e;
        PointF pointF = this.k;
        pointF.set(f3, f4 - (f5 * f2));
        PointF pointF2 = this.l;
        pointF2.set(pointF);
        this.m.set(pointF);
        e eVar = null;
        kg8.e("CaptionTextView", "[calculateTouchPoint] srcHeight:" + h92.b + " captionHeight:" + f5 + " ratio: " + f2 + "; mDrawingOutBound:" + getCurrentDrawingOutBound() + " mCurrTouchPoint: " + pointF + ';', null);
        r43 r432 = this.n;
        if (r432 != null) {
            operationStep = r432.r();
        } else {
            operationStep = null;
        }
        Intrinsics.checkNotNull(operationStep, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
        e eVar2 = (e) operationStep;
        this.g = eVar2;
        if (eVar2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            eVar = eVar2;
        }
        if (eVar != null) {
            eVar.C(pointF);
            eVar.H(this.f, pointF, pointF2, true);
            EditableDrawable editableDrawable = eVar.b;
            editableDrawable.x(true);
            editableDrawable.w(ColorSizeEntry$BoldStateEntry.NORMAL);
            if (z && (function0 = this.s) != null) {
                function0.invoke();
            }
        }
        this.h = this.g;
    }

    public final void setIcons(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "icon");
        this.j = drawable;
    }

    public final void setOnInvalid(Function0<Unit> function0) {
        this.s = function0;
    }

    public final void setOpIconSize(float f) {
        this.o = f;
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public final void a(String str) {
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void b(e eVar) {
    }
}
