package com.oplus.gallery.explorepage.label;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.fhb;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.mid;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xmk;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LabelAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/label/LabelAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLabelAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,406:1\n329#2,2:407\n331#2,2:417\n142#3,8:409\n*S KotlinDebug\n*F\n+ 1 LabelAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetFragment\n*L\n111#1:407,2\n111#1:417,2\n113#1:409,8\n*E\n"})
/* loaded from: classes8.dex */
public final class LabelAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int I0;
    public dj0 G0;
    public final oa1<FloatingTipsView> H0;

    /* compiled from: LabelAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ LabelAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LabelAlbumSetFragment labelAlbumSetFragment) {
            super(0);
            this.this$0 = labelAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            LabelAlbumSetFragment labelAlbumSetFragment = this.this$0;
            int i = LabelAlbumSetFragment.I0;
            return Boolean.valueOf(labelAlbumSetFragment.B4());
        }
    }

    /* compiled from: LabelAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ LabelAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(LabelAlbumSetFragment labelAlbumSetFragment) {
            super(0);
            this.this$0 = labelAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            LabelAlbumSetFragment labelAlbumSetFragment = this.this$0;
            int i = LabelAlbumSetFragment.I0;
            return Boolean.valueOf(labelAlbumSetFragment.z4());
        }
    }

    /* compiled from: LabelAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<FloatingTipsView> {
        final /* synthetic */ LabelAlbumSetFragment this$0;

        /* compiled from: LabelAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
            final /* synthetic */ LabelAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(LabelAlbumSetFragment labelAlbumSetFragment) {
                super(1);
                this.this$0 = labelAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
                invoke(clickType);
                return Unit.INSTANCE;
            }

            public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
                Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
                LabelAlbumSetFragment labelAlbumSetFragment = this.this$0;
                int i = LabelAlbumSetFragment.I0;
                labelAlbumSetFragment.I4();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(LabelAlbumSetFragment labelAlbumSetFragment) {
            super(0);
            this.this$0 = labelAlbumSetFragment;
        }

        public static final void invoke$lambda$1$lambda$0(LabelAlbumSetFragment labelAlbumSetFragment, FloatingTipsView floatingTipsView) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(labelAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(floatingTipsView, "$this_apply");
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            View view = labelAlbumSetFragment.getView();
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.addView(floatingTipsView, layoutParams);
            }
            LabelAlbumSetFragment.G4(labelAlbumSetFragment, floatingTipsView);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FloatingTipsView invoke() {
            NetworkFloatingViewHelper.TipsType tipsType = NetworkFloatingViewHelper.TipsType.LABEL;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FloatingTipsView a2 = NetworkFloatingViewHelper.a(tipsType, requireContext, new a(this.this$0));
            LabelAlbumSetFragment labelAlbumSetFragment = this.this$0;
            View view = labelAlbumSetFragment.getView();
            if (view != null) {
                view.post(new xmk(2, labelAlbumSetFragment, a2));
            }
            return a2;
        }
    }

    /* compiled from: LabelAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ LabelAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(LabelAlbumSetFragment labelAlbumSetFragment) {
            super(1);
            this.this$0 = labelAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "it");
            LabelAlbumSetFragment.G4(this.this$0, floatingTipsView);
        }
    }

    /* compiled from: LabelAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ LabelAlbumSetFragment this$0;

        /* compiled from: LabelAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.label.LabelAlbumSetFragment$refreshNetworkFloatingView$1$1", f = "LabelAlbumSetFragment.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ LabelAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(LabelAlbumSetFragment labelAlbumSetFragment, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = labelAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LabelAlbumSetFragment labelAlbumSetFragment = this.this$0;
                    this.label = 1;
                    int i2 = LabelAlbumSetFragment.I0;
                    labelAlbumSetFragment.getClass();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    if (!r8j.b(context, null, "need_show_labalbum_network_tip", true) || vid.d()) {
                        obj2 = Boxing.boxBoolean(false);
                    } else {
                        obj2 = labelAlbumSetFragment.m2(labelAlbumSetFragment.b2(), this);
                    }
                    obj = obj2;
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }

            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(LabelAlbumSetFragment labelAlbumSetFragment) {
            super(1);
            this.this$0 = labelAlbumSetFragment;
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

    /* compiled from: LabelAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nLabelAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetFragment$showPrivacyDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,406:1\n29#2:407\n81#3:408\n*S KotlinDebug\n*F\n+ 1 LabelAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetFragment$showPrivacyDialog$1\n*L\n347#1:407\n347#1:408\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f implements mwe.c {

        /* renamed from: a */
        public final /* synthetic */ LabelAlbumSetFragment f13922a;
        public final /* synthetic */ Context b;

        public f(LabelAlbumSetFragment labelAlbumSetFragment, Context context) {
            this.f13922a = labelAlbumSetFragment;
            this.b = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.oplus.aiunit.vision.mwe.c
        public final void b() {
            GalleryApplication galleryApplication;
            Object obj;
            LabelAlbumSetFragment labelAlbumSetFragment = this.f13922a;
            FragmentActivity activity = labelAlbumSetFragment.getActivity();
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
                        bja.r8("authorize_request_server_update_and_download");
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
            int i = LabelAlbumSetFragment.I0;
            labelAlbumSetFragment.I4();
        }
    }

    public LabelAlbumSetFragment() {
        dj0 dj0;
        int S2 = S2();
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.G0 = dj0;
        this.H0 = new oa1<>(LifecycleOwnerKt.getLifecycleScope(this), null, false, new c(this), 6);
    }

    public static final void G4(LabelAlbumSetFragment labelAlbumSetFragment, FloatingTipsView floatingTipsView) {
        int i;
        labelAlbumSetFragment.getClass();
        if (floatingTipsView.getLayoutParams() == null) {
            kg8.o("LabelAlbumSetFragment", "updateFloatingTipsMargin layoutParams is null return", null);
            return;
        }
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

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        H4(true);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        Object obj;
        View view2;
        View rootView;
        Bitmap bitmap = null;
        kg8.e("LabelAlbumSetFragment", "onItemClick: viewData = viewData", null);
        if (albumViewData != null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                kg8.K("LabelAlbumSetFragment", "onItemClick , context is null", null);
                return;
            }
            Intrinsics.checkNotNull(activity);
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            fn0.d(g2("2006002"), albumViewData.getId(), albumViewData.getTitle(), "label_album");
            fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
            if (albumViewData.getTitle() != null) {
                int i3 = -1;
                try {
                    Result.Companion companion = Result.Companion;
                    String e2 = jyl.e(albumViewData.getId());
                    if (e2 != null) {
                        Intrinsics.checkNotNull(e2);
                        i3 = Integer.parseInt(e2);
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.o("LabelAlbumSetFragment", "onItemClick id=" + albumViewData.getId() + " error: ", r0);
                }
                w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
                int[] iArr = new int[2];
                if (!(!i2() || (view2 = getView()) == null || (rootView = view2.getRootView()) == null)) {
                    rootView.getLocationOnScreen(iArr);
                }
                View H = O3().H(i);
                float c2 = this.G0.c(activity);
                pkh pkh = new pkh("router://main/time_node_fragment");
                int[] iArr2 = thj.n;
                Bundle a2 = yn.a("ALBUM_NAVIGATION_TRACK_PAGE_ID", "label_album");
                a2.putString("key_label_name", albumViewData.getTitle());
                a2.putInt("key_label_id", i3);
                if (H != null) {
                    SlotView slotView = (SlotView) H.findViewById(R$id.base_album_set_item);
                    TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(H, iArr, 0.0f, false, 12, null);
                    float D = s58.D(slotView, c2);
                    if (slotView != null) {
                        bitmap = zln.e(slotView, 0, 3);
                    }
                    s58.L(a2, triggerViewRectGetter, D, bitmap);
                }
                TimeNodeFragment timeNodeFragment = (TimeNodeFragment) BaseFragment.D2(this, null, 0, pkh, null, null, a2, iArr2, 27);
                if (timeNodeFragment != null) {
                    albumViewData.setModelType("/Local/TimelineAlbum");
                    timeNodeFragment.L4(albumViewData);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, this.k0, new a(this), new b(this), 0, 32)));
        }
        return arrayList;
    }

    public final void H4(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        GalleryGridLayoutManager galleryGridLayoutManager;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        jlb U3 = U3(requireContext);
        Intrinsics.checkNotNullParameter(U3, "<set-?>");
        this.i0 = U3;
        RecyclerView recyclerView = this.j0;
        l99 l99 = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GalleryGridLayoutManager) {
            galleryGridLayoutManager = (GalleryGridLayoutManager) layoutManager;
        } else {
            galleryGridLayoutManager = null;
        }
        if (galleryGridLayoutManager != null) {
            jlb K3 = K3();
            if (K3 instanceof l99) {
                l99 = (l99) K3;
            }
            if (l99 != null) {
                jlb K32 = K3();
                Intrinsics.checkNotNull(K32, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
                l99.i = ((l99) K32).i;
            }
            D4();
            B3();
            galleryGridLayoutManager.setSpanCount(K3().c);
        }
        BaseListAdapter<AlbumViewData> O3 = O3();
        if (z) {
            O3.notifyItemRangeChanged(0, O3.getItemCount());
        } else {
            O3.notifyDataSetChanged();
        }
    }

    public final void I4() {
        this.H0.b(new e(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        fma Z2;
        int i = 0;
        if (g3() && (Z2 = Z2()) != null && hma.h(Z2) && hma.i(Z2)) {
            i = hma.f(Z2);
        }
        return k().f14055a.f14056a.intValue() - i;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        dj0 dj0;
        Intrinsics.checkNotNullParameter(context, "context");
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.G0 = dj0;
        l99.a aVar = new l99.a();
        aVar.f(S2());
        aVar.d = context.getResources().getDimensionPixelOffset(R$dimen.card_album_recyclerView_edge);
        aVar.e(this.G0.e(context));
        aVar.g(this.G0.f());
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_bottom_gap);
        return a2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$drawable.albumsetpage_label_empty_status;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            String fue = t1l.n.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData(fue, 0, "/Label/LabelAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final String W2() {
        return "drawable";
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return R$string.smart_classify_empty_state_desc;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_intelligent_categorization_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean Y3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        LabelAlbumSetViewModel labelAlbumSetViewModel;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (bVar.f14055a.b() && !c4()) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof LabelAlbumSetViewModel) {
                labelAlbumSetViewModel = (LabelAlbumSetViewModel) androidViewModel;
            } else {
                labelAlbumSetViewModel = null;
            }
            if (labelAlbumSetViewModel != null) {
                if (StyleData.getFloat$default(labelAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE), StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null) == this.G0.c(labelAlbumSetViewModel.getContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (!(!z)) {
                    labelAlbumSetViewModel = null;
                }
                if (labelAlbumSetViewModel != null) {
                    l4(labelAlbumSetViewModel);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(labelAlbumSetViewModel), labelAlbumSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new fhb(labelAlbumSetViewModel, null), 2, null);
                }
            }
        }
        if (bVar.e.b()) {
            this.H0.b(new d(this));
            H4(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String b2() {
        return "authorize_request_server_update_and_download";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(LabelAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        if (Intrinsics.areEqual(str, "2006002")) {
            return "intelligence_album_set_page";
        }
        return "label_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.G0.c(context)));
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Float.valueOf(getResources().getDimension(R$dimen.label_album_set_item_cover_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(R$dimen.label_album_set_item_cover_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.label_album_set_frame_stroke_color)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        }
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
            aVar.setTitle(getText(R$string.label_group_title));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void z2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = mwe.f7357a;
        mwe.d(context, new f(this, context), null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }
}
