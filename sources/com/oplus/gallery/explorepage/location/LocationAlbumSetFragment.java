package com.oplus.gallery.explorepage.location;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.cl2;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.mid;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: LocationAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/location/LocationAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocationAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/location/LocationAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,257:1\n329#2,2:258\n331#2,2:268\n142#3,8:260\n*S KotlinDebug\n*F\n+ 1 LocationAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/location/LocationAlbumSetFragment\n*L\n94#1:258,2\n94#1:268,2\n96#1:260,8\n*E\n"})
/* loaded from: classes8.dex */
public final class LocationAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int H0;
    public final oa1<FloatingTipsView> G0 = new oa1<>(LifecycleOwnerKt.getLifecycleScope(this), null, false, new a(this), 6);

    /* compiled from: LocationAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<FloatingTipsView> {
        final /* synthetic */ LocationAlbumSetFragment this$0;

        /* compiled from: LocationAlbumSetFragment.kt */
        /* renamed from: com.oplus.gallery.explorepage.location.LocationAlbumSetFragment$a$a */
        /* loaded from: classes8.dex */
        public static final class C0757a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
            final /* synthetic */ LocationAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0757a(LocationAlbumSetFragment locationAlbumSetFragment) {
                super(1);
                this.this$0 = locationAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
                invoke(clickType);
                return Unit.INSTANCE;
            }

            public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
                Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
                LocationAlbumSetFragment locationAlbumSetFragment = this.this$0;
                int i = LocationAlbumSetFragment.H0;
                locationAlbumSetFragment.I4();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LocationAlbumSetFragment locationAlbumSetFragment) {
            super(0);
            this.this$0 = locationAlbumSetFragment;
        }

        public static final void invoke$lambda$1$lambda$0(LocationAlbumSetFragment locationAlbumSetFragment, FloatingTipsView floatingTipsView) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(locationAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(floatingTipsView, "$this_apply");
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            View view = locationAlbumSetFragment.getView();
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.addView(floatingTipsView, layoutParams);
            }
            LocationAlbumSetFragment.G4(locationAlbumSetFragment, floatingTipsView);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FloatingTipsView invoke() {
            NetworkFloatingViewHelper.TipsType tipsType = NetworkFloatingViewHelper.TipsType.LOCATION;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FloatingTipsView a2 = NetworkFloatingViewHelper.a(tipsType, requireContext, new C0757a(this.this$0));
            LocationAlbumSetFragment locationAlbumSetFragment = this.this$0;
            View view = locationAlbumSetFragment.getView();
            if (view != null) {
                view.post(new cl2(3, locationAlbumSetFragment, a2));
            }
            return a2;
        }
    }

    /* compiled from: LocationAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ LocationAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(LocationAlbumSetFragment locationAlbumSetFragment) {
            super(1);
            this.this$0 = locationAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "it");
            LocationAlbumSetFragment.G4(this.this$0, floatingTipsView);
        }
    }

    /* compiled from: LocationAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ AlbumViewData $data;
        final /* synthetic */ LocationAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(LocationAlbumSetFragment locationAlbumSetFragment, AlbumViewData albumViewData) {
            super(1);
            this.this$0 = locationAlbumSetFragment;
            this.$data = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            int[] iArr;
            Bundle arguments = this.this$0.getArguments();
            if (arguments == null || (iArr = arguments.getIntArray("key_jump_detail_anim")) == null) {
                iArr = BaseFragment.B;
            }
            Intrinsics.checkNotNull(iArr);
            pkh pkh = new pkh("router://main/time_node_fragment");
            Bundle bundle = new Bundle();
            LocationAlbumSetFragment locationAlbumSetFragment = this.this$0;
            bundle.putString("gallery-id-list", str);
            bundle.putBoolean("show_map_title", false);
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "local_album");
            int i = LocationAlbumSetFragment.H0;
            bundle.putBoolean("from_search_activity", locationAlbumSetFragment.S);
            TimeNodeFragment timeNodeFragment = (TimeNodeFragment) BaseFragment.D2(this.this$0, null, 0, pkh, null, null, bundle, iArr, 27);
            if (timeNodeFragment != null) {
                AlbumViewData albumViewData = this.$data;
                albumViewData.setModelType("/Local/TimelineAlbum");
                timeNodeFragment.L4(albumViewData);
            }
        }
    }

    /* compiled from: LocationAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ LocationAlbumSetFragment this$0;

        /* compiled from: LocationAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.location.LocationAlbumSetFragment$refreshNetworkFloatingView$1$1", f = "LocationAlbumSetFragment.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ LocationAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocationAlbumSetFragment locationAlbumSetFragment, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = locationAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:21:0x004c A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L_0x0017
                    if (r1 != r2) goto L_0x000f
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x004d
                L_0x000f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r6)
                    com.oplus.gallery.explorepage.location.LocationAlbumSetFragment r6 = r5.this$0
                    r5.label = r2
                    int r1 = com.oplus.gallery.explorepage.location.LocationAlbumSetFragment.H0
                    boolean r1 = r6.n0
                    if (r1 != 0) goto L_0x0044
                    boolean r1 = com.oplus.aiunit.vision.vid.d()
                    if (r1 != 0) goto L_0x0044
                    android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                    r3 = 0
                    if (r1 == 0) goto L_0x0030
                    goto L_0x0036
                L_0x0030:
                    java.lang.String r1 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r3
                L_0x0036:
                    java.lang.String r4 = "need_show_localbum_network_tip"
                    boolean r1 = com.oplus.aiunit.vision.r8j.b(r1, r3, r4, r2)
                    if (r1 == 0) goto L_0x0044
                    java.lang.Object r5 = com.oplus.gallery.basebiz.uikit.fragment.BaseFragment.n2(r6, r5)
                    goto L_0x0049
                L_0x0044:
                    r5 = 0
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                L_0x0049:
                    r6 = r5
                    if (r6 != r0) goto L_0x004d
                    return r0
                L_0x004d:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.location.LocationAlbumSetFragment.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(LocationAlbumSetFragment locationAlbumSetFragment) {
            super(1);
            this.this$0 = locationAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "networkFloatingView");
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            a aVar = new a(this.this$0, null);
            Intrinsics.checkNotNullParameter(floatingTipsView, "networkFloatingView");
            Intrinsics.checkNotNullParameter(lifecycleScope, "scope");
            Intrinsics.checkNotNullParameter(aVar, "shouldShowFunc");
            Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new mid(aVar, floatingTipsView, null), 3, null);
        }
    }

    /* compiled from: LocationAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nLocationAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/location/LocationAlbumSetFragment$showPrivacyDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,257:1\n29#2:258\n81#3:259\n*S KotlinDebug\n*F\n+ 1 LocationAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/location/LocationAlbumSetFragment$showPrivacyDialog$1\n*L\n184#1:258\n184#1:259\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e implements mwe.c {

        /* renamed from: a */
        public final /* synthetic */ LocationAlbumSetFragment f13924a;
        public final /* synthetic */ Context b;

        public e(LocationAlbumSetFragment locationAlbumSetFragment, Context context) {
            this.f13924a = locationAlbumSetFragment;
            this.b = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.oplus.aiunit.vision.mwe.c
        public final void b() {
            GalleryApplication galleryApplication;
            Object obj;
            LocationAlbumSetFragment locationAlbumSetFragment = this.f13924a;
            FragmentActivity activity = locationAlbumSetFragment.getActivity();
            if (activity != null) {
                Context applicationContext = activity.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(bja.class);
                } else {
                    obj = th;
                }
                bja bja = (bja) obj;
                if (bja != null) {
                    try {
                        bja.r8("authorize_location_resolve");
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            vid.e(this.b);
            int i = LocationAlbumSetFragment.H0;
            locationAlbumSetFragment.I4();
        }
    }

    public static final void G4(LocationAlbumSetFragment locationAlbumSetFragment, FloatingTipsView floatingTipsView) {
        int i;
        locationAlbumSetFragment.getClass();
        if (floatingTipsView.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = floatingTipsView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int dimensionPixelSize = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_network_margin_horizontal);
                Context context = floatingTipsView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (ogj.k(context)) {
                    i = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_layout_margin_bottom_height);
                } else {
                    i = floatingTipsView.getResources().getDimensionPixelSize(com.support.snackbar.R$dimen.coui_snack_bar_margin_bottom);
                }
                marginLayoutParams.setMargins(dimensionPixelSize, marginLayoutParams.topMargin, dimensionPixelSize, i);
                floatingTipsView.setLayoutParams(marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        String string;
        if (albumViewData != null) {
            g2("2006002");
            fn0.d("location_album_set_page", albumViewData.getId(), albumViewData.getTitle(), "local_album");
            fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            if (supportedAbilities == null || (string = supportedAbilities.getString(AlbumViewData.SUPPORT_EXTRA_NAMES)) == null) {
                String title = albumViewData.getTitle();
                if (title != null) {
                    H4(albumViewData, CollectionsKt.listOf(title));
                    return;
                }
                return;
            }
            Intrinsics.checkNotNull(string);
            List<String> i3 = w07.i(string);
            if (i3 == null) {
                i3 = CollectionsKt.emptyList();
            }
            if (i3 != null && (!i3.isEmpty())) {
                H4(albumViewData, i3);
            }
        }
    }

    public final void H4(AlbumViewData albumViewData, List<String> list) {
        if (bc3.a()) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            BaseViewModel baseViewModel = this.k0;
            if (baseViewModel != null) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                baseViewModel.loadLocationGalleryIdList(context, list, new c(this, albumViewData));
            }
        }
    }

    public final void I4() {
        this.G0.b(new d(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_location_album_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_location_album_fragment_item_padding_bottom);
        return U3;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_location;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        Bundle bundle2 = new Bundle();
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_location_sorter");
        } else {
            serializable = null;
        }
        bundle2.putSerializable("key_location_sorter", serializable);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            String fue = t1l.j.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            listViewModel.setViewData(new AlbumViewData(fue, 0, "/Location/LocationAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), bundle2);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return R$string.main_floating_location_network_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean Y3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (bVar.e.b()) {
            this.G0.b(new b(this));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String b2() {
        return "authorize_location_resolve";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(LocationAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "location_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i) {
        super.m4(i);
        I4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        I4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        TemplateFragment.a aVar;
        super.r4();
        if (!this.n0 && R3() && (aVar = this.T) != null) {
            aVar.setTitle(getText(R$string.main_city_album_set));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void z2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = mwe.f7357a;
        mwe.f(context, new e(this, context), null);
    }
}
