package com.oplus.gallery.photoeditor.editingvvm;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.ap1;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.ey0;
import com.oplus.aiunit.vision.h9a;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.la7;
import com.oplus.aiunit.vision.lw6;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.tpe;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.archv2.section.Section;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseEditingSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/foundation/archv2/section/Section;", "Lcom/oplus/aiunit/vision/h9a;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseEditingSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseEditingSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,526:1\n95#2,14:527\n1#3:541\n36#4:542\n*S KotlinDebug\n*F\n+ 1 BaseEditingSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection\n*L\n192#1:527,14\n404#1:542\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseEditingSection extends Section implements h9a {
    public final ala<EditingFragment, EditingVM> c;
    public View d;
    public ViewGroup e;
    public final BaseActivity f;
    public final Resources g;
    public final Context h;
    public final Lazy i;
    public final vpa j;
    public final lw6 k;
    public final ArrayList<Animator> l;
    public final ArrayList<Animator> m;
    public AnimatorSet n;
    public pd6 o;
    public int p;

    /* compiled from: BaseEditingSection.kt */
    /* loaded from: classes10.dex */
    public class a implements GestureRecognizerView2.a {

        /* renamed from: a  reason: collision with root package name */
        public float f14685a = 1.0f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean a(float f, float f2) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean c(float f, float f2) {
            han.d(BaseEditingSection.this.j, "Preview/AnimationCommand", new c.C0956c(f, f2));
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean d(float f, float f2, float f3, float f4, kdj kdj) {
            Intrinsics.checkNotNullParameter(kdj, "detector");
            han.d(BaseEditingSection.this.j, "Preview/AnimationCommand", new c.b(f4 / this.f14685a, f, f2));
            this.f14685a = f4;
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean e(float f, float f2) {
            han.d(BaseEditingSection.this.j, "Preview/AnimationCommand", c.h.f14991a);
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean onDoubleTap() {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public boolean onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }
    }

    /* compiled from: BaseEditingSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addExtraViewToBaseUIView] view already has parent, add failed";
        }
    }

    /* compiled from: BaseEditingSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addExtraViewToBaseView] view already has parent, add failed";
        }
    }

    /* compiled from: BaseEditingSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<LayoutInflater> {
        final /* synthetic */ BaseEditingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseEditingSection baseEditingSection) {
            super(0);
            this.this$0 = baseEditingSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LayoutInflater invoke() {
            Object systemService = this.this$0.f.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            return (LayoutInflater) systemService;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEditingSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Resources resources;
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.c = ala;
        FragmentActivity requireActivity = ala.Y().requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        this.f = (BaseActivity) requireActivity;
        Context context = ala.Y().getContext();
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        this.g = resources;
        this.h = ala.Y().getContext();
        this.i = LazyKt.lazy(new d(this));
        this.j = ala.K();
        this.k = new lw6();
        this.l = new ArrayList<>();
        this.m = new ArrayList<>();
        this.p = -1;
    }

    @Override // com.oplus.aiunit.vision.h9a
    public int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pv0
    public void N(tpe.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "func");
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.addListener(new ap1(cVar));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00df A[ADDED_TO_REGION] */
    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r12) {
        /*
        // Method dump skipped, instructions count: 305
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):void");
    }

    @Override // com.oplus.aiunit.vision.h9a
    public void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            boolean t = kw6.t(pd6.f8441a);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (t && l0() != 0) {
                layoutParams.width = viewGroup.getContext().getResources().getDimensionPixelOffset(l0());
            } else if (!t && j0() != 0) {
                layoutParams.height = viewGroup.getContext().getResources().getDimensionPixelOffset(j0());
            }
            viewGroup.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if (r0.isRunning() == true) goto L_0x002e;
     */
    @Override // com.oplus.gallery.foundation.archv2.section.Section
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c0() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onPageAssembled "
            r0.<init>(r1)
            java.lang.Class r1 = r4.getClass()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "BaseEditingSection"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
            android.animation.AnimatorSet r0 = r4.n
            r1 = 0
            if (r0 == 0) goto L_0x002d
            boolean r0 = r0.isRunning()
            r3 = 1
            if (r0 != r3) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r3 = r1
        L_0x002e:
            if (r3 == 0) goto L_0x0037
            android.animation.AnimatorSet r0 = r4.n
            if (r0 == 0) goto L_0x0037
            r0.cancel()
        L_0x0037:
            android.view.View r0 = r4.d
            if (r0 != 0) goto L_0x003c
            goto L_0x003f
        L_0x003c:
            r0.setVisibility(r1)
        L_0x003f:
            java.util.ArrayList<android.animation.Animator> r0 = r4.l
            android.animation.AnimatorSet r0 = com.oplus.aiunit.vision.nd6.f(r0, r2)
            r4.n = r0
            com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r0 = r4.c
            com.oplus.gallery.photoeditor.EditingFragment r0 = r0.Y()
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r0 = r0.k()
            r4.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.c0():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0029, code lost:
        if (r0.isRunning() == true) goto L_0x002d;
     */
    @Override // com.oplus.gallery.foundation.archv2.section.Section
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d0() {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onPageDisassembled "
            r0.<init>(r1)
            java.lang.Class r1 = r3.getClass()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "BaseEditingSection"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            android.animation.AnimatorSet r0 = r3.n
            if (r0 == 0) goto L_0x002c
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r1 = 0
        L_0x002d:
            if (r1 == 0) goto L_0x0036
            android.animation.AnimatorSet r0 = r3.n
            if (r0 == 0) goto L_0x0036
            r0.cancel()
        L_0x0036:
            java.util.ArrayList<android.animation.Animator> r0 = r3.m
            com.oplus.aiunit.vision.mok r1 = new com.oplus.aiunit.vision.mok
            r2 = 6
            r1.<init>(r3, r2)
            android.animation.AnimatorSet r0 = com.oplus.aiunit.vision.nd6.f(r0, r1)
            r3.n = r0
            if (r0 != 0) goto L_0x004f
            android.view.View r3 = r3.d
            if (r3 != 0) goto L_0x004b
            goto L_0x004f
        L_0x004b:
            r0 = 4
            r3.setVisibility(r0)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.d0():void");
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final ViewGroup e() {
        return this.e;
    }

    public final void e0(ObjectAnimator objectAnimator) {
        Intrinsics.checkNotNullParameter(objectAnimator, "animator");
        this.l.add(objectAnimator);
    }

    public final void f0(View view, View view2) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null) {
            kg8.P("BaseEditingSection", null, b.INSTANCE, 2);
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.c.e().findViewById(R$id.photo_editor_ui_framework);
        if (view2 != null) {
            i = relativeLayout.indexOfChild(view2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            relativeLayout.addView(view, i);
        } else {
            relativeLayout.addView(view);
        }
    }

    public final void g0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null) {
            kg8.P("BaseEditingSection", null, c.INSTANCE, 2);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.c.e().findViewById(R$id.default_preview_area);
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
    }

    public final BaseActivity h0() {
        return this.f;
    }

    public final mth i0() {
        mth mth = (mth) han.b(this.c.K(), "PreviewVM/PreviewAnimationProperties");
        if (mth != null) {
            return mth;
        }
        RectF rectF = new RectF();
        Matrix matrix = new Matrix();
        Pose pose = new Pose();
        ey0 ey0 = new ey0(matrix, matrix, matrix);
        ey0 ey02 = new ey0(pose, pose, pose);
        ey0 ey03 = new ey0(rectF, rectF, rectF);
        return new mth(ey0, ey02, ey0, ey02, ey03, new iy0(zw0.g.h), ey03, rectF, rectF, rectF);
    }

    public int j0() {
        return 0;
    }

    public int k0() {
        return 0;
    }

    public int l0() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pv0
    public boolean m() {
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            return animatorSet.isRunning();
        }
        return false;
    }

    public final e9a m0() {
        Integer num = (Integer) han.b(this.j, "PageManagementVM/StrategyID");
        if (num == null) {
            return null;
        }
        return (e9a) this.c.X().p.get(Integer.valueOf(num.intValue()));
    }

    public final LayoutInflater n0() {
        return (LayoutInflater) this.i.getValue();
    }

    public final ala<EditingFragment, EditingVM> o0() {
        return this.c;
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onCreate() {
        boolean z;
        boolean z2;
        View view;
        View inflate;
        kg8.e("BaseEditingSection", "onCreate " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
        Integer valueOf = Integer.valueOf(k0());
        boolean z3 = false;
        if (valueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        ala<EditingFragment, EditingVM> ala = this.c;
        if (valueOf != null) {
            this.e = (ViewGroup) ala.e().findViewById(valueOf.intValue());
        }
        lw6 lw6 = this.k;
        lw6.c(this.f);
        Integer valueOf2 = Integer.valueOf(C(ala.Y().k()));
        if (valueOf2.intValue() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            valueOf2 = null;
        }
        if (!(valueOf2 == null || (inflate = n0().inflate(valueOf2.intValue(), this.e, false)) == null)) {
            Intrinsics.checkNotNull(inflate);
            this.d = inflate;
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.addView(inflate);
            }
        }
        lw6.d(this, null);
        e9a m0 = m0();
        if (m0 != null && m0.u() == 1) {
            z3 = true;
        }
        if (z3 && (view = this.d) != null) {
            ObjectAnimator a2 = nd6.a(view, true, 180, la7.f6680a, 180);
            Intrinsics.checkNotNullExpressionValue(a2, "createAlphaAnimator(...)");
            e0(a2);
        }
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onDestroy() {
        kg8.e("BaseEditingSection", "onDestroy " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
        View view = this.d;
        if (view != null) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            this.d = null;
        }
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onPause() {
        kg8.e("BaseEditingSection", "onPause " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onResume() {
        kg8.e("BaseEditingSection", "onResume " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onStart() {
        kg8.e("BaseEditingSection", "onStart " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public void onStop() {
        kg8.e("BaseEditingSection", "onStop " + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), null);
    }

    public final vpa p0() {
        return this.j;
    }

    public final void q0(long j) {
        han.e(this.j, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, j, null, null, null, false, 4015));
    }

    @Override // com.oplus.aiunit.vision.h9a
    public List<Integer> r() {
        return CollectionsKt.emptyList();
    }

    public final void s0(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.c.e().post(runnable);
    }

    public final void t0(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.c.e().postDelayed(runnable, j);
    }

    public final void u0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((RelativeLayout) this.c.e().findViewById(R$id.photo_editor_ui_framework)).removeView(view);
    }

    public final void v0(long j) {
        han.e(this.j, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, j, 0, i0().i, null, null, false, 3917));
    }
}
