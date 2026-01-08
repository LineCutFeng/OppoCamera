package com.oplus.gallery.photoeditor.editingvvm.airepair;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.AIRepairIntroductionDialog;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.b41;
import com.oplus.aiunit.vision.c41;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.j3a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.pf;
import com.oplus.aiunit.vision.ts7;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.yld;
import com.oplus.aiunit.vision.zmi;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIRepairSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIRepairSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,488:1\n1#2:489\n*E\n"})
/* loaded from: classes10.dex */
public final class AIRepairSection extends BaseEditingSection {
    public static final doj y = new doj(AIRepairSection.class);
    public AIRepairEffectView q;
    public AIRepairStateView r;
    public View s;
    public ImageButton t;
    public AIWatermarkView u;
    public final b v = new b(this);
    public final c w = new c(this);
    public final d x = new d(this);

    /* compiled from: AIRepairSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14767a;

        static {
            int[] iArr = new int[AIRepairType.values().length];
            try {
                iArr[AIRepairType.DEREFLECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIRepairType.DEBLURING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIRepairType.DEGLARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIRepairType.DEFOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14767a = iArr;
        }
    }

    /* compiled from: AIRepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<pf, Unit> {
        final /* synthetic */ AIRepairSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIRepairSection aIRepairSection) {
            super(1);
            this.this$0 = aIRepairSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pf pfVar) {
            invoke(pfVar);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:96:0x01d4  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.pf r17) {
            /*
            // Method dump skipped, instructions count: 625
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection.b.invoke(com.oplus.aiunit.vision.pf):void");
        }
    }

    /* compiled from: AIRepairSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<List<? extends AIRepairIntroductionDialog>, Unit> {
        final /* synthetic */ AIRepairSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIRepairSection aIRepairSection) {
            super(1);
            this.this$0 = aIRepairSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AIRepairIntroductionDialog> list) {
            invoke((List<AIRepairIntroductionDialog>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<AIRepairIntroductionDialog> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            kg8.e("AIRepairSection", "[introductionViewDataList] size:" + list.size(), null);
            AIRepairSection aIRepairSection = this.this$0;
            doj doj = AIRepairSection.y;
            aIRepairSection.getClass();
            Context requireContext = aIRepairSection.c.Y().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            AIRepairIntroductionBuilder aIRepairIntroductionBuilder = new AIRepairIntroductionBuilder(requireContext, list);
            aIRepairIntroductionBuilder.setOnDismissListener(new yld(aIRepairSection, 1));
            aIRepairIntroductionBuilder.show();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIRepairSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final void A0() {
        RelativeLayout.LayoutParams layoutParams;
        boolean z;
        AIWatermarkView aIWatermarkView = this.u;
        if (aIWatermarkView != null) {
            ViewGroup.LayoutParams layoutParams2 = aIWatermarkView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                kg8.o("AIRepairSection", "[updateWatermarkViewPosition] error, can't find layoutParams", null);
                return;
            }
            int i = R$id.title_bar_container;
            layoutParams.addRule(2, i);
            layoutParams.addRule(14);
            ala<EditingFragment, EditingVM> ala = this.c;
            AppUiResponder.b k = ala.Y().k();
            boolean t = kw6.t(k);
            if (k.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                z = true;
            } else {
                z = false;
            }
            BaseActivity baseActivity = this.f;
            if (t || z) {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height_landscape);
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height);
                layoutParams.bottomMargin = -((RelativeLayout) ala.e().findViewById(i)).getPaddingTop();
            }
            aIWatermarkView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.photo_editor_ai_repair_toolbar_landscape;
        }
        return R$layout.photo_editor_ai_repair_toolbar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        AIRepairStateView aIRepairStateView = this.r;
        if (aIRepairStateView != null) {
            aIRepairStateView.post(new b41(this, 7));
        }
        x0();
        View view = this.s;
        if (view != null) {
            view.post(new c41(this, 3));
        }
        AIWatermarkView aIWatermarkView = this.u;
        if (aIWatermarkView != null) {
            aIWatermarkView.post(new d41(this, 8));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_ai_repair_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_ai_repair_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        View inflate = n0().inflate(R$layout.picture3d_editor_tips_interactive_view, (ViewGroup) ((RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework)), false);
        Intrinsics.checkNotNull(inflate);
        ImageButton imageButton = null;
        f0(inflate, null);
        this.s = inflate;
        ImageButton imageButton2 = (ImageButton) inflate.findViewById(R$id.tips_button);
        if (imageButton2 != null) {
            imageButton2.setEnabled(false);
            imageButton2.setOnClickListener(new ts7(this, 4));
            imageButton = imageButton2;
        }
        this.t = imageButton;
        y0();
        nd6.d(this.s, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
        vpa vpa = this.j;
        han.i(vpa, "AIRepairVM/RepairStatus", "AIRepairSection", this.v);
        han.i(vpa, "AIRepairVM/IntroductionViewData", "AIRepairSection", this.w);
        han.l(vpa, "OperatingVM/ModifyState", this.x);
        zmi.a(ala.Y().getActivity(), 60.0f);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        zmi.a(this.c.Y().getActivity(), 0.0f);
        vpa vpa = this.j;
        han.r(vpa, "AIRepairVM/RepairStatus", "AIRepairSection", this.v);
        han.r(vpa, "AIRepairVM/IntroductionViewData", "AIRepairSection", this.w);
        vpa.h("OperatingVM/ModifyState", this.x);
        View view = this.s;
        if (view != null) {
            u0(view);
        }
        View view2 = this.u;
        if (view2 != null) {
            u0(view2);
        }
        AIRepairEffectView aIRepairEffectView = this.q;
        if (aIRepairEffectView != null) {
            aIRepairEffectView.setRepairProgressListener(null);
            aIRepairEffectView.e();
            aIRepairEffectView.f = null;
            aIRepairEffectView.setContentDrawingOutBoundGetter(null);
            u0(aIRepairEffectView);
        }
        View view3 = this.r;
        if (view3 != null) {
            u0(view3);
        }
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void onWindowFocusChanged(boolean z) {
        han.e(this.j, "AIRepairVM/FocusChanged", Boolean.valueOf(z));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf(Integer.valueOf(R$id.ai_repair_list));
    }

    public final void x0() {
        RelativeLayout.LayoutParams layoutParams;
        ala<EditingFragment, EditingVM> ala = this.c;
        View findViewById = ala.e().findViewById(R$id.compare_button);
        ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.removeRule(8);
            layoutParams.removeRule(3);
            layoutParams.addRule(2, R$id.editor_ai_watermark_root_view);
            layoutParams.topMargin = 0;
            layoutParams.setMarginEnd(ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_compare_button_margin_end_portrait));
            layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_end);
            findViewById.setLayoutParams(layoutParams);
        }
    }

    public final void y0() {
        AppUiResponder.b k = this.c.Y().k();
        View view = this.s;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            AppUiResponder.ScreenMode screenMode = k.g.f14056a;
            AppUiResponder.ScreenMode screenMode2 = AppUiResponder.ScreenMode.SMALL;
            BaseActivity baseActivity = this.f;
            if (screenMode == screenMode2 && k.e.f14056a.intValue() == 2) {
                WindowSizeForm.Companion.getClass();
                if (WindowSizeForm.a.a(k) != WindowSizeForm.TABLET_LANDSCAPE) {
                    layoutParams.addRule(19, R$id.default_preview_area);
                    layoutParams.setMarginEnd(baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_end_small_landscape));
                    layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_top_small_landscape);
                    view.setLayoutParams(layoutParams);
                }
            }
            layoutParams.setMarginEnd(baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_end));
            layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_top);
            if (kw6.t(k)) {
                layoutParams.addRule(19, R$id.toolbar_container);
            } else {
                layoutParams.addRule(21);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    public final void z0() {
        j3a<RectF> j3a;
        RectF a2;
        AIRepairStateView aIRepairStateView = this.r;
        if (aIRepairStateView != null) {
            ala<EditingFragment, EditingVM> ala = this.c;
            Resources resources = ala.e().getResources();
            int i = R$dimen.picture3d_ai_repair_state_view_margin;
            int dimensionPixelSize = resources.getDimensionPixelSize(i);
            mth mth = (mth) han.b(this.j, "PreviewVM/PreviewAnimationProperties");
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (mth == null || (j3a = mth.e) == null || (a2 = j3a.a()) == null) {
                kg8.o("AIRepairSection", "[updateStateViewPosition] can't not calculate topMargin because drawingOutBound is null", null);
            } else {
                int i2 = ((int) a2.bottom) + dimensionPixelSize;
                Resources resources2 = ala.e().getResources();
                View findViewById = ala.e().findViewById(R$id.title_bar_container);
                Rect rect = new Rect();
                findViewById.getGlobalVisibleRect(rect);
                int dimensionPixelSize2 = resources2.getDimensionPixelSize(R$dimen.picture3d_ai_repair_watermark_height);
                int min = Math.min(i2, ((rect.top - dimensionPixelSize2) - resources2.getDimensionPixelSize(i)) - resources2.getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_progress_capsule_state_layout_height));
                ViewGroup.LayoutParams layoutParams = aIRepairStateView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = min;
                    aIRepairStateView.setLayoutParams(marginLayoutParams);
                }
            }
            aIRepairStateView.bringToFront();
        }
    }

    /* compiled from: AIRepairSection.kt */
    @SourceDebugExtension({"SMAP\nAIRepairSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairSection$onModifyStateChanged$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,488:1\n262#2,2:489\n*S KotlinDebug\n*F\n+ 1 AIRepairSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairSection$onModifyStateChanged$1\n*L\n100#1:489,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AIRepairSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIRepairSection aIRepairSection) {
            super(1);
            this.this$0 = aIRepairSection;
        }

        public final void invoke(boolean z) {
            nl.f("[onModifyStateChanged] is change :", z, "AIRepairSection", null);
            AIRepairSection aIRepairSection = this.this$0;
            int i = 8;
            if (aIRepairSection.u == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                Context context = aIRepairSection.c.e().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                AIWatermarkView aIWatermarkView = new AIWatermarkView(context, null);
                aIRepairSection.f0(aIWatermarkView, null);
                aIWatermarkView.setVisibility(8);
                aIWatermarkView.setLayoutParams(layoutParams);
                aIRepairSection.u = aIWatermarkView;
                aIRepairSection.A0();
            }
            AIWatermarkView aIWatermarkView2 = this.this$0.u;
            if (aIWatermarkView2 != null) {
                if (z) {
                    i = 0;
                }
                aIWatermarkView2.setVisibility(i);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
