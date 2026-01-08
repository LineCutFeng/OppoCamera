package com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.aae;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.ey0;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.mx;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.p08;
import com.oplus.aiunit.vision.q08;
import com.oplus.aiunit.vision.t18;
import com.oplus.aiunit.vision.uri;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterSelector.kt */
@SourceDebugExtension({"SMAP\nFilterSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n32#2:851\n95#2,14:852\n329#3,4:866\n329#3,4:870\n329#3,4:876\n260#3:880\n40#3:885\n56#3:886\n1855#4,2:874\n55#5,4:881\n1#6:887\n*S KotlinDebug\n*F\n+ 1 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector\n*L\n147#1:851\n147#1:852,14\n257#1:866,4\n298#1:870,4\n563#1:876,4\n676#1:880\n713#1:885\n713#1:886\n403#1:874,2\n692#1:881,4\n*E\n"})
/* loaded from: classes10.dex */
public final class FilterSelector implements AiCompositionMaskView.b, FilterAdapter.a {
    public static final COUIMoveEaseInterpolator t = new COUIMoveEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f14715a;
    public ViewGroup c;
    public ViewGroup d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public EditorLinearListView i;
    public FilterAdapter m;
    public final ValueAnimator o;
    public FilterAdapter.a q;
    public final Lazy b = LazyKt.lazy(new b(this));
    public int j;
    public int k = this.j;
    public boolean l = true;
    public final ArrayList n = new ArrayList();
    public final g31 p = new g31(this, 6);
    public final a r = new a(this);
    public final FilterSelector$filterListViewScrollListener$1 s = new FilterSelector$filterListViewScrollListener$1(this);

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ FilterSelector this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FilterSelector filterSelector) {
            super(1);
            this.this$0 = filterSelector;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipRect");
            FilterSelector filterSelector = this.this$0;
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
            filterSelector.l(rectF);
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ FilterSelector this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FilterSelector filterSelector) {
            super(0);
            this.this$0 = filterSelector;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool = (Boolean) han.b(this.this$0.f14715a.K(), "AiCompositionVM/IsSupportAutoAdjust");
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFilterSelectChanged. position=" + this.$position;
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $nextPosition;
        final /* synthetic */ FilterSelector this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(FilterSelector filterSelector, int i) {
            super(0);
            this.this$0 = filterSelector;
            this.$nextPosition = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSlideLeft. position:");
            FilterSelector filterSelector = this.this$0;
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
            sb.append(filterSelector.g());
            sb.append(" -> ");
            sb.append(this.$nextPosition);
            return sb.toString();
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $nextPosition;
        final /* synthetic */ FilterSelector this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FilterSelector filterSelector, int i) {
            super(0);
            this.this$0 = filterSelector;
            this.$nextPosition = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSlideRight. position:");
            FilterSelector filterSelector = this.this$0;
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
            sb.append(filterSelector.g());
            sb.append(" -> ");
            sb.append(this.$nextPosition);
            return sb.toString();
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "filterContainer is null";
        }
    }

    /* compiled from: FilterSelector.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateFilterListPosition clipRect = null";
        }
    }

    public FilterSelector(ala<EditingFragment, EditingVM> ala) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.f14715a = ala;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(500L);
        ofInt.setInterpolator(mx.b);
        Intrinsics.checkNotNull(ofInt);
        ofInt.addListener(new g(this));
        this.o = ofInt;
    }

    public static final boolean d(FilterSelector filterSelector, int i) {
        EditorLinearListView editorLinearListView;
        FilterItemView filterItemView;
        EditorLinearListView editorLinearListView2 = filterSelector.i;
        FilterItemView filterItemView2 = null;
        if (editorLinearListView2 != null) {
            int childCount = editorLinearListView2.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = editorLinearListView2.getChildAt(i2);
                if (childAt instanceof FilterItemView) {
                    filterItemView = (FilterItemView) childAt;
                } else {
                    filterItemView = null;
                }
                if (filterItemView == null) {
                    return false;
                }
                filterItemView.setItemBackgroundId(R$color.photo_editor_ai_composition_filter_item_unselected_color);
            }
        }
        if (i == 0 && (editorLinearListView = filterSelector.i) != null) {
            RecyclerView.LayoutManager layoutManager = editorLinearListView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            View findViewByPosition = ((LinearLayoutManager) layoutManager).findViewByPosition(filterSelector.j);
            if (findViewByPosition instanceof FilterItemView) {
                filterItemView2 = (FilterItemView) findViewByPosition;
            }
            if (filterItemView2 == null) {
                return false;
            }
            filterItemView2.setItemBackgroundId(R$color.photo_editor_ai_composition_filter_item_selected_color);
        }
        return true;
    }

    public static int f(View view, int i, int i2, boolean z) {
        if (z) {
            return view.getResources().getDimensionPixelSize(i);
        }
        return view.getResources().getDimensionPixelSize(i2);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter.a
    public final void a(int i) {
        kg8.c("FilterSelector", 3, new c(i));
        this.j = i;
        m(i);
        FilterAdapter.a aVar = this.q;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 < r3) goto L_0x0022;
     */
    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r5 = this;
            int r0 = r5.g()
            r1 = 1
            int r0 = r0 - r1
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector$e r2 = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector$e
            r2.<init>(r5, r0)
            java.lang.String r3 = "FilterSelector"
            r4 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r4, r2)
            r2 = 0
            if (r0 < 0) goto L_0x0021
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter r3 = r5.m
            if (r3 == 0) goto L_0x001d
            int r3 = r3.getItemCount()
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            if (r0 >= r3) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = r2
        L_0x0022:
            if (r1 == 0) goto L_0x003b
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x002b
            r1.stopScroll()
        L_0x002b:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x0032
            r1.smoothScrollToPosition(r0)
        L_0x0032:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x0039
            r1.setKeepFocusItemPosition(r0)
        L_0x0039:
            r5.k = r0
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector.b():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 < r3) goto L_0x0022;
     */
    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r5 = this;
            int r0 = r5.g()
            r1 = 1
            int r0 = r0 + r1
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector$d r2 = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector$d
            r2.<init>(r5, r0)
            java.lang.String r3 = "FilterSelector"
            r4 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r4, r2)
            r2 = 0
            if (r0 < 0) goto L_0x0021
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter r3 = r5.m
            if (r3 == 0) goto L_0x001d
            int r3 = r3.getItemCount()
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            if (r0 >= r3) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = r2
        L_0x0022:
            if (r1 == 0) goto L_0x003b
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x002b
            r1.stopScroll()
        L_0x002b:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x0032
            r1.smoothScrollToPosition(r0)
        L_0x0032:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r5.i
            if (r1 == 0) goto L_0x0039
            r1.setKeepFocusItemPosition(r0)
        L_0x0039:
            r5.k = r0
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector.c():void");
    }

    public final mth e() {
        mth mth = (mth) han.b(this.f14715a.K(), "PreviewVM/PreviewAnimationProperties");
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

    public final int g() {
        EditorLinearListView editorLinearListView = this.i;
        boolean z = false;
        if (editorLinearListView != null && editorLinearListView.getScrollState() == 2) {
            z = true;
        }
        if (!z) {
            return this.j;
        }
        return this.k;
    }

    public final void h() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.animate().cancel();
            viewGroup.setVisibility(4);
        }
        this.f14715a.K().h("PreviewVM/PreviewClipRect", this.r);
    }

    public final boolean i(float f2) {
        if (f2 < 3.1707318f || j(this.f14715a.Y().k())) {
            return true;
        }
        return false;
    }

    public final boolean j(AppUiResponder.b bVar) {
        Context requireContext = this.f14715a.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean k = ogj.k(requireContext);
        boolean t2 = kw6.t(bVar);
        if (k || !t2) {
            return false;
        }
        return true;
    }

    public final void k() {
        l(e().g.b());
        ala<EditingFragment, EditingVM> ala = this.f14715a;
        han.l(ala.K(), "PreviewVM/PreviewClipRect", this.r);
        ala.e().post(new h31(this, 6));
    }

    public final void l(RectF rectF) {
        int i;
        Float f2;
        EditorLinearListView editorLinearListView;
        int i2;
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            if (!rectF.isEmpty()) {
                ala<EditingFragment, EditingVM> ala = this.f14715a;
                boolean j = j(ala.Y().k());
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    int f3 = f(viewGroup, R$dimen.photo_editor_ai_composition_filter_container_small_landscape_height, R$dimen.photo_editor_ai_composition_filter_container_height, j);
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        float width = rectF.width() / rectF.height();
                        int i3 = 0;
                        if (width > 3.1707318f) {
                            marginLayoutParams.leftMargin = (int) rectF.left;
                            ViewParent parent = viewGroup.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            marginLayoutParams.rightMargin = ((ViewGroup) parent).getWidth() - ((int) rectF.right);
                            i = R$color.photo_editor_ai_composition_filter_title_bg_color2;
                        } else if (width < 0.33333334f) {
                            if (j) {
                                View findViewById = ala.e().findViewById(R$id.left_safe_area);
                                if (findViewById != null) {
                                    i2 = findViewById.getRight();
                                } else {
                                    i2 = 0;
                                }
                                marginLayoutParams.leftMargin = i2;
                                marginLayoutParams.rightMargin = viewGroup.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_filter_container_small_landscape_margin);
                            } else {
                                marginLayoutParams.leftMargin = 0;
                                marginLayoutParams.rightMargin = 0;
                            }
                            i = R$color.photo_editor_ai_composition_filter_title_bg_color3;
                        } else {
                            marginLayoutParams.leftMargin = (int) rectF.left;
                            ViewParent parent2 = viewGroup.getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                            marginLayoutParams.rightMargin = ((ViewGroup) parent2).getWidth() - ((int) rectF.right);
                            i = R$color.photo_editor_ai_composition_filter_title_bg_color1;
                            float dimension = viewGroup.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_fading_edge_max_width);
                            float dimension2 = viewGroup.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_fading_edge_min_width);
                            float dimension3 = viewGroup.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_center_small_landscape_fading_edge_width);
                            float dimension4 = viewGroup.getResources().getDimension(R$dimen.base_editor_fading_edge_width);
                            float width2 = (float) viewGroup.getWidth();
                            if (width2 >= dimension2) {
                                if (width2 >= dimension) {
                                    dimension3 = dimension4;
                                } else {
                                    dimension3 = kw5.a(dimension4, dimension3, (width2 - dimension2) / (dimension - dimension2), dimension3);
                                }
                            }
                            EditorLinearListView editorLinearListView2 = this.i;
                            if (editorLinearListView2 != null) {
                                f2 = Float.valueOf(editorLinearListView2.getCurrentFadingWidth());
                            } else {
                                f2 = null;
                            }
                            if (!Intrinsics.areEqual(f2, dimension3) && (editorLinearListView = this.i) != null) {
                                editorLinearListView.setFadingWidth(dimension3);
                            }
                        }
                        ValueAnimator valueAnimator = this.o;
                        if (valueAnimator.isRunning()) {
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            i3 = ((Integer) animatedValue).intValue();
                        } else if (!i(width)) {
                            valueAnimator.setIntValues(0, 0);
                            valueAnimator.setCurrentFraction(0.0f);
                        } else {
                            i3 = -f3;
                            valueAnimator.setIntValues(i3, i3);
                            valueAnimator.setCurrentFraction(0.0f);
                        }
                        viewGroup.setTranslationY(((float) Math.ceil((double) rectF.bottom)) + ((float) i3));
                        ViewGroup viewGroup2 = this.d;
                        if (viewGroup2 != null) {
                            viewGroup2.setBackgroundColor(viewGroup.getContext().getColor(i));
                        }
                        viewGroup.setLayoutParams(marginLayoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                }
                EditorLinearListView editorLinearListView3 = this.i;
                if (editorLinearListView3 != null) {
                    editorLinearListView3.setKeepFocusItemPosition(this.j);
                    return;
                }
                return;
            }
            kg8.H("FilterSelector", 3, h.INSTANCE);
            h();
        }
    }

    public final void m(int i) {
        ViewGroup viewGroup = this.d;
        if (viewGroup == null || this.l || i != 0) {
            boolean z = false;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            TextView textView = this.h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            t18 t18 = (t18) CollectionsKt.getOrNull(this.n, i);
            if (t18 != null) {
                int i2 = t18.b;
                if (i2 == 1) {
                    ImageView imageView2 = this.e;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    TextView textView3 = this.h;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                } else if (i2 == 2) {
                    TextView textView4 = this.g;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                        textView4.setText(R$string.picture3d_new_editor_text_filter_c_g_ssx04_2020);
                    }
                    TextView textView5 = this.h;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                } else if (i2 == 3) {
                    TextView textView6 = this.g;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                        textView6.setText(R$string.base_photo_edit_cc_film);
                    }
                    TextView textView7 = this.h;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                } else if (i2 == 4) {
                    TextView textView8 = this.g;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                        textView8.setText(R$string.base_photo_edit_nc_film);
                    }
                    TextView textView9 = this.h;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                    }
                } else if (i2 == 5) {
                    TextView textView10 = this.g;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                        textView10.setText(R$string.base_photo_edit_nh_film);
                    }
                    TextView textView11 = this.h;
                    if (textView11 != null) {
                        textView11.setVisibility(0);
                    }
                }
                TextView textView12 = this.f;
                if (textView12 != null) {
                    textView12.setText(t18.f10174a);
                }
                ViewGroup viewGroup2 = this.d;
                if (viewGroup2 != null) {
                    if (viewGroup2.getAlpha() == 1.0f) {
                        z = true;
                    }
                    if (!z) {
                        ViewPropertyAnimator alpha = viewGroup2.animate().alpha(1.0f);
                        alpha.setDuration(450);
                        alpha.setInterpolator(t);
                        alpha.withEndAction(new uri(3, viewGroup2, this));
                        alpha.start();
                        return;
                    }
                    Handler handler = viewGroup2.getHandler();
                    if (handler != null) {
                        Intrinsics.checkNotNull(handler);
                        g31 g31 = this.p;
                        handler.removeCallbacks(g31);
                        handler.postDelayed(g31, 3000);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        viewGroup.setVisibility(4);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void n(View view, AppUiResponder.b bVar) {
        int i;
        boolean j = j(bVar);
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            i = viewGroup.getVisibility();
        } else {
            i = 4;
        }
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R$id.filter_selector_container);
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        Intrinsics.checkNotNull(viewGroup2);
        layoutParams.height = f(viewGroup2, R$dimen.photo_editor_ai_composition_filter_container_small_landscape_height, R$dimen.photo_editor_ai_composition_filter_container_height, j);
        viewGroup2.setVisibility(i);
        if (i == 0) {
            l(e().g.b());
        }
        this.c = viewGroup2;
        ViewGroup viewGroup3 = (ViewGroup) view.findViewById(R$id.filter_title_container);
        viewGroup3.setBackgroundColor(viewGroup3.getContext().getColor(R$color.photo_editor_ai_composition_filter_title_bg_color1));
        viewGroup3.setOutlineProvider(new q08(viewGroup3));
        ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
        Intrinsics.checkNotNull(viewGroup3);
        layoutParams2.height = f(viewGroup3, R$dimen.photo_editor_ai_composition_filter_title_small_landscape_height, R$dimen.photo_editor_ai_composition_filter_title_height, j);
        ViewGroup.LayoutParams layoutParams3 = viewGroup3.getLayoutParams();
        if (layoutParams3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.topMargin = f(viewGroup3, R$dimen.photo_editor_ai_composition_filter_title_small_landscape_top_margin, R$dimen.photo_editor_ai_composition_filter_title_top_margin, j);
            viewGroup3.setLayoutParams(marginLayoutParams);
            viewGroup3.setClipToOutline(true);
            viewGroup3.setVisibility(4);
            this.d = viewGroup3;
            this.e = (ImageView) view.findViewById(R$id.filter_title_icon);
            TextView textView = (TextView) view.findViewById(R$id.filter_title_text);
            Intrinsics.checkNotNull(textView);
            int i2 = R$dimen.photo_editor_ai_composition_filter_title_text_small_landscape_size;
            int i3 = R$dimen.photo_editor_ai_composition_filter_title_text_size;
            textView.setTextSize(0, (float) f(textView, i2, i3, j));
            this.f = textView;
            this.h = (TextView) view.findViewById(R$id.filter_title_point);
            TextView textView2 = (TextView) view.findViewById(R$id.filter_title_prefix_text);
            Intrinsics.checkNotNull(textView2);
            textView2.setTextSize(0, (float) f(textView2, i2, i3, j));
            this.g = textView2;
            ViewGroup viewGroup4 = (ViewGroup) view.findViewById(R$id.filter_indicator_container);
            ViewGroup.LayoutParams layoutParams4 = viewGroup4.getLayoutParams();
            Intrinsics.checkNotNull(viewGroup4);
            layoutParams4.height = f(viewGroup4, R$dimen.photo_editor_ai_composition_filter_list_small_landscape_height, R$dimen.photo_editor_ai_composition_filter_list_height, j);
            ViewGroup.LayoutParams layoutParams5 = viewGroup4.getLayoutParams();
            if (layoutParams5 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams2.topMargin = f(viewGroup4, R$dimen.photo_editor_ai_composition_filter_list_small_landscape_top_margin, R$dimen.photo_editor_ai_composition_filter_list_top_margin, j);
                viewGroup4.setLayoutParams(marginLayoutParams2);
                EditorLinearListView editorLinearListView = this.i;
                FilterSelector$filterListViewScrollListener$1 filterSelector$filterListViewScrollListener$1 = this.s;
                if (editorLinearListView != null) {
                    editorLinearListView.removeOnScrollListener(filterSelector$filterListViewScrollListener$1);
                }
                EditorLinearListView editorLinearListView2 = this.i;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setOnCenterViewChangedListener(null);
                }
                EditorLinearListView editorLinearListView3 = this.i;
                if (editorLinearListView3 != null) {
                    editorLinearListView3.setOnAdsorptionChangeListener(null);
                }
                EditorLinearListView editorLinearListView4 = (EditorLinearListView) view.findViewById(R$id.composition_filter_list);
                Intrinsics.checkNotNull(editorLinearListView4);
                editorLinearListView4.setItemSpacing(f(editorLinearListView4, R$dimen.photo_editor_ai_composition_filter_title_small_landscape_spacing, R$dimen.photo_editor_ai_composition_filter_title_spacing, j));
                this.i = editorLinearListView4;
                ImageView imageView = (ImageView) view.findViewById(R$id.filter_center_indicator);
                ViewGroup.LayoutParams layoutParams6 = imageView.getLayoutParams();
                Intrinsics.checkNotNull(imageView);
                int i4 = R$dimen.photo_editor_ai_composition_filter_list_center_small_landscape_indicator_height;
                int i5 = R$dimen.photo_editor_ai_composition_filter_list_center_indicator_height;
                layoutParams6.width = f(imageView, i4, i5, j);
                imageView.getLayoutParams().height = f(imageView, i4, i5, j);
                EditorLinearListView editorLinearListView5 = this.i;
                if (editorLinearListView5 != null) {
                    editorLinearListView5.setHorizontalFlingFriction(EditorLinearListView.E);
                    editorLinearListView5.setDisplayInCenter(true);
                    editorLinearListView5.setAdapter(this.m);
                    FilterAdapter filterAdapter = this.m;
                    if (filterAdapter != null) {
                        filterAdapter.p = j;
                    }
                    editorLinearListView5.setKeepFocusItemPosition(this.j);
                    editorLinearListView5.scrollToPosition(this.j);
                    FilterAdapter filterAdapter2 = this.m;
                    if (filterAdapter2 != null) {
                        filterAdapter2.notifyDataSetChanged();
                    }
                    editorLinearListView5.setOnAdsorptionChangeListener(new EditorLinearListView.d() { // from class: com.oplus.aiunit.vision.i08
                        @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
                        public final void a0(int i6, View view2) {
                            boolean z;
                            FilterSelector filterSelector = FilterSelector.this;
                            Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                            Intrinsics.checkNotNull(view2);
                            FilterAdapter filterAdapter3 = filterSelector.m;
                            if (filterAdapter3 == null || i6 != filterAdapter3.F()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                view2.performClick();
                            }
                        }
                    });
                    editorLinearListView5.setOnCenterViewChangedListener(new EditorLinearListView.e() { // from class: com.oplus.aiunit.vision.j08
                        @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
                        public final void w(int i6, int i7, View view2) {
                            FilterSelector filterSelector = FilterSelector.this;
                            Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                            Intrinsics.checkNotNullParameter(view2, "view");
                            kg8.c("FilterSelector", 3, new m08(i6, i7));
                            boolean z = false;
                            filterSelector.l = false;
                            EditorLinearListView editorLinearListView6 = filterSelector.i;
                            if (editorLinearListView6 != null && !editorLinearListView6.p) {
                                z = true;
                            }
                            if (z) {
                                kg8.c("FilterSelector", 3, n08.INSTANCE);
                            } else {
                                view2.post(new l08(i7, view2, filterSelector));
                            }
                        }
                    });
                    editorLinearListView5.addOnScrollListener(filterSelector$filterListViewScrollListener$1);
                    editorLinearListView5.post(new aae(2, editorLinearListView5, this));
                    EditorLinearListView editorLinearListView6 = this.i;
                    if (editorLinearListView6 != null) {
                        editorLinearListView6.addOnLayoutChangeListener(new p08(editorLinearListView6, this));
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n147#3:139\n98#4:140\n97#5:141\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ FilterSelector f14717a;

        public g(FilterSelector filterSelector) {
            this.f14717a = filterSelector;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FilterSelector filterSelector = this.f14717a;
            filterSelector.l(filterSelector.e().g.b());
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
