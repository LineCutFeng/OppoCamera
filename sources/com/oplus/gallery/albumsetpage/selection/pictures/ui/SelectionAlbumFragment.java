package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.btk;
import com.oplus.aiunit.vision.ddl;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.u0d;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vrj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zuj;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionAlbumViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionBottomBarViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,466:1\n78#2,5:467\n1#3:472\n1855#4,2:473\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment\n*L\n118#1:467,5\n359#1:473,2\n*E\n"})
/* loaded from: classes8.dex */
public class SelectionAlbumFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int U1 = 0;
    public SelectInputData S1;
    public final Lazy T1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionBottomBarViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* compiled from: SelectionAlbumFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0634a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0634a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Object obj;
                SelectionAlbumFragment selectionAlbumFragment = SelectionAlbumFragment.this;
                try {
                    Result.Companion companion = Result.Companion;
                    Fragment parentFragment = selectionAlbumFragment.getParentFragment();
                    Unit unit = null;
                    Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                    PanelDialog panelDialog = parentFragment2 instanceof PanelDialog ? (PanelDialog) parentFragment2 : null;
                    if (panelDialog != null) {
                        panelDialog.backToFirstPanel();
                        unit = panelDialog;
                    } else {
                        FragmentActivity activity = selectionAlbumFragment.getActivity();
                        if (activity != null) {
                            activity.onBackPressed();
                            unit = Unit.INSTANCE;
                        }
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.o("SelectionAlbumFragment", "backup error", r0);
                    FragmentActivity activity2 = selectionAlbumFragment.getActivity();
                    if (activity2 != null) {
                        activity2.onBackPressed();
                    }
                }
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            SelectionToolBar selectionToolBar;
            ActionBar supportActionBar;
            int i;
            int i2 = SelectionAlbumFragment.U1;
            SelectionAlbumFragment selectionAlbumFragment = SelectionAlbumFragment.this;
            COUIToolbar cOUIToolbar = selectionAlbumFragment.F;
            AppCompatActivity appCompatActivity = null;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(!(selectionAlbumFragment.getParentFragment() instanceof PanelFragment));
            }
            selectionAlbumFragment.v3(selectionAlbumFragment.F, new C0634a(this));
            FragmentActivity activity = selectionAlbumFragment.getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            }
            if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
                if (selectionAlbumFragment.L2()) {
                    i = R$drawable.base_menu_ic_back_arrow_sliding_up;
                } else {
                    i = R$drawable.base_menu_ic_back_arrow;
                }
                supportActionBar.setHomeAsUpIndicator(i);
                supportActionBar.setHomeActionContentDescription(R$string.base_close);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = SelectionAlbumFragment.U1;
            COUIToolbar cOUIToolbar = SelectionAlbumFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            String str;
            int i = SelectionAlbumFragment.U1;
            SelectionAlbumFragment selectionAlbumFragment = SelectionAlbumFragment.this;
            AlbumViewData albumViewData = selectionAlbumFragment.I0;
            if (albumViewData != null) {
                str = albumViewData.getTitle();
            } else {
                str = null;
            }
            COUIToolbar cOUIToolbar = selectionAlbumFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(str);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setSubtitle(CharSequence charSequence) {
            int i = SelectionAlbumFragment.U1;
            COUIToolbar cOUIToolbar = SelectionAlbumFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setSubtitle(charSequence);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = SelectionAlbumFragment.U1;
            COUIToolbar cOUIToolbar = SelectionAlbumFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public final class b extends n58 {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            super(SelectionAlbumFragment.this);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionAlbumFragment selectionAlbumFragment = SelectionAlbumFragment.this;
            selectionAlbumFragment.O1(!(selectionAlbumFragment.getParentFragment() instanceof PanelFragment));
            selectionAlbumFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionAlbumFragment selectionAlbumFragment = SelectionAlbumFragment.this;
            int i = 0;
            selectionAlbumFragment.y(0);
            if (!(selectionAlbumFragment.getParentFragment() instanceof PanelFragment)) {
                selectionAlbumFragment.q(!COUIDarkModeUtil.isNightMode(selectionAlbumFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionAlbumFragment.W()) {
                    i = d.bottom;
                }
                selectionAlbumFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13401a;

        static {
            int[] iArr = new int[SelectLimitType.values().length];
            try {
                iArr[SelectLimitType.LIMIT_MAX_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MAX_COUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MIN_VIDEO_DURATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MAX_OLIVE_DURATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f13401a = iArr;
        }
    }

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<qlc, Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final Boolean invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "it");
            GifSynthesisSpecificationChecker.f13557a.getClass();
            return Boolean.valueOf(GifSynthesisSpecificationChecker.d(qlc));
        }
    }

    /* compiled from: SelectionAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nSelectionAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment$doViewCreated$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,466:1\n162#2,8:467\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment$doViewCreated$2\n*L\n159#1:467,8\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SelectionAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionAlbumFragment selectionAlbumFragment) {
            super(1);
            this.this$0 = selectionAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            if (num != null) {
                int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(R$dimen.base_album_set_recyclerview_padding_bottom);
                RecyclerView recyclerView = this.this$0.j0;
                if (recyclerView != null) {
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), num.intValue() + dimensionPixelSize);
                }
            }
        }
    }

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13402a;

        public f(e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "function");
            this.f13402a = eVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13402a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13402a;
        }

        public final int hashCode() {
            return this.f13402a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13402a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public TemplateFragment.b E3() {
        return new a();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean L2() {
        if ((!this.O || !super.L2()) && !i5().isForceDarkTheme()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final int M4(int i) {
        Integer thumbnailType = i5().getThumbnailType();
        if (thumbnailType != null) {
            return thumbnailType.intValue();
        }
        return m6m.d(i);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return 0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public int Q3() {
        if (!i5().getSelectMulti()) {
            return super.Q3();
        }
        return getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_multi_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_selection_album_set_fragment_padding_bottom_append);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        Fragment fragment;
        PanelDialog panelDialog;
        Fragment parentFragment = getParentFragment();
        Integer num = null;
        if (parentFragment != null) {
            fragment = parentFragment.getParentFragment();
        } else {
            fragment = null;
        }
        if (fragment instanceof PanelDialog) {
            panelDialog = (PanelDialog) fragment;
        } else {
            panelDialog = null;
        }
        if (panelDialog != null) {
            num = panelDialog.O1();
        }
        if (num == null) {
            return super.S2();
        }
        return num.intValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean T4() {
        return i5().getSelectMulti();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNull(createConfigurationContext);
        return super.U3(createConfigurationContext);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        sla<fue> selectionModel;
        sla<fue> selectionModel2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        u4(i5().getSelectMulti());
        this.f0 = i5().getCanShowChecked();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (!(listViewModel == 0 || (selectionModel2 = listViewModel.getSelectionModel()) == null)) {
            HashMap<String, WeakReference<com.oplus.gallery.framework.abilities.data.model.a<?>>> hashMap = gtj.f4737a;
            selectionModel2.m(gtj.a(i5().getSelectionModelBundle(), i5().getSelectionModelType()));
        }
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (!(listViewModel2 == 0 || (selectionModel = listViewModel2.getSelectionModel()) == null)) {
            Map createMapBuilder = MapsKt.createMapBuilder();
            createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE, new btk(i5().getVideoMaxSizeLimit()));
            createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE, new btk(i5().getImageMaxSizeLimit()));
            createMapBuilder.put(SelectLimitType.LIMIT_MAX_COUNT, new btk((long) i5().getCountAtMost()));
            createMapBuilder.put(SelectLimitType.LIMIT_MIN_VIDEO_DURATION, new u0d(i5().getMinVideoDuration()));
            if (i5().getMaxSizeLimit() != 1099511627776L) {
                createMapBuilder.put(SelectLimitType.LIMIT_MAX_SIZE, new btk(i5().getMaxSizeLimit()));
            }
            if (Intrinsics.areEqual(i5().getFromWhere(), "from_gif_synthesis")) {
                createMapBuilder.put(SelectLimitType.LIMIT_STRATEGY_IMAGE, new ddl(d.INSTANCE));
            }
            selectionModel.u(MapsKt.build(createMapBuilder));
        }
        int selectionDataId = i5().getSelectionDataId();
        ListViewModel<Data, TViewData> listViewModel3 = this.k0;
        if (listViewModel3 != 0) {
            listViewModel3.enterSelectionMode(selectionDataId);
            Unit unit = Unit.INSTANCE;
        }
        if (i5().getSelectMulti()) {
            ((SelectionBottomBarViewModel) this.T1.getValue()).b.observe(this, new f(new e(this)));
        }
        q4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean W3() {
        int i;
        if (PerformanceLevelUtils.b() != PerformanceLevelUtils.PerformanceLevel.LOWER) {
            return false;
        }
        AlbumViewData albumViewData = this.I0;
        if (albumViewData != null) {
            i = albumViewData.getTotalCount();
        } else {
            i = 0;
        }
        if (i >= 30) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    /* renamed from: W4 */
    public void o(int i, vbb vbb, int i2, View view) {
        String str;
        boolean z;
        SelectionActivity selectionActivity = null;
        if (vbb != null) {
            str = vbb.getId();
        } else {
            str = null;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof SelectionActivity) {
            selectionActivity = (SelectionActivity) activity;
        }
        if (selectionActivity != null) {
            z = selectionActivity.v0(str);
        } else {
            z = false;
        }
        if (!z) {
            super.o(i, vbb, i2, view);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.album_fragment_selection_album;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void d4(SelectLimitType selectLimitType) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(selectLimitType, "selectLimitType");
        boolean z = false;
        Integer num = null;
        switch (c.f13401a[selectLimitType.ordinal()]) {
            case 1:
                kim.h(kg2.d(this, R$string.base_select_max_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(i5().getMaxSizeLimit(), getContext())));
                FragmentActivity activity = getActivity();
                String fromWhere = i5().getFromWhere();
                Intrinsics.checkNotNullParameter("3", "toastType");
                if (activity != null) {
                    if (Intrinsics.areEqual(fromWhere, "from_gallery")) {
                        str = activity.getPackageName();
                    } else {
                        str = tt.b(activity);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity, str, "3"), 12);
                    return;
                }
                return;
            case 2:
                kim.h(kg2.d(this, R$string.base_select_image_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(i5().getImageMaxSizeLimit(), getContext())));
                FragmentActivity activity2 = getActivity();
                String fromWhere2 = i5().getFromWhere();
                Intrinsics.checkNotNullParameter("1", "toastType");
                if (activity2 != null) {
                    if (Intrinsics.areEqual(fromWhere2, "from_gallery")) {
                        str2 = activity2.getPackageName();
                    } else {
                        str2 = tt.b(activity2);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity2, str2, "1"), 12);
                    return;
                }
                return;
            case 3:
                kim.h(kg2.d(this, R$string.base_select_video_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(i5().getVideoMaxSizeLimit(), getContext())));
                FragmentActivity activity3 = getActivity();
                String fromWhere3 = i5().getFromWhere();
                Intrinsics.checkNotNullParameter("2", "toastType");
                if (activity3 != null) {
                    if (Intrinsics.areEqual(fromWhere3, "from_gallery")) {
                        str3 = activity3.getPackageName();
                    } else {
                        str3 = tt.b(activity3);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity3, str3, "2"), 12);
                    return;
                }
                return;
            case 4:
                kim.h(kg2.d(this, R$string.base_select_max_count_limit_toast, Integer.valueOf(i5().getCountAtMost())));
                FragmentActivity activity4 = getActivity();
                String fromWhere4 = i5().getFromWhere();
                Intrinsics.checkNotNullParameter("4", "toastType");
                if (activity4 != null) {
                    if (Intrinsics.areEqual(fromWhere4, "from_gallery")) {
                        str4 = activity4.getPackageName();
                    } else {
                        str4 = tt.b(activity4);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity4, str4, "4"), 12);
                    return;
                }
                return;
            case 5:
                Integer valueOf = Integer.valueOf(i5().getMinVideoDurationHintResId());
                if (valueOf.intValue() != 0) {
                    z = true;
                }
                if (z) {
                    num = valueOf;
                }
                if (num == null || (str5 = getString(num.intValue())) == null) {
                    str5 = kg2.d(this, R$string.base_select_min_video_duration_limit_toast, Long.valueOf(i5().getMinVideoDuration() / ((long) 1000)));
                }
                kim.h(str5);
                FragmentActivity activity5 = getActivity();
                String fromWhere5 = i5().getFromWhere();
                Intrinsics.checkNotNullParameter(TrackHelper.VALUE_SOURCE_QQ_0, "toastType");
                if (activity5 != null) {
                    if (Intrinsics.areEqual(fromWhere5, "from_gallery")) {
                        str6 = activity5.getPackageName();
                    } else {
                        str6 = tt.b(activity5);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity5, str6, TrackHelper.VALUE_SOURCE_QQ_0), 12);
                    return;
                }
                return;
            case 6:
                kim.h(kg2.d(this, R$string.collage_only_support_live_photo_under_limited_seconds_v2, new Object[0]));
                FragmentActivity activity6 = getActivity();
                String fromWhere6 = i5().getFromWhere();
                Intrinsics.checkNotNullParameter(TrackHelper.VALUE_SOURCE_QQ_1, "toastType");
                if (activity6 != null) {
                    if (Intrinsics.areEqual(fromWhere6, "from_gallery")) {
                        str7 = activity6.getPackageName();
                    } else {
                        str7 = tt.b(activity6);
                    }
                    ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity6, str7, TrackHelper.VALUE_SOURCE_QQ_1), 12);
                    return;
                }
                return;
            default:
                kg8.e("SelectionAlbumFragment", "onCheckSelectLimit: " + selectLimitType, null);
                return;
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void d5(Bundle bundle, boolean z, Integer num) {
        pkh pkh;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_force_finish_activity", true);
        bundle.putLong("min-video-duration-limit", i5().getMinVideoDuration());
        bundle.putInt("min-video-duration-hint-res-id", i5().getMinVideoDurationHintResId());
        bundle.putLong("max-olive-duration-limit", i5().getMaxOliveDuration());
        if (z) {
            bundle.putInt("max-count-limit", i5().getCountAtMost());
            bundle.putLong("max-size-limit", i5().getMaxSizeLimit());
            bundle.putLong("single-image-max-size-limit", i5().getImageMaxSizeLimit());
            bundle.putLong("single-video-max-size-limit", i5().getVideoMaxSizeLimit());
            bundle.putString("media-from", i5().getFromWhere());
        } else {
            bundle.putInt("max-count-limit", Integer.MAX_VALUE);
            bundle.putLong("max-size-limit", Long.MAX_VALUE);
            bundle.putLong("single-image-max-size-limit", Long.MAX_VALUE);
            bundle.putLong("single-video-max-size-limit", Long.MAX_VALUE);
        }
        if (Intrinsics.areEqual(i5i.a(), i5i.c)) {
            pkh = new pkh("router://videoeditor/memories_inner_gallery_activity");
        } else {
            pkh = new pkh("router://main/inner_gallery_activity");
        }
        new a7l.a((Object) this, bundle, pkh, (Integer) null, (Bundle) null, false, false, (Function1) new g(this), 248).a();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public ListViewModel<qlc, vbb> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(SelectionAlbumViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean g3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b();
    }

    public final SelectInputData i5() {
        SelectInputData selectInputData = this.S1;
        if (selectInputData != null) {
            return selectInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
        return null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* renamed from: j4 */
    public void onSelectionChange(fue fue, NotifyState notifyState) {
        COUIToolbar cOUIToolbar;
        MenuItem findItem;
        int i;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        super.onSelectionChange(fue, notifyState);
        if (i5().getSelectMulti() && (cOUIToolbar = this.F) != null && (findItem = cOUIToolbar.getMenu().findItem(R$id.save)) != null) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            boolean z = true;
            if (listViewModel != 0) {
                i = listViewModel.getSelectedItemCount(true);
            } else {
                i = 0;
            }
            if (i <= 0) {
                z = false;
            }
            findItem.setEnabled(z);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        boolean z;
        Integer num;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        super.k4();
        RecyclerView recyclerView = this.j0;
        if (recyclerView == null || !recyclerView.isComputingLayout()) {
            z = false;
        } else {
            z = true;
        }
        Integer num2 = null;
        if (z) {
            kg8.o("SelectionAlbumFragment", "onSelectionStateChange recyclerView.isComputingLayout", null);
            return;
        }
        RecyclerView recyclerView2 = this.j0;
        if (recyclerView2 == null || (layoutManager2 = recyclerView2.getLayoutManager()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(qmi.a(layoutManager2));
        }
        RecyclerView recyclerView3 = this.j0;
        if (!(recyclerView3 == null || (layoutManager = recyclerView3.getLayoutManager()) == null)) {
            num2 = Integer.valueOf(qmi.b(layoutManager));
        }
        if (num != null && num2 != null) {
            O3().notifyItemRangeChanged(num.intValue(), (num2.intValue() - num.intValue()) + 1);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        StyleType styleType = StyleType.TYPE_RECT_THUMB_STYLE;
        StyleData style = listViewModel.getStyle(styleType);
        style.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(M4(K3().h)));
        listViewModel.addStyle(styleType, style);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.S1 = selectInputData;
        this.O = !(getParentFragment() instanceof PanelFragment);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Intent intent;
        super.onDestroy();
        if (i5().getFinishPreviewPageWhenDestroy()) {
            nt ntVar = nt.f7752a;
            for (WeakReference weakReference : nt.b()) {
                Activity activity = (Activity) weakReference.get();
                if (!(activity == null || (intent = activity.getIntent()) == null)) {
                    if (intent.getBooleanExtra("key_preview_page_for_selection" + hashCode(), false)) {
                        kg8.c("SelectionAlbumFragment", 3, new vrj(activity));
                        activity.finish();
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        return true;
    }

    /* compiled from: SelectionAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ SelectionAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionAlbumFragment selectionAlbumFragment) {
            super(1);
            this.this$0 = selectionAlbumFragment;
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            intent.setAction("com.coloros.gallery.action.INNER_ALBUM");
            intent.setType("*/*");
            intent.putExtra("key_should_finish_activity", true);
            SelectionAlbumFragment selectionAlbumFragment = this.this$0;
            int i = SelectionAlbumFragment.U1;
            intent.putExtra("key_preview_page_for_selection" + selectionAlbumFragment.hashCode(), true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
    }
}
