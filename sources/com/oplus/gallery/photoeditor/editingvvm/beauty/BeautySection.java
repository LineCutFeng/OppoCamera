package com.oplus.gallery.photoeditor.editingvvm.beauty;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d02;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e02;
import com.oplus.aiunit.vision.f02;
import com.oplus.aiunit.vision.g02;
import com.oplus.aiunit.vision.g5j;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.h02;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.n4a;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.p7j;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautySection;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautySection.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005B\u001b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/photoeditor/widget/RuleScrollerView$a;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$e;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter$a;", "Lcom/oplus/aiunit/vision/sl6;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBeautySection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautySection.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,584:1\n1855#2,2:585\n1#3:587\n*S KotlinDebug\n*F\n+ 1 BeautySection.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection\n*L\n140#1:585,2\n*E\n"})
/* loaded from: classes10.dex */
public final class BeautySection extends BaseEditingSection implements RuleScrollerView.a, EditorLinearListView.d, EditorLinearListView.e, BaseRecyclerAdapter.a<sl6> {
    public static final doj E = new doj(BeautySection.class);
    public gmd<Unit> A;
    public int B;
    public SuitableSizeTextView C;
    public EditorLinearListView q;
    public RuleScrollerView r;
    public BeautySection$initViews$3 s;
    public DividerItemDecoration t;
    public int u;
    public gmd<Unit> z;
    public final a v = new a(this);
    public final f w = new f(this);
    public final b x = new b(this);
    public final e y = new e(this);
    public final List<Integer> D = CollectionsKt.mutableListOf(0);

    /* compiled from: BeautySection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BeautySection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BeautySection beautySection) {
            super(1);
            this.this$0 = beautySection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            BeautySection$initViews$3 beautySection$initViews$3 = this.this$0.s;
            if (beautySection$initViews$3 != null) {
                beautySection$initViews$3.Q(i);
            }
        }
    }

    /* compiled from: BeautySection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<List<? extends Integer>, Unit> {
        final /* synthetic */ BeautySection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BeautySection beautySection) {
            super(1);
            this.this$0 = beautySection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            invoke((List<Integer>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            List<Integer> list2 = this.this$0.D;
            list2.clear();
            list2.addAll(list);
        }
    }

    /* compiled from: BeautySection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectValueChanged: is not from user.";
        }
    }

    /* compiled from: BeautySection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ BeautySection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BeautySection beautySection) {
            super(0);
            this.this$0 = beautySection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BeautySection beautySection;
            BeautySection$initViews$3 beautySection$initViews$3;
            BeautySection$initViews$3 beautySection$initViews$32 = this.this$0.s;
            if (!(beautySection$initViews$32 != null && beautySection$initViews$32.F() == this.this$0.u) && (beautySection$initViews$3 = (beautySection = this.this$0).s) != null) {
                beautySection$initViews$3.L(beautySection.u);
            }
        }
    }

    /* compiled from: BeautySection.kt */
    @SourceDebugExtension({"SMAP\nBeautySection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautySection.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection$removeViewRunnable$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,584:1\n1#2:585\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BeautySection f14769a;

        public e(BeautySection beautySection) {
            this.f14769a = beautySection;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BeautySection beautySection = this.f14769a;
            SuitableSizeTextView suitableSizeTextView = beautySection.C;
            if (suitableSizeTextView != null) {
                Intrinsics.checkNotNullParameter(suitableSizeTextView, "view");
                ViewGroup viewGroup = (ViewGroup) beautySection.c.e().findViewById(R$id.default_preview_area);
                if (viewGroup != null) {
                    viewGroup.removeView(suitableSizeTextView);
                }
            }
        }
    }

    /* compiled from: BeautySection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<p7j, Unit> {
        final /* synthetic */ BeautySection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BeautySection beautySection) {
            super(1);
            this.this$0 = beautySection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(p7j p7j) {
            invoke(p7j);
            return Unit.INSTANCE;
        }

        public final void invoke(p7j p7j) {
            n4a n4a;
            Intrinsics.checkNotNullParameter(p7j, "it");
            BeautySection beautySection = this.this$0;
            doj doj = BeautySection.E;
            beautySection.getClass();
            if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                n4a = new q8j();
            } else {
                n4a = new g5j();
            }
            if (n4a.d()) {
                if (beautySection.D.contains(Integer.valueOf(p7j.e))) {
                    beautySection.x0(p7j.e);
                    return;
                }
            }
            RuleScrollerView ruleScrollerView = beautySection.r;
            if (ruleScrollerView != null) {
                boolean z = ruleScrollerView.getCurrentValue() != p7j.b;
                boolean c = l22.c(p7j.f8373a);
                ruleScrollerView.setEnabled(c);
                ruleScrollerView.setEnablePaintAlpha(true ^ l22.b(p7j.f8373a, 32));
                ruleScrollerView.setStartValue(p7j.d);
                ruleScrollerView.setCurrentValue(p7j.b);
                ruleScrollerView.p();
                RuleScrollerView ruleScrollerView2 = beautySection.r;
                if (ruleScrollerView2 != null) {
                    ruleScrollerView2.setDefaultIndex(p7j.c);
                }
                int currentValue = ruleScrollerView.getCurrentValue();
                ruleScrollerView.G = currentValue;
                if (currentValue > ruleScrollerView.n) {
                    ruleScrollerView.G = ruleScrollerView.m;
                }
                ruleScrollerView.invalidate();
                ruleScrollerView.h();
                int e = ruleScrollerView.e(ruleScrollerView.G);
                int f = ruleScrollerView.f(ruleScrollerView.G);
                ruleScrollerView.T = false;
                ruleScrollerView.scrollTo(e, f);
                if (z && c) {
                    ruleScrollerView.r();
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        boolean z2;
        boolean z3;
        RuleScrollerView ruleScrollerView;
        if (!z) {
            kg8.c("BeautySection", 3, c.INSTANCE);
            return;
        }
        BeautySection$initViews$3 beautySection$initViews$3 = this.s;
        int i2 = 0;
        if (beautySection$initViews$3 == null || beautySection$initViews$3.F() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && (ruleScrollerView = this.r) != null) {
            ruleScrollerView.setEnablePaintAlpha(true);
        }
        gmd<Unit> gmd = this.A;
        if (gmd != null) {
            gmd.a(Integer.valueOf(i), new d(this));
        }
        RuleScrollerView ruleScrollerView2 = this.r;
        if (ruleScrollerView2 == null || this.B != ruleScrollerView2.getScrollerIndex()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            RuleScrollerView ruleScrollerView3 = this.r;
            if (ruleScrollerView3 != null) {
                i2 = ruleScrollerView3.getScrollerIndex();
            }
            this.B = i2;
            Context applicationContext = this.f.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            VibratorUtils.e(applicationContext, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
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

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        sl6.setCenterText("");
        BeautySection$initViews$3 beautySection$initViews$3 = this.s;
        if (beautySection$initViews$3 != null) {
            beautySection$initViews$3.Q(i);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void J(View view, int i, sl6 sl6) {
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void S(int i) {
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(true);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        if (view != null) {
            BeautySection$initViews$3 beautySection$initViews$3 = this.s;
            if (beautySection$initViews$3 != null) {
                beautySection$initViews$3.L(i);
            }
            y0(i);
            Integer valueOf = Integer.valueOf(i);
            List<Integer> list = this.D;
            if (list.contains(valueOf)) {
                this.u = i;
            }
            gmd<Unit> gmd = this.z;
            if (gmd != null) {
                gmd.a(Integer.valueOf(view.getId()), Boolean.TRUE, Integer.valueOf(this.u));
            }
            if (!list.contains(Integer.valueOf(i))) {
                this.u = i;
            }
            x0(i);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        boolean z;
        Drawable drawable;
        EditorLinearListView editorLinearListView;
        EditorLinearListView editorLinearListView2;
        EditorLinearListView editorLinearListView3;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        a96.b(this.e, this.q, this.r, pd6.f8441a);
        List<Integer> list = this.D;
        boolean z2 = false;
        if (list.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DividerItemDecoration dividerItemDecoration = this.t;
            if (!(dividerItemDecoration == null || (editorLinearListView3 = this.q) == null)) {
                editorLinearListView3.removeItemDecoration(dividerItemDecoration);
            }
            BeautySection$initViews$3 beautySection$initViews$3 = this.s;
            if (beautySection$initViews$3 != null && beautySection$initViews$3.n == 1) {
                z2 = true;
            }
            int intValue = ((Number) CollectionsKt.last((List<? extends Object>) list)).intValue();
            Context context = this.h;
            DividerItemDecoration dividerItemDecoration2 = null;
            if (context != null) {
                drawable = ContextCompat.getDrawable(context, R$drawable.beauty_item_diver_port);
            } else {
                drawable = null;
            }
            if (z2) {
                if (context != null) {
                    drawable = ContextCompat.getDrawable(context, R$drawable.beauty_item_diver_land);
                } else {
                    drawable = null;
                }
            }
            if (!(drawable == null || context == null || (editorLinearListView2 = this.q) == null)) {
                dividerItemDecoration2 = new DividerItemDecoration(intValue, editorLinearListView2.getItemSpacing(), context, drawable);
            }
            this.t = dividerItemDecoration2;
            if (dividerItemDecoration2 != null && (editorLinearListView = this.q) != null) {
                editorLinearListView.addItemDecoration(dividerItemDecoration2);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void d() {
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(false);
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        int i2;
        boolean z;
        String str;
        sl6 sl62 = sl6;
        if (view == null) {
            kg8.H("BeautySection", 3, g02.INSTANCE);
            return;
        }
        y0(i);
        gmd<Unit> gmd = this.z;
        if (gmd != null) {
            gmd.a(Integer.valueOf(view.getId()), Boolean.FALSE, Integer.valueOf(this.u));
        }
        x0(i);
        RuleScrollerView ruleScrollerView = this.r;
        if (ruleScrollerView != null) {
            i2 = ruleScrollerView.getScrollerIndex();
        } else {
            i2 = 0;
        }
        this.B = i2;
        if (sl62 == null || !(!sl62.isDisableStyle())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List list = (List) han.d(this.j, "BeautyVM/MultiItemHintInfo", new Object[0]);
            if (list == null || (str = (String) list.get(i)) == null) {
                str = "";
            }
            if (Intrinsics.areEqual(str, "")) {
                kg8.H("BeautySection", 3, h02.INSTANCE);
            } else {
                SuitableSizeTextView suitableSizeTextView = this.C;
                ala<EditingFragment, EditingVM> ala = this.c;
                if (suitableSizeTextView != null) {
                    Intrinsics.checkNotNullParameter(suitableSizeTextView, "view");
                    ViewGroup viewGroup = (ViewGroup) ala.e().findViewById(R$id.default_preview_area);
                    if (viewGroup != null) {
                        viewGroup.removeView(suitableSizeTextView);
                    }
                }
                View inflate = n0().inflate(R$layout.picture3d_editor_beauty_ecffect_top_tip_layout, (ViewGroup) null, false);
                Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.ui.SuitableSizeTextView");
                SuitableSizeTextView suitableSizeTextView2 = (SuitableSizeTextView) inflate;
                this.C = suitableSizeTextView2;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(10);
                layoutParams.addRule(14);
                if (suitableSizeTextView2 != null) {
                    suitableSizeTextView2.setLayoutParams(layoutParams);
                }
                if (suitableSizeTextView2 != null) {
                    suitableSizeTextView2.setText(str);
                }
                if (suitableSizeTextView2 != null) {
                    g0(suitableSizeTextView2);
                    nd6.e(suitableSizeTextView2, true, 300, null);
                }
                View e2 = ala.e();
                int i3 = R$id.default_preview_area;
                e eVar = this.y;
                ((RelativeLayout) e2.findViewById(i3)).removeCallbacks(eVar);
                ((RelativeLayout) ala.e().findViewById(i3)).postDelayed(eVar, 3000);
            }
        }
        if (!this.D.contains(Integer.valueOf(i))) {
            a0(i, view);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_beauty_container_bar_height;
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
        RuleScrollerView ruleScrollerView;
        n4a n4a;
        EditorLinearListView editorLinearListView;
        n4a n4a2;
        super.onCreate();
        ViewGroup viewGroup = this.e;
        EditorLinearListView editorLinearListView2 = null;
        if (viewGroup == null || (ruleScrollerView = (RuleScrollerView) viewGroup.findViewById(R$id.scroller_view)) == null) {
            ruleScrollerView = null;
        } else {
            ruleScrollerView.setOnSelectValueChangeListener(this);
            if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                n4a2 = new q8j();
            } else {
                n4a2 = new g5j();
            }
            if (n4a2.d()) {
                ruleScrollerView.setVisibility(4);
            } else {
                ruleScrollerView.setDefaultIndex(25);
                ruleScrollerView.setEnabled(false);
                ruleScrollerView.setCurrentValue(0);
            }
        }
        this.r = ruleScrollerView;
        ViewGroup viewGroup2 = this.e;
        if (!(viewGroup2 == null || (editorLinearListView = (EditorLinearListView) viewGroup2.findViewById(R$id.menu_item_list)) == null)) {
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView.setDisplayInCenter(true);
            editorLinearListView.setOnAdsorptionChangeListener(this);
            editorLinearListView.setOnCenterViewChangedListener(this);
            editorLinearListView2 = editorLinearListView;
        }
        this.q = editorLinearListView2;
        BeautySection$initViews$3 beautySection$initViews$3 = new BeautySection$initViews$3(this, this.f, CollectionsKt.emptyList());
        beautySection$initViews$3.m = true;
        beautySection$initViews$3.f = this;
        beautySection$initViews$3.l = false;
        EditorLinearListView editorLinearListView3 = this.q;
        if (editorLinearListView3 != null) {
            editorLinearListView3.setAdapter(beautySection$initViews$3);
        }
        this.s = beautySection$initViews$3;
        vpa vpa = this.j;
        this.z = han.k(vpa, "BeautyVM/SelectItem");
        this.A = han.k(vpa, "BeautyVM/ChangeValue");
        han.i(vpa, "BeautyVM/UpdateItem", "BeautySection", this.v);
        han.i(vpa, "BeautyVM/RulerViewState", "BeautySection", this.w);
        han.i(vpa, "BeautyVM/MultiItemIndexList", "BeautySection", this.x);
        d02 d02 = new d02(this);
        Intrinsics.checkNotNullParameter(vpa, "<this>");
        Intrinsics.checkNotNullParameter("BeautyVM/Menu", "topic");
        Intrinsics.checkNotNullParameter("BeautySection", "subscriber");
        Intrinsics.checkNotNullParameter(d02, "observer");
        han.j(vpa, han.a("BeautyVM/Menu", "BeautySection"), d02);
        han.e(vpa, "BeautyVM/LoadMenu", new Object[0]);
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() == BeautyFeatureType.IPU) {
            for (Number number : this.D) {
                int intValue = number.intValue();
                EditorLinearListView editorLinearListView4 = this.q;
                if (editorLinearListView4 != null) {
                    editorLinearListView4.C.add(Integer.valueOf(intValue));
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        SuitableSizeTextView suitableSizeTextView;
        super.onDestroy();
        vpa vpa = this.j;
        han.r(vpa, "BeautyVM/UpdateItem", "BeautySection", this.v);
        han.r(vpa, "BeautyVM/RulerViewState", "BeautySection", this.w);
        han.r(vpa, "BeautyVM/MultiItemIndexList", "BeautySection", this.x);
        han.s(vpa, "BeautyVM/ChangeValue", this.A);
        han.s(vpa, "BeautyVM/SelectItem", this.z);
        RelativeLayout relativeLayout = (RelativeLayout) this.c.e().findViewById(R$id.default_preview_area);
        if (relativeLayout != null && (suitableSizeTextView = this.C) != null) {
            relativeLayout.removeView(suitableSizeTextView);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.scroller_view)});
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView == null || editorLinearListView.p) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.c("BeautySection", 3, e02.INSTANCE);
        } else if (i == i2) {
            kg8.c("BeautySection", 3, f02.INSTANCE);
        } else {
            x0(i2);
            s0(new Runnable(view, i2) { // from class: com.oplus.aiunit.vision.c02
                public final /* synthetic */ View b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    doj doj = BeautySection.E;
                    BeautySection beautySection = BeautySection.this;
                    Intrinsics.checkNotNullParameter(beautySection, "this$0");
                    View view2 = this.b;
                    Intrinsics.checkNotNullParameter(view2, "$view");
                    beautySection.a0(this.c, view2);
                }
            });
        }
    }

    public final void x0(int i) {
        n4a n4a;
        RuleScrollerView ruleScrollerView;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.d() && (ruleScrollerView = this.r) != null) {
            Integer valueOf = Integer.valueOf(i);
            List<Integer> list = this.D;
            if (list.contains(valueOf)) {
                if (!list.contains(Integer.valueOf(this.u))) {
                    ruleScrollerView.setVisibility(0);
                    ruleScrollerView.setEnabled(true);
                    return;
                }
                ruleScrollerView.setVisibility(4);
            } else if (ruleScrollerView.getVisibility() != 0) {
                ruleScrollerView.setVisibility(0);
                ruleScrollerView.clearAnimation();
            }
        }
    }

    public final void y0(int i) {
        n4a n4a;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() != BeautyFeatureType.IPU || !this.D.contains(Integer.valueOf(i))) {
            EditorLinearListView editorLinearListView = this.q;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
                return;
            }
            return;
        }
        EditorLinearListView editorLinearListView2 = this.q;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setKeepFocusItemPosition(-1);
        }
    }
}
