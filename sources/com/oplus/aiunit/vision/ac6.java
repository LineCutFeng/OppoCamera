package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ac6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1861a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ pe6 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ac6(cc6 cc6, View view, int i) {
        this.c = cc6;
        this.d = view;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1861a;
        Object obj = this.d;
        pe6 pe6 = this.c;
        switch (i) {
            case 0:
                cc6 cc6 = (cc6) pe6;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(cc6, "this$0");
                Intrinsics.checkNotNullParameter(view, "$view");
                cc6.a0(this.b, view);
                return;
            default:
                dx6 dx6 = (dx6) pe6;
                int i2 = this.b;
                yyl yyl = (yyl) obj;
                PathInterpolator pathInterpolator = dx6.B0;
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                Intrinsics.checkNotNullParameter(yyl, "$texture");
                cy8 cy8 = dx6.p.b.O;
                ClipFrameView clipFrameView = dx6.P;
                ConstraintLayout constraintLayout = null;
                if (clipFrameView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClipFrameView");
                    clipFrameView = null;
                }
                RectF t = cy8.t();
                Intrinsics.checkNotNullExpressionValue(t, "getDisplayRect(...)");
                clipFrameView.setDisplayRect(t);
                ClipFrameView clipFrameView2 = dx6.P;
                if (clipFrameView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClipFrameView");
                    clipFrameView2 = null;
                }
                RectF u = cy8.u();
                Intrinsics.checkNotNullExpressionValue(u, "getFinalDrawingOutBound(...)");
                clipFrameView2.y(u);
                ClipFrameView clipFrameView3 = dx6.P;
                if (clipFrameView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClipFrameView");
                    clipFrameView3 = null;
                }
                dx6.x(clipFrameView3, false, true);
                dx6.A = true;
                dx6.B = i2;
                if (i2 != 1) {
                    dx6.F = yyl;
                }
                RectF rectF = new RectF();
                rectF.set(cy8.u());
                RectF rectF2 = new RectF();
                rectF2.set(cy8.u());
                rectF2.bottom = (((float) yyl.d()) * (rectF2.width() / ((float) yyl.f()))) + rectF2.top;
                dx6.g0(new Runnable(i2, dx6, yyl, cy8, rectF, rectF2) { // from class: com.oplus.aiunit.vision.bx6

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f2573a;
                    public final /* synthetic */ dx6 b;
                    public final /* synthetic */ yyl c;
                    public final /* synthetic */ cy8 d;
                    public final /* synthetic */ RectF e;
                    public final /* synthetic */ RectF f;

                    {
                        this.f2573a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                        this.f = r6;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = this.f2573a;
                        dx6 dx62 = this.b;
                        yyl yyl2 = this.c;
                        cy8 cy82 = this.d;
                        RectF rectF3 = this.e;
                        RectF rectF4 = this.f;
                        Intrinsics.checkNotNullParameter(dx62, "this$0");
                        Intrinsics.checkNotNullParameter(yyl2, "$texture");
                        Intrinsics.checkNotNullParameter(rectF3, "$startRect");
                        Intrinsics.checkNotNullParameter(rectF4, "$originRect");
                        if (i3 == 1 || i3 == 2) {
                            dx62.p.c.e0(yyl2);
                        }
                        RectF rectF5 = new RectF(0.0f, 0.0f, (float) yyl2.f(), (float) yyl2.d());
                        synchronized (cy82) {
                            cy82.r.set(rectF5);
                        }
                        RectF n = cy82.n();
                        Intrinsics.checkNotNull(n);
                        dx62.getClass();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.setInterpolator((PathInterpolator) dx62.O.getValue());
                        ofFloat.setDuration(300L);
                        ofFloat.addUpdateListener(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0072: INVOKE  
                              (r2v5 'ofFloat' android.animation.ValueAnimator)
                              (wrap: com.oplus.aiunit.vision.cx6 : 0x006f: CONSTRUCTOR  (r9v0 com.oplus.aiunit.vision.cx6 A[REMOVE]) = 
                              (wrap: android.graphics.RectF : 0x006a: CONSTRUCTOR  (r5v8 android.graphics.RectF A[REMOVE]) =  call: android.graphics.RectF.<init>():void type: CONSTRUCTOR)
                              (r4v0 'rectF3' android.graphics.RectF)
                              (r0v2 'n' android.graphics.RectF)
                              (r1v0 'dx62' com.oplus.aiunit.vision.dx6)
                             call: com.oplus.aiunit.vision.cx6.<init>(android.graphics.RectF, android.graphics.RectF, android.graphics.RectF, com.oplus.aiunit.vision.dx6):void type: CONSTRUCTOR)
                             type: VIRTUAL call: android.animation.ValueAnimator.addUpdateListener(android.animation.ValueAnimator$AnimatorUpdateListener):void in method: com.oplus.aiunit.vision.bx6.run():void, file: classes10.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.cx6, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 15 more
                            */
                        /*
                        // Method dump skipped, instructions count: 246
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bx6.run():void");
                    }
                });
                ConstraintLayout constraintLayout2 = dx6.X;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToolbarLayout");
                } else {
                    constraintLayout = constraintLayout2;
                }
                constraintLayout.bringToFront();
                dx6.h.bringToFront();
                if (i2 == 2) {
                    dx6.C = false;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ac6(dx6 dx6, int i, yyl yyl) {
        this.c = dx6;
        this.b = i;
        this.d = yyl;
    }
}
