package com.oplus.gallery.photoeditor.editingvvm.adjustment;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.k1o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kv;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.yv;
import com.oplus.aiunit.vision.zv;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustmentSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustmentSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AdjustmentSection extends BaseEditingSection implements EditorLinearListView.d {
    public static final doj A = new doj(AdjustmentSection.class);
    public AdjustmentMenuAdapter q;
    public View r;
    public GallerySeekbar t;
    public VerticalWrapperLayout u;
    public EditorLinearListView v;
    public gmd<Unit> w;
    public final k1o s = new k1o(new WeakReference(this));
    public final a x = new a(this);
    public final b y = new b(this);
    public final c z = new c(this);

    /* compiled from: AdjustmentSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<kv, Unit> {
        final /* synthetic */ AdjustmentSection this$0;

        /* compiled from: AdjustmentSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0904a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14691a;

            static {
                int[] iArr = new int[AdjustBeanId.values().length];
                try {
                    iArr[AdjustBeanId.RECOVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdjustBeanId.ALGO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AdjustBeanId.RESTORE_AUTO_ADJUST_BUTTON.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AdjustBeanId.UPDATE_RULE_VIEW.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AdjustBeanId.POST_UPDATE_ITEM_VIEW.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AdjustBeanId.UPDATE_ITEM_VIEW.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AdjustBeanId.ADSORPTION_COMPLETE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f14691a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AdjustmentSection adjustmentSection) {
            super(1);
            this.this$0 = adjustmentSection;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(AdjustmentSection adjustmentSection, int i) {
            Intrinsics.checkNotNullParameter(adjustmentSection, "this$0");
            AdjustmentMenuAdapter adjustmentMenuAdapter = adjustmentSection.q;
            if (adjustmentMenuAdapter != null) {
                adjustmentMenuAdapter.Q(i);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(kv kvVar) {
            invoke(kvVar);
            return Unit.INSTANCE;
        }

        public final void invoke(kv kvVar) {
            AdjustEntry adjustEntry;
            Intrinsics.checkNotNullParameter(kvVar, "bean");
            AdjustmentMenuAdapter adjustmentMenuAdapter = null;
            kg8.e("AdjustmentSection", "adjustObserver: " + kvVar.f6477a, null);
            switch (C0904a.f14691a[kvVar.f6477a.ordinal()]) {
                case 1:
                    AdjustmentSection adjustmentSection = this.this$0;
                    doj doj = AdjustmentSection.A;
                    kv kvVar2 = (kv) han.b(adjustmentSection.j, "AdjustmentVM/UiState");
                    if (kvVar2 != null) {
                        AdjustmentMenuAdapter adjustmentMenuAdapter2 = adjustmentSection.q;
                        if (adjustmentMenuAdapter2 != null) {
                            adjustmentMenuAdapter2.O(kvVar2.l);
                        }
                        EditorLinearListView editorLinearListView = adjustmentSection.v;
                        if (editorLinearListView != null) {
                            editorLinearListView.setKeepFocusItemPosition(kvVar2.c);
                        }
                        adjustmentSection.x0(kvVar2);
                        return;
                    }
                    return;
                case 2:
                    AdjustmentSection adjustmentSection2 = this.this$0;
                    doj doj2 = AdjustmentSection.A;
                    vpa vpa = adjustmentSection2.j;
                    kv kvVar3 = (kv) han.b(vpa, "AdjustmentVM/UiState");
                    if (kvVar3 != null) {
                        AdjustmentMenuAdapter adjustmentMenuAdapter3 = new AdjustmentMenuAdapter(adjustmentSection2.f, kvVar3.l, kvVar3);
                        adjustmentSection2.q = adjustmentMenuAdapter3;
                        adjustmentMenuAdapter3.m = true;
                        adjustmentMenuAdapter3.f = adjustmentSection2.y;
                        adjustmentMenuAdapter3.l = false;
                    }
                    EditorLinearListView editorLinearListView2 = adjustmentSection2.v;
                    if (editorLinearListView2 != null) {
                        editorLinearListView2.setHorizontalFlingFriction(EditorLinearListView.E);
                        editorLinearListView2.setDisplayInCenter(true);
                        editorLinearListView2.setAdapter(adjustmentSection2.q);
                        editorLinearListView2.setOnAdsorptionChangeListener(adjustmentSection2);
                        editorLinearListView2.setOnCenterViewChangedListener(adjustmentSection2.z);
                    }
                    kv kvVar4 = (kv) han.b(vpa, "AdjustmentVM/UiState");
                    if (kvVar4 != null) {
                        AdjustmentMenuAdapter adjustmentMenuAdapter4 = adjustmentSection2.q;
                        if (adjustmentMenuAdapter4 != null) {
                            adjustmentMenuAdapter4.L(kvVar4.c);
                        }
                        EditorLinearListView editorLinearListView3 = adjustmentSection2.v;
                        if (editorLinearListView3 != null) {
                            editorLinearListView3.setKeepFocusItemPosition(kvVar4.c);
                        }
                        GallerySeekbar gallerySeekbar = adjustmentSection2.t;
                        if (gallerySeekbar != null) {
                            gallerySeekbar.clearAnimation();
                            gallerySeekbar.setVisibility(4);
                        }
                        adjustmentSection2.x0(kvVar4);
                        return;
                    }
                    return;
                case 3:
                    AdjustmentSection adjustmentSection3 = this.this$0;
                    AdjustmentMenuAdapter adjustmentMenuAdapter5 = adjustmentSection3.q;
                    if (adjustmentMenuAdapter5 instanceof AdjustmentMenuAdapter) {
                        adjustmentMenuAdapter = adjustmentMenuAdapter5;
                    }
                    if (adjustmentMenuAdapter != null) {
                        adjustmentMenuAdapter.P = kvVar.i;
                    }
                    Intrinsics.checkNotNull(adjustmentMenuAdapter5, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentMenuAdapter");
                    if (adjustmentMenuAdapter5.P != 1) {
                        AdjustmentMenuAdapter adjustmentMenuAdapter6 = adjustmentSection3.q;
                        Intrinsics.checkNotNull(adjustmentMenuAdapter6, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentMenuAdapter");
                        adjustmentMenuAdapter6.P = 2;
                    }
                    kv kvVar5 = (kv) han.b(adjustmentSection3.j, "AdjustmentVM/UiState");
                    if (kvVar5 != null) {
                        HashMap<Integer, AdjustEntry> hashMap = kvVar5.m;
                        if (AdjustEntry.e(kvVar5.b) && (!hashMap.isEmpty()) && (adjustEntry = hashMap.get(Integer.valueOf(R$id.picture3d_editor_id_adjust_auto_adjust))) != null) {
                            adjustEntry.d(0);
                            adjustEntry.h = AdjustEntry.AdjustState.DISABLE;
                            sl6 sl6 = kvVar5.l.get(0);
                            if (!sl6.isDisableStyle()) {
                                sl6.setDisableStyle(true);
                                AdjustmentMenuAdapter adjustmentMenuAdapter7 = adjustmentSection3.q;
                                if (adjustmentMenuAdapter7 != null) {
                                    adjustmentMenuAdapter7.Q(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 4:
                    AdjustmentSection adjustmentSection4 = this.this$0;
                    AdjustmentMenuAdapter adjustmentMenuAdapter8 = adjustmentSection4.q;
                    if (adjustmentMenuAdapter8 instanceof AdjustmentMenuAdapter) {
                        adjustmentMenuAdapter = adjustmentMenuAdapter8;
                    }
                    if (adjustmentMenuAdapter != null) {
                        adjustmentMenuAdapter.P = kvVar.i;
                    }
                    EditorLinearListView editorLinearListView4 = adjustmentSection4.v;
                    if (editorLinearListView4 != null) {
                        editorLinearListView4.setKeepFocusItemPosition(kvVar.c);
                    }
                    this.this$0.x0(kvVar);
                    return;
                case 5:
                    AdjustmentSection adjustmentSection5 = this.this$0;
                    doj doj3 = AdjustmentSection.A;
                    kv kvVar6 = (kv) han.b(adjustmentSection5.j, "AdjustmentVM/UiState");
                    if (kvVar6 != null) {
                        Integer valueOf = Integer.valueOf(kvVar6.c);
                        AdjustmentSection adjustmentSection6 = this.this$0;
                        adjustmentSection6.s0(new yv(valueOf.intValue(), 0, adjustmentSection6));
                        return;
                    }
                    return;
                case 6:
                    AdjustmentMenuAdapter adjustmentMenuAdapter9 = this.this$0.q;
                    if (adjustmentMenuAdapter9 != null) {
                        adjustmentMenuAdapter9.Q(kvVar.c);
                    }
                    if (kvVar.h) {
                        this.this$0.x0(kvVar);
                        return;
                    }
                    return;
                case 7:
                    View view = this.this$0.r;
                    if (view != null) {
                        view.performClick();
                    }
                    AdjustmentMenuAdapter adjustmentMenuAdapter10 = this.this$0.q;
                    if (adjustmentMenuAdapter10 instanceof AdjustmentMenuAdapter) {
                        adjustmentMenuAdapter = adjustmentMenuAdapter10;
                    }
                    if (adjustmentMenuAdapter != null) {
                        adjustmentMenuAdapter.P = kvVar.i;
                        return;
                    }
                    return;
                default:
                    kg8.e("AdjustmentSection", "adjustObserver: do nothing", null);
                    return;
            }
        }
    }

    /* compiled from: AdjustmentSection.kt */
    /* loaded from: classes10.dex */
    public static final class b implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AdjustmentSection f14692a;

        public b(AdjustmentSection adjustmentSection) {
            this.f14692a = adjustmentSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            sl6 sl62 = sl6;
            AdjustmentSection adjustmentSection = this.f14692a;
            if (adjustmentSection.t != null && view != null) {
                sl62.setCenterText("");
                AdjustmentMenuAdapter adjustmentMenuAdapter = adjustmentSection.q;
                if (adjustmentMenuAdapter != null) {
                    adjustmentMenuAdapter.Q(i);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void J(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            boolean z;
            gmd<Unit> gmd;
            sl6 sl62 = sl6;
            int i2 = 0;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            doj doj = AdjustmentSection.A;
            AdjustmentSection adjustmentSection = this.f14692a;
            GallerySeekbar gallerySeekbar = adjustmentSection.t;
            if (gallerySeekbar != null) {
                if (!z) {
                    gallerySeekbar.clearAnimation();
                    i2 = 4;
                }
                gallerySeekbar.setVisibility(i2);
            }
            if (view != null && (gmd = adjustmentSection.w) != null) {
                AdjustBeanId adjustBeanId = AdjustBeanId.UPDATE_ADJUST_STATE_FROM_USER;
                int id = view.getId();
                AdjustmentMenuAdapter adjustmentMenuAdapter = adjustmentSection.q;
                Intrinsics.checkNotNull(adjustmentMenuAdapter, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentMenuAdapter");
                gmd.a(new kv(adjustBeanId, i, id, 0, adjustmentMenuAdapter.P, sl62, false, 15590));
            }
        }
    }

    /* compiled from: AdjustmentSection.kt */
    /* loaded from: classes10.dex */
    public static final class c implements EditorLinearListView.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AdjustmentSection f14693a;

        public c(AdjustmentSection adjustmentSection) {
            this.f14693a = adjustmentSection;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
        public final void w(int i, int i2, View view) {
            boolean z;
            Intrinsics.checkNotNullParameter(view, "view");
            AdjustmentSection adjustmentSection = this.f14693a;
            EditorLinearListView editorLinearListView = adjustmentSection.v;
            if (editorLinearListView == null || editorLinearListView.p) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                adjustmentSection.s0(new zv(adjustmentSection, view, i2));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustmentSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_adjust_toolbar_landscape;
        }
        return R$layout.picture3d_editor_adjust_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        if (view != null) {
            int id = view.getId();
            this.r = view;
            gmd<Unit> gmd = this.w;
            if (gmd != null) {
                gmd.a(new kv(AdjustBeanId.ADSORPTION_COMPLETE, 0, id, 0, 0, null, false, 16366));
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        VerticalWrapperLayout verticalWrapperLayout = this.u;
        if (verticalWrapperLayout != null) {
            if (kw6.t(pd6.f8441a)) {
                verticalWrapperLayout.setOrientation(1);
            } else {
                verticalWrapperLayout.setOrientation(0);
            }
        }
        a96.a(this.e, this.v, pd6.f8441a);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_adjustment_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_adjustment_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        GallerySeekbar gallerySeekbar;
        VerticalWrapperLayout verticalWrapperLayout;
        boolean z;
        gmd<Unit> gmd;
        super.onCreate();
        ViewGroup viewGroup = this.e;
        EditorLinearListView editorLinearListView = null;
        if (viewGroup != null) {
            gallerySeekbar = (GallerySeekbar) viewGroup.findViewById(R$id.adjustment_seekbar);
        } else {
            gallerySeekbar = null;
        }
        this.t = gallerySeekbar;
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            verticalWrapperLayout = (VerticalWrapperLayout) viewGroup2.findViewById(R$id.adjustment_seekBar_layout);
        } else {
            verticalWrapperLayout = null;
        }
        this.u = verticalWrapperLayout;
        GallerySeekbar gallerySeekbar2 = this.t;
        if (gallerySeekbar2 != null) {
            gallerySeekbar2.setOnExtendSeekBarChangeListener(this.s);
        }
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            editorLinearListView = (EditorLinearListView) viewGroup3.findViewById(R$id.menu_item_list);
        }
        this.v = editorLinearListView;
        vpa vpa = this.j;
        gmd<Unit> h = han.h(vpa, "AdjustmentVM/UiState", this.x);
        this.w = h;
        if (h != null) {
            h.a(new kv(AdjustBeanId.ALGO, 0, 0, 0, 0, null, false, 16382));
        }
        mse mse = (mse) han.b(vpa, "InputArgumentsVM/ParametricDataSource");
        if (mse != null) {
            z = mse.d;
        } else {
            z = false;
        }
        if (z && (gmd = this.w) != null) {
            gmd.a(new kv(AdjustBeanId.RECOVER, 0, 0, 0, 0, null, false, 16382));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        GallerySeekbar gallerySeekbar = this.t;
        if (gallerySeekbar != null) {
            gallerySeekbar.setOnExtendSeekBarChangeListener(null);
        }
        han.q(this.j, "AdjustmentVM/UiState", this.w, this.x);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.adjustment_seekBar_layout), Integer.valueOf(R$id.adjustment_seekbar)});
    }

    public final void x0(kv kvVar) {
        boolean z;
        GallerySeekbar gallerySeekbar;
        AdjustEntry adjustEntry;
        float f;
        if (kvVar != null) {
            AdjustEntry adjustEntry2 = kvVar.b;
            boolean z2 = false;
            if (adjustEntry2 == null || adjustEntry2.c() != AdjustEntry.AdjustAttr.AUTO_ENHANCE.getOrder()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (gallerySeekbar = this.t) != null && (adjustEntry = kvVar.b) != null) {
                sl6 sl6 = kvVar.l.get(kvVar.c);
                AdjustEntry adjustEntry3 = kvVar.b;
                if (adjustEntry3 != null && adjustEntry3.c() == AdjustEntry.AdjustAttr.AUTO_ENHANCE.getOrder()) {
                    z2 = true;
                }
                if (!z2) {
                    gallerySeekbar.setEnabled(true);
                    if (!sl6.isDisableStyle()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    gallerySeekbar.setAlpha(f);
                }
                int i = adjustEntry.f;
                GallerySeekbar gallerySeekbar2 = this.t;
                if (gallerySeekbar2 != null) {
                    gallerySeekbar2.setMinData(adjustEntry.b);
                }
                GallerySeekbar gallerySeekbar3 = this.t;
                if (gallerySeekbar3 != null) {
                    gallerySeekbar3.setMaxData(adjustEntry.c);
                }
                GallerySeekbar gallerySeekbar4 = this.t;
                if (gallerySeekbar4 != null) {
                    gallerySeekbar4.setCurrentValue(i);
                }
                float f2 = ((float) i) / 100.0f;
                sl6.setLoadProgress(f2);
                sl6.setOldLoadProgress(f2);
            }
        }
    }
}
