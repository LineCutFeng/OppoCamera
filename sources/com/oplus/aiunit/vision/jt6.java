package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.ohl;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.supertext.core.view.ExtractionIconView;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSuperTextState.kt */
/* loaded from: classes10.dex */
public final class jt6 extends he6 {
    public boolean A;
    public int C;
    public boolean D;
    public boolean E;
    public final ohl O;
    public pjl w;
    public pil x;
    public oil y;
    public boolean z;
    public final Matrix B = new Matrix();
    public final ft6 F = new ft6(this);
    public final nt6 G = new nt6(this);
    public final co H = new co(this);

    /* compiled from: EditorSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$create$1", f = "EditorSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ jt6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jt6 jt6, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = jt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:31:0x008a  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x008d  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0090  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00a9  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00ae  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto L_0x00be
                kotlin.ResultKt.throwOnFailure(r8)
                com.oplus.aiunit.vision.jt6 r7 = r7.this$0
                com.oplus.aiunit.vision.ljk r8 = r7.g
                boolean r0 = r8 instanceof com.oplus.aiunit.vision.pjl
                r1 = 0
                if (r0 == 0) goto L_0x0016
                com.oplus.aiunit.vision.pjl r8 = (com.oplus.aiunit.vision.pjl) r8
                goto L_0x0017
            L_0x0016:
                r8 = r1
            L_0x0017:
                java.lang.String r0 = "EditorSuperTextState"
                if (r8 != 0) goto L_0x0022
                java.lang.String r7 = "ocrWithPath, can't ocr because superTextSheet is null"
                com.oplus.aiunit.vision.kg8.K(r0, r7, r1)
                goto L_0x00bb
            L_0x0022:
                com.oplus.aiunit.vision.oil r2 = r8.e0()
                if (r2 != 0) goto L_0x002f
                java.lang.String r7 = "[ocrWithPath], mediaImageInfo == null"
                com.oplus.aiunit.vision.kg8.K(r0, r7, r1)
                goto L_0x00bb
            L_0x002f:
                r7.y = r2
                com.oplus.aiunit.vision.pil r0 = r8.a0()
                if (r0 == 0) goto L_0x003c
                com.oplus.aiunit.vision.cjl r0 = r0.d
                android.graphics.Bitmap r0 = r0.f2823a
                goto L_0x003d
            L_0x003c:
                r0 = r1
            L_0x003d:
                if (r0 == 0) goto L_0x0075
                int r3 = r0.getWidth()
                int r4 = r0.getHeight()
                com.oplus.aiunit.vision.vn6 r8 = r8.c
                com.oplus.gallery.business_lib.model.data.base.MediaObject r8 = r8.h()
                boolean r5 = r8 instanceof com.oplus.aiunit.vision.qlc
                if (r5 == 0) goto L_0x0054
                com.oplus.aiunit.vision.qlc r8 = (com.oplus.aiunit.vision.qlc) r8
                goto L_0x0055
            L_0x0054:
                r8 = r1
            L_0x0055:
                if (r8 == 0) goto L_0x006d
                com.oplus.gallery.business_lib.supertext.a$a r5 = com.oplus.gallery.business_lib.supertext.a.h
                int r6 = r8.R()
                int r8 = r8.y()
                r5.getClass()
                float r8 = com.oplus.gallery.business_lib.supertext.a.C0667a.a(r6, r8, r3, r4)
                java.lang.Float r8 = java.lang.Float.valueOf(r8)
                goto L_0x006e
            L_0x006d:
                r8 = r1
            L_0x006e:
                if (r8 == 0) goto L_0x0075
                float r8 = r8.floatValue()
                goto L_0x0077
            L_0x0075:
                r8 = 1065353216(0x3f800000, float:1.0)
            L_0x0077:
                com.oplus.aiunit.vision.ljk r3 = r7.g
                java.lang.String r4 = "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.SuperTextSheet"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
                com.oplus.aiunit.vision.pjl r3 = (com.oplus.aiunit.vision.pjl) r3
                com.oplus.aiunit.vision.vn6 r3 = r3.c
                com.oplus.gallery.business_lib.model.data.base.MediaObject r3 = r3.h()
                boolean r4 = r3 instanceof com.oplus.aiunit.vision.qlc
                if (r4 == 0) goto L_0x008d
                com.oplus.aiunit.vision.qlc r3 = (com.oplus.aiunit.vision.qlc) r3
                goto L_0x008e
            L_0x008d:
                r3 = r1
            L_0x008e:
                if (r3 == 0) goto L_0x00a7
                int r1 = r3.K()
                boolean r1 = com.oplus.aiunit.vision.h21.a(r1)
                if (r1 == 0) goto L_0x009f
                int r1 = r3.y()
                goto L_0x00a3
            L_0x009f:
                int r1 = r3.R()
            L_0x00a3:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L_0x00a7:
                if (r1 == 0) goto L_0x00ae
                int r1 = r1.intValue()
                goto L_0x00af
            L_0x00ae:
                r1 = 0
            L_0x00af:
                r7.C = r1
                com.oplus.aiunit.vision.lt6 r1 = new com.oplus.aiunit.vision.lt6
                r1.<init>(r7)
                com.oplus.gallery.business_lib.supertext.a r7 = r7.v
                r7.i(r0, r2, r8, r1)
            L_0x00bb:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x00be:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jt6.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jt6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("SuperText", q8h, relativeLayout, photoEditorView);
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        ohl ohl = new ohl();
        ohl.f8061a = new ot6(this);
        this.O = ohl;
    }

    public static void X(jt6 jt6, View view) {
        Intrinsics.checkNotNullParameter(jt6, "this$0");
        super.n(view);
    }

    public static final void Y(jt6 jt6) {
        jt6.E = false;
        ExtractionIconView extractionIconView = jt6.O.d;
        if (extractionIconView != null) {
            extractionIconView.setIconLoading(false);
        }
        PhotoEditorView photoEditorView = jt6.c;
        photoEditorView.G = true;
        photoEditorView.D = true;
        photoEditorView.a0 = jt6.H;
        photoEditorView.h0(true);
        photoEditorView.b0.add(jt6.G);
        pe6 pe6 = jt6.h;
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextUIController");
        ((qt6) pe6).E0(true);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "defaultRect");
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        q8h q8h = this.d;
        rectF.right = (float) q8h.r0().k().f14055a.f14056a.intValue();
        rectF.bottom = (float) q8h.r0().k().b.f14056a.intValue();
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void K(boolean z) {
        super.K(z);
        PhotoEditorView photoEditorView = this.c;
        if (photoEditorView != null) {
            photoEditorView.h0(false);
            photoEditorView.b0.remove(this.G);
            photoEditorView.P(this.F);
        }
        this.O.a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0177  */
    @Override // com.oplus.aiunit.vision.zd6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N(boolean r15) {
        /*
        // Method dump skipped, instructions count: 380
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jt6.N(boolean):void");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void S(boolean z) {
        if (this.D) {
            this.D = false;
            return;
        }
        this.c.g0 = false;
        super.S(z);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new qt6(q8h, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void U() {
        this.b.F(0);
        this.b.F.h(this);
    }

    public final void Z(boolean z) {
        int i;
        this.E = true;
        ohl ohl = this.O;
        if (z) {
            ExtractionIconView extractionIconView = ohl.d;
            if (extractionIconView != null) {
                extractionIconView.setIconLoading(true);
            }
        } else {
            ExtractionIconView.AnimType animType = ExtractionIconView.AnimType.LOADING;
            ohl.getClass();
            Intrinsics.checkNotNullParameter(animType, "animType");
            ExtractionIconView extractionIconView2 = ohl.d;
            if (extractionIconView2 != null) {
                Intrinsics.checkNotNullParameter(animType, "type");
                extractionIconView2.e.c.removeAllListeners();
                int i2 = ExtractionIconView.b.f16005a[animType.ordinal()];
                if (i2 == 1) {
                    extractionIconView2.setMinAndMaxFrame(0, 11);
                } else if (i2 == 2) {
                    extractionIconView2.setMinAndMaxFrame(12, 46);
                    i = -1;
                    extractionIconView2.setRepeatCount(i);
                    extractionIconView2.playAnimation();
                } else if (i2 == 3) {
                    extractionIconView2.setMinAndMaxFrame(47, 60);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                i = 0;
                extractionIconView2.setRepeatCount(i);
                extractionIconView2.playAnimation();
            }
            int i3 = ohl.a.f8062a[animType.ordinal()];
        }
        PhotoEditorView photoEditorView = this.c;
        photoEditorView.G = false;
        photoEditorView.D = false;
        photoEditorView.a0 = null;
        pe6 pe6 = this.h;
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextUIController");
        ((qt6) pe6).E0(false);
    }

    public final void a0() {
        Pose pose;
        float f;
        cy8 cy8 = this.c.A;
        if (cy8 != null) {
            synchronized (cy8) {
                pose = cy8.j;
            }
        } else {
            pose = null;
        }
        int i = this.C;
        if (i <= 0) {
            f = 0.0f;
        } else {
            f = this.b.O.b() / ((float) i);
        }
        Matrix matrix = this.B;
        matrix.reset();
        matrix.postScale(pose.getScaleX() * f, pose.getScaleY() * f);
        matrix.postTranslate(pose.getX(), pose.getY());
        matrix.postRotate(pose.getDegree(), 0.0f, 0.0f);
        ohl ohl = this.O;
        ohl.getClass();
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
        if (superTextSelectionLayout != null) {
            superTextSelectionLayout.setImageMatrix(matrix);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        View view2;
        if (this.A) {
            kg8.K("EditorSuperTextState", "clickCancel: entering adjust state, cannot exit.", null);
            return;
        }
        ohl ohl = this.O;
        if (!ohl.a()) {
            SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
            boolean z = true;
            if (superTextSelectionLayout != null) {
                SuperTextView superTextView = superTextSelectionLayout.h;
                superTextView.f.a(false, null, true);
                superTextView.setDoubleClickEnable(false);
                superTextView.d.p = true;
                superTextView.k();
            }
            ExtractionIconView extractionIconView = ohl.d;
            if (extractionIconView != null) {
                extractionIconView.setSelected(false);
            }
            pe6 pe6 = this.h;
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextUIController");
            qt6 qt6 = (qt6) pe6;
            qt6.E0(false);
            et6 et6 = new ld6.b(view) { // from class: com.oplus.aiunit.vision.et6
                public final /* synthetic */ View b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.ld6.b
                public final void onAnimationEnd() {
                    jt6.X(jt6.this, this.b);
                }
            };
            Intrinsics.checkNotNullParameter(et6, "listener");
            ArrayList arrayList = new ArrayList();
            AppUiResponder.b k = qt6.d.r0().k();
            if (!k.i.f14056a.booleanValue() && !k.h.f14056a.booleanValue() && k.c.f14056a.intValue() > 600) {
                z = false;
            }
            if (z) {
                view2 = qt6.k;
            } else {
                view2 = qt6.h;
            }
            arrayList.add(ld6.b(view2, false, 150, null, 0));
            arrayList.add(ld6.b(qt6.O, false, 150, null, 0));
            ld6.f(arrayList, 150, 0, et6);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        pe6 pe6 = this.h;
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextUIController");
        ((qt6) pe6).D0(false);
        Z(false);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.u, Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        pjl pjl = new pjl();
        this.w = pjl;
        return pjl;
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        CoroutineScopeKt.cancel$default(this.u, null, 1, null);
        this.v.j();
        PhotoEditorView photoEditorView = this.c;
        photoEditorView.a0 = null;
        photoEditorView.h0(false);
        photoEditorView.b0.remove(this.G);
        ohl ohl = this.O;
        ohl.a();
        ohl.f8061a = null;
        ohl.f = null;
        ohl.h = null;
        ohl.g = null;
        SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
        if (superTextSelectionLayout != null) {
            superTextSelectionLayout.setNegateNextImmersionChangeCallback(null);
            superTextSelectionLayout.setInterceptParentMotionCallback(null);
            superTextSelectionLayout.setStateChangedCallback(null);
            superTextSelectionLayout.setOnTouchUpCallback(null);
            superTextSelectionLayout.setSingleTapCallback(null);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        super.w(q8h, photoEditorView, r86);
        pjl pjl = this.w;
        if (pjl != null) {
            pjl.r = this.v;
            pjl.b0(new x4i(this, 7));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean x() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
    }
}
