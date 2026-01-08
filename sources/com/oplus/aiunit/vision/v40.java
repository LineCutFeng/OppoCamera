package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.vx0;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AiIDPhotoEditorAnimProcessor.kt */
/* loaded from: classes10.dex */
public final class v40 {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoEditorView f11092a;
    public final AnimationGradientTexture b;
    public final ValueAnimator c;
    public final ValueAnimator d;
    public final ValueAnimator g;
    public yyl v;
    public vx0.a w;
    public float x;
    public boolean e = true;
    public float f = 1.0f;
    public final ArrayList<Float> h = new ArrayList<>();
    public final ArrayList<Float> i = new ArrayList<>();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final RectF n = new RectF();
    public final RectF o = new RectF();
    public final RectF p = new RectF();
    public final RectF q = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF t = new RectF();
    public final RectF u = new RectF();
    public final Handler y = new Handler(Looper.getMainLooper());

    /* compiled from: AiIDPhotoEditorAnimProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v40 f11093a;

        public a(v40 v40) {
            this.f11093a = v40;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f11093a.c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f11093a.c();
        }
    }

    /* compiled from: AiIDPhotoEditorAnimProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v40 f11094a;

        public b(v40 v40) {
            this.f11094a = v40;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            v40 v40 = this.f11094a;
            v40.e = false;
            v40.f11092a.Z(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            v40 v40 = this.f11094a;
            v40.e = false;
            v40.f11092a.Z(false);
        }
    }

    /* compiled from: AiIDPhotoEditorAnimProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v40 f11095a;

        public c(v40 v40) {
            this.f11095a = v40;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            v40 v40 = this.f11095a;
            PhotoEditorView photoEditorView = v40.f11092a;
            photoEditorView.Z(false);
            photoEditorView.t();
            vx0.a aVar = v40.w;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            v40 v40 = this.f11095a;
            PhotoEditorView photoEditorView = v40.f11092a;
            photoEditorView.Z(false);
            photoEditorView.t();
            vx0.a aVar = v40.w;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* compiled from: AiIDPhotoEditorAnimProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class d implements hia {

        /* renamed from: a  reason: collision with root package name */
        public float f11096a = -1.0f;
        public float b = -1.0f;
        public final /* synthetic */ v40 c;

        public d(v40 v40) {
            this.c = v40;
        }

        @Override // com.oplus.aiunit.vision.hia
        public final RectF a(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "srcDisplayRectF");
            v40 v40 = this.c;
            boolean isEmpty = v40.j.isEmpty();
            RectF rectF2 = v40.j;
            if (isEmpty) {
                kg8.e("AiIDPhotoEditorAnimProcessor", "[generateDisplayBounds]:tempCropBounds->" + v40.k + ",srcDisplayRectF->" + rectF, null);
                rectF2.set(rectF);
            }
            return rectF2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0056, code lost:
            if (r2 != false) goto L_0x0058;
         */
        @Override // com.oplus.aiunit.vision.hia
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.foundation.opengl.transform.Matrix b(com.oplus.gallery.foundation.opengl.transform.Matrix r12) {
            /*
                r11 = this;
                java.lang.String r0 = "currentMatrix"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                com.oplus.aiunit.vision.v40 r0 = r11.c
                boolean r1 = r0.e
                if (r1 == 0) goto L_0x0084
                float r1 = r0.f
                r2 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                r2 = 0
                r3 = 1
                if (r1 != 0) goto L_0x0017
                r1 = r3
                goto L_0x0018
            L_0x0017:
                r1 = r2
            L_0x0018:
                com.oplus.gallery.photoeditor.base.PhotoEditorView r4 = r0.f11092a
                if (r1 == 0) goto L_0x0037
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r5 = "[transform]:endEnterAnimator enterAnimScaleProgress->"
                r1.<init>(r5)
                float r5 = r0.f
                r1.append(r5)
                java.lang.String r1 = r1.toString()
                r5 = 0
                java.lang.String r6 = "AiIDPhotoEditorAnimProcessor"
                com.oplus.aiunit.vision.kg8.e(r6, r1, r5)
                r0.e = r2
                r4.Z(r2)
            L_0x0037:
                float r0 = r0.f
                r1 = 1050253722(0x3e99999a, float:0.3)
                float r0 = r0 * r1
                r1 = 1060320051(0x3f333333, float:0.7)
                float r8 = r0 + r1
                float r0 = r11.f11096a
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L_0x004c
                r0 = r3
                goto L_0x004d
            L_0x004c:
                r0 = r2
            L_0x004d:
                if (r0 != 0) goto L_0x0058
                float r0 = r11.b
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L_0x0056
                r2 = r3
            L_0x0056:
                if (r2 == 0) goto L_0x006e
            L_0x0058:
                com.oplus.aiunit.vision.yyl r0 = r4.q
                int r0 = r0.f()
                float r0 = (float) r0
                r1 = 1073741824(0x40000000, float:2.0)
                float r0 = r0 / r1
                r11.f11096a = r0
                com.oplus.aiunit.vision.yyl r0 = r4.q
                int r0 = r0.d()
                float r0 = (float) r0
                float r0 = r0 / r1
                r11.b = r0
            L_0x006e:
                com.oplus.gallery.foundation.opengl.transform.Matrix r0 = new com.oplus.gallery.foundation.opengl.transform.Matrix
                r0.<init>()
                r0.reset()
                r0.set(r12)
                float r9 = r11.f11096a
                float r10 = r11.b
                r5 = r0
                r6 = r8
                r7 = r8
                r5.scale(r6, r7, r8, r9, r10)
                r12 = r0
            L_0x0084:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v40.d.b(com.oplus.gallery.foundation.opengl.transform.Matrix):com.oplus.gallery.foundation.opengl.transform.Matrix");
        }

        @Override // com.oplus.aiunit.vision.hia
        public final RectF c(RectF rectF, RectF rectF2) {
            Intrinsics.checkNotNullParameter(rectF, "srcCropRectF");
            Intrinsics.checkNotNullParameter(rectF2, "srcDisplayRectF");
            v40 v40 = this.c;
            boolean isEmpty = v40.k.isEmpty();
            RectF rectF3 = v40.k;
            if (isEmpty) {
                kg8.e("AiIDPhotoEditorAnimProcessor", "[generateCropBounds]:tempCropBounds->" + rectF3 + ",srcDisplayRectF->" + rectF2, null);
                rectF3.set(rectF2);
            }
            return rectF3;
        }
    }

    /* compiled from: AiIDPhotoEditorAnimProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ vy4 $cropRect;
        final /* synthetic */ float $dx;
        final /* synthetic */ float $dy;
        final /* synthetic */ boolean $enableAnimation;
        final /* synthetic */ float $factor;
        final /* synthetic */ Ref.ObjectRef<PointF> $point;
        final /* synthetic */ int $realHeight;
        final /* synthetic */ float $realOffset;
        final /* synthetic */ int $realWidth;
        final /* synthetic */ v40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, vy4 vy4, float f, float f2, boolean z, v40 v40, float f3, float f4, Ref.ObjectRef<PointF> objectRef) {
            super(0);
            this.$realWidth = i;
            this.$realHeight = i2;
            this.$cropRect = vy4;
            this.$realOffset = f;
            this.$factor = f2;
            this.$enableAnimation = z;
            this.this$0 = v40;
            this.$dx = f3;
            this.$dy = f4;
            this.$point = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[process]:rw-rh:");
            sb.append(this.$realWidth);
            sb.append('*');
            sb.append(this.$realHeight);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.$cropRect);
            sb.append(",realOffset->");
            sb.append(this.$realOffset);
            sb.append(",factor->");
            sb.append(this.$factor);
            sb.append(" ,enableAnimation->");
            sb.append(this.$enableAnimation);
            sb.append("\n,currDrawingBound：");
            cy8 cy8 = this.this$0.f11092a.A;
            sb.append(cy8 != null ? cy8.q() : null);
            sb.append(",,dx->");
            sb.append(this.$dx);
            sb.append("，dy->");
            sb.append(this.$dy);
            sb.append(",finalDisplayPoint->");
            sb.append(this.$point.element);
            return sb.toString();
        }
    }

    public v40(PhotoEditorView photoEditorView, AnimationGradientTexture animationGradientTexture) {
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        this.f11092a = photoEditorView;
        this.b = animationGradientTexture;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new z6e(this, 2));
        ofFloat.addListener(new a(this));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        this.c = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f));
        ofFloat2.setDuration(350L);
        ofFloat2.addUpdateListener(new uii(this, 3));
        ofFloat2.addListener(new c(this));
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "apply(...)");
        this.d = ofFloat2;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.setDuration(333L);
        ofFloat3.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.1f, 1.0f));
        ofFloat3.addUpdateListener(new jl2(this, 2));
        ofFloat3.addListener(new b(this));
        Intrinsics.checkNotNullExpressionValue(ofFloat3, "apply(...)");
        this.g = ofFloat3;
        d dVar = new d(this);
        photoEditorView.R = dVar;
    }

    public static final RectF d(RectF rectF, RectF rectF2, float f) {
        float f2 = rectF.left;
        float a2 = kw5.a(rectF2.left, f2, f, f2);
        float f3 = rectF.top;
        float a3 = kw5.a(rectF2.top, f3, f, f3);
        float f4 = rectF.right;
        float a4 = kw5.a(rectF2.right, f4, f, f4);
        float f5 = rectF.bottom;
        return new RectF(a2, a3, a4, kw5.a(rectF2.bottom, f5, f, f5));
    }

    public final void a(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            if (Looper.myLooper() != null) {
                valueAnimator.cancel();
            } else {
                this.y.post(new tri(valueAnimator, 7));
            }
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
        }
    }

    public final RectF b() {
        Matrix matrix;
        float[] matrix2;
        cy8 cy8 = this.f11092a.A;
        if (cy8 != null) {
            matrix = cy8.c();
        } else {
            matrix = null;
        }
        RectF rectF = this.j;
        if (matrix == null || (matrix2 = matrix.getMatrix()) == null) {
            return rectF;
        }
        float f = matrix2[0];
        float f2 = matrix2[12];
        float f3 = matrix2[13];
        return new RectF((rectF.left * f) + f2, (rectF.top * f) + f3, (rectF.right * f) + f2, (rectF.bottom * f) + f3);
    }

    public final void c() {
        int size = this.i.size();
        PhotoEditorView photoEditorView = this.f11092a;
        if (size < 16) {
            photoEditorView.Z(false);
            return;
        }
        f();
        photoEditorView.Z(false);
        photoEditorView.t();
    }

    /* JADX WARN: Type inference failed for: r14v4, types: [android.graphics.PointF, T] */
    /* JADX WARN: Type inference failed for: r3v18, types: [android.graphics.PointF, T] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0259  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.aiunit.vision.y40 r37, boolean r38) {
        /*
        // Method dump skipped, instructions count: 854
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v40.e(com.oplus.aiunit.vision.y40, boolean):void");
    }

    public final void f() {
        ArrayList<Float> arrayList = this.i;
        if (arrayList.size() >= 16) {
            this.f11092a.getClass();
            RectF rectF = this.j;
            Float f = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(f, "get(...)");
            float floatValue = f.floatValue();
            Float f2 = arrayList.get(1);
            Intrinsics.checkNotNullExpressionValue(f2, "get(...)");
            float floatValue2 = f2.floatValue();
            Float f3 = arrayList.get(2);
            Intrinsics.checkNotNullExpressionValue(f3, "get(...)");
            float floatValue3 = f3.floatValue();
            Float f4 = arrayList.get(3);
            Intrinsics.checkNotNullExpressionValue(f4, "get(...)");
            rectF.set(floatValue, floatValue2, floatValue3, f4.floatValue());
            RectF rectF2 = this.k;
            Float f5 = arrayList.get(4);
            Intrinsics.checkNotNullExpressionValue(f5, "get(...)");
            float floatValue4 = f5.floatValue();
            Float f6 = arrayList.get(5);
            Intrinsics.checkNotNullExpressionValue(f6, "get(...)");
            float floatValue5 = f6.floatValue();
            Float f7 = arrayList.get(6);
            Intrinsics.checkNotNullExpressionValue(f7, "get(...)");
            float floatValue6 = f7.floatValue();
            Float f8 = arrayList.get(7);
            Intrinsics.checkNotNullExpressionValue(f8, "get(...)");
            rectF2.set(floatValue4, floatValue5, floatValue6, f8.floatValue());
            AnimationGradientTexture animationGradientTexture = this.b;
            if (animationGradientTexture != null) {
                Float f9 = arrayList.get(8);
                Intrinsics.checkNotNullExpressionValue(f9, "get(...)");
                float floatValue7 = f9.floatValue();
                Float f10 = arrayList.get(9);
                Intrinsics.checkNotNullExpressionValue(f10, "get(...)");
                float floatValue8 = f10.floatValue();
                Float f11 = arrayList.get(10);
                Intrinsics.checkNotNullExpressionValue(f11, "get(...)");
                float floatValue9 = f11.floatValue();
                Float f12 = arrayList.get(11);
                Intrinsics.checkNotNullExpressionValue(f12, "get(...)");
                animationGradientTexture.n.set(floatValue7, floatValue8, floatValue9, f12.floatValue());
                Float f13 = arrayList.get(12);
                Intrinsics.checkNotNullExpressionValue(f13, "get(...)");
                float floatValue10 = f13.floatValue();
                Float f14 = arrayList.get(13);
                Intrinsics.checkNotNullExpressionValue(f14, "get(...)");
                float floatValue11 = f14.floatValue();
                Float f15 = arrayList.get(14);
                Intrinsics.checkNotNullExpressionValue(f15, "get(...)");
                float floatValue12 = f15.floatValue();
                Float f16 = arrayList.get(15);
                Intrinsics.checkNotNullExpressionValue(f16, "get(...)");
                animationGradientTexture.o.set(floatValue10, floatValue11, floatValue12, f16.floatValue());
                animationGradientTexture.r = 1.0f;
            }
        }
    }

    public final void g(ValueAnimator valueAnimator) {
        if (Looper.myLooper() != null) {
            valueAnimator.start();
        } else {
            this.y.post(new v92(valueAnimator, 6));
        }
    }
}
