package com.oplus.gallery.photoeditor.editingvvm.repair;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bm2;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hld;
import com.oplus.aiunit.vision.iti;
import com.oplus.aiunit.vision.jti;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kti;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lti;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pge;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.qti;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RepairSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/repair/RepairSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRepairSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepairSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/repair/RepairSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
/* loaded from: classes10.dex */
public class RepairSection extends BaseEditingSection {
    public static final doj F = new doj(RepairSection.class);
    public ObjectAnimator A;
    public AnimatorSet B;
    public Drawable C;
    public final a D = new a(this);
    public final b E = new b(this);
    public View q;
    public int r;
    public RelativeLayout s;
    public View t;
    public RelativeLayout u;
    public RelativeLayout v;
    public gmd<Unit> w;
    public int x;
    public ObjectAnimator y;
    public ObjectAnimator z;

    /* compiled from: RepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $status;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$status = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAnimation] status=" + this.$status;
        }
    }

    /* compiled from: RepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ RepairSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RepairSection repairSection) {
            super(0);
            this.this$0 = repairSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateAnimation. mRefreshBgView  getVisibility = ");
            View view = this.this$0.t;
            sb.append(view != null ? Integer.valueOf(view.getVisibility()) : null);
            return sb.toString();
        }
    }

    /* compiled from: RepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAnimation] status=ANIMATION_LOADING";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RepairSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(RepairSection repairSection) {
        han.e(repairSection.j, "NotificationVM/NotificationAction", new hld(R$string.picture3d_editor_text_network_cancel, R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, R$string.picture_button_cancel, repairSection.D));
    }

    public final void A0(int i) {
        kg8.i("RepairSection", new c(i), 2);
        if (i == 1) {
            kg8.i("RepairSection", e.INSTANCE, 2);
            y0();
            View view = this.t;
            if (view != null) {
                view.setVisibility(0);
            }
            RelativeLayout relativeLayout = this.v;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
        } else if (i == 2) {
            C0();
            RelativeLayout relativeLayout2 = this.v;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(4);
            }
            Drawable drawable = this.C;
            if (drawable instanceof AnimatedImageDrawable) {
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
                ((AnimatedImageDrawable) drawable).start();
            }
            AnimatorSet animatorSet = this.B;
            if (animatorSet != null) {
                animatorSet.start();
            }
            RelativeLayout relativeLayout3 = this.u;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
        } else if (i == 4) {
            RelativeLayout relativeLayout4 = this.s;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(4);
            }
        } else if (i == 8) {
            kg8.i("RepairSection", new d(this), 2);
            y0();
        }
    }

    public final void B0(View view) {
        qti qti = (qti) han.b(this.j, "RepairVM/UiState");
        if (qti == null) {
            qti = new qti(null, false, null, 0, 127);
        }
        RectF rectF = qti.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (rectF != null) {
            int i = this.r;
            layoutParams2.width = ((int) (rectF.right - rectF.left)) + i;
            layoutParams2.height = ((int) (rectF.bottom - rectF.top)) + i;
            if (ResourceUtils.e(view.getContext())) {
                layoutParams2.setMargins(0, (int) rectF.top, (int) rectF.left, 0);
            } else {
                layoutParams2.setMargins((int) rectF.left, (int) rectF.top, 0, 0);
            }
        }
        view.setLayoutParams(layoutParams2);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_doodle_toolbar_landscape;
        }
        return R$layout.picture3d_editor_doodle_toolbar;
    }

    public final void C0() {
        qti qti = (qti) han.b(this.j, "RepairVM/UiState");
        if (qti == null) {
            qti = new qti(null, false, null, 0, 127);
        }
        RectF rectF = qti.b;
        if (rectF != null) {
            int i = ((int) (rectF.bottom - rectF.top)) + this.r;
            ObjectAnimator objectAnimator = this.y;
            if (objectAnimator != null) {
                int i2 = this.x;
                objectAnimator.setFloatValues((float) (i - i2), (float) (0 - i2));
            }
            ObjectAnimator objectAnimator2 = this.z;
            if (objectAnimator2 != null) {
                int i3 = this.x;
                objectAnimator2.setFloatValues((float) (0 - i3), (float) ((-i) - i3));
            }
            ObjectAnimator objectAnimator3 = this.A;
            if (objectAnimator3 != null) {
                objectAnimator3.setFloatValues(0.0f, -((float) i));
            }
        }
        View view = this.t;
        if (view != null) {
            B0(view);
        }
        RelativeLayout relativeLayout = this.u;
        if (relativeLayout != null) {
            B0(relativeLayout);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        int i2;
        ViewGroup viewGroup;
        Integer num;
        Integer num2;
        Integer num3;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        boolean t = kw6.t(pd6.f8441a);
        Resources resources = this.g;
        RelativeLayout.LayoutParams layoutParams = null;
        if (!t && (viewGroup = this.e) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 != null) {
                num = Integer.valueOf(layoutParams2.height);
            } else {
                num = null;
            }
            if (resources != null) {
                num2 = Integer.valueOf(resources.getDimensionPixelOffset(R$dimen.picture3d_bottom_container_bar_height));
            } else {
                num2 = null;
            }
            if (!Intrinsics.areEqual(num, num2)) {
                if (layoutParams2 != null) {
                    if (resources != null) {
                        num3 = Integer.valueOf(resources.getDimensionPixelOffset(R$dimen.picture3d_bottom_container_bar_height));
                    } else {
                        num3 = null;
                    }
                    layoutParams2.height = num3.intValue();
                }
                ViewGroup viewGroup2 = this.e;
                if (viewGroup2 != null) {
                    viewGroup2.setLayoutParams(layoutParams2);
                }
            }
        }
        AppUiResponder.b bVar = pd6.f8441a;
        boolean t2 = kw6.t(bVar);
        int C = C(bVar);
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            if (C != 0 || !t2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewGroup3.setVisibility(i2);
        }
        EditorCompareButton editorCompareButton = (EditorCompareButton) this.c.e().findViewById(R$id.compare_button);
        if (editorCompareButton != null) {
            ViewGroup.LayoutParams layoutParams3 = editorCompareButton.getLayoutParams();
            if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams3;
            }
            int i3 = R$dimen.picture3d_editor_compare_button_margin_bottom_portrait;
            if (resources != null) {
                int dimensionPixelOffset = resources.getDimensionPixelOffset(i3);
                if (layoutParams != null) {
                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, dimensionPixelOffset);
                }
            }
        }
        View view = this.t;
        if (view != null) {
            view.post(new bm2(this, 3));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_bottom_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        RelativeLayout relativeLayout;
        ImageView imageView;
        Drawable drawable;
        RelativeLayout.LayoutParams layoutParams;
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        View e2 = ala.e();
        int i = R$id.photo_editor_ui_framework;
        View inflate = n0().inflate(R$layout.picture3d_editor_ai_repair_menu_layout, (ViewGroup) e2.findViewById(i), false);
        this.q = inflate;
        if (inflate != null) {
            f0(inflate, ala.e().findViewById(R$id.compare_button));
            ViewGroup.LayoutParams layoutParams2 = inflate.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                int i2 = R$id.toolbar_container;
                layoutParams.addRule(2, i2);
                layoutParams.addRule(8, i2);
                layoutParams.addRule(14, i2);
            }
        }
        kg8.i("RepairSection", kti.INSTANCE, 2);
        View inflate2 = n0().inflate(R$layout.picture3d_ai_repair_loading, (ViewGroup) ala.e().findViewById(i), false);
        if (inflate2 instanceof RelativeLayout) {
            relativeLayout = (RelativeLayout) inflate2;
        } else {
            relativeLayout = null;
        }
        this.v = relativeLayout;
        if (relativeLayout != null) {
            imageView = (ImageView) relativeLayout.findViewById(R$id.loading_gif);
        } else {
            imageView = null;
        }
        if (imageView != null) {
            drawable = imageView.getDrawable();
        } else {
            drawable = null;
        }
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
        RelativeLayout relativeLayout2 = this.v;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(4);
        }
        RelativeLayout relativeLayout3 = this.v;
        if (relativeLayout3 != null) {
            f0(relativeLayout3, null);
        }
        this.w = han.h(this.j, "RepairVM/UiState", this.E);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        han.q(this.j, "RepairVM/UiState", this.w, this.E);
        RelativeLayout relativeLayout = this.v;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        y0();
        RelativeLayout relativeLayout2 = this.s;
        if (relativeLayout2 != null) {
            u0(relativeLayout2);
        }
        View view = this.q;
        if (view != null) {
            u0(view);
        }
        RelativeLayout relativeLayout3 = this.v;
        if (relativeLayout3 != null) {
            u0(relativeLayout3);
        }
        this.s = null;
        this.q = null;
        this.v = null;
    }

    public final void y0() {
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        RelativeLayout relativeLayout = this.u;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        View view = this.t;
        if (view != null) {
            view.setVisibility(4);
        }
        Drawable drawable = this.C;
        if (drawable instanceof AnimatedImageDrawable) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
            ((AnimatedImageDrawable) drawable).stop();
        }
    }

    public final void z0() {
        gmd<Unit> gmd = this.w;
        if (gmd != null) {
            gmd.a(new qti(RepairBeanId.REPAIR_STATUS, false, null, 1, 110));
        }
        gmd<Unit> gmd2 = this.w;
        if (gmd2 != null) {
            gmd2.a(new qti(RepairBeanId.UPDATE_IMAGE_RECTF, true, null, 0, 122));
        }
    }

    /* compiled from: RepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class a implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RepairSection f15004a;

        public a(RepairSection repairSection) {
            this.f15004a = repairSection;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            doj doj = RepairSection.F;
            han.e(this.f15004a.j, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!NetworkMonitor.d) {
                RepairSection.x0(this.f15004a);
                return;
            }
            RepairSection repairSection = this.f15004a;
            doj doj = RepairSection.F;
            repairSection.getClass();
            kg8.i("RepairSection", lti.INSTANCE, 2);
            repairSection.A0(1);
            repairSection.z0();
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }

    /* compiled from: RepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<qti, Unit> {
        final /* synthetic */ RepairSection this$0;

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] init";
            }
        }

        /* compiled from: RepairSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.repair.RepairSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0957b extends Lambda implements Function0<String> {
            public static final C0957b INSTANCE = new C0957b();

            public C0957b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] update image rectf";
            }
        }

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] update animation";
            }
        }

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] reset";
            }
        }

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] show dialog";
            }
        }

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[repairObserver] start repair";
            }
        }

        /* compiled from: RepairSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class g {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15005a;

            static {
                int[] iArr = new int[RepairBeanId.values().length];
                try {
                    iArr[RepairBeanId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RepairBeanId.UPDATE_IMAGE_RECTF.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RepairBeanId.UPDATE_ANIMATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[RepairBeanId.RESET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[RepairBeanId.SHOW_DIALOG.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[RepairBeanId.START_REPAIR.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15005a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RepairSection repairSection) {
            super(1);
            this.this$0 = repairSection;
        }

        public final void invoke(qti qti) {
            AnimatorSet.Builder with;
            Intrinsics.checkNotNullParameter(qti, "it");
            switch (g.f15005a[qti.f9161a.ordinal()]) {
                case 1:
                    kg8.i("RepairSection", a.INSTANCE, 2);
                    RepairSection repairSection = this.this$0;
                    repairSection.C = qti.d;
                    Resources resources = repairSection.g;
                    repairSection.r = resources != null ? resources.getDimensionPixelOffset(R$dimen.picture3d_ai_repair_loading_bg_offset) : 0;
                    View inflate = repairSection.n0().inflate(R$layout.picture3d_ai_repair_refresh, repairSection.e, false);
                    Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
                    RelativeLayout relativeLayout = (RelativeLayout) inflate;
                    repairSection.s = relativeLayout;
                    ImageView imageView = null;
                    repairSection.t = relativeLayout != null ? relativeLayout.findViewById(R$id.ai_repair_bg) : null;
                    RelativeLayout relativeLayout2 = repairSection.s;
                    RelativeLayout relativeLayout3 = relativeLayout2 != null ? (RelativeLayout) relativeLayout2.findViewById(R$id.ai_repair_refresh_layout) : null;
                    repairSection.u = relativeLayout3;
                    if (relativeLayout3 != null) {
                        repairSection.B0(relativeLayout3);
                    }
                    RelativeLayout relativeLayout4 = repairSection.u;
                    if (relativeLayout4 != null) {
                        imageView = (ImageView) relativeLayout4.findViewById(R$id.ai_repair_refresh_gif);
                    }
                    if (imageView != null) {
                        gmd<Unit> gmd = repairSection.w;
                        if (gmd != null) {
                            gmd.a(new qti(RepairBeanId.REFRESH_DRAWABLE, false, imageView.getDrawable(), 0, 118));
                        }
                        View view = repairSection.t;
                        if (view != null) {
                            view.setVisibility(4);
                        }
                        RelativeLayout relativeLayout5 = repairSection.u;
                        if (relativeLayout5 != null) {
                            relativeLayout5.setVisibility(4);
                        }
                        RelativeLayout relativeLayout6 = repairSection.s;
                        if (relativeLayout6 != null) {
                            repairSection.f0(relativeLayout6, repairSection.c.e().findViewById(R$id.compare_button));
                        }
                        qti qti2 = (qti) han.b(repairSection.j, "RepairVM/UiState");
                        if (qti2 == null) {
                            qti2 = new qti(null, false, null, 0, 127);
                        }
                        RectF rectF = qti2.b;
                        if (rectF != null) {
                            int i = ((int) (rectF.bottom - rectF.top)) + repairSection.r;
                            if (resources != null) {
                                int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.picture3d_ai_repair_loading_offset);
                                repairSection.x = dimensionPixelOffset;
                                repairSection.y = ObjectAnimator.ofFloat(repairSection.u, "translationY", (float) (i - dimensionPixelOffset), (float) (0 - dimensionPixelOffset));
                                RelativeLayout relativeLayout7 = repairSection.u;
                                int i2 = repairSection.x;
                                repairSection.z = ObjectAnimator.ofFloat(relativeLayout7, "translationY", (float) (0 - i2), (float) ((-i) - i2));
                                repairSection.A = ObjectAnimator.ofFloat(repairSection.t, "translationY", 0.0f, -((float) i));
                                pge pge = new pge(0.465d, 0.015d, 0.795d, 0.66d);
                                pge pge2 = new pge(0.205d, 0.34d, 0.495d, 1.0d);
                                ObjectAnimator objectAnimator = repairSection.y;
                                if (objectAnimator != null) {
                                    objectAnimator.setDuration(700L);
                                    objectAnimator.setInterpolator(pge);
                                }
                                ObjectAnimator objectAnimator2 = repairSection.z;
                                if (objectAnimator2 != null) {
                                    objectAnimator2.setDuration(700L);
                                    objectAnimator2.setInterpolator(pge2);
                                    objectAnimator2.addListener(new iti(repairSection));
                                }
                                ObjectAnimator objectAnimator3 = repairSection.A;
                                if (objectAnimator3 != null) {
                                    objectAnimator3.setDuration(700L);
                                    objectAnimator3.setInterpolator(pge);
                                    objectAnimator3.addListener(new jti(repairSection));
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                repairSection.B = animatorSet;
                                AnimatorSet.Builder play = animatorSet.play(repairSection.y);
                                if (play != null && (with = play.with(repairSection.A)) != null) {
                                    with.before(repairSection.z);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    kg8.i("RepairSection", C0957b.INSTANCE, 2);
                    RepairSection repairSection2 = this.this$0;
                    doj doj = RepairSection.F;
                    repairSection2.C0();
                    if (qti.c) {
                        this.this$0.A0(1);
                        if (!NetworkMonitor.d) {
                            RepairSection.x0(this.this$0);
                            return;
                        } else if (NetworkMonitor.b()) {
                            gmd<Unit> gmd2 = this.this$0.w;
                            if (gmd2 != null) {
                                gmd2.a(new qti(RepairBeanId.REQUEST_CACHE, false, null, 0, 126));
                                return;
                            }
                            return;
                        } else {
                            gmd<Unit> gmd3 = this.this$0.w;
                            if (gmd3 != null) {
                                gmd3.a(new qti(RepairBeanId.REQUEST_NETWORK, false, null, 0, 126));
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                case 3:
                    kg8.i("RepairSection", c.INSTANCE, 2);
                    RepairSection repairSection3 = this.this$0;
                    int i3 = qti.f;
                    doj doj2 = RepairSection.F;
                    repairSection3.A0(i3);
                    return;
                case 4:
                    kg8.i("RepairSection", d.INSTANCE, 2);
                    RepairSection repairSection4 = this.this$0;
                    doj doj3 = RepairSection.F;
                    repairSection4.getClass();
                    kg8.i("RepairSection", lti.INSTANCE, 2);
                    repairSection4.A0(1);
                    repairSection4.z0();
                    return;
                case 5:
                    kg8.i("RepairSection", e.INSTANCE, 2);
                    RepairSection repairSection5 = this.this$0;
                    doj doj4 = RepairSection.F;
                    RelativeLayout relativeLayout8 = repairSection5.v;
                    if (relativeLayout8 != null) {
                        relativeLayout8.setVisibility(4);
                    }
                    int i4 = qti.g;
                    if (i4 == 4) {
                        RepairSection.x0(this.this$0);
                        return;
                    } else if (i4 == 8) {
                        RepairSection repairSection6 = this.this$0;
                        han.e(repairSection6.j, "NotificationVM/NotificationAction", new hld(R$string.picture3d_enhance_text_doc_certificate_error_tip, R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, R$string.picture3d_photo_editor_repair_dialog_cancel, repairSection6.D));
                        return;
                    } else if (i4 != 16) {
                        RepairSection repairSection7 = this.this$0;
                        han.e(repairSection7.j, "NotificationVM/NotificationAction", new hld(R$string.picture3d_service_busy, R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, R$string.picture3d_photo_editor_repair_dialog_cancel, repairSection7.D));
                        return;
                    } else {
                        RepairSection repairSection8 = this.this$0;
                        int i5 = R$string.picture3d_photo_editor_repair_dialog_poor_network_title;
                        han.e(repairSection8.j, "NotificationVM/NotificationAction", new hld(i5, R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, i5, repairSection8.D));
                        return;
                    }
                case 6:
                    kg8.i("RepairSection", f.INSTANCE, 2);
                    RepairSection repairSection9 = this.this$0;
                    doj doj5 = RepairSection.F;
                    repairSection9.z0();
                    return;
                default:
                    return;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(qti qti) {
            invoke(qti);
            return Unit.INSTANCE;
        }
    }
}
