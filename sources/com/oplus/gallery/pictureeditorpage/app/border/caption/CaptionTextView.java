package com.oplus.gallery.pictureeditorpage.app.border.caption;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hqk;
import com.oplus.aiunit.vision.i92;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.q43;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.w43;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.common.drawable.d;
import com.oplus.gallery.photoeditor.common.drawable.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionTextView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00052\u00020\u0006J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/border/caption/CaptionTextView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView;", "Lcom/oplus/aiunit/vision/kge$a;", "Lcom/oplus/gallery/photoeditor/common/drawable/e;", "Lcom/oplus/gallery/photoeditor/common/drawable/d$a;", "", "Lcom/oplus/aiunit/vision/hqk$a;", "Landroid/graphics/drawable/Drawable;", "icon", "", "setIcons", "", "size", "setOpIconSize", "", "g", "Z", "getShowDeviceName", "()Z", "setShowDeviceName", "(Z)V", "showDeviceName", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCaptionTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionTextView.kt\ncom/oplus/gallery/pictureeditorpage/app/border/caption/CaptionTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,344:1\n1#2:345\n30#3,7:346\n30#3,7:353\n30#3,7:360\n*S KotlinDebug\n*F\n+ 1 CaptionTextView.kt\ncom/oplus/gallery/pictureeditorpage/app/border/caption/CaptionTextView\n*L\n168#1:346,7\n279#1:353,7\n296#1:360,7\n*E\n"})
/* loaded from: classes10.dex */
public final class CaptionTextView extends GestureRecognizerView implements kge.a<e>, d.a, hqk.a {
    public static final /* synthetic */ int w = 0;
    public final i92 f;
    public e i;
    public e j;
    public Drawable l;
    public q43 p;
    public float q;
    public boolean r;
    public boolean v;
    public boolean g = true;
    public OperationStep.OperateType h = OperationStep.OperateType.CREATE;
    public final Matrix k = new Matrix();
    public final PointF m = new PointF();
    public final PointF n = new PointF();
    public final PointF o = new PointF();
    public final PointF s = new PointF(-1.0f, -1.0f);
    public String t = "";
    public float u = Float.NaN;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionTextView(Context context, i92 i92) {
        super(context);
        Intrinsics.checkNotNullParameter(i92, "captionConfig");
        this.f = i92;
    }

    public static /* synthetic */ void u(CaptionTextView captionTextView, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        captionTextView.t(null, z);
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public final void e(String str) {
        if (str == null) {
            str = "";
        }
        this.t = str;
        u(this, 3);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.kge.a
    public final /* bridge */ /* synthetic */ void f(e eVar, boolean z) {
    }

    public final boolean getShowDeviceName() {
        return this.g;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void l(e eVar) {
        EditableDrawable editableDrawable;
        e eVar2 = this.i;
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
        this.i = null;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        this.r = false;
        this.v = true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        EditableDrawable editableDrawable;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        OperationStep.OperateType operateType = this.h;
        if (operateType == OperationStep.OperateType.INVALID) {
            return true;
        }
        if (operateType == OperationStep.OperateType.TRANSLATE) {
            e eVar = this.i;
            if (eVar != null) {
                editableDrawable = eVar.b;
            } else {
                editableDrawable = null;
            }
            if (editableDrawable != null) {
                editableDrawable.x(true);
            }
        }
        r();
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
        this.r = true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        OperationStep.OperateType operateType;
        EditableDrawable editableDrawable;
        EditableDrawable editableDrawable2;
        EditableDrawable editableDrawable3;
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (this.r) {
            this.h = OperationStep.OperateType.INVALID;
            return true;
        }
        RectF rectF = this.b;
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.n;
        PointF pointF2 = this.m;
        EditableDrawable editableDrawable4 = null;
        if (!contains) {
            PointF pointF3 = this.s;
            pointF2.set(pointF3);
            pointF.set(pointF3);
            this.h = OperationStep.OperateType.INVALID;
            kg8.e("CaptionTextView", "[onDown], out of image outBound. x = " + motionEvent.getX() + ", y = " + motionEvent.getY() + ", outBound = " + rectF, null);
            return true;
        }
        this.u = motionEvent.getX();
        pointF2.set(this.u, motionEvent.getY());
        pointF.set(pointF2);
        e eVar = this.i;
        if (eVar == null) {
            operateType = OperationStep.OperateType.CREATE;
        } else if (eVar.q(pointF2.x, pointF2.y, this.q)) {
            operateType = OperationStep.OperateType.DELETE;
        } else if (eVar.b.o(pointF2)) {
            operateType = OperationStep.OperateType.TRANSLATE;
        } else {
            operateType = OperationStep.OperateType.OUT_BOUNDS;
        }
        this.h = operateType;
        if (operateType == OperationStep.OperateType.CREATE) {
            if (this.j == null) {
                u(this, 3);
            } else {
                e eVar2 = this.i;
                if (eVar2 != null) {
                    editableDrawable4 = eVar2.b;
                }
                if (editableDrawable4 != null) {
                    editableDrawable4.x(true);
                }
            }
            this.i = this.j;
        } else {
            boolean z = false;
            if (operateType == OperationStep.OperateType.OUT_BOUNDS) {
                e eVar3 = this.i;
                if (eVar3 != null) {
                    editableDrawable3 = eVar3.b;
                } else {
                    editableDrawable3 = null;
                }
                if (editableDrawable3 != null) {
                    editableDrawable3.x(false);
                }
                e eVar4 = this.i;
                if (eVar4 != null && !eVar4.a()) {
                    z = true;
                }
                if (z) {
                    this.i = null;
                }
            } else if (operateType == OperationStep.OperateType.DELETE) {
                e eVar5 = this.i;
                if (eVar5 != null) {
                    eVar5.u = "";
                }
                this.t = "";
                if (eVar5 != null) {
                    editableDrawable = eVar5.b;
                } else {
                    editableDrawable = null;
                }
                Intrinsics.checkNotNull(editableDrawable, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextDrawable");
                d dVar = (d) editableDrawable;
                dVar.X = null;
                dVar.S = "";
                e eVar6 = this.i;
                if (eVar6 != null) {
                    editableDrawable2 = eVar6.b;
                } else {
                    editableDrawable2 = null;
                }
                if (editableDrawable2 != null) {
                    editableDrawable2.x(false);
                }
                this.i = null;
                this.j = null;
            }
        }
        e eVar7 = this.i;
        if (eVar7 != null) {
            eVar7.M(this.h);
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
        EditableDrawable editableDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        s();
        if (!this.v) {
            StringBuilder sb = new StringBuilder("[onDraw] is no ready, no nee draw, isAnimationRunning: ");
            sb.append(this.r);
            sb.append(" isInitAnimFinish: ");
            k3c.a(sb, this.v, "CaptionTextView", null);
            return;
        }
        canvas.clipRect(this.b);
        int save = canvas.save();
        try {
            if (this.g) {
                q43 q43 = this.p;
                Intrinsics.checkNotNull(q43, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextDrawable");
                q43.R(canvas);
            }
            e eVar = this.i;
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
            e eVar2 = this.i;
            if (eVar2 != null) {
                editableDrawable = eVar2.b;
            } else {
                editableDrawable = null;
            }
            if (editableDrawable != null) {
                editableDrawable.x(false);
            }
            r();
        }
    }

    public final void setIcons(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "icon");
        this.l = drawable;
    }

    public final void setOpIconSize(float f) {
        this.q = f;
    }

    public final void setShowDeviceName(boolean z) {
        this.g = z;
    }

    public final void t(RectF rectF, boolean z) {
        RectF rectF2;
        OperationStep operationStep;
        boolean z2;
        this.h = OperationStep.OperateType.CREATE;
        RectF rectF3 = this.b;
        if (rectF == null) {
            rectF2 = rectF3;
        } else {
            rectF2 = rectF;
        }
        float f = rectF2.left;
        float a2 = vp1.a(rectF2.right, f, 2.0f, f);
        float width = rectF2.width();
        i92 i92 = this.f;
        float f2 = width / ((float) i92.g);
        i92.c = f2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        q43 q43 = new q43(context, EditableDrawable.DrawableType.TEXT, this.k, this.t, this.f);
        q43.M();
        q43.m = new w43(rectF, this);
        q43.W.L(q43.D);
        q43.t = this.l;
        q43.E = this;
        Intrinsics.checkNotNullParameter(this, "listener");
        q43.g0 = this;
        this.p = q43;
        float f3 = a2 - (((float) q43.G) / 2.0f);
        float f4 = rectF2.bottom;
        float f5 = i92.d;
        PointF pointF = this.m;
        pointF.set(f3, f4 - (f5 * f2));
        PointF pointF2 = this.n;
        pointF2.set(pointF);
        this.o.set(pointF);
        e eVar = null;
        kg8.e("CaptionTextView", "[calculateTouchPoint] srcHeight:" + i92.g + " captionHeight:" + f5 + " ratio: " + f2 + "; mDrawingOutBound:" + rectF3 + " mCurrTouchPoint: " + pointF + ';', null);
        q43 q432 = this.p;
        if (q432 != null) {
            operationStep = q432.r();
        } else {
            operationStep = null;
        }
        Intrinsics.checkNotNull(operationStep, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.common.drawable.TextOperationStep");
        e eVar2 = (e) operationStep;
        this.i = eVar2;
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
            eVar.H(this.h, pointF, pointF2, true);
            EditableDrawable editableDrawable = eVar.b;
            editableDrawable.x(true);
            editableDrawable.w(ColorSizeEntry$BoldStateEntry.NORMAL);
            if (z) {
                r();
            }
        }
        this.j = this.i;
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public final void a(String str) {
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d.a
    public final void b(e eVar) {
    }
}
