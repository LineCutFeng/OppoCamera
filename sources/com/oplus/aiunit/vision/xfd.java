package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import com.oplus.gallery.albumsetpage.allalbum.viewdata.MyAlbumsViewDataBinding$onItemTouchListener$1;
import com.oplus.gallery.albumsetpage.allalbum.viewdata.MyAlbumsViewDataBinding$onScrollerListener$1;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.base.widget.HorizontalSpanLayoutManager;
import com.oplus.gallery.albumsetpage.base.widget.LinearItemGapDecoration;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyAlbumsViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMyAlbumsViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,468:1\n1#2:469\n147#3,8:470\n*S KotlinDebug\n*F\n+ 1 MyAlbumsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding\n*L\n435#1:470,8\n*E\n"})
/* loaded from: classes8.dex */
public final class xfd extends gy1<vfd, BaseViewHolder<vfd>> implements cbb, qbb {
    public final m3c c;
    public final Function0<dj0> d;
    public final c9e<AlbumViewData> e;
    public ViewGroup f;
    public TextView g;
    public ImageView h;
    public COUIRecyclerView i;
    public BaseListAdapter<AlbumViewData> j;
    public MyAlbumSetViewModel m;
    public int k = -1;
    public int l = -1;
    public final Lazy n = LazyKt.lazy(new yfd(this));
    public boolean o = true;
    public int p = -1;
    public final MyAlbumsViewDataBinding$onScrollerListener$1 q = new MyAlbumsViewDataBinding$onScrollerListener$1(this);
    public boolean r = true;
    public final MyAlbumsViewDataBinding$onItemTouchListener$1 s = new MyAlbumsViewDataBinding$onItemTouchListener$1(this);

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a<TViewData extends uln> extends mj5<BaseListViewHolder<TViewData>> {
        public final BaseListAdapter<TViewData> c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseListAdapter<TViewData> baseListAdapter) {
            super(baseListAdapter);
            Intrinsics.checkNotNull(baseListAdapter, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder<TViewData of com.oplus.gallery.albumsetpage.allalbum.viewdata.MyAlbumsViewDataBinding.DiffCallback>>");
            this.c = baseListAdapter;
        }

        @Override // com.oplus.aiunit.vision.mj5
        public final int b(int i) {
            int i2;
            BaseListAdapter<TViewData> baseListAdapter = this.c;
            if (baseListAdapter != null) {
                i2 = baseListAdapter.F();
            } else {
                i2 = 0;
            }
            return i + i2;
        }
    }

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ xfd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xfd xfd) {
            super(0);
            this.this$0 = xfd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addItemDecoration, isComputingLayout = ");
            COUIRecyclerView cOUIRecyclerView = this.this$0.i;
            sb.append(cOUIRecyclerView != null ? Boolean.valueOf(cOUIRecyclerView.isComputingLayout()) : null);
            return sb.toString();
        }
    }

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f12093a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f12093a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f12093a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f12093a;
        }

        public final int hashCode() {
            return this.f12093a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f12093a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xfd(m3c m3c, f.h hVar, MainTabAlbumSetFragment.b.a aVar) {
        super(m3c.f7025a);
        Intrinsics.checkNotNullParameter(m3c, "lifecycleFields");
        Intrinsics.checkNotNullParameter(hVar, "onAlbumSetScreenAdapterGet");
        Intrinsics.checkNotNullParameter(aVar, "albumItemListener");
        this.c = m3c;
        this.d = hVar;
        this.e = aVar;
    }

    @Override // com.oplus.aiunit.vision.qbb
    public final boolean b(View view, int i, uln uln) {
        AlbumViewData albumViewData = (AlbumViewData) uln;
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R$id.base_album_set_item);
        int i2 = ti0.h;
        Bundle bundle = new Bundle();
        MyAlbumSetViewModel myAlbumSetViewModel = this.m;
        if (!(myAlbumSetViewModel instanceof AlbumMovable)) {
            myAlbumSetViewModel = null;
        }
        bundle.putSerializable("album_moveable_shortcut", myAlbumSetViewModel);
        Unit unit = Unit.INSTANCE;
        findViewById.setTag(i2, bundle);
        Intrinsics.checkNotNull(findViewById);
        return this.e.p0(i, 2, findViewById, albumViewData);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1<vfd, BaseViewHolder<vfd>> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final String d() {
        throw null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln] */
    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder<vfd> baseViewHolder, int i, vfd vfd) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final BaseViewHolder<vfd> f(ViewGroup viewGroup, int i) {
        LiveData<Boolean> forceRefreshDataSetLiveData;
        LiveData<ListViewModel<wmc, AlbumViewData>.a> activeInfoLiveData;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.album_group_myalbums_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        BaseViewHolder<vfd> baseViewHolder = new BaseViewHolder<>(inflate, this);
        int i2 = com.oplus.gallery.albumsetpage.R$id.title_parent_view;
        View view = baseViewHolder.f15517a;
        this.f = (ViewGroup) view.findViewById(i2);
        this.g = (TextView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.tv_title);
        this.h = (ImageView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.my_album_set_enter);
        this.i = (COUIRecyclerView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.my_album_set_recyclerView);
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setOnClickListener(new mm2(this, 1));
        }
        BaseListAdapter<AlbumViewData> baseListAdapter = new BaseListAdapter<>(new jlb(), new fgd(this));
        baseListAdapter.n = this;
        baseListAdapter.o = this;
        this.j = baseListAdapter;
        COUIRecyclerView cOUIRecyclerView = this.i;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setMotionEventSplittingEnabled(false);
            Context context = cOUIRecyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cOUIRecyclerView.setLayoutManager(new HorizontalSpanLayoutManager(context, new zfd(this), new agd(cOUIRecyclerView), new bgd(this, cOUIRecyclerView)));
            cOUIRecyclerView.addOnScrollListener(this.q);
            cOUIRecyclerView.setAdapter(this.j);
            h();
            BaseListItemAnimator baseListItemAnimator = new BaseListItemAnimator();
            baseListItemAnimator.b(new cgd(this));
            cOUIRecyclerView.setItemAnimator(baseListItemAnimator);
            cOUIRecyclerView.addOnItemTouchListener(this.s);
        }
        BaseListAdapter<AlbumViewData> baseListAdapter2 = this.j;
        if (baseListAdapter2 != null) {
            baseListAdapter2.c = new dgd(this);
            baseListAdapter2.s = new egd(this);
        }
        m3c m3c = this.c;
        MyAlbumSetViewModel myAlbumSetViewModel = (MyAlbumSetViewModel) new ViewModelProvider(m3c.c.invoke()).get(MyAlbumSetViewModel.class);
        j(myAlbumSetViewModel);
        this.m = myAlbumSetViewModel;
        ListViewModel.setViewData$default(myAlbumSetViewModel, new AlbumViewData("", 0, "/local/MyAlbumSet", false, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        MyAlbumSetViewModel myAlbumSetViewModel2 = this.m;
        Function0<LifecycleOwner> function0 = m3c.d;
        if (!(myAlbumSetViewModel2 == null || (activeInfoLiveData = myAlbumSetViewModel2.getActiveInfoLiveData()) == null)) {
            activeInfoLiveData.observe(function0.invoke(), new c(new igd(this)));
        }
        MyAlbumSetViewModel myAlbumSetViewModel3 = this.m;
        if (!(myAlbumSetViewModel3 == null || (forceRefreshDataSetLiveData = myAlbumSetViewModel3.getForceRefreshDataSetLiveData()) == null)) {
            forceRefreshDataSetLiveData.observe(function0.invoke(), new c(new jgd(this)));
        }
        MyAlbumSetViewModel myAlbumSetViewModel4 = this.m;
        if (myAlbumSetViewModel4 != null) {
            myAlbumSetViewModel4.setVisibleRange(this.k, this.l);
        }
        return baseViewHolder;
    }

    public final void h() {
        COUIRecyclerView cOUIRecyclerView = this.i;
        Unit unit = null;
        if (cOUIRecyclerView != null) {
            if (!(!cOUIRecyclerView.isComputingLayout())) {
                cOUIRecyclerView = null;
            }
            if (cOUIRecyclerView != null) {
                Context context = this.f4837a;
                cOUIRecyclerView.addItemDecoration(new LinearItemGapDecoration(this.d.invoke().e(context), context.getResources().getDimensionPixelSize(R$dimen.base_album_set_item_edge_margin), ResourceUtils.e(context)));
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            kg8.H("MyAlbumsViewDataBinding", 3, new b(this));
        }
    }

    public final void i(boolean z) {
        boolean z2;
        BaseListAdapter<AlbumViewData> baseListAdapter;
        StyleData style;
        MyAlbumSetViewModel myAlbumSetViewModel = this.m;
        Unit unit = null;
        float f = 0.0f;
        if (!(myAlbumSetViewModel == null || (style = myAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE)) == null)) {
            f = StyleData.getFloat$default(style, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null);
        }
        Context context = this.f4837a;
        int i = (f > this.d.invoke().c(context) ? 1 : (f == this.d.invoke().c(context) ? 0 : -1));
        boolean z3 = false;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            MyAlbumSetViewModel myAlbumSetViewModel2 = this.m;
            if (myAlbumSetViewModel2 != null) {
                j(myAlbumSetViewModel2);
            }
            MyAlbumSetViewModel myAlbumSetViewModel3 = this.m;
            if (myAlbumSetViewModel3 != null) {
                myAlbumSetViewModel3.updateThumbnailRadiusAsync();
            }
        }
        COUIRecyclerView cOUIRecyclerView = this.i;
        if (cOUIRecyclerView != null) {
            if (cOUIRecyclerView.getItemDecorationCount() > 0 && !cOUIRecyclerView.isComputingLayout()) {
                z3 = true;
            }
            if (!z3) {
                cOUIRecyclerView = null;
            }
            if (cOUIRecyclerView != null) {
                for (int itemDecorationCount = cOUIRecyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                    cOUIRecyclerView.removeItemDecoration(cOUIRecyclerView.getItemDecorationAt(itemDecorationCount));
                }
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            kg8.H("MyAlbumsViewDataBinding", 3, new ggd(this));
        }
        h();
        if (z && (baseListAdapter = this.j) != null) {
            baseListAdapter.notifyDataSetChanged();
        }
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.oplus.gallery.albumsetpage.R$dimen.album_set_title_padding_horizontal);
        TextView textView = this.g;
        if (textView != null) {
            textView.setPaddingRelative(dimensionPixelOffset, textView.getPaddingTop(), dimensionPixelOffset, textView.getPaddingBottom());
        }
    }

    public final void j(MyAlbumSetViewModel myAlbumSetViewModel) {
        Context context = this.f4837a;
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.d.invoke().c(context)));
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d((int) context.getResources().getDimension(R$dimen.label_album_set_item_cover_width))));
        Resources resources = context.getResources();
        int i = com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width;
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(resources.getDimension(i)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
        myAlbumSetViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        StyleData copy = styleData.copy();
        copy.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(i)));
        myAlbumSetViewModel.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, copy);
    }

    @Override // com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        AlbumViewData albumViewData = (AlbumViewData) uln;
        COUIRecyclerView cOUIRecyclerView = this.i;
        if (cOUIRecyclerView != null) {
            qmi.c(cOUIRecyclerView);
        }
        this.e.o(i, i2, view, albumViewData);
    }
}
