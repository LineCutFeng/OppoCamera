package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.h82;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l08;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.n4b;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.t72;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w72;
import com.oplus.aiunit.vision.x72;
import com.oplus.aiunit.vision.y72;
import com.oplus.aiunit.vision.z72;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurSection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/blur/BlurSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$e;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BlurSection extends BaseEditingSection implements EditorLinearListView.d, EditorLinearListView.e {
    public static final doj B = new doj(BlurSection.class);
    public EditorLinearListView r;
    public RuleScrollerView s;
    public gmd<Unit> x;
    public final BlurView q = new BlurView(this.f);
    public final BlurSection$menuAdapter$1 t = new BlurSection$menuAdapter$1(this, this.f, CollectionsKt.emptyList());
    public final d u = new d(this);
    public final h v = new h(this);
    public final b w = new b(this);
    public final a y = new a(this);
    public final e z = new e(this);
    public final c A = new c(this);

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class b implements GestureRecognizerView2.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BlurSection f14774a;

        public b(BlurSection blurSection) {
            this.f14774a = blurSection;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean a(float f, float f2) {
            doj doj = BlurSection.B;
            han.e(this.f14774a.j, "OperatingVM/CompareTarget", CompareTarget.PreEffect);
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean b(float f, float f2, float f3, float f4) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean c(float f, float f2) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean d(float f, float f2, float f3, float f4, kdj kdj) {
            Intrinsics.checkNotNullParameter(kdj, "detector");
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean e(float f, float f2) {
            doj doj = BlurSection.B;
            han.e(this.f14774a.j, "OperatingVM/CompareTarget", CompareTarget.RecoverEffect);
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean f(float f, float f2, float f3, float f4) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onDoubleTap() {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ BlurSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BlurSection blurSection) {
            super(1);
            this.this$0 = blurSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            BlurSection blurSection = this.this$0;
            doj doj = BlurSection.B;
            blurSection.getClass();
            kg8.x("BlurSection", 3, new y72(mp6));
            blurSection.q.w();
        }
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class d implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BlurSection f14775a;

        public d(BlurSection blurSection) {
            this.f14775a = blurSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("BlurSection", 3, new b(view, i));
            BlurSection blurSection = this.f14775a;
            sl6 sl62 = (sl6) blurSection.t.c.get(i);
            if (sl62 != null) {
                sl62.setCenterText("");
            }
            blurSection.t.Q(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("BlurSection", 3, new a(view, i));
            BlurSection blurSection = this.f14775a;
            gmd<Unit> gmd = blurSection.x;
            if (gmd != null) {
                gmd.a(new h82(BlurBeanId.SELECTED_INDEX, i, 0, 0, 60));
            }
            han.d(blurSection.j, "BlurVM/GetCurrentEntry", new Object[0]);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<? extends sl6>, Unit> {
        final /* synthetic */ BlurSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BlurSection blurSection) {
            super(1);
            this.this$0 = blurSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends sl6> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends sl6> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.this$0.t.O(list);
        }
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ boolean $needAnimate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, boolean z) {
            super(0);
            this.$index = i;
            this.$needAnimate = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSelectedIndexChanged] index: " + this.$index + ", needAnimate: " + this.$needAnimate;
        }
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ h82 $bean;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(h82 h82) {
            super(0);
            this.$bean = h82;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUiConfigChanged] selectedIndex: " + this.$bean.b;
        }
    }

    /* compiled from: BlurSection.kt */
    @SourceDebugExtension({"SMAP\nBlurSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurSection$ruleSelectValueChangeListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,448:1\n1#2:449\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class h implements RuleScrollerView.a {

        /* renamed from: a  reason: collision with root package name */
        public int f14776a;
        public final /* synthetic */ BlurSection b;

        /* compiled from: BlurSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $finalValue;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$finalValue = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onChangeValueComplete] value: " + this.$finalValue;
            }
        }

        /* compiled from: BlurSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onStartChangeValue] menuListView setTouchable false";
            }
        }

        public h(BlurSection blurSection) {
            this.b = blurSection;
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void B(int i, boolean z) {
            boolean z2;
            if (z) {
                BlurSection blurSection = this.b;
                BlurSection.x0(blurSection, i);
                RuleScrollerView ruleScrollerView = blurSection.s;
                if (ruleScrollerView != null) {
                    Integer valueOf = Integer.valueOf(ruleScrollerView.getScrollerIndex());
                    if (valueOf.intValue() != this.f14776a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        int intValue = valueOf.intValue();
                        VibratorUtils.e(blurSection.f, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
                        this.f14776a = intValue;
                    }
                }
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void S(int i) {
            kg8.c("BlurSection", 3, new a(i));
            BlurSection blurSection = this.b;
            BlurSection.x0(blurSection, i);
            BlurView blurView = blurSection.q;
            han.e(blurSection.j, "BlurVM/UpdateBlur", new t72(blurView.getBlurRadius(), blurView.getCenterX(), blurView.getCenterY(), blurView.getRotatedAngle(), blurView.getImageDrawingBound()));
            EditorLinearListView editorLinearListView = blurSection.r;
            if (editorLinearListView != null) {
                editorLinearListView.setTouchable(true);
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void d() {
            kg8.c("BlurSection", 3, b.INSTANCE);
            BlurSection blurSection = this.b;
            EditorLinearListView editorLinearListView = blurSection.r;
            if (editorLinearListView != null) {
                editorLinearListView.setTouchable(false);
            }
            blurSection.q.getMainHandler().sendEmptyMessage(2);
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final boolean f() {
            return true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BlurSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(BlurSection blurSection, int i) {
        h82 h82 = (h82) han.b(blurSection.j, "BlurVM/UiState");
        if (h82 == null) {
            h82 = new h82(null, 0, 0, 0, 63);
        }
        if (h82.b == 1) {
            gmd<Unit> gmd = blurSection.x;
            if (gmd != null) {
                gmd.a(new h82(BlurBeanId.LINEAR_PROGRESS, 0, 0, i, 54));
                return;
            }
            return;
        }
        gmd<Unit> gmd2 = blurSection.x;
        if (gmd2 != null) {
            gmd2.a(new h82(BlurBeanId.CIRCLE_PROGRESS, 0, i, 0, 58));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_adjust_old_toolbar_landscape;
        }
        return R$layout.picture3d_editor_adjust_old_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != this.t.F()) {
            view.performClick();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        a96.b(this.e, this.r, this.s, pd6.f8441a);
        h82 h82 = (h82) han.b(this.j, "BlurVM/UiState");
        if (h82 == null) {
            h82 = new h82(null, 0, 0, 0, 63);
        }
        kg8.c("BlurSection", 3, new g(h82));
        EditorLinearListView editorLinearListView = this.r;
        if (editorLinearListView != null) {
            editorLinearListView.setPositionInCenter(h82.b);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_blurring_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        EditorLinearListView editorLinearListView;
        RuleScrollerView ruleScrollerView;
        super.onCreate();
        kg8.c("BlurSection", 3, x72.INSTANCE);
        View findViewById = this.c.e().findViewById(R$id.compare_button);
        BlurView blurView = this.q;
        f0(blurView, findViewById);
        vpa vpa = this.j;
        mth mth = (mth) han.b(vpa, "PreviewVM/PreviewAnimationProperties");
        if (mth != null) {
            blurView.setAnimationProperties(mth);
        } else {
            kg8.H("BlurSection", 3, w72.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
        blurView.setBlurChangedListener(new n4b(this));
        blurView.setSimpleGestureListener(this.w);
        blurView.setForceDarkAllowed(false);
        d dVar = this.u;
        BlurSection$menuAdapter$1 blurSection$menuAdapter$1 = this.t;
        blurSection$menuAdapter$1.f = dVar;
        blurSection$menuAdapter$1.m = true;
        blurSection$menuAdapter$1.l = false;
        ViewGroup viewGroup = this.e;
        RuleScrollerView ruleScrollerView2 = null;
        if (viewGroup == null || (editorLinearListView = (EditorLinearListView) viewGroup.findViewById(R$id.menu_item_list)) == null) {
            editorLinearListView = null;
        } else {
            editorLinearListView.setDisplayInCenter(true);
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView.setOverScrollEnable(true);
            editorLinearListView.setAdapter(blurSection$menuAdapter$1);
            editorLinearListView.setOnAdsorptionChangeListener(this);
            editorLinearListView.setOnCenterViewChangedListener(this);
        }
        this.r = editorLinearListView;
        ViewGroup viewGroup2 = this.e;
        if (!(viewGroup2 == null || (ruleScrollerView = (RuleScrollerView) viewGroup2.findViewById(R$id.scroller_view)) == null)) {
            ruleScrollerView.setOnSelectValueChangeListener(this.v);
            ruleScrollerView.setDefaultIndex(0);
            ruleScrollerView2 = ruleScrollerView;
        }
        this.s = ruleScrollerView2;
        this.x = han.h(vpa, "BlurVM/UiState", this.y);
        han.l(vpa, "BlurVM/MenuItemList", this.z);
        han.l(vpa, "Pipeline/EditorResultState", this.A);
        gmd<Unit> gmd = this.x;
        if (gmd != null) {
            gmd.a(new h82(BlurBeanId.SET_DEFAULT, 0, 0, 0, 62));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        gmd<Unit> gmd = this.x;
        vpa vpa = this.j;
        han.q(vpa, "BlurVM/UiState", gmd, this.y);
        vpa.h("BlurVM/MenuItemList", this.z);
        vpa.h("Pipeline/EditorResultState", this.A);
        u0(this.q);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.scroller_view)});
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        EditorLinearListView editorLinearListView = this.r;
        if (editorLinearListView == null || editorLinearListView.p) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            s0(new l08(this, view, i2));
        }
    }

    public final void y0(int i, boolean z) {
        RuleScrollerView ruleScrollerView;
        kg8.c("BlurSection", 3, new f(i, z));
        this.t.L(i);
        EditorLinearListView editorLinearListView = this.r;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(i);
        }
        boolean z2 = false;
        vpa vpa = this.j;
        BlurEntry blurEntry = (BlurEntry) han.d(vpa, "BlurVM/GetCurrentEntry", new Object[0]);
        BlurView blurView = this.q;
        if (blurEntry != null) {
            BlurEntry.BlurAttr blurAttr = blurEntry.f14772a;
            Intrinsics.checkNotNullExpressionValue(blurAttr, "getAttr(...)");
            blurView.getClass();
            Intrinsics.checkNotNullParameter(blurAttr, "blurType");
            blurView.t = blurAttr;
            blurView.y(z);
            int i2 = blurEntry.h;
            RuleScrollerView ruleScrollerView2 = this.s;
            if (ruleScrollerView2 != null && ruleScrollerView2.getCurrentValue() == i2) {
                z2 = true;
            }
            boolean z3 = !z2;
            RuleScrollerView ruleScrollerView3 = this.s;
            if (ruleScrollerView3 != null) {
                ruleScrollerView3.setCurrentValue(i2);
            }
            RuleScrollerView ruleScrollerView4 = this.s;
            if (ruleScrollerView4 != null) {
                ruleScrollerView4.p();
            }
            if (z3 && (ruleScrollerView = this.s) != null) {
                ruleScrollerView.r();
            }
        }
        han.e(vpa, "BlurVM/UpdateBlur", new t72(blurView.getBlurRadius(), blurView.getCenterX(), blurView.getCenterY(), blurView.getRotatedAngle(), blurView.getImageDrawingBound()));
    }

    /* compiled from: BlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<h82, Unit> {
        final /* synthetic */ BlurSection this$0;

        /* compiled from: BlurSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.blur.BlurSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0919a extends Lambda implements Function0<String> {
            final /* synthetic */ h82 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0919a(h82 h82) {
                super(0);
                this.$it = h82;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[blurUiBeanObserver] do nothing. id: " + this.$it.f4953a;
            }
        }

        /* compiled from: BlurSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14773a;

            static {
                int[] iArr = new int[BlurBeanId.values().length];
                try {
                    iArr[BlurBeanId.SET_DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BlurBeanId.SELECTED_INDEX.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BlurBeanId.CIRCLE_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[BlurBeanId.LINEAR_PROGRESS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14773a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BlurSection blurSection) {
            super(1);
            this.this$0 = blurSection;
        }

        public final void invoke(h82 h82) {
            Intrinsics.checkNotNullParameter(h82, "it");
            int i = b.f14773a[h82.f4953a.ordinal()];
            if (i == 1) {
                BlurSection blurSection = this.this$0;
                doj doj = BlurSection.B;
                blurSection.getClass();
                kg8.c("BlurSection", 3, z72.INSTANCE);
                blurSection.y0(h82.b, true);
                blurSection.t.Q(h82.b);
            } else if (i == 2) {
                BlurSection blurSection2 = this.this$0;
                int i2 = h82.b;
                doj doj2 = BlurSection.B;
                blurSection2.y0(i2, false);
            } else if (i == 3) {
                BlurSection blurSection3 = this.this$0;
                int i3 = h82.b;
                int i4 = h82.c;
                float f = h82.e;
                if (i3 == 0) {
                    BlurSection$menuAdapter$1 blurSection$menuAdapter$1 = blurSection3.t;
                    ((sl6) blurSection$menuAdapter$1.c.get(0)).setLoadProgress(f);
                    ((sl6) blurSection$menuAdapter$1.c.get(0)).setOldLoadProgress(f);
                    ((sl6) blurSection$menuAdapter$1.c.get(0)).setCenterText(String.valueOf(i4));
                    blurSection$menuAdapter$1.Q(0);
                    return;
                }
                doj doj3 = BlurSection.B;
                blurSection3.getClass();
            } else if (i != 4) {
                kg8.H("BlurSection", 3, new C0919a(h82));
            } else {
                BlurSection blurSection4 = this.this$0;
                int i5 = h82.b;
                int i6 = h82.d;
                float f2 = h82.f;
                if (i5 == 1) {
                    BlurSection$menuAdapter$1 blurSection$menuAdapter$12 = blurSection4.t;
                    ((sl6) blurSection$menuAdapter$12.c.get(1)).setLoadProgress(f2);
                    ((sl6) blurSection$menuAdapter$12.c.get(1)).setOldLoadProgress(f2);
                    ((sl6) blurSection$menuAdapter$12.c.get(1)).setCenterText(String.valueOf(i6));
                    blurSection$menuAdapter$12.Q(1);
                    return;
                }
                doj doj4 = BlurSection.B;
                blurSection4.getClass();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h82 h82) {
            invoke(h82);
            return Unit.INSTANCE;
        }
    }
}
