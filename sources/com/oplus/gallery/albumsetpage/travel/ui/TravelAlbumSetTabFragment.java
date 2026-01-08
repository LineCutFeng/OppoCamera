package com.oplus.gallery.albumsetpage.travel.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bzm;
import com.oplus.aiunit.vision.czm;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.fwm;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.jda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mxm;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.taa;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yim;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.travel.TravelAlbumSetTabAdapter;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TravelAlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/taa;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTravelAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,313:1\n1#2:314\n162#3,8:315\n62#4,4:323\n*S KotlinDebug\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment\n*L\n246#1:315,8\n98#1:323,4\n*E\n"})
/* loaded from: classes8.dex */
public class TravelAlbumSetTabFragment extends TemplateFragment implements taa {
    public static final /* synthetic */ int m0 = 0;
    public View d0;
    public COUIChipGroup e0;
    public ResponsiveUIModel g0;
    public COUIViewPager2 l0;
    public List<String> f0 = CollectionsKt.emptyList();
    public final fwm h0 = new fwm(this);
    public final Lazy i0 = LazyKt.lazy(new f(this));
    public final Lazy j0 = LazyKt.lazy(new g(this));
    public final Lazy k0 = LazyKt.lazy(new c(this));

    /* compiled from: TravelAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "chipGroupCheckedStateChangeListener checkedIds is null";
        }
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<TravelAlbumSetTabAdapter> {
        final /* synthetic */ TravelAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
            super(0);
            this.this$0 = travelAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TravelAlbumSetTabAdapter invoke() {
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            return new TravelAlbumSetTabAdapter(childFragmentManager, lifecycle);
        }
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $uiConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AppUiResponder.b bVar) {
            super(0);
            this.$uiConfig = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAppUiStateChanged,windowWidth:" + this.$uiConfig.f14055a + " windowHeight:" + this.$uiConfig.b;
        }
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumSetTabFragment$onResume$1", f = "TravelAlbumSetTabFragment.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTravelAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment$onResume$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,313:1\n1549#2:314\n1620#2,3:315\n*S KotlinDebug\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment$onResume$1\n*L\n140#1:314\n140#1:315,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TravelAlbumSetTabFragment this$0;

        /* compiled from: TravelAlbumSetTabFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<String> $travelYears;
            final /* synthetic */ TravelAlbumSetTabFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
                super(0);
                this.$travelYears = list;
                this.this$0 = travelAlbumSetTabFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("onResume. travelYears: ");
                sb.append(this.$travelYears);
                sb.append(", chips: ");
                COUIChipGroup cOUIChipGroup = this.this$0.e0;
                sb.append(cOUIChipGroup != null ? Integer.valueOf(cOUIChipGroup.getChipCount()) : null);
                return sb.toString();
            }
        }

        /* compiled from: TravelAlbumSetTabFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumSetTabFragment$onResume$1$2", f = "TravelAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTravelAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment$onResume$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n2634#2:314\n1#3:315\n1#3:316\n*S KotlinDebug\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment$onResume$1$2\n*L\n161#1:314\n161#1:315\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<String> $travelYears;
            int label;
            final /* synthetic */ TravelAlbumSetTabFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<String> list, TravelAlbumSetTabFragment travelAlbumSetTabFragment, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$travelYears = list;
                this.this$0 = travelAlbumSetTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$travelYears, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                COUIChip chipAt;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$travelYears.isEmpty()) {
                        if (this.$travelYears.size() == 1) {
                            View view = this.this$0.d0;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                        } else {
                            View view2 = this.this$0.d0;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                        }
                        COUIChipGroup cOUIChipGroup = this.this$0.e0;
                        if (cOUIChipGroup != null) {
                            cOUIChipGroup.removeAllChips(false);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        View inflate = this.this$0.getLayoutInflater().inflate(R$layout.albumsetpage_item_chip_travel, (ViewGroup) this.this$0.e0, false);
                        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
                        COUIChip cOUIChip = (COUIChip) inflate;
                        TravelAlbumSetTabFragment travelAlbumSetTabFragment = this.this$0;
                        Context context = cOUIChip.getContext();
                        if (context != null) {
                            str = context.getString(R$string.main_filter_all);
                        } else {
                            str = null;
                        }
                        cOUIChip.setText(str);
                        COUIChipGroup cOUIChipGroup2 = travelAlbumSetTabFragment.e0;
                        if (cOUIChipGroup2 != null) {
                            cOUIChipGroup2.addChip(cOUIChip, false);
                        }
                        linkedHashMap.put(Boxing.boxInt(0), "router://main/travel_all_fragment");
                        TravelAlbumSetTabFragment travelAlbumSetTabFragment2 = this.this$0;
                        for (String str2 : this.$travelYears) {
                            View inflate2 = travelAlbumSetTabFragment2.getLayoutInflater().inflate(R$layout.albumsetpage_item_chip_travel, (ViewGroup) travelAlbumSetTabFragment2.e0, false);
                            Intrinsics.checkNotNull(inflate2, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
                            COUIChip cOUIChip2 = (COUIChip) inflate2;
                            StringBuilder a2 = d61.a(str2, ' ');
                            a2.append(cOUIChip2.getResources().getString(com.oplus.gallery.albumsetpage.R$string.main_tab_album_set_text_year));
                            cOUIChip2.setText(a2.toString());
                            COUIChipGroup cOUIChipGroup3 = travelAlbumSetTabFragment2.e0;
                            if (cOUIChipGroup3 != null) {
                                cOUIChipGroup3.addChip(cOUIChip2, false);
                            }
                            Intrinsics.checkNotNull(str2);
                            linkedHashMap.put(Boxing.boxInt(Integer.parseInt(str2)), "router://main/travel_year_fragment");
                        }
                        TravelAlbumSetTabAdapter travelAlbumSetTabAdapter = (TravelAlbumSetTabAdapter) this.this$0.k0.getValue();
                        travelAlbumSetTabAdapter.getClass();
                        Intrinsics.checkNotNullParameter(linkedHashMap, "routeList");
                        LinkedHashMap linkedHashMap2 = travelAlbumSetTabAdapter.b;
                        linkedHashMap2.clear();
                        linkedHashMap2.putAll(linkedHashMap);
                        travelAlbumSetTabAdapter.notifyDataSetChanged();
                        COUIChipGroup cOUIChipGroup4 = this.this$0.e0;
                        if (!(cOUIChipGroup4 == null || (chipAt = cOUIChipGroup4.getChipAt(0)) == null)) {
                            int id = chipAt.getId();
                            COUIChipGroup cOUIChipGroup5 = this.this$0.e0;
                            if (cOUIChipGroup5 != null) {
                                cOUIChipGroup5.check(id);
                            }
                        }
                    } else {
                        this.this$0.N2();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TravelAlbumSetTabFragment travelAlbumSetTabFragment, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = travelAlbumSetTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mxm.f7372a.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                try {
                    Result.Companion companion = Result.Companion;
                    gfi.a aVar = new gfi.a();
                    aVar.f6623a = 0;
                    aVar.b = 20;
                    aVar.f = " SELECT travel_start_time,strftime('%Y', travel_start_time / 1000, 'unixepoch', 'localtime') AS year FROM scan_travel_view GROUP BY year;";
                    aVar.h = new e93();
                    Cursor cursor = (Cursor) new gfi(aVar).a();
                    if (cursor != null) {
                        Intrinsics.checkNotNull(cursor);
                        Cursor cursor2 = cursor;
                        Cursor cursor3 = cursor2;
                        int columnIndex = cursor3.getColumnIndex("travel_start_time");
                        int columnIndex2 = cursor3.getColumnIndex("year");
                        while (cursor3.moveToNext()) {
                            arrayList.add(Long.valueOf(cursor3.getLong(columnIndex)));
                            if (bi8.g()) {
                                kg8.c("TravelDBTableHelper", 3, new bzm(cursor3, columnIndex, columnIndex2));
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj2 = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
                if (r2 != null) {
                    kg8.s("TravelDBTableHelper", 3, null, new czm(r2), 4);
                }
                kg8.c("TravelDBTableHelper", 3, new dzm(arrayList, currentTimeMillis));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(uam.b(((Number) it.next()).longValue(), "yyyy"));
                }
                List<String> sortedDescending = CollectionsKt.sortedDescending(CollectionsKt.distinct(arrayList2));
                if (Intrinsics.areEqual(this.this$0.f0, sortedDescending)) {
                    kg8.b("TravelAlbumSetTabFragment", 3, "onResume. no need change. last: " + this.this$0.f0 + ", cur: " + sortedDescending);
                    return Unit.INSTANCE;
                }
                TravelAlbumSetTabFragment travelAlbumSetTabFragment = this.this$0;
                travelAlbumSetTabFragment.f0 = sortedDescending;
                kg8.c("TravelAlbumSetTabFragment", 3, new a(sortedDescending, travelAlbumSetTabFragment));
                MainCoroutineDispatcher main = Dispatchers.getMain();
                b bVar = new b(sortedDescending, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<jda> {
        final /* synthetic */ TravelAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
            super(0);
            this.this$0 = travelAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jda invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            if (parentFragment instanceof jda) {
                return (jda) parentFragment;
            }
            return null;
        }
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ TravelAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
            super(0);
            this.this$0 = travelAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            TravelAlbumSetTabFragment travelAlbumSetTabFragment = this.this$0;
            int i = TravelAlbumSetTabFragment.m0;
            return Boolean.valueOf(((jda) travelAlbumSetTabFragment.i0.getValue()) != null);
        }
    }

    public final void B3(Context context) {
        boolean z;
        ResponsiveUIModel responsiveUIModel;
        int intValue = k().f14055a.f14056a.intValue();
        int integer = context.getResources().getInteger(R$integer.basebiz_travel_album_set_edge_columns_num);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.basebiz_travel_album_set_fragment_item_edge_width);
        if (intValue >= ogj.a(600)) {
            if (!hma.j(Z2()) || !hma.g(Z2())) {
                z = false;
            } else {
                z = true;
            }
            if (z && (responsiveUIModel = this.g0) != null) {
                dimensionPixelSize = responsiveUIModel.calculateGridWidth(integer);
            }
        }
        View view = this.d0;
        if (view != null) {
            view.setPadding(dimensionPixelSize, view.getPaddingTop(), dimensionPixelSize, view.getPaddingBottom());
        }
    }

    @Override // com.oplus.aiunit.vision.taa
    public final boolean I1() {
        BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment;
        COUIViewPager2 cOUIViewPager2 = this.l0;
        if (cOUIViewPager2 != null) {
            Fragment fragmentWithPosition = ((TravelAlbumSetTabAdapter) this.k0.getValue()).getFragmentWithPosition(cOUIViewPager2.getCurrentItem());
            if (fragmentWithPosition instanceof BaseTravelChipAlbumSetFragment) {
                baseTravelChipAlbumSetFragment = (BaseTravelChipAlbumSetFragment) fragmentWithPosition;
            } else {
                baseTravelChipAlbumSetFragment = null;
            }
            if (baseTravelChipAlbumSetFragment != null) {
                return baseTravelChipAlbumSetFragment.I1();
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return new b(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        ResponsiveUIModel responsiveUIModel;
        ActionBar supportActionBar;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        AppCompatActivity appCompatActivity = null;
        if (context != null) {
            responsiveUIModel = new ResponsiveUIModel(context, getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
        } else {
            responsiveUIModel = null;
        }
        this.g0 = responsiveUIModel;
        super.W1(view, bundle);
        yim.b(this, false, 2, null, null, 28);
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            }
            if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
            cOUIToolbar.setIsTitleCenterStyle(false);
            cOUIToolbar.setTitle(getText(R$string.travel_group_title));
        }
        TemplateFragment.G2(this);
        this.e0 = (COUIChipGroup) view.findViewById(R$id.travel_chip_group);
        this.d0 = view.findViewById(R$id.chip_group_wrapper);
        COUIChipGroup cOUIChipGroup = this.e0;
        if (cOUIChipGroup != null) {
            cOUIChipGroup.setOnCheckedStateChangeListener(this.h0);
        }
        Context context2 = getContext();
        if (context2 != null) {
            B3(context2);
        }
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) view.findViewById(R$id.coui_viewpager2);
        cOUIViewPager2.setUserInputEnabled(false);
        cOUIViewPager2.setAdapter((TravelAlbumSetTabAdapter) this.k0.getValue());
        cOUIViewPager2.setSaveEnabled(false);
        cOUIViewPager2.setDuration(100);
        this.l0 = cOUIViewPager2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.albumsetpage_travel_album_tab_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Context context;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        kg8.c("TravelAlbumSetTabFragment", 3, new d(bVar));
        if ((bVar.f14055a.b() || bVar.g.b()) && (context = getContext()) != null) {
            B3(context);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getDefault(), null, new e(this, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.taa
    public final boolean u() {
        return false;
    }

    /* compiled from: TravelAlbumSetTabFragment.kt */
    @SourceDebugExtension({"SMAP\nTravelAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumSetTabFragment$createSidePaneListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n1#2:314\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements com.oplus.gallery.basebiz.sidepane.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TravelAlbumSetTabFragment f13448a;

        public b(TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
            this.f13448a = travelAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.kma
        public final void A0(SidePaneState sidePaneState) {
            Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        }

        @Override // com.oplus.aiunit.vision.kma
        public final void H(SidePaneState sidePaneState) {
            Intrinsics.checkNotNullParameter(sidePaneState, "newState");
            TravelAlbumSetTabFragment travelAlbumSetTabFragment = this.f13448a;
            Context context = travelAlbumSetTabFragment.getContext();
            if (context != null) {
                int i = TravelAlbumSetTabFragment.m0;
                travelAlbumSetTabFragment.B3(context);
            }
        }

        @Override // com.oplus.aiunit.vision.lma
        public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
            a.C0639a.a(sidePaneState, sidePaneState2);
        }

        @Override // com.oplus.aiunit.vision.kma
        public final void y1(SidePaneState sidePaneState, float f) {
            Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        }

        @Override // com.oplus.aiunit.vision.lma
        public final void g0(int i) {
        }
    }
}
