package com.oplus.gallery.photoeditor.editingvvm.filter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e08;
import com.oplus.aiunit.vision.f08;
import com.oplus.aiunit.vision.g08;
import com.oplus.aiunit.vision.h08;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.y4m;
import com.oplus.aiunit.vision.z08;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterSection.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u000bB\u001b\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/filter/FilterSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$e;", "Lcom/coui/appcompat/seekbar/COUISeekBar$OnSeekBarChangeListener;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFilterSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterSection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n1855#2,2:410\n*S KotlinDebug\n*F\n+ 1 FilterSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterSection\n*L\n250#1:410,2\n*E\n"})
/* loaded from: classes10.dex */
public final class FilterSection extends BaseEditingSection implements EditorLinearListView.d, EditorLinearListView.e, COUISeekBar.OnSeekBarChangeListener {
    public static final doj x = new doj(FilterSection.class);
    public EditorLinearListView q;
    public FilterSection$initViews$3 r;
    public COUISeekBar s;
    public final Lazy t = LazyKt.lazy(d.INSTANCE);
    public final c u = new c(this);
    public final e v = new e(this);
    public final b w = new b(this);

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            List<T> list;
            sl6 sl62;
            FilterSection filterSection = FilterSection.this;
            FilterSection$initViews$3 filterSection$initViews$3 = filterSection.r;
            if (filterSection$initViews$3 != null && (list = filterSection$initViews$3.c) != 0 && (sl62 = (sl6) list.get(i)) != null && !TextUtils.isEmpty(sl62.getCenterText())) {
                sl62.setCenterText("");
                FilterSection$initViews$3 filterSection$initViews$32 = filterSection.r;
                if (filterSection$initViews$32 != null) {
                    filterSection$initViews$32.Q(i);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            List<T> list;
            sl6 sl62;
            FilterSection filterSection = FilterSection.this;
            FilterSection$initViews$3 filterSection$initViews$3 = filterSection.r;
            if (filterSection$initViews$3 != null && (list = filterSection$initViews$3.c) != 0 && (sl62 = (sl6) list.get(i)) != null && !TextUtils.isEmpty(sl62.getCenterText())) {
                sl62.setCenterText("");
                FilterSection$initViews$3 filterSection$initViews$32 = filterSection.r;
                if (filterSection$initViews$32 != null) {
                    filterSection$initViews$32.Q(i);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            int i2;
            doj doj = FilterSection.x;
            FilterSection filterSection = FilterSection.this;
            if (filterSection.x0() != i) {
                Integer num = (Integer) han.d(filterSection.j, "FilterVM/SelectMenuItem", Integer.valueOf(i));
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 0;
                }
                EditorLinearListView editorLinearListView = filterSection.q;
                if (editorLinearListView != null) {
                    editorLinearListView.setKeepFocusItemPosition(i);
                }
                if (i == 0) {
                    COUISeekBar cOUISeekBar = filterSection.s;
                    if (cOUISeekBar != null) {
                        cOUISeekBar.setVisibility(4);
                    }
                    EditorLinearListView editorLinearListView2 = filterSection.q;
                    if (editorLinearListView2 != null) {
                        editorLinearListView2.setTouchable(true);
                    }
                    COUISeekBar cOUISeekBar2 = filterSection.s;
                    if (cOUISeekBar2 != null) {
                        cOUISeekBar2.clearAnimation();
                        cOUISeekBar2.setEnabled(false);
                        return;
                    }
                    return;
                }
                COUISeekBar cOUISeekBar3 = filterSection.s;
                if (cOUISeekBar3 != null) {
                    cOUISeekBar3.setEnabled(true);
                    cOUISeekBar3.setVisibility(0);
                    cOUISeekBar3.setProgress(i2);
                }
            }
        }
    }

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<List<? extends sl6>, Unit> {
        final /* synthetic */ FilterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FilterSection filterSection) {
            super(1);
            this.this$0 = filterSection;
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
            FilterSection$initViews$3 filterSection$initViews$3 = this.this$0.r;
            if (filterSection$initViews$3 != null) {
                filterSection$initViews$3.O(list);
            }
        }
    }

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<? extends y4m>, Unit> {
        final /* synthetic */ FilterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FilterSection filterSection) {
            super(1);
            this.this$0 = filterSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends y4m> list) {
            invoke((List<y4m>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<y4m> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            FilterSection filterSection = this.this$0;
            FilterSection$initViews$3 filterSection$initViews$3 = filterSection.r;
            List list2 = filterSection$initViews$3 != null ? filterSection$initViews$3.c : null;
            if (list2 != null) {
                Iterator it = new CopyOnWriteArrayList(list).iterator();
                while (it.hasNext()) {
                    y4m y4m = (y4m) it.next();
                    int i = y4m.f12405a;
                    ((sl6) list2.get(i)).setImage(y4m.b);
                    FilterSection$initViews$3 filterSection$initViews$32 = filterSection.r;
                    if (filterSection$initViews$32 != null) {
                        filterSection$initViews$32.Q(i);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FilterSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_filter_toolbar_landscape;
        }
        return R$layout.picture3d_editor_filter_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        FilterSection$initViews$3 filterSection$initViews$3 = this.r;
        if (filterSection$initViews$3 == null || i != filterSection$initViews$3.F()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            view.performClick();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Unit unit;
        COUISeekBar cOUISeekBar;
        int i2;
        VerticalWrapperLayout verticalWrapperLayout;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        a96.a(this.e, this.q, pd6.f8441a);
        if (kw6.t(pd6.f8441a)) {
            EditorLinearListView editorLinearListView = this.q;
            if (editorLinearListView != null) {
                editorLinearListView.setCenterPaddingCompensation(baseActivity.getResources().getDimensionPixelOffset(R$dimen.base_editor_menu_item_icon_height_landscape) % 2);
            }
        } else {
            EditorLinearListView editorLinearListView2 = this.q;
            if (editorLinearListView2 != null) {
                editorLinearListView2.setCenterPaddingCompensation(baseActivity.getResources().getDimensionPixelOffset(R$dimen.base_editor_menu_item_icon_width) % 2);
            }
        }
        ViewGroup viewGroup = this.e;
        if (!(viewGroup == null || (verticalWrapperLayout = (VerticalWrapperLayout) viewGroup.findViewById(R$id.seekBar_layout)) == null)) {
            verticalWrapperLayout.setOrientation(kw6.i(pd6.f8441a));
        }
        FilterSection$initViews$3 filterSection$initViews$3 = this.r;
        if (filterSection$initViews$3 != null) {
            int F = filterSection$initViews$3.F();
            COUISeekBar cOUISeekBar2 = this.s;
            if (cOUISeekBar2 != null) {
                if (F > 0) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                cOUISeekBar2.setVisibility(i2);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null && (cOUISeekBar = this.s) != null) {
            cOUISeekBar.setVisibility(4);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return com.oplus.gallery.photoeditor.R$dimen.picture3d_aiFilter_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_filter_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        COUISeekBar cOUISeekBar;
        EditorLinearListView editorLinearListView;
        super.onCreate();
        ViewGroup viewGroup = this.e;
        EditorMenuItemView editorMenuItemView = null;
        if (viewGroup == null || (cOUISeekBar = (COUISeekBar) viewGroup.findViewById(R$id.filter_seek_bar)) == null) {
            cOUISeekBar = null;
        } else {
            cOUISeekBar.setVisibility(4);
            cOUISeekBar.setProgress(100);
            cOUISeekBar.setOnSeekBarChangeListener(this);
        }
        this.s = cOUISeekBar;
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 == null || (editorLinearListView = (EditorLinearListView) viewGroup2.findViewById(R$id.filter_horizontal_list)) == null) {
            editorLinearListView = null;
        } else {
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView.setDisplayInCenter(true);
            editorLinearListView.setOnAdsorptionChangeListener(this);
            editorLinearListView.setOnCenterViewChangedListener(this);
        }
        this.q = editorLinearListView;
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            editorMenuItemView = (EditorMenuItemView) viewGroup3.findViewById(R$id.choose);
        }
        if (editorMenuItemView != null) {
            editorMenuItemView.setNormalDrawFlag(64);
        }
        vpa vpa = this.j;
        FilterSection$initViews$3 filterSection$initViews$3 = new FilterSection$initViews$3((List) han.c(vpa, "FilterVM/MenuItemList", "FilterSection"), this, this.c.Y().getContext());
        int x0 = x0();
        EditorLinearListView editorLinearListView2 = this.q;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setKeepFocusItemPosition(x0);
        }
        filterSection$initViews$3.L(x0);
        filterSection$initViews$3.m = true;
        filterSection$initViews$3.f13607a = true;
        filterSection$initViews$3.l = false;
        filterSection$initViews$3.f = new a();
        EditorLinearListView editorLinearListView3 = this.q;
        if (editorLinearListView3 != null) {
            editorLinearListView3.setAdapter(filterSection$initViews$3);
        }
        this.r = filterSection$initViews$3;
        han.i(vpa, "FilterVM/MenuItemList", "FilterSection", this.u);
        han.i(vpa, "FilterVM/ThumbnailList", "FilterSection", this.v);
        han.e(vpa, "FilterVM/LoadFilters", new Object[0]);
        han.i(vpa, "FilterVM/UiState", "FilterSection", this.w);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        vpa vpa = this.j;
        han.r(vpa, "FilterVM/MenuItemList", "FilterSection", this.u);
        han.r(vpa, "FilterVM/ThumbnailList", "FilterSection", this.v);
        han.r(vpa, "FilterVM/UiState", "FilterSection", this.w);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        int i2;
        FilterSection$initViews$3 filterSection$initViews$3;
        if (cOUISeekBar != null) {
            i2 = cOUISeekBar.getProgress();
        } else {
            i2 = 0;
        }
        han.e(this.j, "FilterVM/RulerValue", Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2));
        int x0 = x0();
        if (x0 != 0 && (filterSection$initViews$3 = this.r) != null) {
            filterSection$initViews$3.Q(x0);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(false);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(true);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.filter_horizontal_list), Integer.valueOf(R$id.choose), Integer.valueOf(R$id.seekBar_layout), Integer.valueOf(R$id.filter_seek_bar)});
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (((Boolean) this.t.getValue()).booleanValue()) {
            kg8.c("FilterSection", 3, f08.INSTANCE);
            return;
        }
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView == null || editorLinearListView.p) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.c("FilterSection", 3, g08.INSTANCE);
        } else {
            s0(new e08(i2, 0, this, view));
        }
    }

    public final int x0() {
        Integer num = (Integer) han.c(this.j, "FilterVM/CurrentMenuIndex", "FilterSection");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<z08, Unit> {
        final /* synthetic */ FilterSection this$0;

        /* compiled from: FilterSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filterObserver] do nothing";
            }
        }

        /* compiled from: FilterSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.filter.FilterSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0926b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14816a;

            static {
                int[] iArr = new int[FilterUIBeanId.values().length];
                try {
                    iArr[FilterUIBeanId.RECOVER_RECORD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14816a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FilterSection filterSection) {
            super(1);
            this.this$0 = filterSection;
        }

        public final void invoke(z08 z08) {
            Intrinsics.checkNotNullParameter(z08, "it");
            if (C0926b.f14816a[z08.f12785a.ordinal()] == 1) {
                FilterSection filterSection = this.this$0;
                doj doj = FilterSection.x;
                filterSection.getClass();
                kg8.c("FilterSection", 3, new h08(z08));
                FilterSection$initViews$3 filterSection$initViews$3 = filterSection.r;
                int i = z08.b;
                if (filterSection$initViews$3 != null) {
                    filterSection$initViews$3.L(i);
                }
                EditorLinearListView editorLinearListView = filterSection.q;
                if (editorLinearListView != null) {
                    editorLinearListView.setKeepFocusItemPosition(i);
                }
                COUISeekBar cOUISeekBar = filterSection.s;
                int i2 = z08.c;
                if (cOUISeekBar != null) {
                    cOUISeekBar.setProgress(i2);
                }
                COUISeekBar cOUISeekBar2 = filterSection.s;
                if (cOUISeekBar2 != null) {
                    cOUISeekBar2.setVisibility(i == 0 ? 4 : 0);
                }
                filterSection.onProgressChanged(filterSection.s, i2, false);
                return;
            }
            kg8.c("FilterSection", 3, a.INSTANCE);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z08 z08) {
            invoke(z08);
            return Unit.INSTANCE;
        }
    }
}
