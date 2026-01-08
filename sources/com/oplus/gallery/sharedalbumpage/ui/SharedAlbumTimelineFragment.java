package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.a2l;
import com.oplus.aiunit.vision.ack;
import com.oplus.aiunit.vision.b4b;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.cb4;
import com.oplus.aiunit.vision.chk;
import com.oplus.aiunit.vision.dhk;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gja;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.hgk;
import com.oplus.aiunit.vision.hja;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.igk;
import com.oplus.aiunit.vision.jgk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kgk;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lgk;
import com.oplus.aiunit.vision.mgk;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ngk;
import com.oplus.aiunit.vision.nik;
import com.oplus.aiunit.vision.ogk;
import com.oplus.aiunit.vision.ohm;
import com.oplus.aiunit.vision.pgk;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qgk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r3b;
import com.oplus.aiunit.vision.rgk;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.t8i;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u8i;
import com.oplus.aiunit.vision.ufk;
import com.oplus.aiunit.vision.ui7;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vck;
import com.oplus.aiunit.vision.vfk;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yck;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zhk;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumUserResponse;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$menu;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultFooter;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultHeader;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumTimelineFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumTimelineFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment;", "Lcom/oplus/aiunit/vision/hja;", "Lcom/oplus/aiunit/vision/ibe;", "Lcom/oplus/aiunit/vision/wae;", "<init>", "()V", "PlaceholderViewState", com.baidu.mapauto.auth.net.a.b, "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumTimelineFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1045:1\n56#2,3:1046\n78#2,5:1049\n56#2,3:1054\n1#3:1057\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumTimelineFragment\n*L\n128#1:1046,3\n129#1:1049,5\n132#1:1054,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumTimelineFragment extends TimeNodeFragment implements hja, ibe, wae {
    public static final /* synthetic */ int y1 = 0;
    public MenuItem k1;
    public PullLayout l1;
    public FrameLayout n1;
    public SharedAlbumTimelineTopTipView o1;
    public COUIFloatingButton p1;
    public er4 t1;
    public h6i u1;
    public final t8i m1 = new t8i();
    public final Lazy q1 = LazyKt.lazy(new k(this));
    public final Lazy r1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumTimelineViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public final Lazy s1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy v1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMemberViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$viewModels$default$3
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$special$$inlined$viewModels$default$4
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public final Lazy w1 = LazyKt.lazy(new e(this));
    public PlaceholderViewState x1 = PlaceholderViewState.EMPTY_DATA;

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumTimelineFragment$PlaceholderViewState;", "", "iconAnimRes", "", "titleRes", "subTitleRes", "buttonTextRes", "(Ljava/lang/String;IIIII)V", "getButtonTextRes", "()I", "getIconAnimRes", "getSubTitleRes", "getTitleRes", "EMPTY_DATA", "NO_NETWORK", "ERROR_NETWORK", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class PlaceholderViewState extends Enum<PlaceholderViewState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PlaceholderViewState[] $VALUES;
        public static final PlaceholderViewState EMPTY_DATA = new PlaceholderViewState("EMPTY_DATA", 0, R$raw.base_empty_view_normal, R$string.base_no_photo_tips, com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_timeline_empty_summary, com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_timeline_empty_button);
        public static final PlaceholderViewState ERROR_NETWORK;
        public static final PlaceholderViewState NO_NETWORK;
        private final int buttonTextRes;
        private final int iconAnimRes;
        private final int subTitleRes;
        private final int titleRes;

        private static final /* synthetic */ PlaceholderViewState[] $values() {
            return new PlaceholderViewState[]{EMPTY_DATA, NO_NETWORK, ERROR_NETWORK};
        }

        static {
            int i = R$raw.base_empty_view_network;
            NO_NETWORK = new PlaceholderViewState("NO_NETWORK", 1, i, R$string.base_sync_download_toast_disconnect, -1, R$string.base_permission_setting);
            ERROR_NETWORK = new PlaceholderViewState("ERROR_NETWORK", 2, i, com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_network_error, -1, com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_sync_retry);
            PlaceholderViewState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PlaceholderViewState(String str, int i, int i2, int i3, int i4, int i5) {
            this.iconAnimRes = i2;
            this.titleRes = i3;
            this.subTitleRes = i4;
            this.buttonTextRes = i5;
        }

        public static EnumEntries<PlaceholderViewState> getEntries() {
            return $ENTRIES;
        }

        public static PlaceholderViewState valueOf(String str) {
            return (PlaceholderViewState) Enum.valueOf(PlaceholderViewState.class, str);
        }

        public static PlaceholderViewState[] values() {
            return (PlaceholderViewState[]) $VALUES.clone();
        }

        public final int getButtonTextRes() {
            return this.buttonTextRes;
        }

        public final int getIconAnimRes() {
            return this.iconAnimRes;
        }

        public final int getSubTitleRes() {
            return this.subTitleRes;
        }

        public final int getTitleRes() {
            return this.titleRes;
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends com.oplus.gallery.business_lib.timeline.viewmodel.f {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(x8j x8j, rgk rgk) {
            super(x8j, rgk, false);
            Intrinsics.checkNotNullParameter(x8j, "swConfig");
            Intrinsics.checkNotNullParameter(rgk, "onModelGetter");
        }

        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
        public final void N(ExtraMap extraMap, qlc qlc) {
            Intrinsics.checkNotNullParameter(extraMap, "map");
            super.N(extraMap, qlc);
            if (qlc instanceof nik) {
                kg8.e("SharedAlbumTimelineFragment", "updateProperties", null);
                nik nik = (nik) qlc;
                extraMap.putInt("sharedFileCheck", nik.b0);
                extraMap.putBoolean("sharedThumbnailDownload", nik.a0);
                extraMap.putBoolean("sharedUploaded", !nik.S());
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15434a;

        static {
            int[] iArr = new int[PlaceholderViewState.values().length];
            try {
                iArr[PlaceholderViewState.NO_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaceholderViewState.ERROR_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15434a = iArr;
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends TimeNodeFragment.b {
        public final /* synthetic */ SharedAlbumTimelineFragment c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(sharedAlbumTimelineFragment, sharedAlbumTimelineFragment);
            this.c = sharedAlbumTimelineFragment;
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment.b, com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            super.b(windowInsetsCompat, z);
            SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.c;
            if (sharedAlbumTimelineFragment.W()) {
                BottomNavigationView Q2 = sharedAlbumTimelineFragment.Q2();
                boolean z2 = false;
                if (Q2 != null && Q2.a()) {
                    z2 = true;
                }
                if (!z2) {
                    sharedAlbumTimelineFragment.N1(COUIThemeUtils.getThemeAttrColor(sharedAlbumTimelineFragment.requireContext(), R$attr.couiColorBackgroundWithCard));
                }
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ View $view;
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view, SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(1);
            this.$view = view;
            this.this$0 = sharedAlbumTimelineFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ViewGroup.LayoutParams layoutParams = this.$view.findViewById(R$id.pull_down_refresh_root).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(R$dimen.default_header_loading_height);
            int dimensionPixelOffset = this.this$0.getResources().getDimensionPixelOffset(R$dimen.pull_refresh_head_top_padding);
            int dimensionPixelOffset2 = this.this$0.getResources().getDimensionPixelOffset(R$dimen.pull_refresh_head_bottom_padding);
            layoutParams2.topMargin = i - (dimensionPixelSize + dimensionPixelOffset);
            int dimensionPixelSize2 = this.this$0.getResources().getDimensionPixelSize(R$dimen.default_footer_loading_height);
            layoutParams2.bottomMargin = -(dimensionPixelSize2 + dimensionPixelOffset);
            PullLayout pullLayout = this.this$0.l1;
            if (pullLayout != null) {
                pullLayout.setHeaderDragDistanceThreshold(dimensionPixelSize + dimensionPixelOffset2 + dimensionPixelOffset);
            }
            PullLayout pullLayout2 = this.this$0.l1;
            if (pullLayout2 != null) {
                pullLayout2.setFooterDragDistanceThreshold(dimensionPixelSize2 + dimensionPixelOffset2 + dimensionPixelOffset);
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<com.oplus.gallery.sharedalbumpage.view.a> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(0);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.sharedalbumpage.view.a invoke() {
            SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
            int i = SharedAlbumTimelineFragment.y1;
            return new com.oplus.gallery.sharedalbumpage.view.a(sharedAlbumTimelineFragment, sharedAlbumTimelineFragment.Q4().J(), false, "photos_page");
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<ArrayList<String>, Unit> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(1);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ArrayList<String> arrayList) {
            invoke(arrayList);
            return Unit.INSTANCE;
        }

        public final void invoke(ArrayList<String> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "it");
            if (!arrayList.isEmpty()) {
                SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
                int i = SharedAlbumTimelineFragment.y1;
                sharedAlbumTimelineFragment.Q4().F(arrayList, CollectionsKt.emptyList(), "photos_page");
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(1);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kg8.K("SharedAlbumTimelineFragment", "onCreate is not login", null);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(1);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kim.c(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_state_enable);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment$onPushProcessor$1", f = "SharedAlbumTimelineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedAlbumMessage $sharedAlbumMessage;
        int label;
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SharedAlbumTimelineFragment sharedAlbumTimelineFragment, SharedAlbumMessage sharedAlbumMessage, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineFragment;
            this.$sharedAlbumMessage = sharedAlbumMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$sharedAlbumMessage, continuation);
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String albumName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
                int i = SharedAlbumTimelineFragment.y1;
                String albumId = sharedAlbumTimelineFragment.P4().getAlbumId();
                SharedAlbumResponse album = this.$sharedAlbumMessage.getAlbum();
                if (album != null) {
                    str = album.getAlbumId();
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(albumId, str)) {
                    String type = this.$sharedAlbumMessage.getType();
                    if (type != null) {
                        switch (type.hashCode()) {
                            case 1477665:
                                if (type.equals("0012")) {
                                    SharedAlbumResponse J = this.this$0.Q4().J();
                                    if (!(J == null || (albumName = J.getAlbumName()) == null)) {
                                        kim.h(this.this$0.getString(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_your_be_removed, albumName));
                                    }
                                    this.this$0.Q4().setNeedExit(true);
                                    break;
                                }
                                break;
                            case 1477696:
                                if (type.equals("0022")) {
                                    if (this.this$0.isResumed()) {
                                        kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_has_deleted);
                                    }
                                    this.this$0.Q4().setNeedExit(true);
                                    break;
                                }
                                break;
                            case 1477697:
                                if (type.equals("0023")) {
                                    SharedAlbumResponse album2 = this.$sharedAlbumMessage.getAlbum();
                                    if (album2 != null) {
                                        SharedAlbumMessage sharedAlbumMessage = this.$sharedAlbumMessage;
                                        SharedAlbumTimelineFragment sharedAlbumTimelineFragment2 = this.this$0;
                                        album2.setAlbumName(sharedAlbumMessage.getAlbumName());
                                        sharedAlbumTimelineFragment2.q1(album2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                    kg8.e("SharedAlbumTimelineFragment", "onPushProcessInfo not handle type = " + this.$sharedAlbumMessage.getType(), null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15435a;

        public j(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15435a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15435a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15435a;
        }

        public final int hashCode() {
            return this.f15435a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15435a.invoke(obj);
        }
    }

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<SharedAlbumResponse> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(0);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedAlbumResponse invoke() {
            SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
            int i = SharedAlbumTimelineFragment.y1;
            Bundle arguments = sharedAlbumTimelineFragment.getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("bundle_current_album") : null;
            if (serializable instanceof SharedAlbumResponse) {
                return (SharedAlbumResponse) serializable;
            }
            return new SharedAlbumResponse();
        }
    }

    @Override // com.oplus.aiunit.vision.hja
    public final boolean A1(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        return this.m1.A1(view);
    }

    @Override // com.oplus.aiunit.vision.wae
    public final void D1(SharedAlbumMessage sharedAlbumMessage) {
        Intrinsics.checkNotNullParameter(sharedAlbumMessage, "sharedAlbumMessage");
        kg8.e("SharedAlbumTimelineFragment", "onPushProcess type = " + sharedAlbumMessage.getType(), null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new i(this, sharedAlbumMessage, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void F4(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.F4(view);
        yim.c(this, false, 0, null, false, new d(view, this), 47);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.y9e
    public final void G1(int i2, int i3, String str, Bundle bundle) {
        String str2;
        String str3;
        SharedAlbumUserResponse owner;
        Intrinsics.checkNotNullParameter(str, "elementType");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        if (!Intrinsics.areEqual(str, "elementSlotItem")) {
            super.G1(i2, i3, str, bundle);
        } else if (P3().w()) {
            kg8.e("SharedAlbumTimelineFragment", "dispatchItemClick. Current is selection mode, skip.", null);
        } else {
            SharedAlbumResponse J = Q4().J();
            if (J == null || (owner = J.getOwner()) == null || (str2 = owner.getUserId()) == null) {
                str2 = "";
            }
            vam e2 = P3().n.d.n().e(i3);
            if (e2 != null) {
                str3 = e2.getId();
            } else {
                str3 = null;
            }
            if (str3 == null) {
                kg8.o("SharedAlbumTimelineFragment", "dispatchItemClick invalid itemPath, return", null);
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("media-set-path", a2l.b.e(P4().getAlbumId()).toString());
            bundle2.putString("media-item-path", str3);
            bundle2.putString("media_model_type", "/Shared/SharedAlbum");
            bundle2.putInt("index-hint", i3);
            bundle2.putString("key_shared_album_id", P4().getAlbumId());
            bundle2.putString("key_shared_album_create_user_id", str2);
            bundle2.putBoolean("key_enter_photo_animate", true);
            bundle2.putString("position_controller", this.v0);
            bundle2.putParcelable("open-animation-rect", P3().p(i3));
            BaseFragment.D2(this, 0, e65.c(getActivity()), new pkh("router://picture3d/picture_fragment"), null, null, bundle2, null, 88);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void H4() {
        int i2 = 8;
        if (V3()) {
            P3().setOverScrollEnable(false);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
            y3(false);
            COUIFloatingButton cOUIFloatingButton = this.p1;
            if (cOUIFloatingButton != null) {
                cOUIFloatingButton.setVisibility(8);
            }
            COUIEmptyStateView cOUIEmptyStateView = this.D;
            if (cOUIEmptyStateView != null) {
                cOUIEmptyStateView.setOnButtonClickListener(new cb4(this, 2));
                return;
            }
            return;
        }
        P3().setOverScrollEnable(true);
        c3();
        COUIFloatingButton cOUIFloatingButton2 = this.p1;
        if (cOUIFloatingButton2 != null) {
            if (!P3().w()) {
                i2 = 0;
            }
            cOUIFloatingButton2.setVisibility(i2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final int J3() {
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void J4() {
        TemplateFragment.a aVar;
        super.J4();
        kg8.e("SharedAlbumTimelineFragment", "refreshToolbar isSelectionMode = " + P3().w(), null);
        if (!P3().w() && (aVar = this.T) != null) {
            aVar.setTitle(Q4().K());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = new Bundle();
        bundle2.putString("path_str", a2l.b.e(P4().getAlbumId()).toString());
        return y45.c(bundle2, "/Shared/SharedAlbum");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.aiunit.vision.uim.a
    public final void M() {
        TemplateFragment.a aVar;
        super.M();
        if (!P3().w() && (aVar = this.T) != null) {
            aVar.setTitle(Q4().K());
        }
    }

    public final void N4() {
        Float f2;
        Resources resources;
        Resources resources2;
        if (W()) {
            FragmentActivity activity = getActivity();
            if (!(activity == null || (resources2 = activity.getResources()) == null)) {
                f2 = Float.valueOf(resources2.getDimension(R$dimen.bar_add_button_has_virtual_key));
            }
            f2 = null;
        } else {
            FragmentActivity activity2 = getActivity();
            if (!(activity2 == null || (resources = activity2.getResources()) == null)) {
                f2 = Float.valueOf(resources.getDimension(R$dimen.bar_add_button_no_has_virtual_key));
            }
            f2 = null;
        }
        if (f2 != null) {
            int floatValue = (int) f2.floatValue();
            COUIFloatingButton cOUIFloatingButton = this.p1;
            if (cOUIFloatingButton != null) {
                zln.p(cOUIFloatingButton, 0, 0, 0, floatValue, 7);
            }
        }
    }

    public final SharedAlbumMemberViewModel O4() {
        return (SharedAlbumMemberViewModel) this.v1.getValue();
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void P0(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.shared_album_timeline_navigation_menu;
    }

    public final SharedAlbumResponse P4() {
        return (SharedAlbumResponse) this.q1.getValue();
    }

    public final SharedAlbumTimelineViewModel Q4() {
        return (SharedAlbumTimelineViewModel) this.r1.getValue();
    }

    public final void R4() {
        Object obj;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intent intent = new Intent();
        intent.setPackage((String) y11.f.c.getValue());
        intent.setAction("android.net.wifi.PICK_WIFI_NETWORK");
        intent.setFlags(268435456);
        intent.putExtra("navigate_parent_package", context.getPackageName());
        intent.putExtra("navigate_title_text", context.getString(com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloudsync_app_name));
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("SharedAlbumTimelineFragment", "gotoWifiSettings, failed!", r3);
        }
    }

    public final void S4() {
        if (!NetworkMonitor.d) {
            Q4().b0(1, "upload");
            kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_no_network_connection_no_upload);
            return;
        }
        int i2 = Q4().L().f15458a;
        SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
        if (sharedAlbumConfigResponse == null) {
            sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
            ack.f1866a = sharedAlbumConfigResponse;
        }
        if (i2 >= sharedAlbumConfigResponse.getMaxAlbumMediaItemCount()) {
            Q4().b0(5, "upload");
            kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_reach_max_file_count_no_upload);
            return;
        }
        Q4().b0(0, "upload");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            yck.d(activity, Q4().L().f15458a, new f(this));
        }
    }

    public final void T4(zhk zhk, Function0<Unit> function0, Function0<Unit> function02) {
        boolean z;
        ufk ufk = new ufk(this);
        FragmentActivity activity = getActivity();
        if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
            ufk.invoke();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            er4.a aVar = new er4.a(activity2);
            String str = zhk.c;
            r3b r3b = new r3b(function0, 2);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton((CharSequence) str, (DialogInterface.OnClickListener) r3b);
            cOUIAlertDialogBuilder.setNegativeButton((CharSequence) zhk.d, (DialogInterface.OnClickListener) new b4b(function02, 3));
            if (zhk.b.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                aVar.m(zhk.b);
            }
            aVar.j(zhk.f13008a);
            aVar.f(false);
            er4 k2 = aVar.a();
            k2.k();
            this.t1 = k2;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int U2() {
        return this.x1.getButtonTextRes();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return this.x1.getIconAnimRes();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.n1 = (FrameLayout) view.findViewById(R$id.timeline_frame_layout);
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = (SharedAlbumTimelineTopTipView) view.findViewById(R$id.top_tip_view);
        this.o1 = sharedAlbumTimelineTopTipView;
        if (sharedAlbumTimelineTopTipView != null) {
            TimelineView P3 = P3();
            Intrinsics.checkNotNullParameter(P3, "timelineView");
            sharedAlbumTimelineTopTipView.c = P3;
        }
        COUIFloatingButton cOUIFloatingButton = (COUIFloatingButton) view.findViewById(R$id.btn_shared_upload);
        this.p1 = cOUIFloatingButton;
        if (cOUIFloatingButton != null) {
            cOUIFloatingButton.setFloatingButtonClickListener(new ui7(this));
        }
        boolean z = true;
        ViewCompat.setNestedScrollingEnabled(P3(), true);
        PullLayout pullLayout = (PullLayout) view.findViewById(R$id.pull_layout);
        View childAt = pullLayout.getChildAt(0);
        pullLayout.l = this;
        pullLayout.m = childAt;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        DefaultHeader defaultHeader = new DefaultHeader(requireContext);
        int i2 = R$id.pull_down_refresh_root;
        pullLayout.t = defaultHeader;
        defaultHeader.setParent((ViewGroup) view.findViewById(i2));
        if (pullLayout.r) {
            defaultHeader.setCanTranslation(false);
        }
        defaultHeader.setOutlineProvider(new u8i(pullLayout, defaultHeader));
        defaultHeader.setClipToOutline(true);
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        DefaultFooter defaultFooter = new DefaultFooter(requireContext2);
        pullLayout.w = defaultFooter;
        pullLayout.setIsFooter(true);
        defaultFooter.setParent((ViewGroup) view.findViewById(i2));
        if (pullLayout.r) {
            defaultFooter.setCanTranslation(false);
        }
        pullLayout.setEventForwardingHelper(new ngk(this));
        pullLayout.setPullCallBack(new ogk(this));
        pullLayout.setMaxDragDistance(pullLayout.getResources().getDimensionPixelOffset(R$dimen.pull_refresh_down_fragment_max_drag_distance));
        this.l1 = pullLayout;
        P3().g(new pgk(this));
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView2 = this.o1;
        if (sharedAlbumTimelineTopTipView2 != null) {
            sharedAlbumTimelineTopTipView2.setOnViewDetachTrack(new qgk(this));
        }
        N4();
        String albumId = P4().getAlbumId();
        if (!(albumId == null || albumId.length() == 0)) {
            z = false;
        }
        if (z) {
            kg8.o("SharedAlbumTimelineFragment", "initData albumId is null", null);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        Q4().d.observe(this, new j(new hgk(this)));
        ((SharedAlbumMainViewModel) this.s1.getValue()).C(this);
        xek xek = xek.f12082a;
        xek.b(this);
        Q4().k.observe(this, new j(igk.INSTANCE));
        Q4().i.observe(this, new j(new jgk(this)));
        Q4().g.observe(this, new j(new kgk(this)));
        Q4().s.observe(this, new j(new lgk(this)));
        Q4().getNeedExit().observe(this, new j(new mgk(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return this.x1.getSubTitleRes();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        N4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return this.x1.getTitleRes();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_shared_album_timeline;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean b4() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void c3() {
        FrameLayout frameLayout = this.n1;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        super.c3();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        if (!isResumed()) {
            P3().n.d.P(S2());
        }
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void f0(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        if (Intrinsics.areEqual(P4().getAlbumId(), str)) {
            Q4().a0();
            Q4().setNeedExit(true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void f4(List list, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        Set<fue> selectedItems = Q3().getSelectedItems();
        if (i2 == R$id.action_download) {
            SharedAlbumTimelineViewModel.V(Q4(), selectedItems);
        } else if (i2 == R$id.action_delete) {
            SharedAlbumTimelineViewModel Q4 = Q4();
            Q4.getClass();
            Intrinsics.checkNotNullParameter(selectedItems, "selected");
            Job unused = BuildersKt__Builders_commonKt.launch$default(Q4, Dispatchers.getIO(), null, new dhk(selectedItems, Q4, null), 2, null);
        } else {
            kg8.e("SharedAlbumTimelineFragment", "onBottomNavBarItemClicked unknown menuItemId", null);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final ArrayList h4() {
        ArrayList arrayList = new ArrayList();
        AppUiResponder.b k2 = k();
        Lazy lazy = bbm.f2297a;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        arrayList.add(new a(bbm.c(requireContext, k2.f14055a.f14056a.intValue(), k2.b.f14056a.intValue()), new rgk(this)));
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new c(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void k4() {
        super.k4();
        kg8.e("SharedAlbumTimelineFragment", "onEnterSelectionMode", null);
        COUIFloatingButton cOUIFloatingButton = this.p1;
        if (cOUIFloatingButton != null) {
            cOUIFloatingButton.setVisibility(8);
        }
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.o1;
        if (sharedAlbumTimelineTopTipView != null) {
            sharedAlbumTimelineTopTipView.setVisibility(8);
        }
        Q4().b0(0, "select");
        PullLayout pullLayout = this.l1;
        if (pullLayout != null) {
            pullLayout.b();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void l4() {
        super.l4();
        kg8.e("SharedAlbumTimelineFragment", "onExitSelectionMode", null);
        COUIFloatingButton cOUIFloatingButton = this.p1;
        if (cOUIFloatingButton != null) {
            cOUIFloatingButton.setVisibility(0);
        }
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.o1;
        if (sharedAlbumTimelineTopTipView != null && sharedAlbumTimelineTopTipView.getChildCount() > 0) {
            sharedAlbumTimelineTopTipView.setVisibility(0);
        }
        Q4().I();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        MenuItem menuItem;
        Drawable icon;
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        super.m3(gnb, wj5, arrayList);
        if (!s() && (menuItem = this.k1) != null && (icon = menuItem.getIcon()) != null) {
            ohm ohm = new ohm(icon, (gja) gnb, false, 12);
            ohm.f();
            arrayList.add(ohm);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void o3() {
        super.o3();
        vfk vfk = new vfk(this);
        FragmentActivity activity = getActivity();
        if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
            vfk.invoke();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SharedAlbumTimelineViewModel Q4 = Q4();
        SharedAlbumResponse P4 = P4();
        Q4.getClass();
        Intrinsics.checkNotNullParameter(P4, "albumResponse");
        String albumId = P4.getAlbumId();
        if (albumId == null) {
            albumId = "";
        }
        Q4.f15457a = albumId;
        zr2.e(new StringBuilder("setAlbum albumId = "), Q4.f15457a, "SharedAlbumTimelineViewModel", null);
        Q4.c.setValue(P4);
        Q4.S();
        Lazy lazy = this.s1;
        ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new j(new g(this)));
        ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new j(new h(this)));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        MenuButton menuButton = null;
        this.K0 = null;
        v4(null);
        this.J0 = null;
        this.k1 = null;
        menu.clear();
        if (P3().w()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(true);
            }
            TemplateFragment.t3(this, false);
            menuInflater.inflate(com.oplus.gallery.basebiz.R$menu.base_opt_album_button_cancel, menu);
            MenuItem findItem = menu.findItem(com.oplus.gallery.basebiz.R$id.action_cancel);
            if (findItem != null) {
                View actionView = findItem.getActionView();
                if (actionView instanceof MenuButton) {
                    menuButton = (MenuButton) actionView;
                }
                this.K0 = menuButton;
                if (menuButton != null) {
                    menuButton.setOnClickListener(new View.OnClickListener(findItem) { // from class: com.oplus.aiunit.vision.rfk
                        public final /* synthetic */ MenuItem b;

                        {
                            this.b = r2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i2 = SharedAlbumTimelineFragment.y1;
                            SharedAlbumTimelineFragment sharedAlbumTimelineFragment = SharedAlbumTimelineFragment.this;
                            Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment, "this$0");
                            MenuItem menuItem = this.b;
                            Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                            bc3.a();
                            sharedAlbumTimelineFragment.onOptionsItemSelected(menuItem);
                        }
                    });
                }
            }
        } else {
            menuInflater.inflate(R$menu.shared_album_timeline_toolbar_menu, menu);
            MenuItem findItem2 = menu.findItem(R$id.action_add_shared_member);
            this.k1 = findItem2;
            if (findItem2 != null) {
                findItem2.setIcon(wv5.d(R$drawable.base_menu_ic_add_members, getContext()));
            }
            MenuItem menuItem = this.k1;
            if (menuItem != null) {
                SharedAlbumResponse J = Q4().J();
                if (J != null) {
                    z = J.getMaster();
                } else {
                    z = false;
                }
                menuItem.setVisible(z);
            }
            MenuItem findItem3 = menu.findItem(R$id.action_select_mode);
            if (findItem3 != null) {
                findItem3.setVisible(!V3());
            }
        }
        TemplateFragment.I2(this, P3().G(), true, false, 8);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((SharedAlbumMainViewModel) this.s1.getValue()).F(this);
        xek xek = xek.f12082a;
        xek.c(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_add_shared_member) {
            SharedAlbumResponse J = Q4().J();
            if (J != null) {
                z3 = J.isFamilyAtlas();
            } else {
                z3 = false;
            }
            if (z3) {
                Q4().b0(6, "invite");
                kim.h(getString(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_please_open_family_space_app_add_members));
            } else if (!NetworkMonitor.d) {
                Q4().b0(1, "invite");
                kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_no_network_connection_no_invitation);
            } else if (O4().K()) {
                Q4().b0(4, "invite");
                kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_full_no_invite);
            } else {
                Q4().b0(0, "invite");
                ((com.oplus.gallery.sharedalbumpage.view.a) this.w1.getValue()).a();
            }
        } else if (itemId == R$id.action_select_mode) {
            Q3().enterSelectionMode();
        } else if (itemId == R$id.action_show_shared_member) {
            SharedAlbumResponse J2 = Q4().J();
            if (J2 != null) {
                z2 = J2.isFamilyAtlas();
            } else {
                z2 = false;
            }
            if (z2) {
                Q4().b0(6, "members");
                kim.h(getString(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_please_open_family_space_app_view_members));
            } else {
                SharedAlbumResponse J3 = Q4().J();
                if (J3 != null) {
                    Q4().b0(0, "members");
                    yck.c(this, J3, 0);
                }
            }
        } else if (itemId == R$id.action_shared_setting) {
            SharedAlbumResponse J4 = Q4().J();
            if (J4 != null) {
                z = J4.isFamilyAtlas();
            } else {
                z = false;
            }
            if (z) {
                Q4().b0(6, "setting");
                kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_please_open_family_space_app_to_setting);
            } else {
                SharedAlbumResponse J5 = Q4().J();
                if (J5 != null) {
                    Q4().b0(0, "setting");
                    Intrinsics.checkNotNullParameter(this, "<this>");
                    Intrinsics.checkNotNullParameter(J5, "data");
                    Bundle bundle = new Bundle();
                    bundle.putString("bundle_current_album", ydb.h(J5));
                    yck.b(this, "router://shared_album/setting_activity", bundle);
                }
            }
        } else if (itemId != com.oplus.gallery.basebiz.R$id.action_cancel) {
            return false;
        } else {
            exitSelectionMode();
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (Intrinsics.areEqual(Q4().getNeedExit().getValue(), Boolean.TRUE)) {
            N2();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (O4().i != null) {
            O4().I();
        }
        zhk zhk = (zhk) Q4().i.getValue();
        if (zhk != null && (zhk instanceof zhk.h) && P3().w()) {
            SharedAlbumTimelineViewModel Q4 = Q4();
            Set<fue> selectedItems = Q3().getSelectedItems();
            Q4.getClass();
            Intrinsics.checkNotNullParameter(selectedItems, "paths");
            Job unused = BuildersKt__Builders_commonKt.launch$default(Q4, Dispatchers.getIO(), null, new chk(selectedItems, Q4, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.hja
    public final boolean p1(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        if (!Q4().N() || !this.m1.p1(view)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void q1(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        SharedAlbumResponse J = Q4().J();
        if (J != null && Intrinsics.areEqual(J.getAlbumId(), sharedAlbumResponse.getAlbumId())) {
            J.setAlbumName(sharedAlbumResponse.getAlbumName());
            TemplateFragment.a aVar = this.T;
            if (aVar != null) {
                aVar.setTitle(sharedAlbumResponse.getAlbumName());
            }
            kg8.e("SharedAlbumTimelineFragment", "onSharedAlbumChange albumName = ".concat(gm5.f4648a.a(sharedAlbumResponse.getAlbumName())), null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void y3(boolean z) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        super.y3(z);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean z4() {
        return false;
    }
}
