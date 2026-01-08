package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.buj;
import com.oplus.aiunit.vision.ch0;
import com.oplus.aiunit.vision.duj;
import com.oplus.aiunit.vision.euj;
import com.oplus.aiunit.vision.ew7;
import com.oplus.aiunit.vision.fuj;
import com.oplus.aiunit.vision.guj;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.h6j;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.z63;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: SelectionPreviewTopFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewTopFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"NotifyDataSetChanged"})
/* loaded from: classes8.dex */
public final class SelectionPreviewTopFragment extends BaseSelectionPreviewPartFragment {
    public static final /* synthetic */ int o0 = 0;
    public boolean m0;
    public final String n0 = "SelectionPreviewTopFragment";

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final String B3() {
        return this.n0;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final void D3(SelectionPreviewRecyclerView selectionPreviewRecyclerView) {
        Intrinsics.checkNotNullParameter(selectionPreviewRecyclerView, "rv");
        selectionPreviewRecyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.cuj
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = SelectionPreviewTopFragment.o0;
                SelectionPreviewTopFragment selectionPreviewTopFragment = SelectionPreviewTopFragment.this;
                Intrinsics.checkNotNullParameter(selectionPreviewTopFragment, "this$0");
                if (i4 - i2 != i8 - i6) {
                    if (view.getHandler() != null && view.getHandler().hasCallbacks(selectionPreviewTopFragment.j0)) {
                        view.removeCallbacks(selectionPreviewTopFragment.j0);
                    }
                    view.post(selectionPreviewTopFragment.j0);
                }
            }
        });
        Context context = selectionPreviewRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        selectionPreviewRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(context, 0, false));
        selectionPreviewRecyclerView.setIsUseNativeOverScroll(true);
        selectionPreviewRecyclerView.setClipToPadding(false);
        selectionPreviewRecyclerView.setHorizontalItemAlign(2);
        selectionPreviewRecyclerView.setItemClickableWhileSlowScrolling(false);
        selectionPreviewRecyclerView.addItemDecoration(new SelectionPreviewTopGapDecoration(getResources().getDimensionPixelSize(R$dimen.main_selection_preview_gap_half)));
        BaseListAdapter<vbb> baseListAdapter = new BaseListAdapter<>(new jlb(), new euj(this));
        baseListAdapter.c = new fuj(this);
        baseListAdapter.s = new guj(this);
        selectionPreviewRecyclerView.setAdapter(baseListAdapter);
        this.f0 = baseListAdapter;
        G3(0, false);
        selectionPreviewRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(selectionPreviewRecyclerView) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment$addScrollListener$1
            public final /* synthetic */ SelectionPreviewRecyclerView b;

            /* compiled from: SelectionPreviewTopFragment.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ SelectionPreviewRecyclerView $rv;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(SelectionPreviewRecyclerView selectionPreviewRecyclerView) {
                    super(0);
                    this.$rv = selectionPreviewRecyclerView;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onScrolled] current = " + this.$rv.getCurrentPosition() + ", dx = 0, skip it.";
                }
            }

            {
                this.b = r2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "view");
                SelectionPreviewTopFragment selectionPreviewTopFragment = SelectionPreviewTopFragment.this;
                boolean z = true;
                if (i != 0) {
                    if (i == 1) {
                        selectionPreviewTopFragment.m0 = true;
                    }
                } else if (selectionPreviewTopFragment.m0) {
                    selectionPreviewTopFragment.m0 = false;
                    View findChildViewUnder = recyclerView.findChildViewUnder(((float) recyclerView.getWidth()) / 2.0f, ((float) recyclerView.getHeight()) / 2.0f);
                    if (findChildViewUnder != null) {
                        Integer valueOf = Integer.valueOf(recyclerView.getChildAdapterPosition(findChildViewUnder));
                        if (valueOf.intValue() < 0) {
                            z = false;
                        }
                        if (!z) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            int intValue = valueOf.intValue();
                            this.b.setCurrentPosition(intValue);
                            SelectionPreviewFragment.a aVar = selectionPreviewTopFragment.d0;
                            if (aVar != null) {
                                aVar.b(intValue);
                            }
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                SelectionPreviewFragment.a aVar;
                Intrinsics.checkNotNullParameter(recyclerView, "view");
                SelectionPreviewRecyclerView selectionPreviewRecyclerView2 = this.b;
                if (i == 0) {
                    kg8.i("SelectionPreviewTopFragment", new a(selectionPreviewRecyclerView2), 2);
                    return;
                }
                View b = selectionPreviewRecyclerView2.b(((float) recyclerView.getWidth()) / 2.0f, ((float) recyclerView.getHeight()) / 2.0f);
                if (b != null) {
                    b.getWidth();
                    SelectionPreviewTopFragment selectionPreviewTopFragment = SelectionPreviewTopFragment.this;
                    selectionPreviewTopFragment.getResources().getDimensionPixelSize(R$dimen.main_selection_preview_gap_half);
                    int bindingAdapterPosition = recyclerView.getChildViewHolder(b).getBindingAdapterPosition();
                    selectionPreviewRecyclerView2.setCurrentPosition(bindingAdapterPosition);
                    if (selectionPreviewTopFragment.m0 && bindingAdapterPosition >= 0 && (aVar = selectionPreviewTopFragment.d0) != null) {
                        aVar.a(bindingAdapterPosition);
                    }
                }
            }
        });
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final void F3(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.b()));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_SCALE_TYPE, DrawType.CENTER_INSIDE);
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            listViewModel.addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
        }
    }

    public final void G3(int i, boolean z) {
        if (!this.m0) {
            SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.e0;
            boolean z2 = false;
            if (selectionPreviewRecyclerView != null && selectionPreviewRecyclerView.getCurrentPosition() == i) {
                z2 = true;
            }
            if (!z2) {
                SelectionPreviewRecyclerView selectionPreviewRecyclerView2 = this.e0;
                if (selectionPreviewRecyclerView2 != null) {
                    selectionPreviewRecyclerView2.setCurrentPosition(i);
                }
                SelectionPreviewRecyclerView selectionPreviewRecyclerView3 = this.e0;
                if (selectionPreviewRecyclerView3 != null) {
                    selectionPreviewRecyclerView3.scrollToPosition(i);
                }
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_preview_top;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        BaseListAdapter<vbb> baseListAdapter;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        AppUiResponder.c<Integer> cVar = bVar.j;
        if (cVar.b()) {
            C3().releaseViewDataAndRange();
        }
        if ((bVar.f14055a.b() || bVar.b.b() || bVar.g.b() || cVar.b()) && (baseListAdapter = this.f0) != null) {
            vei vei = baseListAdapter.h;
            vei.f11210a = -1;
            vei.b = -1;
            baseListAdapter.N();
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
        BaseListAdapter<vbb> baseListAdapter;
        BaseListViewHolder baseListViewHolder;
        bob bob;
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.e0;
        if (selectionPreviewRecyclerView != null && (baseListAdapter = this.f0) != null) {
            int F = baseListAdapter.F() + i;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = selectionPreviewRecyclerView.findViewHolderForAdapterPosition(F);
            if (findViewHolderForAdapterPosition instanceof BaseListViewHolder) {
                baseListViewHolder = (BaseListViewHolder) findViewHolderForAdapterPosition;
            } else {
                baseListViewHolder = null;
            }
            if (baseListViewHolder != null) {
                bob = baseListViewHolder.c;
            } else {
                bob = null;
            }
            if (bob != null) {
                bob.m(z, !baseListAdapter.v);
            }
            if (findViewHolderForAdapterPosition == null || (bob == null && !selectionPreviewRecyclerView.isComputingLayout())) {
                kg8.o("SelectionPreviewTopFragment", "onSelectionChange. position=" + i + ", selected=" + z + ", viewHolder=" + findViewHolderForAdapterPosition + ", viewData=" + bob, null);
                baseListAdapter.notifyItemChanged(F);
            }
        }
    }

    /* compiled from: SelectionPreviewTopFragment.kt */
    @SourceDebugExtension({"SMAP\nSelectionPreviewTopFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewTopFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewTopFragment$PreviewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n147#2,8:398\n315#2:406\n329#2,4:407\n316#2:411\n1#3:412\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewTopFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewTopFragment$PreviewDataBinding\n*L\n250#1:398,8\n257#1:406\n257#1:407,4\n257#1:411\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends ch0<vbb> {
        public final SelectionPreviewRecyclerView g;
        public final int h;
        public ImageView i;
        public final Drawable j;
        public final duj k;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView r3, com.oplus.aiunit.vision.ina r4, int r5) {
            /*
                r2 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                android.content.Context r0 = r3.getContext()
                java.lang.String r1 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                r2.<init>(r0, r4)
                r2.g = r3
                r2.h = r5
                r3 = 0
                if (r4 == 0) goto L_0x0036
                com.oplus.aiunit.vision.ggl r5 = new com.oplus.aiunit.vision.ggl
                com.oplus.gallery.business_lib.viewmodel.style.StyleType r0 = com.oplus.gallery.business_lib.viewmodel.style.StyleType.TYPE_RECT_THUMB_STYLE
                com.oplus.gallery.standard_lib.graphics.StyleData r4 = r4.getStyle(r0)
                r5.<init>(r4)
                android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable
                android.content.Context r0 = r2.f4837a
                int r1 = com.oplus.gallery.basebiz.R$color.base_placeholder_color
                int r0 = r0.getColor(r1)
                r4.<init>(r0)
                r0 = 6
                android.graphics.drawable.Drawable r3 = com.oplus.aiunit.vision.ggl.d(r5, r4, r3, r0)
            L_0x0036:
                r2.j = r3
                com.oplus.aiunit.vision.duj r3 = new com.oplus.aiunit.vision.duj
                r3.<init>(r2)
                r2.k = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment.a.<init>(com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView, com.oplus.aiunit.vision.ina, int):void");
        }

        public static Drawable v(Drawable drawable) {
            BitmapDrawable bitmapDrawable;
            h6j h6j;
            Drawable drawable2 = null;
            if (drawable == null) {
                return null;
            }
            if (drawable instanceof BitmapDrawable) {
                bitmapDrawable = (BitmapDrawable) drawable;
            } else {
                bitmapDrawable = null;
            }
            if (bitmapDrawable != null) {
                return bitmapDrawable;
            }
            if (drawable instanceof h6j) {
                h6j = (h6j) drawable;
            } else {
                h6j = null;
            }
            if (h6j != null) {
                drawable2 = h6j.h;
            }
            return v(drawable2);
        }

        @Override // com.oplus.aiunit.vision.gy1
        public final gy1 c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new a(this.g, this.f, this.h);
        }

        @Override // com.oplus.aiunit.vision.gy1
        public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
            Drawable drawable;
            BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
            vbb vbb = (vbb) uln;
            Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
            View view = baseListViewHolder.f15517a;
            view.setTag(vbb);
            view.setElevation(-((float) i));
            if (vbb != null) {
                zln.m(view, ew7.d(vbb));
                ax1 ax1 = vbb.d;
                if (ax1 != null) {
                    s(ax1, vbb, view);
                    drawable = ax1.d();
                    view.addOnLayoutChangeListener(this.k);
                    t(drawable);
                }
            }
            drawable = null;
            view.addOnLayoutChangeListener(this.k);
            t(drawable);
        }

        @Override // com.oplus.aiunit.vision.bob
        public final View j(ViewGroup viewGroup, int i) {
            View inflate = z63.a(viewGroup, "parent").inflate(this.h, viewGroup, false);
            View findViewById = inflate.findViewById(R$id.iv_image);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.i = (ImageView) findViewById;
            inflate.setForceDarkAllowed(false);
            Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
            return inflate;
        }

        @Override // com.oplus.aiunit.vision.bob
        /* renamed from: k */
        public final BaseListViewHolder<vbb> f(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            BaseListViewHolder<vbb> k = super.f(viewGroup, i);
            t(null);
            return k;
        }

        @Override // com.oplus.aiunit.vision.ch0
        public final void t(Drawable drawable) {
            if (drawable == null) {
                drawable = this.j;
            }
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                imageView = null;
            }
            imageView.setImageDrawable(drawable);
            SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.g;
            w((float) selectionPreviewRecyclerView.getWidth(), (float) selectionPreviewRecyclerView.getHeight());
        }

        /* JADX WARNING: Removed duplicated region for block: B:45:0x0092  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x00f2  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x0174  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x0180  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x0186  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void w(float r13, float r14) {
            /*
            // Method dump skipped, instructions count: 415
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment.a.w(float, float):void");
        }

        public final void x(int i, View view) {
            SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.g;
            int dimensionPixelSize = selectionPreviewRecyclerView.getResources().getDimensionPixelSize(R$dimen.main_selection_preview_gap_half) * 2;
            int clamp = MathUtils.clamp(((selectionPreviewRecyclerView.getWidth() - view.getWidth()) - dimensionPixelSize) / 2, 0, selectionPreviewRecyclerView.getWidth() / 2);
            int width = ((selectionPreviewRecyclerView.getWidth() - MathKt.roundToInt(((float) selectionPreviewRecyclerView.getWidth()) * 0.3f)) - dimensionPixelSize) / 2;
            if (clamp != i && clamp <= width) {
                selectionPreviewRecyclerView.setPaddingRelative(clamp, selectionPreviewRecyclerView.getPaddingTop(), clamp, selectionPreviewRecyclerView.getPaddingBottom());
                selectionPreviewRecyclerView.addOnLayoutChangeListener(new buj(selectionPreviewRecyclerView));
            }
        }

        @Override // com.oplus.aiunit.vision.bob
        public final void m(boolean z, boolean z2) {
        }
    }
}
