package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorMemoriesBaseUiController.kt */
/* loaded from: classes11.dex */
public class ml6 extends te6 {
    public static final /* synthetic */ int Y = 0;
    public final int A;
    public final List<Integer> B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public View S;
    public View T;
    public EditorLinearListView U;
    public RelativeLayout V;
    public RelativeLayout W;
    public View X;
    public final int z;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ml6(Context context, ControlBarView controlBarView, ae6 ae6) {
        this(context, controlBarView, ae6, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controlBarView, "rootView");
        Intrinsics.checkNotNullParameter(ae6, "state");
    }

    public final ArrayList A(AppUiResponder.b bVar, boolean z, BaseActivity baseActivity) {
        boolean z2;
        int i;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        if (z) {
            z2 = kw6.t(bVar);
        } else if (ogj.q(bVar.b.f14056a.intValue()) <= 540) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view = this.S;
        if (view == null || (layoutParams3 = view.getLayoutParams()) == null) {
            i = 0;
        } else {
            i = layoutParams3.width;
        }
        int intValue = ((Number) this.P.getValue()).intValue();
        View view2 = this.T;
        if (view2 == null || (layoutParams2 = view2.getLayoutParams()) == null) {
            i2 = 0;
        } else {
            i2 = layoutParams2.width;
        }
        int z3 = z() + baseActivity.i1(false);
        if (z) {
            i3 = ydn.l(y(), bVar, 1);
        } else {
            i3 = y();
        }
        int intValue2 = ((Number) this.F.getValue()).intValue() + ((Number) this.G.getValue()).intValue() + z3 + i3;
        if (z2) {
            intValue = ((Number) this.Q.getValue()).intValue();
            if (z) {
                intValue2 = z() + baseActivity.i1(false);
            } else {
                intValue2 = ((Number) this.C.getValue()).intValue() + z() + baseActivity.i1(false);
            }
            if (z) {
                View view3 = this.T;
                if (!(view3 == null || (layoutParams = view3.getLayoutParams()) == null)) {
                    i2 = layoutParams.width;
                }
                i2 += ((Number) this.O.getValue()).intValue();
            }
        }
        return new ArrayList(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(intValue), Integer.valueOf(i2), Integer.valueOf(intValue2)}));
    }

    @Override // com.oplus.aiunit.vision.h9a
    public int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (l(bVar)) {
            return this.z;
        }
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        View view;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        if (this.k != null && this.e.getParent() != null) {
            AppUiResponder.b bVar = pd6.f8441a;
            if (this.S == null) {
                this.S = this.e.findViewById(R$id.start_safe_area);
            }
            if (this.T == null) {
                this.T = this.e.findViewById(R$id.end_safe_area);
            }
            View view2 = this.T;
            if (!(view2 == null || (view = this.S) == null)) {
                ydn.a(baseActivity, view, view2, bVar);
            }
            ViewGroup viewGroup = this.i;
            Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
            AppUiResponder.b bVar2 = pd6.f8441a;
            v(i, viewGroup, bVar2, baseActivity);
            w(viewGroup, bVar2, baseActivity);
            Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
            s(i, viewGroup, pd6.f8441a, baseActivity);
        }
    }

    @Override // com.oplus.aiunit.vision.te6
    public void j(boolean z) {
        AnimatorSet.Builder builder = null;
        this.S = null;
        this.T = null;
        this.W = null;
        this.V = null;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R$id.title_bar_container);
            ViewGroup viewGroup3 = (ViewGroup) this.e.findViewById(R$id.toolbar_container);
            if (z) {
                ArrayList arrayList = new ArrayList();
                ArrayList a2 = te6.a(viewGroup2);
                if (a2 != null) {
                    arrayList.addAll(a2);
                }
                ArrayList a3 = te6.a(viewGroup3);
                if (a3 != null) {
                    arrayList.addAll(a3);
                }
                if (!arrayList.isEmpty()) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        mg1 mg1 = (mg1) it.next();
                        if (builder == null) {
                            builder = animatorSet.play(mg1.b);
                        } else {
                            builder.with(mg1.b);
                        }
                    }
                    animatorSet.start();
                }
            } else {
                if (viewGroup2 != null) {
                    viewGroup2.removeAllViews();
                }
                if (viewGroup3 != null) {
                    viewGroup3.removeAllViews();
                }
            }
            this.e.setVisibility(4);
            ViewGroup viewGroup4 = this.e;
            ViewGroup viewGroup5 = this.i;
            viewGroup5.removeView(viewGroup4);
            viewGroup5.requestLayout();
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return this.B;
    }

    public void s(int i, ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(viewGroup, "view");
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        t(viewGroup, bVar, baseActivity, true);
    }

    public final void t(ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "view");
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        if (this.V == null) {
            this.V = (RelativeLayout) viewGroup.findViewById(R$id.preview_area);
        }
        RelativeLayout relativeLayout = this.V;
        if (relativeLayout != null) {
            relativeLayout.post(new Runnable(this, bVar, z) { // from class: com.oplus.aiunit.vision.al6
                public final /* synthetic */ ml6 b;
                public final /* synthetic */ AppUiResponder.b c;
                public final /* synthetic */ boolean d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    BaseActivity baseActivity2 = BaseActivity.this;
                    Intrinsics.checkNotNullParameter(baseActivity2, "$context");
                    ml6 ml6 = this.b;
                    Intrinsics.checkNotNullParameter(ml6, "this$0");
                    AppUiResponder.b bVar2 = this.c;
                    Intrinsics.checkNotNullParameter(bVar2, "$config");
                    ObjectAnimator objectAnimator = null;
                    if (baseActivity2.isFinishing() || baseActivity2.isDestroyed()) {
                        kg8.e("EditorMemoriesBaseUiController", "adaptPreviewArea, UI controller has been destroyed, cancel perform post runnable", null);
                        return;
                    }
                    ml6.x(baseActivity2, bVar2);
                    ViewGroup viewGroup2 = ml6.i;
                    Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.memories.app.ControlBarView");
                    ViewGroup editorVideoView = ((ControlBarView) viewGroup2).getEditorVideoView();
                    if (editorVideoView == null) {
                        kg8.e("EditorMemoriesBaseUiController", "adaptPreviewArea, videoEditorView is null", null);
                        return;
                    }
                    boolean z2 = this.d;
                    ArrayList A = ml6.A(bVar2, z2, baseActivity2);
                    int intValue = ((Number) A.get(0)).intValue();
                    int intValue2 = ((Number) A.get(1)).intValue();
                    int intValue3 = ((Number) A.get(2)).intValue();
                    int intValue4 = ((Number) A.get(3)).intValue();
                    if (editorVideoView.getPaddingBottom() != intValue4) {
                        if (ml6.o) {
                            ArrayList A2 = ml6.A(bVar2, !z2, baseActivity2);
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.setDuration(417L);
                            ofFloat.setInterpolator(te6.y);
                            ofFloat.addListener(new qe6(ml6, editorVideoView, A2, A));
                            ofFloat.addUpdateListener(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00a1: INVOKE  
                                  (r0v2 'ofFloat' android.animation.ValueAnimator)
                                  (wrap: com.oplus.aiunit.vision.je6 : 0x009e: CONSTRUCTOR  (r2v4 com.oplus.aiunit.vision.je6 A[REMOVE]) = 
                                  (r1v1 'ml6' com.oplus.aiunit.vision.ml6)
                                  (r3v5 'editorVideoView' android.view.ViewGroup)
                                  (r13v4 'A2' java.util.ArrayList)
                                  (r4v1 'A' java.util.ArrayList)
                                 call: com.oplus.aiunit.vision.je6.<init>(com.oplus.aiunit.vision.ml6, android.view.ViewGroup, java.util.ArrayList, java.util.ArrayList):void type: CONSTRUCTOR)
                                 type: VIRTUAL call: android.animation.ValueAnimator.addUpdateListener(android.animation.ValueAnimator$AnimatorUpdateListener):void in method: com.oplus.aiunit.vision.al6.run():void, file: classes11.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.je6, state: NOT_LOADED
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
                                	... 39 more
                                */
                            /*
                                this = this;
                                com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = com.oplus.gallery.basebiz.uikit.activity.BaseActivity.this
                                java.lang.String r1 = "$context"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                                com.oplus.aiunit.vision.ml6 r1 = r13.b
                                java.lang.String r2 = "this$0"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                                com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r2 = r13.c
                                java.lang.String r3 = "$config"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                                boolean r3 = r0.isFinishing()
                                java.lang.String r4 = "EditorMemoriesBaseUiController"
                                r5 = 0
                                if (r3 != 0) goto L_0x00d9
                                boolean r3 = r0.isDestroyed()
                                if (r3 == 0) goto L_0x0026
                                goto L_0x00d9
                            L_0x0026:
                                r1.x(r0, r2)
                                android.view.ViewGroup r3 = r1.i
                                java.lang.String r6 = "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.memories.app.ControlBarView"
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r6)
                                com.oplus.gallery.videoeditorpage.memories.app.ControlBarView r3 = (com.oplus.gallery.videoeditorpage.memories.app.ControlBarView) r3
                                android.view.ViewGroup r3 = r3.getEditorVideoView()
                                if (r3 != 0) goto L_0x003f
                                java.lang.String r13 = "adaptPreviewArea, videoEditorView is null"
                                com.oplus.aiunit.vision.kg8.e(r4, r13, r5)
                                goto L_0x00de
                            L_0x003f:
                                boolean r13 = r13.d
                                java.util.ArrayList r4 = r1.A(r2, r13, r0)
                                r6 = 0
                                java.lang.Object r6 = r4.get(r6)
                                java.lang.Number r6 = (java.lang.Number) r6
                                int r6 = r6.intValue()
                                r7 = 1
                                java.lang.Object r8 = r4.get(r7)
                                java.lang.Number r8 = (java.lang.Number) r8
                                int r8 = r8.intValue()
                                r9 = 2
                                java.lang.Object r10 = r4.get(r9)
                                java.lang.Number r10 = (java.lang.Number) r10
                                int r10 = r10.intValue()
                                r11 = 3
                                java.lang.Object r11 = r4.get(r11)
                                java.lang.Number r11 = (java.lang.Number) r11
                                int r11 = r11.intValue()
                                int r12 = r3.getPaddingBottom()
                                if (r12 != r11) goto L_0x0078
                                goto L_0x00de
                            L_0x0078:
                                boolean r12 = r1.o
                                if (r12 == 0) goto L_0x00d5
                                r13 = r13 ^ r7
                                java.util.ArrayList r13 = r1.A(r2, r13, r0)
                                float[] r0 = new float[r9]
                                r0 = {x00e0: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
                                android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
                                r8 = 417(0x1a1, double:2.06E-321)
                                r0.setDuration(r8)
                                android.view.animation.PathInterpolator r2 = com.oplus.aiunit.vision.te6.y
                                r0.setInterpolator(r2)
                                com.oplus.aiunit.vision.qe6 r2 = new com.oplus.aiunit.vision.qe6
                                r2.<init>(r1, r3, r13, r4)
                                r0.addListener(r2)
                                com.oplus.aiunit.vision.je6 r2 = new com.oplus.aiunit.vision.je6
                                r2.<init>(r1, r3, r13, r4)
                                r0.addUpdateListener(r2)
                                android.view.View r13 = r1.X
                                if (r13 == 0) goto L_0x00c3
                                r1 = 150(0x96, float:2.1E-43)
                                android.animation.ObjectAnimator r5 = com.oplus.aiunit.vision.od6.a(r13, r1, r7)
                                com.coui.appcompat.animation.COUIEaseInterpolator r1 = new com.coui.appcompat.animation.COUIEaseInterpolator
                                r1.<init>()
                                r5.setInterpolator(r1)
                                r1 = 267(0x10b, double:1.32E-321)
                                r5.setStartDelay(r1)
                                com.oplus.aiunit.vision.se6 r1 = new com.oplus.aiunit.vision.se6
                                r1.<init>(r13)
                                r5.addListener(r1)
                            L_0x00c3:
                                android.animation.AnimatorSet r13 = new android.animation.AnimatorSet
                                r13.<init>()
                                android.animation.AnimatorSet$Builder r0 = r13.play(r0)
                                if (r5 == 0) goto L_0x00d1
                                r0.with(r5)
                            L_0x00d1:
                                r13.start()
                                goto L_0x00de
                            L_0x00d5:
                                r3.setPadding(r6, r8, r10, r11)
                                goto L_0x00de
                            L_0x00d9:
                                java.lang.String r13 = "adaptPreviewArea, UI controller has been destroyed, cancel perform post runnable"
                                com.oplus.aiunit.vision.kg8.e(r4, r13, r5)
                            L_0x00de:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.al6.run():void");
                        }
                    });
                }
            }

            public void v(int i, ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity) {
                ControlBarView controlBarView;
                View timeSeekBar;
                Intrinsics.checkNotNullParameter(bVar, "config");
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                ViewGroup viewGroup2 = this.i;
                if (viewGroup2 instanceof ControlBarView) {
                    controlBarView = (ControlBarView) viewGroup2;
                } else {
                    controlBarView = null;
                }
                if (controlBarView != null && (timeSeekBar = controlBarView.getTimeSeekBar()) != null) {
                    timeSeekBar.post(new Runnable(this, bVar, timeSeekBar) { // from class: com.oplus.aiunit.vision.bl6
                        public final /* synthetic */ ml6 b;
                        public final /* synthetic */ AppUiResponder.b c;
                        public final /* synthetic */ View d;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            boolean z2;
                            int i2;
                            int i3;
                            BaseActivity baseActivity2 = BaseActivity.this;
                            Intrinsics.checkNotNullParameter(baseActivity2, "$context");
                            ml6 ml6 = this.b;
                            Intrinsics.checkNotNullParameter(ml6, "this$0");
                            AppUiResponder.b bVar2 = this.c;
                            Intrinsics.checkNotNullParameter(bVar2, "$config");
                            View view = this.d;
                            Intrinsics.checkNotNullParameter(view, "$this_apply");
                            FrameLayout.LayoutParams layoutParams = null;
                            if (baseActivity2.isFinishing() || baseActivity2.isDestroyed()) {
                                kg8.e("EditorMemoriesBaseUiController", "adaptTimeSeekBarContainer, UI controller has been destroyed, cancel perform post runnable", null);
                                return;
                            }
                            ml6.x(baseActivity2, bVar2);
                            Rect rect = ogj.f8043a;
                            boolean z3 = false;
                            int a2 = ogj.a(ydn.g(ogj.q(bVar2.f14055a.f14056a.intValue()))) - baseActivity2.F(false);
                            if (ml6.X == null) {
                                ml6.X = view.findViewById(R$id.time_seek_bar_content);
                            }
                            View view2 = ml6.X;
                            if (view2 != null) {
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                if (layoutParams2 != null) {
                                    i3 = layoutParams2.width;
                                } else {
                                    i3 = 0;
                                }
                                if (i3 != a2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                                if (layoutParams3 != null) {
                                    layoutParams3.width = a2;
                                }
                                view2.setPadding(((Number) ml6.D.getValue()).intValue(), 0, ((Number) ml6.E.getValue()).intValue(), 0);
                                if (ml6.o) {
                                    view2.setVisibility(4);
                                }
                            } else {
                                z = false;
                            }
                            int i4 = ydn.f12519a;
                            int i5 = ydn.b;
                            if (ml6.l(bVar2)) {
                                i5 = ydn.b + ((Number) ml6.O.getValue()).intValue();
                            }
                            if (i4 == view.getPaddingLeft() && i5 == view.getPaddingRight()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                view.setPadding(i4, 0, i5, 0);
                            }
                            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                                layoutParams = (FrameLayout.LayoutParams) layoutParams4;
                            }
                            if (layoutParams != null) {
                                if (ml6.l(bVar2)) {
                                    i2 = ml6.z();
                                } else {
                                    i2 = ml6.y() + ml6.z();
                                }
                                int intValue = ((Number) ml6.G.getValue()).intValue();
                                if (!(i2 == layoutParams.bottomMargin && intValue == layoutParams.height)) {
                                    z3 = true;
                                }
                                if (z3) {
                                    layoutParams.width = -1;
                                    layoutParams.height = intValue;
                                    layoutParams.bottomMargin = i2;
                                    layoutParams.gravity = 81;
                                }
                            }
                            if (z3 || z) {
                                view.requestLayout();
                            }
                        }
                    });
                }
            }

            public void w(ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity) {
                int i;
                Intrinsics.checkNotNullParameter(viewGroup, "view");
                Intrinsics.checkNotNullParameter(bVar, "config");
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                boolean l = l(bVar);
                ViewGroup viewGroup2 = this.k;
                Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                RelativeLayout relativeLayout = (RelativeLayout) viewGroup2;
                if (l) {
                    i = 21;
                } else {
                    i = 81;
                }
                relativeLayout.setGravity(i);
                int dimensionPixelOffset = baseActivity.getResources().getDimensionPixelOffset(R$dimen.video_editor_toolbar_container_padding_end_landscape);
                int dimensionPixelOffset2 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_toolbar_container_padding_bottom);
                if (!l) {
                    dimensionPixelOffset = 0;
                }
                if (l) {
                    dimensionPixelOffset2 = 0;
                }
                relativeLayout.setPadding(0, 0, dimensionPixelOffset, dimensionPixelOffset2);
                if (this.W == null) {
                    this.W = (RelativeLayout) this.e.findViewById(R$id.menu_layout);
                }
                RelativeLayout relativeLayout2 = this.W;
                if (relativeLayout2 != null) {
                    relativeLayout2.post(new pj3(1, baseActivity, this, bVar, relativeLayout2));
                }
                float j = ydn.j(1, bVar);
                if (!l(bVar)) {
                    int l2 = ydn.l(y(), bVar, 1);
                    ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = l2;
                    relativeLayout.setLayoutParams(layoutParams);
                }
                relativeLayout.setScaleX(j);
                relativeLayout.setScaleY(j);
            }

            public final void x(BaseActivity baseActivity, AppUiResponder.b bVar) {
                View view;
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                Intrinsics.checkNotNullParameter(bVar, "config");
                View view2 = this.T;
                if (view2 != null && (view = this.S) != null) {
                    ydn.a(baseActivity, view, view2, bVar);
                }
            }

            public final int y() {
                return ((Number) this.H.getValue()).intValue();
            }

            public final int z() {
                return ((Number) this.R.getValue()).intValue();
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public ml6(Context context, ControlBarView controlBarView, ae6 ae6, int i) {
                super(context, controlBarView, ae6, i);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(controlBarView, "rootView");
                Intrinsics.checkNotNullParameter(ae6, "state");
                this.z = R$layout.videoeditor_memories_frame_layout_landscape;
                this.A = R$layout.videoeditor_memories_frame_layout;
                this.B = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.preview_area), Integer.valueOf(R$id.time_seek_bar_area), Integer.valueOf(R$id.start_safe_area), Integer.valueOf(R$id.title_bar_container), Integer.valueOf(R$id.toolbar_container)});
                this.C = LazyKt.lazy(new kl6(context));
                this.D = LazyKt.lazy(new jl6(context));
                this.E = LazyKt.lazy(new gl6(context));
                this.F = LazyKt.lazy(new il6(context));
                this.G = LazyKt.lazy(new hl6(context));
                this.H = LazyKt.lazy(new cl6(context));
                this.O = LazyKt.lazy(new dl6(context));
                this.P = LazyKt.lazy(new el6(context));
                this.Q = LazyKt.lazy(new fl6(context));
                this.R = LazyKt.lazy(new ll6(context));
            }
        }
