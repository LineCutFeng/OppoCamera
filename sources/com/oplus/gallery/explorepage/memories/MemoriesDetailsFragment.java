package com.oplus.gallery.explorepage.memories;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.nn0;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.otc;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ptc;
import com.oplus.aiunit.vision.q5a;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qtc;
import com.oplus.aiunit.vision.rtc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.x5a;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneDependencyAnimation;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MemoriesDetailsFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/memories/MemoriesDetailsFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMemoriesDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesDetailsFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,429:1\n1#2:430\n29#3:431\n81#4:432\n*S KotlinDebug\n*F\n+ 1 MemoriesDetailsFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesDetailsFragment\n*L\n317#1:431\n317#1:432\n*E\n"})
/* loaded from: classes8.dex */
public final class MemoriesDetailsFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int a2 = 0;
    public final boolean S1 = true;
    public final String T1 = "memories_details_fragment";
    public final boolean U1 = true;
    public String V1 = "memory_album";
    public final c W1 = new c(this);
    public final b X1 = new b(this);
    public otc Y1;
    public ima Z1;

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ MemoriesDetailsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MemoriesDetailsFragment memoriesDetailsFragment) {
            super(1);
            this.this$0 = memoriesDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "headView");
            MemoriesDetailsFragment memoriesDetailsFragment = this.this$0;
            SidePaneDependencyAnimation sidePaneDependencyAnimation = null;
            if (memoriesDetailsFragment.Y1 != null) {
                RecyclerView recyclerView = memoriesDetailsFragment.j0;
                if (recyclerView != null) {
                    sidePaneDependencyAnimation = new SidePaneDependencyAnimation(view, recyclerView, view.findViewById(R$id.memories_background));
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = memoriesDetailsFragment.p1;
                if (sidePaneWithAlbumAnimation != null) {
                    sidePaneWithAlbumAnimation.g(memoriesDetailsFragment.Z1);
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation2 = memoriesDetailsFragment.p1;
                if (!(sidePaneWithAlbumAnimation2 == null || sidePaneDependencyAnimation == null)) {
                    sidePaneWithAlbumAnimation2.e().add(sidePaneDependencyAnimation);
                }
            }
            memoriesDetailsFragment.Z1 = sidePaneDependencyAnimation;
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ MemoriesDetailsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MemoriesDetailsFragment memoriesDetailsFragment) {
            super(0);
            this.this$0 = memoriesDetailsFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            AlbumViewData albumViewData;
            MemoriesDetailsFragment memoriesDetailsFragment = this.this$0;
            int i = MemoriesDetailsFragment.a2;
            StringBuilder sb = new StringBuilder("gotoMemoriesVideo , mMediaSetPath = ");
            AlbumViewData albumViewData2 = memoriesDetailsFragment.I0;
            zr2.e(sb, albumViewData2 != null ? albumViewData2.getId() : null, "MemoriesDetailsFragment", null);
            try {
                Result.Companion companion = Result.Companion;
                FragmentActivity activity = memoriesDetailsFragment.getActivity();
                if (!(activity == null || (albumViewData = memoriesDetailsFragment.I0) == null)) {
                    String subTitle = albumViewData.getSubTitle();
                    String title = albumViewData.getTitle();
                    Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                    ynm.c(kom.b, "2006002004", "2006002", null, false, new nn0(subTitle, title, String.valueOf(albumViewData.getTotalCount()), String.valueOf(supportedAbilities != null ? Integer.valueOf(supportedAbilities.getInt("memoryType", 0)) : null)), 12);
                    new a7l.a((Object) activity, (Bundle) null, new pkh("router://videoeditor/memories_activity"), (Integer) 5, (Bundle) null, false, false, (Function1) new rtc(activity, albumViewData), 242).a();
                    Intrinsics.checkNotNull(activity);
                    Context applicationContext = activity.getApplicationContext();
                    GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                    q5a q5a = (q5a) (galleryApplication != null ? galleryApplication.a(q5a.class) : null);
                    if (q5a != null) {
                        x5a j6 = q5a.j6();
                        if (j6 != null) {
                            x5a.a.a(j6, false, true, 4);
                            Unit unit = Unit.INSTANCE;
                        }
                        AutoCloseableKt.closeFinally(q5a, null);
                    }
                    activity.overridePendingTransition(0, 0);
                }
                kg8.F("MemoriesDetailsFragment", "gotoMemoriesVideo.startActivityForResult");
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r15 = Result.m102exceptionOrNullimpl(obj);
            if (r15 != null) {
                kg8.K("MemoriesDetailsFragment", "gotoMemoriesVideo startActivityForResult error:", r15);
            }
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ MemoriesDetailsFragment this$0;

        /* compiled from: MemoriesDetailsFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AlbumViewData $albumViewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewData albumViewData) {
                super(0);
                this.$albumViewData = albumViewData;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "memoriesViewDataBinding " + this.$albumViewData.getTotalCount();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MemoriesDetailsFragment memoriesDetailsFragment) {
            super(1);
            this.this$0 = memoriesDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            Context context;
            ax1 thumbnail;
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            if (albumViewData != null) {
                MemoriesDetailsFragment memoriesDetailsFragment = this.this$0;
                otc otc = memoriesDetailsFragment.Y1;
                if (otc != null) {
                    Intrinsics.checkNotNullParameter(albumViewData, "<set-?>");
                    otc.g = albumViewData;
                    if (albumViewData.getTotalCount() <= 5) {
                        MemoriesDetailsFragment.i5(memoriesDetailsFragment);
                    } else if (memoriesDetailsFragment.O3().F() == 0) {
                        memoriesDetailsFragment.j5();
                        memoriesDetailsFragment.O3().A(otc);
                        memoriesDetailsFragment.O3().notifyItemRangeInserted(0, memoriesDetailsFragment.O3().F());
                    } else {
                        ax1 thumbnail2 = otc.g.getThumbnail();
                        if (thumbnail2 != null) {
                            Drawable d = thumbnail2.d();
                            if (!(d == null || (coroutineScope2 = otc.j) == null)) {
                                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, tfj.b(Dispatchers.INSTANCE), null, new ptc(otc, d, null), 2, null);
                            }
                            thumbnail2.e = new qtc(otc);
                        }
                        memoriesDetailsFragment.O3().notifyItemChanged(0);
                    }
                } else {
                    kg8.c("MemoriesDetailsFragment", 3, new a(albumViewData));
                    if (albumViewData.getTotalCount() > 5 && (context = memoriesDetailsFragment.getContext()) != null) {
                        Intrinsics.checkNotNull(context);
                        memoriesDetailsFragment.Y1 = new otc(context, albumViewData, memoriesDetailsFragment.k0, memoriesDetailsFragment.W1, memoriesDetailsFragment.X1, LifecycleOwnerKt.getLifecycleScope(memoriesDetailsFragment));
                        memoriesDetailsFragment.j5();
                        BaseListAdapter<vbb> O3 = memoriesDetailsFragment.O3();
                        otc otc2 = memoriesDetailsFragment.Y1;
                        Intrinsics.checkNotNull(otc2);
                        O3.A(otc2);
                        memoriesDetailsFragment.O3().notifyDataSetChanged();
                        otc otc3 = memoriesDetailsFragment.Y1;
                        if (otc3 != null && (thumbnail = otc3.g.getThumbnail()) != null) {
                            Drawable d2 = thumbnail.d();
                            if (!(d2 == null || (coroutineScope = otc3.j) == null)) {
                                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, tfj.b(Dispatchers.INSTANCE), null, new ptc(otc3, d2, null), 2, null);
                            }
                            thumbnail.e = new qtc(otc3);
                        }
                    }
                }
            } else {
                MemoriesDetailsFragment.i5(this.this$0);
            }
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ MemoriesDetailsFragment this$0;

        /* compiled from: MemoriesDetailsFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $albumName;
            final /* synthetic */ MemoriesDetailsFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, MemoriesDetailsFragment memoriesDetailsFragment) {
                super(0);
                this.$albumName = str;
                this.this$0 = memoriesDetailsFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "afterViewCreated albumNameLiveData albumName=" + this.$albumName + " isSelectionMode=" + this.this$0.n0;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MemoriesDetailsFragment memoriesDetailsFragment) {
            super(1);
            this.this$0 = memoriesDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            TemplateFragment.a aVar;
            kg8.c("MemoriesDetailsFragment", 3, new a(str, this.this$0));
            MemoriesDetailsFragment memoriesDetailsFragment = this.this$0;
            int i = MemoriesDetailsFragment.a2;
            AlbumViewData albumViewData = memoriesDetailsFragment.I0;
            if (albumViewData != null) {
                albumViewData.setTitle(str);
            }
            MemoriesDetailsFragment memoriesDetailsFragment2 = this.this$0;
            if (!memoriesDetailsFragment2.n0 && memoriesDetailsFragment2.R3() && (aVar = memoriesDetailsFragment2.T) != null) {
                aVar.setTitle(str);
            }
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ MemoriesDetailsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MemoriesDetailsFragment memoriesDetailsFragment) {
            super(1);
            this.this$0 = memoriesDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                MemoriesDetailsFragment memoriesDetailsFragment = this.this$0;
                int i = TemplateFragment.c0;
                memoriesDetailsFragment.y3(false);
            }
        }
    }

    /* compiled from: MemoriesDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13930a;

        public g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13930a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13930a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13930a;
        }

        public final int hashCode() {
            return this.f13930a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13930a.invoke(obj);
        }
    }

    public static final void i5(MemoriesDetailsFragment memoriesDetailsFragment) {
        memoriesDetailsFragment.O3().notifyItemRangeRemoved(0, memoriesDetailsFragment.O3().F());
        memoriesDetailsFragment.O3().G().c();
        memoriesDetailsFragment.Y1 = null;
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = memoriesDetailsFragment.p1;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.g(memoriesDetailsFragment.Z1);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i, MotionEvent motionEvent) {
        return super.C3(i - O3().F(), motionEvent);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final int H4() {
        int i;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        if (this.Y1 == null) {
            i = 0;
        } else {
            i = 1;
        }
        RecyclerView recyclerView = this.j0;
        GridLayoutManager gridLayoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        }
        if (gridLayoutManager == null || (childAt = gridLayoutManager.getChildAt(i)) == null) {
            return 0;
        }
        return childAt.getWidth();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean J4() {
        return this.U1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final Function1<Integer, Integer> L4() {
        return a.INSTANCE;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        float dimension = context.getResources().getDimension(R$dimen.base_album_fragment_item_view_horizontal_gap);
        aVar.f(S2());
        aVar.e((int) dimension);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            if (!hma.j(Z2()) || !hma.g(Z2())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i = 7;
                aVar.g(i);
                l99 a3 = aVar.a();
                a3.b = 0;
                a3.f5942a = 1;
                RectF rectF = a3.g;
                rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
                rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
                return a3;
            }
        }
        i = 5;
        aVar.g(i);
        l99 a3 = aVar.a();
        a3.b = 0;
        a3.f5942a = 1;
        RectF rectF = a3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
        return a3;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean U4() {
        return this.S1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        if (S4()) {
            return R$raw.base_empty_view_search_result;
        }
        return R$raw.base_empty_view_memories;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        j5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        if (S4()) {
            return R$string.main_filter_empty_result;
        }
        return R$string.base_no_memories_album_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void b5(Bundle bundle) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        if (this.I0 == null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(fue.b(bundle.getString("media-path")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            fue fue = (fue) obj;
            String string = bundle.getString("album_title");
            kg8.e("MemoriesDetailsFragment", "setViewDataInOnCreate: keyMediaPath " + fue, null);
            if (fue == null || (str = fue.toString()) == null) {
                str = "";
            }
            AlbumViewData albumViewData = new AlbumViewData(str, 0, "/Memories/MemoriesAlbum", true, 0, 0, string, null, null, null, null, null, 0, 8064, null);
            Bundle bundle2 = new Bundle();
            bundle2.putInt("memories_id", bundle.getInt("key_memories_set_id"));
            bundle2.putString("memories_name", string);
            bundle2.putInt("memories_type", bundle.getInt("key_memories_type"));
            bundle2.putString("memories_sub_title", bundle.getString("key_memories_sub_title"));
            bundle2.putInt("memories_count", bundle.getInt("key_memories_count"));
            Unit unit = Unit.INSTANCE;
            a5(albumViewData, bundle2);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String d2() {
        return this.V1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        return this.T1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(MemoriesDetailsViewModel.class);
        ((MemoriesDetailsViewModel) viewModel).s = this.S1;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        return "memory_album_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void h4() {
        MemoriesDetailsViewModel memoriesDetailsViewModel;
        super.h4();
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof MemoriesDetailsViewModel) {
            memoriesDetailsViewModel = (MemoriesDetailsViewModel) androidViewModel;
        } else {
            memoriesDetailsViewModel = null;
        }
        if (memoriesDetailsViewModel != null) {
            memoriesDetailsViewModel.v.observe(this, new g(new d(this)));
            memoriesDetailsViewModel.x.observe(this, new g(new e(this)));
            memoriesDetailsViewModel.z.observe(this, new g(new f(this)));
        }
    }

    public final void j5() {
        float f2;
        boolean z;
        boolean z2;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height_large);
        } else {
            AppUiResponder.b k = k();
            boolean z3 = true;
            if (k.e.f14056a.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                z3 = false;
            }
            if (z3) {
                f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height_landspace_samll);
            } else {
                f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height);
            }
        }
        otc otc = this.Y1;
        if (otc != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) f2);
            Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
            otc.m = layoutParams;
            MemoriesHeaderView memoriesHeaderView = otc.k;
            if (memoriesHeaderView != null) {
                memoriesHeaderView.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        super.k4();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            if (selectedItemCount == listViewModel.getTotalSize() || selectedItemCount == 0) {
                O3().notifyItemRangeChanged(0, O3().getItemCount());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 1);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            listViewModel.addStyle(StyleType.TYPE_MEMORY_DETAIL_THUMB_STYLE, styleData);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Q0 = false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        AlbumViewData albumViewData;
        TemplateFragment.a aVar;
        super.r4();
        otc otc = this.Y1;
        if (otc != null && (albumViewData = otc.g) != null) {
            AlbumViewData albumViewData2 = this.I0;
            if (albumViewData2 != null) {
                albumViewData2.setTitle(albumViewData.getTitle());
            }
            String title = albumViewData.getTitle();
            if (!this.n0 && R3() && (aVar = this.T) != null) {
                aVar.setTitle(title);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void x2(String str) {
        this.V1 = str;
    }
}
