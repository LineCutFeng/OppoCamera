package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.l99;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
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

/* compiled from: BaseShortcutRVSection.kt */
@SourceDebugExtension({"SMAP\nBaseShortcutRVSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseShortcutRVSection.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/BaseShortcutRVSection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,423:1\n1864#2,3:424\n1#3:427\n162#4,8:428\n*S KotlinDebug\n*F\n+ 1 BaseShortcutRVSection.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/BaseShortcutRVSection\n*L\n169#1:424,3\n331#1:428,8\n*E\n"})
/* loaded from: classes8.dex */
public abstract class tv1<VM extends ShortcutAlbumSetViewModel> implements cbb, qbb {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f10532a;
    public final rjk b;
    public final c9e<AlbumViewData> c;
    public COUIRecyclerView d;
    public l99 e;
    public VM f;
    public MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> g;
    public final MediatorLiveData<Integer> j;
    public final MediatorLiveData k;
    public boolean l;
    public final Lazy h = LazyKt.lazy(new e(this));
    public final Lazy i = LazyKt.lazy(new d(this));
    @SuppressLint({"NotifyDataSetChanged"})
    public final sv1 m = new sv1(this);

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tv1<VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tv1<VM> tv1) {
            super(0);
            this.this$0 = tv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addItemDecoration, isComputingLayout = ");
            COUIRecyclerView cOUIRecyclerView = this.this$0.d;
            sb.append(cOUIRecyclerView != null ? Boolean.valueOf(cOUIRecyclerView.isComputingLayout()) : null);
            return sb.toString();
        }
    }

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "attach";
        }
    }

    /* compiled from: BaseShortcutRVSection.kt */
    @SourceDebugExtension({"SMAP\nBaseShortcutRVSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseShortcutRVSection.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/BaseShortcutRVSection$diffNotifyCallback$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<mj5<BaseViewHolder<AlbumViewData>>> {
        final /* synthetic */ tv1<VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(tv1<VM> tv1) {
            super(0);
            this.this$0 = tv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final mj5<BaseViewHolder<AlbumViewData>> invoke() {
            MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter = this.this$0.g;
            if (multiTypeListAdapter != null) {
                return new mj5<>(multiTypeListAdapter);
            }
            return null;
        }
    }

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<LifecycleOwner> {
        final /* synthetic */ tv1<VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(tv1<VM> tv1) {
            super(0);
            this.this$0 = tv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LifecycleOwner invoke() {
            return this.this$0.b.f9511a.invoke();
        }
    }

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f10534a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f10534a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f10534a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10534a;
        }

        public final int hashCode() {
            return this.f10534a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10534a.invoke(obj);
        }
    }

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ x2n $dataInfo;
        final /* synthetic */ Integer $lastTotalCount;
        final /* synthetic */ int $totalCount;
        final /* synthetic */ tv1<VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Integer num, int i, x2n x2n, tv1<VM> tv1) {
            super(0);
            this.$lastTotalCount = num;
            this.$totalCount = i;
            this.$dataInfo = x2n;
            this.this$0 = tv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setLiveDataObserver.totalCount:");
            sb.append(this.$lastTotalCount);
            sb.append("->");
            sb.append(this.$totalCount);
            sb.append(' ');
            x2n x2n = this.$dataInfo;
            sb.append(x2n != null ? x2n.c : null);
            sb.append(' ');
            sb.append(this.this$0.g);
            return sb.toString();
        }
    }

    public tv1(Bundle bundle, rjk rjk, c9e<AlbumViewData> c9e) {
        Intrinsics.checkNotNullParameter(rjk, "onCallbackGetter");
        Intrinsics.checkNotNullParameter(c9e, "shortcutAlbumItemListener");
        this.f10532a = bundle;
        this.b = rjk;
        this.c = c9e;
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.j = mediatorLiveData;
        this.k = mediatorLiveData;
    }

    public final void a() {
        l99 l99;
        COUIRecyclerView cOUIRecyclerView = this.d;
        Unit unit = null;
        if (!(cOUIRecyclerView == null || (l99 = this.e) == null)) {
            cOUIRecyclerView.addItemDecoration(new GridItemGapDecoration(l99));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H(e(), 3, new a(this));
        }
    }

    public final void c(COUIRecyclerView cOUIRecyclerView) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(cOUIRecyclerView, "rv");
        this.d = cOUIRecyclerView;
        Context context = cOUIRecyclerView.getContext();
        kg8.c(e(), 3, b.INSTANCE);
        Intrinsics.checkNotNull(context);
        if (this.f != null) {
            kg8.c(e(), 3, vv1.INSTANCE);
        } else {
            VM g2 = g();
            this.f = g2;
            if (g2 != null) {
                i(context, g2);
                LiveData<x2n> resultLiveData = g2.getResultLiveData();
                Lazy lazy = this.h;
                resultLiveData.observe((LifecycleOwner) lazy.getValue(), this.m);
                g2.getTotalCountLiveData().observe((LifecycleOwner) lazy.getValue(), new f(new wv1(this)));
                g2.getRecycleAlbumIndexLiveData().observe((LifecycleOwner) lazy.getValue(), new f(new xv1(this)));
                g2.init(this.f10532a);
            }
        }
        this.e = f(context);
        cOUIRecyclerView.setNestedScrollingEnabled(false);
        cOUIRecyclerView.setOverScrollEnable(false);
        l99 l99 = this.e;
        MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter = null;
        if (l99 != null) {
            layoutManager = new GalleryGridLayoutManager(cOUIRecyclerView, l99);
        } else {
            layoutManager = null;
        }
        cOUIRecyclerView.setLayoutManager(layoutManager);
        MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter2 = this.g;
        if (multiTypeListAdapter2 == null) {
            l99 l992 = this.e;
            if (l992 != null) {
                multiTypeListAdapter = new MultiTypeListAdapter<>(l992, new yv1(context, this));
                multiTypeListAdapter.c = new uv1(this);
                multiTypeListAdapter.n = this;
                multiTypeListAdapter.o = this;
            }
        } else {
            multiTypeListAdapter = multiTypeListAdapter2;
        }
        this.g = multiTypeListAdapter;
        cOUIRecyclerView.setAdapter(multiTypeListAdapter);
        a();
        BaseListItemAnimator baseListItemAnimator = new BaseListItemAnimator();
        baseListItemAnimator.b(new c(this));
        cOUIRecyclerView.setItemAnimator(baseListItemAnimator);
        COUIRecyclerView cOUIRecyclerView2 = this.d;
        if (cOUIRecyclerView2 != null) {
            cOUIRecyclerView2.setPadding((int) cOUIRecyclerView2.getContext().getResources().getDimension(R$dimen.shortcut_view_recycle_padding_left), cOUIRecyclerView2.getPaddingTop(), (int) cOUIRecyclerView2.getContext().getResources().getDimension(R$dimen.shortcut_view_recycle_padding_right), (int) cOUIRecyclerView2.getContext().getResources().getDimension(R$dimen.shortcut_view_recycle_padding_bottom));
        }
    }

    public final StyleData d(Context context) {
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.b.d.invoke().c(context)));
        l99 l99 = this.e;
        if (l99 != null) {
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(l99.h)));
        }
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
        return styleData;
    }

    public abstract String e();

    public final l99 f(Context context) {
        l99.a aVar = new l99.a();
        rjk rjk = this.b;
        aVar.f(rjk.d.invoke().b());
        aVar.d = context.getResources().getDimensionPixelSize(R$dimen.shortcut_view_layout_detail_edge_width);
        aVar.e(rjk.d.invoke().e(context));
        aVar.g(rjk.d.invoke().f());
        l99 a2 = aVar.a();
        a2.g.top = context.getResources().getDimension(R$dimen.shortcut_view_layout_detail_vertical_gap);
        return a2;
    }

    public abstract VM g();

    /* renamed from: h */
    public boolean b(int i, View view, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.c.p0(i, 1, view, albumViewData);
    }

    public final void i(Context context, ShortcutAlbumSetViewModel shortcutAlbumSetViewModel) {
        StyleData d2 = d(context);
        StyleData copy = d2.copy();
        copy.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
        shortcutAlbumSetViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, d2);
        shortcutAlbumSetViewModel.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, copy);
    }

    public final l99 k() {
        Context context;
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        boolean z;
        COUIRecyclerView cOUIRecyclerView = this.d;
        Unit unit = null;
        if (cOUIRecyclerView != null) {
            context = cOUIRecyclerView.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            return null;
        }
        VM vm = this.f;
        boolean z2 = false;
        if (vm != null) {
            if (StyleData.getFloat$default(vm.getStyle(StyleType.TYPE_THUMB_STYLE), StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null) == this.b.d.invoke().c(context)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i(context, vm);
                vm.updateThumbnailRadiusAsync();
            }
        }
        l99 f2 = f(context);
        this.e = f2;
        COUIRecyclerView cOUIRecyclerView2 = this.d;
        if (cOUIRecyclerView2 != null) {
            layoutManager = cOUIRecyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        } else {
            gridLayoutManager = null;
        }
        if (gridLayoutManager != null) {
            f2.i = f2.i;
            COUIRecyclerView cOUIRecyclerView3 = this.d;
            if (cOUIRecyclerView3 != null) {
                if (cOUIRecyclerView3.getItemDecorationCount() > 0 && !cOUIRecyclerView3.isComputingLayout()) {
                    z2 = true;
                }
                if (!z2) {
                    cOUIRecyclerView3 = null;
                }
                if (cOUIRecyclerView3 != null) {
                    for (int itemDecorationCount = cOUIRecyclerView3.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                        cOUIRecyclerView3.removeItemDecoration(cOUIRecyclerView3.getItemDecorationAt(itemDecorationCount));
                    }
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                kg8.H(e(), 3, new zv1(this));
            }
            a();
            gridLayoutManager.setSpanCount(f2.c);
        }
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        this.c.o(i, i2, view, (AlbumViewData) uln);
    }

    /* compiled from: BaseShortcutRVSection.kt */
    /* loaded from: classes8.dex */
    public static final class c implements d9e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tv1<VM> f10533a;

        /* compiled from: BaseShortcutRVSection.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ tv1<VM> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(tv1<VM> tv1) {
                super(0);
                this.this$0 = tv1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onAnimationFinished] " + this.this$0.l;
            }
        }

        public c(tv1<VM> tv1) {
            this.f10533a = tv1;
        }

        @Override // com.oplus.aiunit.vision.d9e
        public final void a() {
            tv1<VM> tv1 = this.f10533a;
            kg8.c(tv1.e(), 3, new a(tv1));
            if (tv1.l) {
                MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter = tv1.g;
                if (multiTypeListAdapter != null) {
                    MultiTypeListAdapter.S(multiTypeListAdapter, null, true, 1);
                }
                tv1.l = false;
            }
        }

        @Override // com.oplus.aiunit.vision.d9e
        public final void onAnimationStart() {
        }
    }

    public void j(int i) {
    }
}
