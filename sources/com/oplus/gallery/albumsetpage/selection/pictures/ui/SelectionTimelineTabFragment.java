package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.btk;
import com.oplus.aiunit.vision.ddl;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.kg2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kgm;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ruj;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.u0d;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zgm;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zuj;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineTabViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SelectionTimelineTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineTabFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment;", "", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionTimelineTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTimelineTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,391:1\n1#2:392\n1855#3,2:393\n*S KotlinDebug\n*F\n+ 1 SelectionTimelineTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineTabFragment\n*L\n346#1:393,2\n*E\n"})
/* loaded from: classes8.dex */
public class SelectionTimelineTabFragment extends TimeNodeFragment {
    public static final /* synthetic */ int n1 = 0;
    public SelectInputData k1;
    public final boolean l1 = true;
    public final boolean m1 = true;

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13418a;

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
            f13418a = iArr;
        }
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<qlc, Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Boolean invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "it");
            GifSynthesisSpecificationChecker.f13557a.getClass();
            return Boolean.valueOf(GifSynthesisSpecificationChecker.d(qlc));
        }
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<SelectLimitType, Unit> {
        final /* synthetic */ SelectionTimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionTimelineTabFragment selectionTimelineTabFragment) {
            super(1);
            this.this$0 = selectionTimelineTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectLimitType selectLimitType) {
            invoke(selectLimitType);
            return Unit.INSTANCE;
        }

        public final void invoke(SelectLimitType selectLimitType) {
            SelectionTimelineTabFragment selectionTimelineTabFragment = this.this$0;
            Intrinsics.checkNotNull(selectLimitType);
            selectionTimelineTabFragment.O4(selectLimitType);
        }
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends n58 {
        public final /* synthetic */ SelectionTimelineTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionTimelineTabFragment selectionTimelineTabFragment) {
            super(selectionTimelineTabFragment);
            this.b = selectionTimelineTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            this.b.O1(false);
        }
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13420a;

        public f(d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "function");
            this.f13420a = dVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13420a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13420a;
        }

        public final int hashCode() {
            return this.f13420a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13420a.invoke(obj);
        }
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ int $cnt;
        final /* synthetic */ SelectionTimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SelectionTimelineTabFragment selectionTimelineTabFragment, int i) {
            super(1);
            this.this$0 = selectionTimelineTabFragment;
            this.$cnt = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            String str;
            Intrinsics.checkNotNullParameter(bundle, "it");
            if (this.this$0.getActivity() != null) {
                if (this.$cnt == 0) {
                    str = this.this$0.getResources().getString(R$string.base_title_select_image);
                } else {
                    Resources resources = this.this$0.getResources();
                    int i = R$plurals.base_title_has_select;
                    int i2 = this.$cnt;
                    str = resources.getQuantityString(i, i2, Integer.valueOf(i2));
                }
                Intrinsics.checkNotNull(str);
                SelectionTimelineTabFragment selectionTimelineTabFragment = this.this$0;
                int i3 = SelectionTimelineTabFragment.n1;
                TemplateFragment.a aVar = selectionTimelineTabFragment.T;
                if (aVar != null) {
                    aVar.setTitle(str);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void C4(int i) {
        if (!Intrinsics.areEqual(P3().getTimelineViewModel().D.getValue(), Boolean.TRUE)) {
            kg8.K("SelectionTimelineTabFragment", "updateToolbarSelectedTitle return isSelectionMode.vale:" + Q3().D.getValue(), null);
            return;
        }
        if (i < 0) {
            i = P3().getTimelineViewModel().getSelectedItemCount();
        }
        h hVar = new h(this, i);
        Intrinsics.checkNotNullParameter(hVar, "getSpecifiedCount");
        Q3().getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count", "key_olive_image_duration"}), hVar);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void F4(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.y9e
    public final void G1(int i, int i2, String str, Bundle bundle) {
        vam vam;
        String str2;
        boolean z;
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        Intrinsics.checkNotNullParameter(str, "elementType");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3().p;
        SelectionActivity selectionActivity = null;
        if (eVar == null || (aVar = eVar.e) == null) {
            vam = null;
        } else {
            vam = aVar.u(i2);
        }
        if (vam != null) {
            str2 = vam.getId();
        } else {
            str2 = null;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof SelectionActivity) {
            selectionActivity = (SelectionActivity) activity;
        }
        if (selectionActivity != null) {
            z = selectionActivity.v0(str2);
        } else {
            z = false;
        }
        if (!z) {
            super.G1(i, i2, str, bundle);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void H4() {
        if (V3()) {
            P3().setOverScrollEnable(false);
            y3(false);
            return;
        }
        P3().setOverScrollEnable(true);
        c3();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = new Bundle(N4().getModelBundle());
        bundle2.putBoolean("is_positive_order", f3());
        return y45.c(bundle2, "/Local/TimelineAlbum");
    }

    public final SelectInputData N4() {
        SelectInputData selectInputData = this.k1;
        if (selectInputData != null) {
            return selectInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
        return null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean O3() {
        return false;
    }

    public void O4(SelectLimitType selectLimitType) {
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
        switch (a.f13418a[selectLimitType.ordinal()]) {
            case 1:
                kim.h(kg2.d(this, R$string.base_select_max_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(N4().getMaxSizeLimit(), getContext())));
                FragmentActivity activity = getActivity();
                String fromWhere = N4().getFromWhere();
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
                kim.h(kg2.d(this, R$string.base_select_image_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(N4().getImageMaxSizeLimit(), getContext())));
                FragmentActivity activity2 = getActivity();
                String fromWhere2 = N4().getFromWhere();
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
                kim.h(kg2.d(this, R$string.base_select_video_size_limit_toast, com.oplus.gallery.standard_lib.file.utils.a.A(N4().getVideoMaxSizeLimit(), getContext())));
                FragmentActivity activity3 = getActivity();
                String fromWhere3 = N4().getFromWhere();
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
                kim.h(kg2.d(this, R$string.base_select_max_count_limit_toast, Integer.valueOf(N4().getCountAtMost())));
                FragmentActivity activity4 = getActivity();
                String fromWhere4 = N4().getFromWhere();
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
                Integer valueOf = Integer.valueOf(N4().getMinVideoDurationHintResId());
                if (valueOf.intValue() != 0) {
                    z = true;
                }
                if (z) {
                    num = valueOf;
                }
                if (num == null || (str5 = getString(num.intValue())) == null) {
                    str5 = kg2.d(this, R$string.base_select_min_video_duration_limit_toast, Long.valueOf(N4().getMinVideoDuration() / ((long) 1000)));
                }
                kim.h(str5);
                FragmentActivity activity5 = getActivity();
                String fromWhere5 = N4().getFromWhere();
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
                String fromWhere6 = N4().getFromWhere();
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
                kg8.e("SelectionTimelineTabFragment", "onCheckSelectLimit: " + selectLimitType, null);
                return;
        }
    }

    /* renamed from: P4 */
    public SelectionTimelineTabViewModel i4() {
        return (SelectionTimelineTabViewModel) new ViewModelProvider(this).get(SelectionTimelineTabViewModel.class);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        Fragment fragment;
        PanelDialog panelDialog;
        Fragment parentFragment;
        Fragment parentFragment2 = getParentFragment();
        Integer num = null;
        if (parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null) {
            fragment = null;
        } else {
            fragment = parentFragment.getParentFragment();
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

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        P3().setCanShowZoomInMode(N4().getSelectMulti());
        P3().setCanShowSelectionMode(N4().getSelectMulti());
        sla<fue> selectionModel = Q3().getSelectionModel();
        HashMap<String, WeakReference<com.oplus.gallery.framework.abilities.data.model.a<?>>> hashMap = gtj.f4737a;
        selectionModel.m(gtj.a(N4().getSelectionModelBundle(), N4().getSelectionModelType()));
        sla<fue> selectionModel2 = Q3().getSelectionModel();
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE, new btk(N4().getVideoMaxSizeLimit()));
        createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE, new btk(N4().getImageMaxSizeLimit()));
        createMapBuilder.put(SelectLimitType.LIMIT_MAX_COUNT, new btk((long) N4().getCountAtMost()));
        createMapBuilder.put(SelectLimitType.LIMIT_MIN_VIDEO_DURATION, new u0d(N4().getMinVideoDuration()));
        if (N4().getMaxSizeLimit() != 1099511627776L) {
            createMapBuilder.put(SelectLimitType.LIMIT_MAX_SIZE, new btk(N4().getMaxSizeLimit()));
        }
        if (Intrinsics.areEqual(N4().getFromWhere(), "from_gif_synthesis")) {
            createMapBuilder.put(SelectLimitType.LIMIT_STRATEGY_IMAGE, new ddl(b.INSTANCE));
        }
        selectionModel2.u(MapsKt.build(createMapBuilder));
        TimelineViewModel Q3 = Q3();
        Q3.b = Q3.getSelectionModel().y(N4().getSelectionDataId());
        if (Q3.T == null) {
            Q3.T = new TimelineViewModel.c();
            Unit unit = Unit.INSTANCE;
        }
        kgm kgm = new kgm(Q3);
        synchronized (Q3) {
            ew4.e(Q3, tfj.b(Dispatchers.INSTANCE), new zgm(Q3, kgm));
        }
        P3().g(new c(this));
        Q3().f.observe(this, new f(new d(this)));
        t4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean Y3() {
        return N4().getSelectMulti();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_timeline;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean Z3() {
        return this.m1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            nl.f("onConfigurationChanged, isDark = ", h3(), "SelectionTimelineTabFragment", null);
            View view = this.I0;
            if (view != null) {
                view.setBackground(ResourcesCompat.getDrawable(getResources(), R$drawable.base_album_top_mask_repeat, activity.getTheme()));
            }
        }
        t4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean a4() {
        return this.l1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean b4() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new e(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.k1 = selectInputData;
        super.onCreate(bundle);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        isResumed();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Intent intent;
        super.onDestroy();
        if (N4().getFinishPreviewPageWhenDestroy() && N4().getFinishPreviewPageWhenDestroy()) {
            nt ntVar = nt.f7752a;
            for (WeakReference weakReference : nt.b()) {
                Activity activity = (Activity) weakReference.get();
                if (!(activity == null || (intent = activity.getIntent()) == null)) {
                    if (intent.getBooleanExtra("key_preview_page_for_selection" + hashCode(), false)) {
                        kg8.c("SelectionTimelineTabFragment", 3, new ruj(activity));
                        activity.finish();
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void t4() {
        int i;
        if (getActivity() != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.main_timeline_margin_top);
            if (N4().getSelectMulti()) {
                i = getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_multi_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_timeline_view_padding_bottom);
            } else {
                i = 0;
            }
            kg8.e(this.e0, bic.a("refreshTimelineViewPadding, timelineBottomPadding=", i), null);
            TimelineView P3 = P3();
            P3.setPadding(P3.getPaddingLeft(), dimensionPixelSize, P3.getPaddingRight(), i);
            FastScrollerButtonView fastScrollerButtonView = this.j0;
            if (fastScrollerButtonView != null) {
                zln.p(fastScrollerButtonView, 0, dimensionPixelSize, 0, i, 5);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void y4(Bundle bundle, boolean z) {
        pkh pkh;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("key_force_finish_activity", true);
        if (z) {
            bundle.putInt("max-count-limit", N4().getCountAtMost());
            bundle.putLong("max-size-limit", N4().getMaxSizeLimit());
            bundle.putLong("single-image-max-size-limit", N4().getImageMaxSizeLimit());
            bundle.putLong("single-video-max-size-limit", N4().getVideoMaxSizeLimit());
            bundle.putLong("min-video-duration-limit", N4().getMinVideoDuration());
            bundle.putInt("min-video-duration-hint-res-id", N4().getMinVideoDurationHintResId());
            bundle.putLong("max-olive-duration-limit", N4().getMaxOliveDuration());
            bundle.putString("media-from", N4().getFromWhere());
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

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ SelectionTimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionTimelineTabFragment selectionTimelineTabFragment) {
            super(1);
            this.this$0 = selectionTimelineTabFragment;
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            intent.setAction("com.coloros.gallery.action.INNER_ALBUM");
            intent.setType("*/*");
            SelectionTimelineTabFragment selectionTimelineTabFragment = this.this$0;
            int i = SelectionTimelineTabFragment.n1;
            intent.putExtra("key_preview_page_for_selection" + selectionTimelineTabFragment.hashCode(), true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void I4() {
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void J4() {
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void b3() {
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
    }

    /* compiled from: SelectionTimelineTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionTimelineTabFragment f13419a;

        public c(SelectionTimelineTabFragment selectionTimelineTabFragment) {
            this.f13419a = selectionTimelineTabFragment;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
            int i2 = SelectionTimelineTabFragment.n1;
            SelectionTimelineTabFragment selectionTimelineTabFragment = this.f13419a;
            TemplateFragment.a aVar = selectionTimelineTabFragment.T;
            if (aVar != null) {
                aVar.V(i);
            }
            TemplateFragment.I2(selectionTimelineTabFragment, selectionTimelineTabFragment.P3().G(), false, false, 14);
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
        }
    }
}
