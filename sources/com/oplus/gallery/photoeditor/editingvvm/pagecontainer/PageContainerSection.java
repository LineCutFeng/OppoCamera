package com.oplus.gallery.photoeditor.editingvvm.pagecontainer;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lw6;
import com.oplus.aiunit.vision.m8h;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageContainerSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageContainerSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPageContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageContainerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageContainerSection\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,572:1\n379#2,2:573\n350#2:575\n368#2:576\n392#2,2:577\n*S KotlinDebug\n*F\n+ 1 PageContainerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageContainerSection\n*L\n526#1:573,2\n527#1:575\n528#1:576\n529#1:577,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PageContainerSection extends BaseEditingSection {
    public static final int F = R$layout.photo_editor_frame_layout;
    public static final int G = R$layout.photo_editor_frame_layout_landscape;
    public static final doj H = new doj(PageContainerSection.class);
    public int A;
    public int B;
    public int C;
    public View q;
    public View r;
    public View s;
    public View t;
    public View u;
    public View v;
    public View x;
    public View y;
    public View z;
    public int w = -1;
    public final b D = new b(this);
    public final c E = new c(this);

    /* compiled from: PageContainerSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14967a;

        static {
            int[] iArr = new int[WindowSizeForm.values().length];
            try {
                iArr[WindowSizeForm.STANDARD_LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WindowSizeForm.TABLET_LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14967a = iArr;
        }
    }

    /* compiled from: PageContainerSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PageContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PageContainerSection pageContainerSection) {
            super(1);
            this.this$0 = pageContainerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            PageContainerSection pageContainerSection = this.this$0;
            int i = PageContainerSection.F;
            pageContainerSection.x0(z);
        }
    }

    /* compiled from: PageContainerSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PageContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PageContainerSection pageContainerSection) {
            super(1);
            this.this$0 = pageContainerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            PageContainerSection pageContainerSection = this.this$0;
            int i2 = PageContainerSection.F;
            AppUiResponder.b k = pageContainerSection.c.Y().k();
            if (pageContainerSection.w != pageContainerSection.C(k)) {
                pageContainerSection.k.a(new pd6(k, false));
            }
            this.this$0.z0();
        }
    }

    /* compiled from: PageContainerSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateBackgroundMaskViewHeight do nothing.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PageContainerSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return G;
        }
        return F;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0282, code lost:
        if ((r4 != null ? r4.bottomMargin : 0) != r16.C) goto L_0x0284;
     */
    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r17, int r18, com.oplus.aiunit.vision.pd6 r19) {
        /*
        // Method dump skipped, instructions count: 996
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection.b0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, int, com.oplus.aiunit.vision.pd6):void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        ViewStub viewStub;
        ViewGroup viewGroup;
        int i;
        kg8.e("PageContainerSection", "onCreate " + Reflection.getOrCreateKotlinClass(PageContainerSection.class).getSimpleName(), null);
        vpa vpa = this.j;
        han.l(vpa, "PageManagementVM/StatusBarState", this.D);
        han.l(vpa, "PageManagementVM/StrategyID", this.E);
        ala<EditingFragment, EditingVM> ala = this.c;
        FragmentActivity activity = ala.Y().getActivity();
        if (activity != null) {
            viewStub = (ViewStub) activity.findViewById(R$id.picture3d_editor_container_view_stub);
        } else {
            viewStub = null;
        }
        if (viewStub != null) {
            viewStub.setLayoutResource(C(ala.Y().k()));
            viewStub.inflate();
        }
        wp4.d.b(ala.Y().getContext());
        wp4.a(ala.Y().getContext());
        FragmentActivity activity2 = ala.Y().getActivity();
        if (activity2 == null || (viewGroup = (ViewGroup) activity2.findViewById(R$id.photo_editor_ui_framework)) == null) {
            viewGroup = null;
        } else {
            this.q = viewGroup.findViewById(R$id.left_safe_area);
            this.r = viewGroup.findViewById(R$id.right_safe_area);
            this.s = viewGroup.findViewById(R$id.right_masking);
            this.t = viewGroup.findViewById(R$id.title_bar_container);
            this.u = viewGroup.findViewById(R$id.toolbar_container);
            this.v = viewGroup.findViewById(R$id.default_preview_area);
            this.x = viewGroup.findViewById(R$id.compare_button);
            this.y = viewGroup.findViewById(R$id.title_bar_background_mask_view);
            this.z = viewGroup.findViewById(R$id.toolbar_background_mask_view);
        }
        this.e = viewGroup;
        FragmentActivity activity3 = ala.Y().getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        lw6 lw6 = this.k;
        lw6.c((BaseActivity) activity3);
        lw6.d(this, null);
        Context context = ala.Y().getContext();
        int i2 = m8h.f7080a;
        if (ps7.f()) {
            i = context.getResources().getColor(R$color.picture3d_photoPage_background_gray);
        } else {
            i = context.getResources().getColor(R$color.picture3d_photoPage_background_normal);
        }
        ala.e().setBackgroundColor(i);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.c.e().setBackgroundColor(0);
        vpa vpa = this.j;
        vpa.h("PageManagementVM/StatusBarState", this.D);
        vpa.h("PageManagementVM/StrategyID", this.E);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.photo_editor_ui_framework), Integer.valueOf(R$id.left_safe_area), Integer.valueOf(R$id.right_safe_area), Integer.valueOf(R$id.right_masking), Integer.valueOf(R$id.title_bar_container), Integer.valueOf(R$id.toolbar_container), Integer.valueOf(R$id.default_preview_area), Integer.valueOf(R$id.compare_button), Integer.valueOf(R$id.toolbar_background_mask_view), Integer.valueOf(R$id.title_bar_background_mask_view)});
    }

    public final void x0(boolean z) {
        nl.f("[onImmersiveChanged] shouldShow=", z, "PageContainerSection", null);
        ala<EditingFragment, EditingVM> ala = this.c;
        if (z) {
            ala.Y().R1();
        } else {
            ala.Y().t();
        }
    }

    public final void y0(boolean z) {
        int i;
        View view = this.z;
        int i2 = 0;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.y;
        if (view2 != null) {
            if (!z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }

    public final void z0() {
        Integer num;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        int i5 = 0;
        boolean z2 = true;
        Set of = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R$id.strategy_adjustment), Integer.valueOf(R$id.strategy_filter), Integer.valueOf(R$id.strategy_beauty), Integer.valueOf(R$id.strategy_editing_page)});
        e9a m0 = m0();
        if (m0 != null) {
            num = Integer.valueOf(m0.e());
        } else {
            num = null;
        }
        if (!CollectionsKt.contains(of, num)) {
            y0(false);
            return;
        }
        y0(true);
        ala<EditingFragment, EditingVM> ala = this.c;
        Resources resources = ala.e().getResources();
        AppUiResponder.b k = ala.Y().k();
        boolean t = kw6.t(k);
        AppUiResponder.ScreenMode screenMode = k.g.f14056a;
        if (screenMode == AppUiResponder.ScreenMode.SMALL) {
            z = true;
        } else {
            z = false;
        }
        if (screenMode != AppUiResponder.ScreenMode.LARGE) {
            z2 = false;
        }
        if (t) {
            View view = this.z;
            if (view != null) {
                view.setBackground(resources.getDrawable(R$drawable.photo_editor_view_right_mask, null));
            }
        } else {
            View view2 = this.z;
            if (view2 != null) {
                view2.setBackground(resources.getDrawable(R$drawable.photo_editor_view_bottom_mask, null));
            }
        }
        AppUiResponder.b k2 = ala.Y().k();
        Resources resources2 = ala.e().getResources();
        boolean t2 = kw6.t(k2);
        View view3 = this.u;
        if (view3 == null || (layoutParams5 = view3.getLayoutParams()) == null) {
            i = 0;
        } else {
            i = layoutParams5.height;
        }
        View view4 = this.u;
        if (view4 == null || (layoutParams4 = view4.getLayoutParams()) == null) {
            i2 = 0;
        } else {
            i2 = layoutParams4.width;
        }
        View view5 = this.t;
        if (view5 == null || (layoutParams3 = view5.getLayoutParams()) == null) {
            i3 = 0;
        } else {
            i3 = layoutParams3.height;
        }
        int i6 = R$dimen.picture3d_editor_mask_view_tool_bar_increment;
        int dimensionPixelOffset = resources2.getDimensionPixelOffset(i6) + i2;
        if (!t2) {
            dimensionPixelOffset = resources2.getDimensionPixelOffset(i6) + i + i3;
        }
        View view6 = this.t;
        if (view6 == null || (layoutParams2 = view6.getLayoutParams()) == null) {
            i4 = 0;
        } else {
            i4 = layoutParams2.height;
        }
        int dimensionPixelOffset2 = ala.e().getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_mask_view_title_bar_increment) + i4;
        View view7 = this.r;
        if (!(view7 == null || (layoutParams = view7.getLayoutParams()) == null)) {
            i5 = layoutParams.width;
        }
        if (!t) {
            View view8 = this.z;
            if (view8 != null) {
                ViewGroup.LayoutParams layoutParams6 = view8.getLayoutParams();
                layoutParams6.height = dimensionPixelOffset;
                view8.setLayoutParams(layoutParams6);
            }
        } else if (t && z) {
            int i7 = dimensionPixelOffset + i5;
            View view9 = this.z;
            if (view9 != null) {
                ViewGroup.LayoutParams layoutParams7 = view9.getLayoutParams();
                layoutParams7.width = i7;
                view9.setLayoutParams(layoutParams7);
            }
            View view10 = this.y;
            if (view10 != null) {
                ViewGroup.LayoutParams layoutParams8 = view10.getLayoutParams();
                layoutParams8.height = dimensionPixelOffset2;
                view10.setLayoutParams(layoutParams8);
            }
        } else if (!t || !z2) {
            kg8.c("PageContainerSection", 3, d.INSTANCE);
        } else {
            int i8 = dimensionPixelOffset + i5;
            View view11 = this.z;
            if (view11 != null) {
                ViewGroup.LayoutParams layoutParams9 = view11.getLayoutParams();
                layoutParams9.width = i8;
                view11.setLayoutParams(layoutParams9);
            }
            View view12 = this.y;
            if (view12 != null) {
                ViewGroup.LayoutParams layoutParams10 = view12.getLayoutParams();
                layoutParams10.height = dimensionPixelOffset2;
                view12.setLayoutParams(layoutParams10);
            }
        }
    }
}
