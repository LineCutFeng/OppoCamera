package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.jm1;
import com.oplus.aiunit.vision.l99;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nBaseAlbumSetFooterViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetFooterViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/BaseAlbumSetFooterViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,560:1\n1#2:561\n147#3,8:562\n147#3,8:570\n262#3,2:578\n262#3,2:588\n1559#4:580\n1590#4,4:581\n1864#4,3:585\n1313#5,2:590\n*S KotlinDebug\n*F\n+ 1 BaseAlbumSetFooterViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/BaseAlbumSetFooterViewDataBinding\n*L\n154#1:562,8\n219#1:570,8\n276#1:578,2\n323#1:588,2\n277#1:580\n277#1:581,4\n315#1:585,3\n377#1:590,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class fm1<ViewModel extends BaseFooterAlbumSetViewModel<?>> extends bob<uln> implements com.oplus.gallery.basebiz.sidepane.a {
    public static final /* synthetic */ int w = 0;
    public final int f;
    public final Bundle g;
    public final Function0<LifecycleOwner> h;
    public final c9e<AlbumViewData> i;
    public final Function0<Integer> j;
    public l99 k;
    public final int l = R$dimen.album_set_title_padding_horizontal;
    public View m;
    public COUIRecyclerView n;
    public COUITextView o;
    public AlbumSetFooterItemAdapter p;
    public ViewModel q;
    public final MediatorLiveData<Integer> r;
    public final MediatorLiveData s;
    public zfj t;
    public SidePaneWithAlbumAnimation u;
    public Function0<? extends fma> v;

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fm1<ViewModel> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fm1<ViewModel> fm1) {
            super(0);
            this.this$0 = fm1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addItemDecoration, isComputingLayout = ");
            COUIRecyclerView cOUIRecyclerView = this.this$0.n;
            sb.append(cOUIRecyclerView != null ? Boolean.valueOf(cOUIRecyclerView.isComputingLayout()) : null);
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<List<? extends MediaAlbumViewData>, Unit> {
        final /* synthetic */ fm1<ViewModel> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fm1<ViewModel> fm1) {
            super(1);
            this.this$0 = fm1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MediaAlbumViewData> list) {
            invoke((List<MediaAlbumViewData>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<MediaAlbumViewData> list) {
            fm1<ViewModel> fm1 = this.this$0;
            int i = fm1.w;
            fm1.A(list);
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ fm1<ViewModel> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(fm1<ViewModel> fm1) {
            super(1);
            this.this$0 = fm1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            this.this$0.r.setValue(num);
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ int $nextSpanCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SidePaneState sidePaneState, int i) {
            super(0);
            this.$newState = sidePaneState;
            this.$nextSpanCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: state=");
            sb.append(this.$newState);
            sb.append(" spanCount=");
            return cic.a(sb, this.$nextSpanCount, " equal skip anim");
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ int $nextSpanCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SidePaneState sidePaneState, int i) {
            super(0);
            this.$newState = sidePaneState;
            this.$nextSpanCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: state=");
            sb.append(this.$newState);
            sb.append(" spanCount=");
            return cic.a(sb, this.$nextSpanCount, " equal skip anim");
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshLayoutManagerIfNeed,recyclerView is null";
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ List<MediaAlbumViewData> $dataList;
        final /* synthetic */ fm1<ViewModel> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(fm1<ViewModel> fm1, List<MediaAlbumViewData> list) {
            super(0);
            this.this$0 = fm1;
            this.$dataList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            List<MediaAlbumViewData> currentList;
            StringBuilder sb = new StringBuilder("updateUIData:type=");
            sb.append(this.this$0.f);
            sb.append(" size:");
            AlbumSetFooterItemAdapter albumSetFooterItemAdapter = this.this$0.p;
            Integer num = null;
            sb.append((albumSetFooterItemAdapter == null || (currentList = albumSetFooterItemAdapter.getCurrentList()) == null) ? null : Integer.valueOf(currentList.size()));
            sb.append("->");
            List<MediaAlbumViewData> list = this.$dataList;
            if (list != null) {
                num = Integer.valueOf(list.size());
            }
            return wr3.b(sb, num, ' ');
        }
    }

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ List<MediaAlbumViewData> $dataList;
        final /* synthetic */ List<MediaAlbumViewData> $oldList;
        final /* synthetic */ fm1<ViewModel> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<MediaAlbumViewData> list, fm1<ViewModel> fm1, List<MediaAlbumViewData> list2) {
            super(0);
            this.$oldList = list;
            this.this$0 = fm1;
            this.$dataList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            List<MediaAlbumViewData> currentList;
            StringBuilder sb = new StringBuilder("updateUIData:end size:");
            List<MediaAlbumViewData> list = this.$oldList;
            StringBuilder sb2 = null;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            AlbumSetFooterItemAdapter albumSetFooterItemAdapter = this.this$0.p;
            sb.append((albumSetFooterItemAdapter == null || (currentList = albumSetFooterItemAdapter.getCurrentList()) == null) ? null : Integer.valueOf(currentList.size()));
            sb.append("->");
            nd5.a(this.$dataList, sb, ",diffLog=");
            AlbumSetFooterItemAdapter albumSetFooterItemAdapter2 = this.this$0.p;
            if (albumSetFooterItemAdapter2 != null) {
                sb2 = albumSetFooterItemAdapter2.d;
            }
            sb.append((Object) sb2);
            sb.append(' ');
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function0<? extends androidx.lifecycle.LifecycleOwner> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fm1(Context context, int i, Bundle bundle, Function0<? extends LifecycleOwner> function0, c9e<AlbumViewData> c9e, Function0<Integer> function02) {
        super(context);
        zfj zfj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onLifecycleOwnerGet");
        Intrinsics.checkNotNullParameter(function02, "onParentWidthGet");
        this.f = i;
        this.g = bundle;
        this.h = function0;
        this.i = c9e;
        this.j = function02;
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.r = mediatorLiveData;
        this.s = mediatorLiveData;
        if (ogj.q(function02.invoke().intValue()) <= 600) {
            zfj = new qxi();
        } else {
            zfj = new dkb();
        }
        this.t = zfj;
    }

    public final void A(List<MediaAlbumViewData> list) {
        boolean z;
        List<MediaAlbumViewData> list2;
        jm1.a(d(), new g(this, list));
        List<MediaAlbumViewData> list3 = list;
        int i = 0;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            r(false);
            return;
        }
        r(true);
        View view = this.m;
        if (view != null) {
            view.setVisibility(0);
        }
        COUITextView cOUITextView = this.o;
        if (cOUITextView != null) {
            cOUITextView.setVisibility(0);
        }
        List<MediaAlbumViewData> list4 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (Object obj : list4) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MediaAlbumViewData copy = ((MediaAlbumViewData) obj).copy();
            copy.setShowItemDivider(this.t.c(list.size(), i));
            copy.setPositionInGroup(this.t.b(list.size(), i));
            arrayList.add(copy);
            i = i2;
        }
        AlbumSetFooterItemAdapter albumSetFooterItemAdapter = this.p;
        if (albumSetFooterItemAdapter != null) {
            list2 = albumSetFooterItemAdapter.getCurrentList();
        } else {
            list2 = null;
        }
        AlbumSetFooterItemAdapter albumSetFooterItemAdapter2 = this.p;
        if (albumSetFooterItemAdapter2 != null) {
            albumSetFooterItemAdapter2.submitList(arrayList, new oj2(1, this, list2, list));
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        int i;
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i2;
        View childAt;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.h.invoke().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && sidePaneState.isFlat()) {
            int t = t();
            l99 z = z();
            if (z != null) {
                i = z.c;
            } else {
                i = t();
            }
            if (t == i) {
                kg8.c(d(), 3, new e(sidePaneState, i));
                return;
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.u;
            if (sidePaneWithAlbumAnimation != null) {
                COUIRecyclerView cOUIRecyclerView = this.n;
                fma fma = null;
                if (cOUIRecyclerView != null) {
                    layoutManager = cOUIRecyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                int i3 = 0;
                if (gridLayoutManager == null || (childAt = gridLayoutManager.getChildAt(0)) == null) {
                    i2 = 0;
                } else {
                    i2 = childAt.getWidth();
                }
                if (z != null) {
                    i3 = z.h;
                }
                Function0<? extends fma> function0 = this.v;
                if (function0 != null) {
                    fma = (fma) function0.invoke();
                }
                sidePaneWithAlbumAnimation.c(new ilk(t, i, i2, i3, hma.f(fma), this.f4837a.getResources().getDimensionPixelOffset(R$dimen.media_group_recycle_view_item_gap), sidePaneState));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        int i;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.u;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.b(sidePaneState);
        }
        if (!this.h.invoke().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && sidePaneState.isFlat()) {
            int t = t();
            l99 z = z();
            if (z != null) {
                i = z.c;
            } else {
                i = t();
            }
            if (t == i) {
                kg8.c(d(), 3, new d(sidePaneState, i));
                return;
            }
            COUIRecyclerView cOUIRecyclerView = this.n;
            if (cOUIRecyclerView != null && (adapter = cOUIRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    @Override // com.oplus.aiunit.vision.bob
    public View j(ViewGroup viewGroup, int i) {
        SimpleItemAnimator simpleItemAnimator;
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = this.f4837a;
        View inflate = LayoutInflater.from(context).inflate(R$layout.album_set_edit_footer, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        this.k = v(context);
        this.m = inflate;
        COUITextView cOUITextView = (COUITextView) inflate.findViewById(R$id.tvTitle);
        this.o = cOUITextView;
        if (cOUITextView != null) {
            cOUITextView.setText(s());
        }
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(u());
        COUITextView cOUITextView2 = this.o;
        if (cOUITextView2 != null) {
            cOUITextView2.setPaddingRelative(dimensionPixelOffset, cOUITextView2.getPaddingTop(), dimensionPixelOffset, cOUITextView2.getPaddingBottom());
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) inflate.findViewById(R$id.recyclerView);
        Function0<LifecycleOwner> function0 = this.h;
        if (cOUIRecyclerView != null) {
            this.n = cOUIRecyclerView;
            cOUIRecyclerView.setNestedScrollingEnabled(false);
            RecyclerView.ItemAnimator itemAnimator = cOUIRecyclerView.getItemAnimator();
            GalleryGridLayoutManager galleryGridLayoutManager = null;
            if (itemAnimator instanceof SimpleItemAnimator) {
                simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
            } else {
                simpleItemAnimator = null;
            }
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            cOUIRecyclerView.setOverScrollEnable(false);
            Function0<? extends fma> function02 = this.v;
            if (!(function02 == null || ((fma) function02.invoke()) == null)) {
                COUIRecyclerView cOUIRecyclerView2 = this.n;
                if (cOUIRecyclerView2 != null) {
                    sidePaneWithAlbumAnimation = new SidePaneWithAlbumAnimation(function0.invoke(), cOUIRecyclerView2);
                } else {
                    sidePaneWithAlbumAnimation = null;
                }
                this.u = sidePaneWithAlbumAnimation;
            }
            l99 l99 = this.k;
            if (l99 != null) {
                galleryGridLayoutManager = new GalleryGridLayoutManager(cOUIRecyclerView, l99);
                galleryGridLayoutManager.setScrollVerticallyEnable(false);
            }
            cOUIRecyclerView.setLayoutManager(galleryGridLayoutManager);
            q();
            AlbumSetFooterItemAdapter albumSetFooterItemAdapter = new AlbumSetFooterItemAdapter(this.f, new gm1(this));
            this.p = albumSetFooterItemAdapter;
            cOUIRecyclerView.setAdapter(albumSetFooterItemAdapter);
        }
        ViewModel x = x();
        this.q = x;
        if (x != null) {
            x.init(this.g);
            x.getAlbumsLiveData().observe(function0.invoke(), new jm1.a(new b(this)));
            x.getTotalCountLiveData().observe(function0.invoke(), new jm1.a(new c(this)));
        }
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    public final void q() {
        Unit unit;
        l99 l99;
        COUIRecyclerView cOUIRecyclerView = this.n;
        if (cOUIRecyclerView == null || (l99 = this.k) == null) {
            unit = null;
        } else {
            cOUIRecyclerView.addItemDecoration(new GridItemGapDecoration(l99));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H(d(), 3, new a(this));
        }
    }

    public final void r(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        Integer num;
        View view = this.m;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (z && layoutParams.height == 0) {
                num = -2;
            } else if (z || layoutParams.height == 0) {
                num = null;
            } else {
                num = 0;
            }
            if (num != null) {
                layoutParams.height = num.intValue();
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public abstract String s();

    public final int t() {
        RecyclerView.LayoutManager layoutManager;
        COUIRecyclerView cOUIRecyclerView = this.n;
        GridLayoutManager gridLayoutManager = null;
        if (cOUIRecyclerView != null) {
            layoutManager = cOUIRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        }
        if (gridLayoutManager != null) {
            return gridLayoutManager.getSpanCount();
        }
        return 1;
    }

    public int u() {
        return this.l;
    }

    public final l99 v(Context context) {
        l99.a aVar = new l99.a();
        aVar.f(this.j.invoke().intValue());
        Intrinsics.checkNotNullParameter(context, "context");
        aVar.d = context.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_album_set_item_edge_margin);
        aVar.e(context.getResources().getDimensionPixelSize(R$dimen.media_group_recycle_view_item_gap));
        aVar.g(this.t.a());
        return aVar.a();
    }

    public void w() {
        ViewModel viewmodel;
        LiveData<List<MediaAlbumViewData>> albumsLiveData;
        List<MediaAlbumViewData> value;
        if (y() && (viewmodel = this.q) != null && (albumsLiveData = viewmodel.getAlbumsLiveData()) != null && (value = albumsLiveData.getValue()) != null) {
            A(value);
        }
    }

    public abstract ViewModel x();

    public final boolean y() {
        zfj zfj;
        float f2;
        boolean z;
        boolean z2;
        RecyclerView.Adapter adapter;
        AlbumSetFooterItemAdapter albumSetFooterItemAdapter;
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        float[] fArr;
        if (ogj.q(this.j.invoke().intValue()) <= 600) {
            zfj = new qxi();
        } else {
            zfj = new dkb();
        }
        l99 l99 = this.k;
        boolean z3 = false;
        if (l99 == null || (fArr = l99.i) == null) {
            f2 = 0.0f;
        } else {
            f2 = fArr[0];
        }
        int i = (int) f2;
        Context context = this.f4837a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != context.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_album_set_item_edge_margin)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(u());
            COUITextView cOUITextView = this.o;
            if (cOUITextView != null) {
                cOUITextView.setPaddingRelative(dimensionPixelOffset, cOUITextView.getPaddingTop(), dimensionPixelOffset, cOUITextView.getPaddingBottom());
            }
        }
        if (zfj.a() != this.t.a() || z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.t = zfj;
            COUIRecyclerView cOUIRecyclerView = this.n;
            Unit unit = null;
            if (cOUIRecyclerView != null) {
                adapter = cOUIRecyclerView.getAdapter();
            } else {
                adapter = null;
            }
            if (adapter instanceof AlbumSetFooterItemAdapter) {
                albumSetFooterItemAdapter = (AlbumSetFooterItemAdapter) adapter;
            } else {
                albumSetFooterItemAdapter = null;
            }
            if (albumSetFooterItemAdapter != null) {
                l99 v = v(context);
                this.k = v;
                COUIRecyclerView cOUIRecyclerView2 = this.n;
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
                    v.i = v.i;
                    COUIRecyclerView cOUIRecyclerView3 = this.n;
                    if (cOUIRecyclerView3 != null) {
                        if (cOUIRecyclerView3.getItemDecorationCount() > 0 && !cOUIRecyclerView3.isComputingLayout()) {
                            z3 = true;
                        }
                        if (!z3) {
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
                        kg8.H(d(), 3, new hm1(this));
                    }
                    q();
                    gridLayoutManager.setSpanCount(v.c);
                }
                return true;
            }
            kg8.c(d(), 3, f.INSTANCE);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.u;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.d(sidePaneState, f2);
        }
    }

    public final l99 z() {
        ViewModel viewmodel;
        LiveData<List<MediaAlbumViewData>> albumsLiveData;
        List<MediaAlbumViewData> value;
        AlbumSetFooterItemAdapter albumSetFooterItemAdapter;
        if (!(!y() || (viewmodel = this.q) == null || (albumsLiveData = viewmodel.getAlbumsLiveData()) == null || (value = albumsLiveData.getValue()) == null || (albumSetFooterItemAdapter = this.p) == null)) {
            int size = value.size();
            List<MediaAlbumViewData> currentList = albumSetFooterItemAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            int i = 0;
            for (Object obj : currentList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) obj;
                mediaAlbumViewData.setShowItemDivider(this.t.c(size, i));
                mediaAlbumViewData.setPositionInGroup(this.t.b(size, i));
                i = i2;
            }
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
    }
}
