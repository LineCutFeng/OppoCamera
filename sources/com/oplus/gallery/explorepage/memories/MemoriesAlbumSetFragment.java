package com.oplus.gallery.explorepage.memories;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.ftc;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.itc;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mid;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.o5c;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wve;
import com.oplus.aiunit.vision.xve;
import com.oplus.aiunit.vision.xw2;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.appcompat.R$drawable;
import com.support.dialog.R$style;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: MemoriesAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/memories/MemoriesAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMemoriesAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,646:1\n329#2,2:647\n331#2,2:657\n142#3,8:649\n1#4:659\n*S KotlinDebug\n*F\n+ 1 MemoriesAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesAlbumSetFragment\n*L\n143#1:647,2\n143#1:657,2\n145#1:649,8\n*E\n"})
/* loaded from: classes8.dex */
public final class MemoriesAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int L0;
    public final Lazy G0 = LazyKt.lazy(new a(this));
    public final String H0 = "memories_album_set_fragment";
    public final Lazy I0 = LazyKt.lazy(new k(this));
    public final oa1<FloatingTipsView> J0 = new oa1<>(LifecycleOwnerKt.getLifecycleScope(this), null, false, new d(this), 6);
    public gxc.a K0;

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<C0758a> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* compiled from: MemoriesAlbumSetFragment.kt */
        /* renamed from: com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment$a$a */
        /* loaded from: classes8.dex */
        public static final class C0758a extends BaseListFragment.b<AlbumViewData> {
            public final /* synthetic */ MemoriesAlbumSetFragment d;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0758a(MemoriesAlbumSetFragment memoriesAlbumSetFragment, BaseListAdapter<AlbumViewData> baseListAdapter) {
                super(baseListAdapter);
                this.d = memoriesAlbumSetFragment;
            }

            @Override // com.oplus.aiunit.vision.mj5, com.oplus.aiunit.vision.c6n
            public final void onInserted(int i, int i2) {
                RecyclerView recyclerView;
                super.onInserted(i, i2);
                if (i == 0 && this.c.h.b(0) && (recyclerView = this.d.j0) != null) {
                    recyclerView.scrollToPosition(0);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(0);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0758a invoke() {
            return new C0758a(this.this$0, this.this$0.O3());
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(0);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.this$0;
            int i = MemoriesAlbumSetFragment.L0;
            return Boolean.valueOf(memoriesAlbumSetFragment.B4());
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(0);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.this$0;
            int i = MemoriesAlbumSetFragment.L0;
            return Boolean.valueOf(memoriesAlbumSetFragment.z4());
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<FloatingTipsView> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* compiled from: MemoriesAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
            final /* synthetic */ MemoriesAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
                super(1);
                this.this$0 = memoriesAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
                invoke(clickType);
                return Unit.INSTANCE;
            }

            public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
                Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
                MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.this$0;
                int i = MemoriesAlbumSetFragment.L0;
                memoriesAlbumSetFragment.J4();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(0);
            this.this$0 = memoriesAlbumSetFragment;
        }

        public static final void invoke$lambda$1$lambda$0(MemoriesAlbumSetFragment memoriesAlbumSetFragment, FloatingTipsView floatingTipsView) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(memoriesAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(floatingTipsView, "$this_apply");
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            View view = memoriesAlbumSetFragment.getView();
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.addView(floatingTipsView, layoutParams);
            }
            MemoriesAlbumSetFragment.G4(memoriesAlbumSetFragment, floatingTipsView);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FloatingTipsView invoke() {
            NetworkFloatingViewHelper.TipsType tipsType = NetworkFloatingViewHelper.TipsType.MEMORIES;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FloatingTipsView a2 = NetworkFloatingViewHelper.a(tipsType, requireContext, new a(this.this$0));
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.this$0;
            View view = memoriesAlbumSetFragment.getView();
            if (view != null) {
                view.post(new xw2(2, memoriesAlbumSetFragment, a2));
            }
            return a2;
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(1);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "it");
            MemoriesAlbumSetFragment.G4(this.this$0, floatingTipsView);
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(1);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            gxc.a aVar = this.this$0.K0;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h implements uim.a {

        /* renamed from: a */
        public final /* synthetic */ uim f13926a;
        public final /* synthetic */ MemoriesAlbumSetFragment b;

        public h(uim uim, MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            this.f13926a = uim;
            this.b = memoriesAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            int i = 0;
            this.f13926a.b = false;
            int i2 = R$string.base_title_select_image;
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.b;
            ListViewModel<Data, TViewData> listViewModel = memoriesAlbumSetFragment.k0;
            if (listViewModel != 0) {
                i = listViewModel.getSelectedItemCount();
            }
            memoriesAlbumSetFragment.F4(i2, i);
            memoriesAlbumSetFragment.J4();
            FragmentActivity activity = memoriesAlbumSetFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i implements uim.a {

        /* renamed from: a */
        public final /* synthetic */ uim f13927a;
        public final /* synthetic */ MemoriesAlbumSetFragment b;

        public i(uim uim, MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            this.f13927a = uim;
            this.b = memoriesAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            this.f13927a.b = true;
            int i = MemoriesAlbumSetFragment.L0;
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.b;
            COUIToolbar cOUIToolbar = memoriesAlbumSetFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(memoriesAlbumSetFragment.getString(R$string.main_album_group_recommend_memories_title));
            }
            FragmentActivity activity = memoriesAlbumSetFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(2);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(str, "result");
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            if (listViewModel != 0) {
                listViewModel.setReleaseInvisibleViewDataWhenPause(true);
            }
            if (Intrinsics.areEqual(str, "result_success") && (recyclerView = this.this$0.j0) != null) {
                recyclerView.scrollToPosition(0);
            }
            fn0.c(String.valueOf(map != null ? map.get("album_name") : null), String.valueOf(map != null ? map.get("create_memory_image_count") : null), null, null, null, null, "9001", "create_memory", null, 828);
            this.this$0.K0 = null;
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(0);
            this.this$0 = memoriesAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_memories_album_set_recyclerview_padding_bottom));
        }
    }

    /* compiled from: MemoriesAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ MemoriesAlbumSetFragment this$0;

        /* compiled from: MemoriesAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment$refreshNetworkFloatingView$1$1", f = "MemoriesAlbumSetFragment.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ MemoriesAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemoriesAlbumSetFragment memoriesAlbumSetFragment, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = memoriesAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:23:0x0052 A[RETURN] */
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
                    goto L_0x0053
                L_0x000f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r6)
                    com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment r6 = r5.this$0
                    r5.label = r2
                    int r1 = com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment.L0
                    boolean r1 = r6.n0
                    if (r1 != 0) goto L_0x004a
                    boolean r1 = com.oplus.aiunit.vision.ps7.h()
                    if (r1 == 0) goto L_0x004a
                    android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                    r3 = 0
                    if (r1 == 0) goto L_0x0030
                    goto L_0x0036
                L_0x0030:
                    java.lang.String r1 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r3
                L_0x0036:
                    java.lang.String r4 = "need_show_memalbum_network_tip"
                    boolean r1 = com.oplus.aiunit.vision.r8j.b(r1, r3, r4, r2)
                    if (r1 == 0) goto L_0x004a
                    boolean r1 = com.oplus.aiunit.vision.vid.d()
                    if (r1 != 0) goto L_0x004a
                    java.lang.Object r5 = com.oplus.gallery.basebiz.uikit.fragment.BaseFragment.n2(r6, r5)
                    goto L_0x004f
                L_0x004a:
                    r5 = 0
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                L_0x004f:
                    r6 = r5
                    if (r6 != r0) goto L_0x0053
                    return r0
                L_0x0053:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment.l.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(MemoriesAlbumSetFragment memoriesAlbumSetFragment) {
            super(1);
            this.this$0 = memoriesAlbumSetFragment;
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

    /* compiled from: MemoriesAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nMemoriesAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesAlbumSetFragment$showPrivacyDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,646:1\n29#2:647\n81#3:648\n*S KotlinDebug\n*F\n+ 1 MemoriesAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/memories/MemoriesAlbumSetFragment$showPrivacyDialog$1\n*L\n631#1:647\n631#1:648\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class m implements mwe.c {

        /* renamed from: a */
        public final /* synthetic */ MemoriesAlbumSetFragment f13928a;
        public final /* synthetic */ Context b;

        public m(MemoriesAlbumSetFragment memoriesAlbumSetFragment, Context context) {
            this.f13928a = memoriesAlbumSetFragment;
            this.b = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.oplus.aiunit.vision.mwe.c
        public final void b() {
            GalleryApplication galleryApplication;
            Object obj;
            MemoriesAlbumSetFragment memoriesAlbumSetFragment = this.f13928a;
            FragmentActivity activity = memoriesAlbumSetFragment.getActivity();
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
                        bja.r8("authorize_get_usual_location");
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
            int i = MemoriesAlbumSetFragment.L0;
            memoriesAlbumSetFragment.J4();
        }
    }

    public static final void G4(MemoriesAlbumSetFragment memoriesAlbumSetFragment, FloatingTipsView floatingTipsView) {
        int i2;
        memoriesAlbumSetFragment.getClass();
        if (floatingTipsView.getLayoutParams() == null) {
            kg8.o("MemoriesAlbumSetFragment", "updateFloatingTipsMargin layoutParams is null return", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = floatingTipsView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int dimensionPixelSize = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_network_margin_horizontal);
            Context context = floatingTipsView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ogj.k(context)) {
                i2 = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_layout_margin_bottom_height);
            } else {
                i2 = floatingTipsView.getResources().getDimensionPixelSize(com.support.snackbar.R$dimen.coui_snack_bar_margin_bottom);
            }
            marginLayoutParams.setMargins(dimensionPixelSize, marginLayoutParams.topMargin, dimensionPixelSize, i2);
            floatingTipsView.setLayoutParams(marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        I4(true);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i2, MotionEvent motionEvent) {
        return this.n0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        Integer num;
        int i4;
        View view2;
        View rootView;
        ListViewModel<Data, TViewData> listViewModel;
        if (!this.n0) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
            if (albumViewData != null) {
                g2("2006002");
                fn0.d("memory_album_set_page", albumViewData.getId(), albumViewData.getTitle(), "memory_album");
                String valueOf = String.valueOf(albumViewData.getTotalCount());
                String title = albumViewData.getTitle();
                Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                COUICardView cOUICardView = null;
                if (supportedAbilities != null) {
                    num = Integer.valueOf(supportedAbilities.getInt("memoryType", 0));
                } else {
                    num = null;
                }
                fn0.c(null, null, title, null, null, null, String.valueOf(num), null, valueOf, 699);
                int[] iArr = new int[2];
                if (!(!i2() || (view2 = getView()) == null || (rootView = view2.getRootView()) == null)) {
                    rootView.getLocationOnScreen(iArr);
                }
                View H = O3().H(i2);
                pkh pkh = new pkh("router://main/memories_detail_fragment");
                int[] iArr2 = thj.n;
                Bundle bundle = new Bundle();
                bundle.putParcelable("albumViewData.key", albumViewData);
                if (H instanceof COUICardView) {
                    cOUICardView = (COUICardView) H;
                }
                if (cOUICardView != null) {
                    TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(cOUICardView, iArr, 0.0f, false, 12, null);
                    float radius = cOUICardView.getRadius();
                    Context context = getContext();
                    Intrinsics.checkNotNullParameter(cOUICardView, "view");
                    int attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorCardBackground);
                    if (s58.F()) {
                        i4 = COUIContextUtil.getColor(context, R$color.coui_color_background_with_card_dark);
                    } else {
                        i4 = 0;
                    }
                    s58.L(bundle, triggerViewRectGetter, radius, zln.f(cOUICardView, attrColor, i4, false, 4));
                }
                MemoriesDetailsFragment memoriesDetailsFragment = (MemoriesDetailsFragment) BaseFragment.D2(this, null, 0, pkh, null, null, bundle, iArr2, 27);
            }
        } else if (albumViewData != null && (listViewModel = this.k0) != 0) {
            listViewModel.toggleItemSelection(albumViewData.getPosition());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new itc(context, this.k0, new b(this), new c(this))));
        }
        return arrayList;
    }

    public final int H4() {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), S2())) {
            return getResources().getInteger(R$integer.main_memories_list_column_normal);
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), S2())) {
            return getResources().getInteger(R$integer.main_memories_list_column_medium);
        }
        if (COUIResponsiveUtils.isLargeScreen(getContext(), S2())) {
            return getResources().getInteger(R$integer.main_memories_list_column_large);
        }
        return getResources().getInteger(R$integer.main_memories_list_column_normal);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListFragment.b<AlbumViewData> I3() {
        return (BaseListFragment.b) this.G0.getValue();
    }

    public final void I4(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        GalleryGridLayoutManager galleryGridLayoutManager;
        int H4 = H4();
        l99.a aVar = new l99.a();
        aVar.f(k().f14055a.f14056a.intValue());
        aVar.d = (int) getResources().getDimension(R$dimen.base_memories_album_set_fragment_item_view_horizontal_page_margin);
        Resources resources = getResources();
        int i2 = R$dimen.base_memories_album_set_fragment_item_view_horizontal_gap;
        aVar.e((int) resources.getDimension(i2));
        aVar.g(H4);
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = 0.0f;
        rectF.bottom = getResources().getDimension(i2);
        Intrinsics.checkNotNullParameter(a2, "<set-?>");
        this.i0 = a2;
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

    public final void J4() {
        this.J0.b(new l(this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.main_selection_memories;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        return ((Number) this.I0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        fma Z2;
        int i2 = 0;
        if (g3() && (Z2 = Z2()) != null && hma.h(Z2) && hma.i(Z2)) {
            i2 = hma.f(Z2);
        }
        return k().f14055a.f14056a.intValue() - i2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        aVar.f((int) ((float) k().f14055a.f14056a.intValue()));
        aVar.d = (int) context.getResources().getDimension(R$dimen.base_memories_album_set_fragment_item_view_horizontal_page_margin);
        Resources resources = context.getResources();
        int i2 = R$dimen.base_memories_album_set_fragment_item_view_horizontal_gap;
        aVar.e((int) resources.getDimension(i2));
        aVar.g(H4());
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = 0.0f;
        rectF.bottom = context.getResources().getDimension(i2);
        return a2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.albumsetpage_memories_empty_status;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            String fue = t1l.k.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData(fue, 0, "/Memories/MemoriesAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (listViewModel2 != 0) {
            listViewModel2.setReleaseInvisibleViewDataWhenPause(true);
        }
        this.E0 = true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return R$string.wonderful_memory_empty_state_desc;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        k3(R2());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_wonderful_memories_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (bVar.f14055a.b()) {
            I4(false);
        }
        if (bVar.e.b()) {
            this.J0.b(new e(this));
        }
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new f(this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String b2() {
        return "authorize_get_usual_location";
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(MemoriesAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            h hVar = new h(a3, this);
            Intrinsics.checkNotNullParameter(hVar, "toolbarAnimationListener");
            a3.f10829a = hVar;
            a3.b();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "memory_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        Menu menu;
        MenuItem findItem;
        super.g4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            i iVar = new i(a3, this);
            Intrinsics.checkNotNullParameter(iVar, "toolbarAnimationListener");
            a3.f10829a = iVar;
            a3.b();
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null || (findItem = menu.findItem(R$id.action_delete)) == null)) {
            Intrinsics.checkNotNull(findItem);
            if (findItem.isEnabled()) {
                findItem.setEnabled(false);
            }
        }
        J4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        BottomMenuHelper bottomMenuHelper;
        String str;
        Resources resources;
        nrj nrj;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        if (menuItem.getItemId() == R$id.action_delete && (bottomMenuHelper = this.D0) != null) {
            String str2 = this.H0;
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                str = listViewModel.getTrackPath();
            } else {
                str = null;
            }
            g2("2006002");
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str2, str, null, null, "memory_album_set_page", 12, null);
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment.g
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                    invoke((List<fue>) list, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<fue> list, int i2) {
                    int i3 = MemoriesAlbumSetFragment.L0;
                    ((MemoriesAlbumSetFragment) this.receiver).i4(i2, list);
                }
            });
            Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
            WeakReference<BaseActivity> weakReference = bottomMenuHelper.f13559a;
            if (weakReference == null || (baseActivity2 = weakReference.get()) == null) {
                resources = null;
            } else {
                resources = baseActivity2.getResources();
            }
            if (resources == null) {
                StringBuilder sb = new StringBuilder("doRecycleMemoryAlbumAction: Activity get is ");
                if (weakReference != null) {
                    baseActivity = weakReference.get();
                } else {
                    baseActivity = null;
                }
                sb.append(baseActivity);
                kg8.l("BottomMenuHelper", 3, sb.toString(), null);
                return;
            }
            WeakReference<nrj> weakReference2 = bottomMenuHelper.b;
            if (weakReference2 != null && (nrj = weakReference2.get()) != null) {
                nrj.submitSelection(new com.oplus.gallery.business_lib.helper.m(bottomMenuHelper, resources, trackCallerEntry, lifecycleCallbackWrapper));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i2) {
        boolean z;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            RecyclerView recyclerView = null;
            if (!Q2.a()) {
                Q2 = null;
            }
            if (Q2 != null) {
                if (i2 > 0) {
                    i2 += T2();
                }
                RecyclerView recyclerView2 = this.j0;
                if (recyclerView2 != null) {
                    if (i2 != recyclerView2.getPaddingBottom()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        recyclerView = recyclerView2;
                    }
                    if (recyclerView != null) {
                        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        CharSequence charSequence;
        Menu menu;
        MenuItem findItem;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            BottomNavigationView Q2 = Q2();
            if (!(Q2 == null || (menu = Q2.getMenu()) == null || (findItem = menu.findItem(R$id.action_delete)) == null)) {
                Intrinsics.checkNotNull(findItem);
                if (findItem.isEnabled() && selectedItemCount < 1) {
                    findItem.setEnabled(false);
                } else if (!findItem.isEnabled() && selectedItemCount >= 1) {
                    findItem.setEnabled(true);
                }
            }
            String string = getString(R$string.main_album_group_recommend_memories_title);
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                charSequence = cOUIToolbar.getTitle();
            } else {
                charSequence = null;
            }
            if (!Intrinsics.areEqual(string, charSequence)) {
                F4(R$string.base_title_select_image, selectedItemCount);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            int i2 = K3().h;
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(i2)));
            styleData.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(i2));
            Resources resources = getResources();
            int i3 = R$dimen.main_memories_album_item_cover_image_corner_radius;
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(resources.getDimension(i3)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            Resources resources2 = getResources();
            int i4 = com.oplus.gallery.basebiz.R$color.common_transparent;
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(resources2.getColor(i4, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getColor(getContext(), i4)));
            StyleData copy = styleData.copy();
            copy.put(StyleData.KEY_THUMB_LAYOUT_VERTICAL_GAP_BETWEEN_CHILD, Float.valueOf(context.getResources().getDimension(R$dimen.memories_album_set_fragment_item_child_vertical_gap)));
            copy.put(StyleData.KEY_THUMB_LAYOUT_HORIZONTAL_GAP_BETWEEN_CHILD, Float.valueOf(context.getResources().getDimension(R$dimen.memories_album_set_fragment_item_child_horizontal_gap)));
            copy.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(i2));
            copy.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(i2 / 2));
            copy.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(i4, null)));
            StyleData copy2 = styleData.copy();
            copy2.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(0)));
            copy2.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(i3)));
            copy2.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(com.oplus.gallery.basebiz.R$color.memories_album_set_sub_drawable_frame_stroke_color, null)));
            Unit unit = Unit.INSTANCE;
            copy.put(StyleData.KEY_SUB_STYLE, copy2);
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
            listViewModel.addStyle(StyleType.TYPE_MEMORIES_THUMB_STYLE, copy);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i2) {
        super.m4(i2);
        J4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        ActionBar supportActionBar2;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.clearMenu();
            }
            AppCompatActivity appCompatActivity2 = null;
            COUITextView cOUITextView = null;
            if (this.n0) {
                COUIToolbar cOUIToolbar2 = this.F;
                if (cOUIToolbar2 != null) {
                    cOUIToolbar2.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
                menuInflater.inflate(R$menu.base_opt_album_cancel, menu);
                MenuItem findItem = menu.findItem(R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof COUITextView) {
                        cOUITextView = (COUITextView) actionView;
                    }
                    if (cOUITextView != null) {
                        cOUITextView.setOnClickListener(new ftc(0, this, findItem));
                        return;
                    }
                    return;
                }
                return;
            }
            TemplateFragment.t3(this, true);
            COUIToolbar cOUIToolbar3 = this.F;
            if (cOUIToolbar3 != null) {
                cOUIToolbar3.setIsTitleCenterStyle(false);
            }
            menuInflater.inflate(R$menu.main_opt_memories_album_set, menu);
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            } else {
                appCompatActivity = null;
            }
            if (!(appCompatActivity == null || (supportActionBar2 = appCompatActivity.getSupportActionBar()) == null)) {
                supportActionBar2.setHomeAsUpIndicator(R$drawable.coui_back_arrow);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 instanceof AppCompatActivity) {
                appCompatActivity2 = (AppCompatActivity) activity2;
            }
            if (appCompatActivity2 != null && (supportActionBar = appCompatActivity2.getSupportActionBar()) != null) {
                supportActionBar.setHomeActionContentDescription(R$string.base_description_home_as_up);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.K0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_create_memories) {
            if (!bc3.a()) {
                return true;
            }
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                listViewModel.setReleaseInvisibleViewDataWhenPause(false);
            }
            this.K0 = new gxc.a();
            o5c o5c = new o5c();
            Intrinsics.checkNotNullParameter(this, "fragment");
            o5c.d = new WeakReference<>(this);
            o5c.c(this.K0);
            String str2 = this.H0;
            ListViewModel<Data, TViewData> listViewModel2 = this.k0;
            if (listViewModel2 != 0) {
                str = listViewModel2.getTrackPath();
            } else {
                str = null;
            }
            o5c.f8198a = new TrackCallerEntry(str2, str, null, null, null, 28, null);
            jxc.f(9, o5c.a(), new j(this), 8);
        } else if (itemId == R$id.memories_album_fragment_edit) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        if (isResumed()) {
            MenuItem findItem = menu.findItem(R$id.action_create_memories);
            if (findItem != null) {
                findItem.setVisible(!this.n0);
            }
            MenuItem findItem2 = menu.findItem(R$id.memories_album_fragment_edit);
            if (findItem2 != null) {
                findItem2.setVisible(!this.n0);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        J4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        c2().h(new BaseFragment.a());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        TemplateFragment.a aVar;
        super.r4();
        if (!this.n0 && R3() && (aVar = this.T) != null) {
            aVar.setTitle(getText(R$string.main_album_group_recommend_memories_title));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void z2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = mwe.f7357a;
        m mVar = new m(this, context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_get_usual_location_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = mwe.a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(mwe.f7357a).setPositiveButton(mwe.b, (DialogInterface.OnClickListener) new wve(mVar, 0)).setNegativeButton(mwe.c, (DialogInterface.OnClickListener) new xve(null, 0)).show(), "show(...)");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }
}
