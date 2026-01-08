package com.oplus.gallery.explorepage.person;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jxe;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kxe;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.lxe;
import com.oplus.aiunit.vision.mid;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.mxe;
import com.oplus.aiunit.vision.nxe;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pxe;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.v1l;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.person.PersonAlbumSetFragment;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PersonAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/person/PersonAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,616:1\n329#2,2:617\n331#2,2:627\n142#3,8:619\n1#4:629\n29#5:630\n29#5:632\n81#6:631\n81#6:633\n*S KotlinDebug\n*F\n+ 1 PersonAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/person/PersonAlbumSetFragment\n*L\n111#1:617,2\n111#1:627,2\n113#1:619,8\n537#1:630\n610#1:632\n537#1:631\n610#1:633\n*E\n"})
/* loaded from: classes8.dex */
public class PersonAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int K0;
    public final String G0 = "person_album_set_fragment";
    public final oa1<FloatingTipsView> H0 = new oa1<>(LifecycleOwnerKt.getLifecycleScope(this), null, false, new e(this), 6);
    public boolean I0 = true;
    public PersonAlbumSetAdapter<AlbumViewData> J0;

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonAlbumSetFragment personAlbumSetFragment) {
            super(0);
            this.this$0 = personAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
            int i = PersonAlbumSetFragment.K0;
            return Boolean.valueOf(personAlbumSetFragment.B4());
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonAlbumSetFragment personAlbumSetFragment) {
            super(0);
            this.this$0 = personAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
            int i = PersonAlbumSetFragment.K0;
            return Boolean.valueOf(personAlbumSetFragment.z4());
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonAlbumSetFragment personAlbumSetFragment) {
            super(0);
            this.this$0 = personAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
            int i = PersonAlbumSetFragment.K0;
            return Boolean.valueOf(personAlbumSetFragment.B4());
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonAlbumSetFragment personAlbumSetFragment) {
            super(0);
            this.this$0 = personAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
            int i = PersonAlbumSetFragment.K0;
            return Boolean.valueOf(personAlbumSetFragment.z4());
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<FloatingTipsView> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* compiled from: PersonAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
            final /* synthetic */ PersonAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonAlbumSetFragment personAlbumSetFragment) {
                super(1);
                this.this$0 = personAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
                invoke(clickType);
                return Unit.INSTANCE;
            }

            public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
                Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
                PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
                int i = PersonAlbumSetFragment.K0;
                personAlbumSetFragment.M4();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PersonAlbumSetFragment personAlbumSetFragment) {
            super(0);
            this.this$0 = personAlbumSetFragment;
        }

        public static final void invoke$lambda$1$lambda$0(PersonAlbumSetFragment personAlbumSetFragment, FloatingTipsView floatingTipsView) {
            boolean z;
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(personAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(floatingTipsView, "$this_apply");
            if (personAlbumSetFragment.getActivity() != null) {
                FragmentActivity activity = personAlbumSetFragment.getActivity();
                boolean z2 = true;
                if (activity == null || !activity.isDestroyed()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    FragmentActivity activity2 = personAlbumSetFragment.getActivity();
                    if (activity2 == null || !activity2.isFinishing()) {
                        z2 = false;
                    }
                    if (!z2) {
                        CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 81;
                        View view = personAlbumSetFragment.getView();
                        if (view instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view;
                        } else {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            viewGroup.addView(floatingTipsView, layoutParams);
                        }
                        PersonAlbumSetFragment.I4(personAlbumSetFragment, floatingTipsView);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final FloatingTipsView invoke() {
            NetworkFloatingViewHelper.TipsType tipsType = NetworkFloatingViewHelper.TipsType.PERSON;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FloatingTipsView a2 = NetworkFloatingViewHelper.a(tipsType, requireContext, new a(this.this$0));
            PersonAlbumSetFragment personAlbumSetFragment = this.this$0;
            View view = personAlbumSetFragment.getView();
            if (view != null) {
                view.post(new kxe(0, personAlbumSetFragment, a2));
            }
            return a2;
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PersonAlbumSetFragment personAlbumSetFragment) {
            super(1);
            this.this$0 = personAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "it");
            PersonAlbumSetFragment.I4(this.this$0, floatingTipsView);
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k implements uim.a {

        /* renamed from: a */
        public final /* synthetic */ PersonAlbumSetFragment f13933a;

        public k(PersonAlbumSetFragment personAlbumSetFragment) {
            this.f13933a = personAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            PersonAlbumSetFragment.G4(this.f13933a, true);
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l implements uim.a {

        /* renamed from: a */
        public final /* synthetic */ PersonAlbumSetFragment f13934a;

        public l(PersonAlbumSetFragment personAlbumSetFragment) {
            this.f13934a = personAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            PersonAlbumSetFragment.G4(this.f13934a, false);
        }
    }

    /* compiled from: PersonAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ PersonAlbumSetFragment this$0;

        /* compiled from: PersonAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.person.PersonAlbumSetFragment$refreshNetworkFloatingView$1$1", f = "PersonAlbumSetFragment.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ PersonAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonAlbumSetFragment personAlbumSetFragment, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = personAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:21:0x004e A[RETURN] */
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
                    goto L_0x004f
                L_0x000f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r6)
                    com.oplus.gallery.explorepage.person.PersonAlbumSetFragment r6 = r5.this$0
                    r5.label = r2
                    int r1 = com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.K0
                    boolean r1 = r6.n0
                    if (r1 != 0) goto L_0x0046
                    android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                    r3 = 0
                    if (r1 == 0) goto L_0x002a
                    goto L_0x0030
                L_0x002a:
                    java.lang.String r1 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r3
                L_0x0030:
                    java.lang.String r4 = "need_show_peralbum_network_tip"
                    boolean r1 = com.oplus.aiunit.vision.r8j.b(r1, r3, r4, r2)
                    if (r1 == 0) goto L_0x0046
                    boolean r1 = com.oplus.aiunit.vision.vid.d()
                    if (r1 != 0) goto L_0x0046
                    java.lang.String r1 = "authorize_request_server_update_and_download"
                    java.lang.Object r5 = r6.m2(r1, r5)
                    goto L_0x004b
                L_0x0046:
                    r5 = 0
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                L_0x004b:
                    r6 = r5
                    if (r6 != r0) goto L_0x004f
                    return r0
                L_0x004f:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.m.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PersonAlbumSetFragment personAlbumSetFragment) {
            super(1);
            this.this$0 = personAlbumSetFragment;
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

    public static final void G4(PersonAlbumSetFragment personAlbumSetFragment, boolean z) {
        if (z) {
            uim a3 = personAlbumSetFragment.a3();
            int i2 = 0;
            if (a3 != null) {
                a3.b = false;
            }
            int i3 = R$string.base_select_face_album;
            ListViewModel<Data, TViewData> listViewModel = personAlbumSetFragment.k0;
            if (listViewModel != 0) {
                i2 = listViewModel.getSelectedItemCount();
            }
            personAlbumSetFragment.F4(i3, i2);
            personAlbumSetFragment.M4();
        } else {
            uim a32 = personAlbumSetFragment.a3();
            if (a32 != null) {
                a32.b = true;
            }
            COUIToolbar cOUIToolbar = personAlbumSetFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(personAlbumSetFragment.K4());
            }
        }
        FragmentActivity activity = personAlbumSetFragment.getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void H4(PersonAlbumSetFragment personAlbumSetFragment, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        FragmentActivity activity = personAlbumSetFragment.getActivity();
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
                    bja.r8(str);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(bja, th2);
                    }
                }
            }
        }
    }

    public static final void I4(PersonAlbumSetFragment personAlbumSetFragment, FloatingTipsView floatingTipsView) {
        int i2;
        personAlbumSetFragment.getClass();
        if (floatingTipsView.getLayoutParams() != null) {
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
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i2) {
        return 8;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i2, MotionEvent motionEvent) {
        PersonAlbumSetAdapter<AlbumViewData> personAlbumSetAdapter = this.J0;
        String str = null;
        if (personAlbumSetAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personAlbumSetAdapter");
            personAlbumSetAdapter = null;
        }
        int O = personAlbumSetAdapter.O(i2);
        if (O < 0) {
            StringBuilder sb = new StringBuilder("updateCurrentViewHolders normalDatas?.isNotEmpty()=");
            sb.append(!personAlbumSetAdapter.d.isEmpty());
            kg8.o("PersonAlbumSetAdapter", sb.toString(), null);
            return false;
        }
        uln uln = (uln) personAlbumSetAdapter.d.get(O);
        if (uln != null) {
            str = uln.getId();
        }
        return Intrinsics.areEqual(str, v1l.b.toString());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        ListViewModel<Data, TViewData> listViewModel;
        kg8.e("PersonAlbumSetFragment", "onItemClick: viewData: " + albumViewData, null);
        if (albumViewData != null) {
            if (this.n0) {
                if ((albumViewData instanceof PersonAlbumViewData) && (listViewModel = this.k0) != 0) {
                    listViewModel.toggleItemSelection(((PersonAlbumViewData) albumViewData).getPosition());
                }
            } else if (bc3.a()) {
                RecyclerView recyclerView = this.j0;
                if (recyclerView != null) {
                    qmi.c(recyclerView);
                }
                if (albumViewData instanceof PersonAlbumViewData) {
                    PersonAlbumViewData personAlbumViewData = (PersonAlbumViewData) albumViewData;
                    fn0.d(J4(), personAlbumViewData.getId(), personAlbumViewData.getTitle(), "face_album");
                    fn0.c(null, null, personAlbumViewData.getTitle(), null, null, null, null, null, String.valueOf(personAlbumViewData.getTotalCount()), 763);
                    PersonDetailAlbumFragment personDetailAlbumFragment = (PersonDetailAlbumFragment) BaseFragment.C2(this, R$id.base_fragment_container, PersonDetailAlbumFragment.class, null, BaseFragment.B, 57);
                    if (personDetailAlbumFragment != null) {
                        personDetailAlbumFragment.L4(albumViewData);
                        personDetailAlbumFragment.n1 = personAlbumViewData.getTitle();
                        personDetailAlbumFragment.o1 = personAlbumViewData.getPersonId();
                    }
                    kg8.e("PersonAlbumSetFragment", "onItemClick: person album set: " + personAlbumViewData.getPersonId(), null);
                    return;
                }
                kg8.e("PersonAlbumSetFragment", "onItemClick: other person album set", null);
                g2("2006002");
                fn0.d("face_album_set_page", albumViewData.getId(), albumViewData.getTitle(), "more_face_album_set_page");
                fn0.c(null, null, albumViewData.getTitle(), String.valueOf(albumViewData.getTotalCount()), null, null, null, null, null, 1011);
                int i4 = R$id.base_fragment_container;
                pkh pkh = new pkh("router://main/other_person_fragment");
                int[] iArr = BaseFragment.B;
                OtherPersonAlbumSetFragment otherPersonAlbumSetFragment = (OtherPersonAlbumSetFragment) BaseFragment.D2(this, null, i4, pkh, "PersonAlbumSetFragment" + hashCode(), null, null, iArr, 49);
                if (otherPersonAlbumSetFragment != null) {
                    otherPersonAlbumSetFragment.setArguments(getArguments());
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
            arrayList.add(new dbb(PersonAlbumViewData.class, new pxe(context, this.k0, new a(this), new b(this))));
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, this.k0, new c(this), new d(this), 0, 34)));
        }
        return arrayList;
    }

    public String J4() {
        return "face_album_set_page";
    }

    public String K4() {
        String string = getString(R$string.main_face_album_set);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<AlbumViewData> L3() {
        PersonAlbumSetAdapter<AlbumViewData> personAlbumSetAdapter = new PersonAlbumSetAdapter<>(K3(), new jxe(this));
        this.J0 = personAlbumSetAdapter;
        return personAlbumSetAdapter;
    }

    public String L4() {
        return "/Person/PersonAlbumSet";
    }

    public final void M4() {
        this.H0.b(new m(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int P2() {
        return R$menu.main_selection_person_album_set_split_tab;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_person_album_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_person_album_fragment_item_padding_bottom);
        return U3;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void V1() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Context applicationContext = activity.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(bja.class);
            } else {
                autoCloseable = null;
            }
            bja bja = (bja) autoCloseable;
            if (bja != null) {
                try {
                    Boolean A1 = bja.A1("authorize_face_scan");
                    Boolean A12 = bja.A1("authorize_request_server_update_and_download");
                    if (!(A1 == null || A12 == null)) {
                        if (!A1.booleanValue() && !A12.booleanValue()) {
                            Context context = getContext();
                            if (context != null) {
                                Intrinsics.checkNotNull(context);
                                mwe.b(context, new lxe(this, context));
                            }
                        } else if (!A1.booleanValue() && A12.booleanValue()) {
                            Context context2 = getContext();
                            if (context2 != null) {
                                Intrinsics.checkNotNull(context2);
                                mwe.g(context2, new nxe(this));
                            }
                        } else if (!A1.booleanValue() || A12.booleanValue()) {
                            AutoCloseableKt.closeFinally(bja, null);
                            return;
                        } else {
                            Context context3 = getContext();
                            if (context3 != null) {
                                Intrinsics.checkNotNull(context3);
                                int i2 = mwe.f7357a;
                                mwe.d(context3, new mxe(this, context3), null);
                            }
                        }
                        AutoCloseableKt.closeFinally(bja, null);
                        return;
                    }
                    AutoCloseableKt.closeFinally(bja, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(bja, th);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_person;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData("", 0, L4(), true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        this.E0 = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return R$string.base_no_face_album_detail_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_photo_or_video_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (bVar.e.b()) {
            this.H0.b(new f(this));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(PersonAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            k kVar = new k(this);
            Intrinsics.checkNotNullParameter(kVar, "toolbarAnimationListener");
            a3.f10829a = kVar;
            a3.b();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "face_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        Menu menu;
        super.g4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            l lVar = new l(this);
            Intrinsics.checkNotNullParameter(lVar, "toolbarAnimationListener");
            a3.f10829a = lVar;
            a3.b();
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
            MenuItem findItem = menu.findItem(R$id.action_merge_person_pet_album);
            if (findItem != null) {
                Intrinsics.checkNotNull(findItem);
                if (findItem.isEnabled()) {
                    findItem.setEnabled(false);
                }
            }
            MenuItem findItem2 = menu.findItem(R$id.action_move_to_other_person_album);
            if (findItem2 != null) {
                Intrinsics.checkNotNull(findItem2);
                if (findItem2.isEnabled()) {
                    findItem2.setEnabled(false);
                }
            }
            MenuItem findItem3 = menu.findItem(R$id.action_merge_and_move_to_person_album);
            if (findItem3 != null) {
                Intrinsics.checkNotNull(findItem3);
                if (findItem3.isEnabled()) {
                    findItem3.setEnabled(false);
                }
            }
            MenuItem findItem4 = menu.findItem(R$id.action_move_to_person_album);
            if (findItem4 != null) {
                Intrinsics.checkNotNull(findItem4);
                if (findItem4.isEnabled()) {
                    findItem4.setEnabled(false);
                }
            }
        }
        M4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        String str;
        BottomMenuHelper bottomMenuHelper;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        String str2 = this.G0;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            str = listViewModel.getTrackPath();
        } else {
            str = null;
        }
        g2("2006002");
        TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str2, str, null, null, "face_album_set_page", 12, null);
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_merge_person_pet_album) {
            BottomMenuHelper bottomMenuHelper2 = this.D0;
            if (bottomMenuHelper2 != null) {
                Lifecycle lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                bottomMenuHelper2.u(new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.g
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                        invoke((List<fue>) list, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list, int i2) {
                        int i3 = PersonAlbumSetFragment.K0;
                        ((PersonAlbumSetFragment) this.receiver).i4(i2, list);
                    }
                }), trackCallerEntry, false);
            }
        } else if (itemId == R$id.action_move_to_other_person_album) {
            BottomMenuHelper bottomMenuHelper3 = this.D0;
            if (bottomMenuHelper3 != null) {
                Lifecycle lifecycle2 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle2, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.h
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                        invoke((List<fue>) list, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list, int i2) {
                        int i3 = PersonAlbumSetFragment.K0;
                        ((PersonAlbumSetFragment) this.receiver).i4(i2, list);
                    }
                });
                Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                BottomMenuHelper.l(bottomMenuHelper3, "action_move_to_person_album", null, null, null, false, trackCallerEntry, lifecycleCallbackWrapper, 14);
            }
        } else if (itemId == R$id.action_merge_and_move_to_person_album) {
            BottomMenuHelper bottomMenuHelper4 = this.D0;
            if (bottomMenuHelper4 != null) {
                Lifecycle lifecycle3 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                bottomMenuHelper4.u(new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.i
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                        invoke((List<fue>) list, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list, int i2) {
                        int i3 = PersonAlbumSetFragment.K0;
                        ((PersonAlbumSetFragment) this.receiver).i4(i2, list);
                    }
                }), trackCallerEntry, true);
            }
        } else if (itemId == R$id.action_move_to_person_album && (bottomMenuHelper = this.D0) != null) {
            Lifecycle lifecycle4 = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle4, "<get-lifecycle>(...)");
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle4, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.explorepage.person.PersonAlbumSetFragment.j
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                    invoke((List<fue>) list, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<fue> list, int i2) {
                    int i3 = PersonAlbumSetFragment.K0;
                    ((PersonAlbumSetFragment) this.receiver).i4(i2, list);
                }
            });
            Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
            BottomMenuHelper.l(bottomMenuHelper, "action_move_to_person_album", null, null, null, true, trackCallerEntry, lifecycleCallbackWrapper2, 14);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i2) {
        boolean z;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            if (i2 != recyclerView.getPaddingBottom()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i2);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        CharSequence charSequence;
        Menu menu;
        boolean z;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            BottomNavigationView Q2 = Q2();
            if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
                boolean z2 = false;
                if (selectedItemCount >= 1) {
                    z = true;
                } else {
                    z = false;
                }
                MenuItem findItem = menu.findItem(R$id.action_move_to_person_album);
                if (findItem != null) {
                    findItem.setEnabled(z);
                }
                MenuItem findItem2 = menu.findItem(R$id.action_move_to_other_person_album);
                if (findItem2 != null) {
                    findItem2.setEnabled(z);
                }
                if (selectedItemCount > 1) {
                    z2 = true;
                }
                MenuItem findItem3 = menu.findItem(R$id.action_merge_and_move_to_person_album);
                if (findItem3 != null) {
                    findItem3.setEnabled(z2);
                }
                MenuItem findItem4 = menu.findItem(R$id.action_merge_person_pet_album);
                if (findItem4 != null) {
                    findItem4.setEnabled(z2);
                }
            }
            String K4 = K4();
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                charSequence = cOUIToolbar.getTitle();
            } else {
                charSequence = null;
            }
            if (!Intrinsics.areEqual(K4, charSequence)) {
                F4(R$string.base_select_face_album, listViewModel.getSelectedItemCount());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        if (getContext() != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            K3().getClass();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            Context context = getContext();
            int i2 = R$attr.gColorPressBackground;
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i2)));
            StyleData copy = styleData.copy();
            copy.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            copy.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(R$dimen.base_album_item_cover_image_corner_radius)));
            K3().getClass();
            copy.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            copy.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_padding)));
            copy.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(K3().h));
            copy.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(K3().h));
            copy.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_gap)));
            copy.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i2)));
            StyleData copy2 = styleData.copy();
            copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            copy2.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i2)));
            Unit unit = Unit.INSTANCE;
            copy.put(StyleData.KEY_SUB_STYLE, copy2);
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
            listViewModel.addStyle(StyleType.TYPE_GRID_THUMB_STYLE, copy);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i2) {
        super.m4(i2);
        M4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void n4(AlbumViewData[] albumViewDataArr) {
        String str;
        int i2;
        AlbumViewData[] albumViewDataArr2 = albumViewDataArr;
        Intrinsics.checkNotNullParameter(albumViewDataArr2, "viewDataArray");
        boolean z = false;
        AlbumViewData albumViewData = albumViewDataArr2[0];
        if (albumViewData != null) {
            str = albumViewData.getId();
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, v1l.b.toString())) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                i2 = listViewModel.getTotalSize();
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                z = true;
            }
        }
        boolean z2 = this.I0;
        if (z2 != z) {
            this.I0 = !z2;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        COUITextView cOUITextView;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.clearMenu();
            }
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
                    } else {
                        cOUITextView = null;
                    }
                    if (cOUITextView != null) {
                        cOUITextView.setOnClickListener(new View.OnClickListener(findItem) { // from class: com.oplus.aiunit.vision.ixe
                            public final /* synthetic */ MenuItem b;

                            {
                                this.b = r2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i2 = PersonAlbumSetFragment.K0;
                                PersonAlbumSetFragment personAlbumSetFragment = PersonAlbumSetFragment.this;
                                Intrinsics.checkNotNullParameter(personAlbumSetFragment, "this$0");
                                MenuItem menuItem = this.b;
                                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                                bc3.a();
                                personAlbumSetFragment.onOptionsItemSelected(menuItem);
                            }
                        });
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
            menuInflater.inflate(R$menu.main_opt_person_album_set, menu);
            E4();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.edit_album) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        super.onPrepareOptionsMenu(menu);
        if (isResumed() && (findItem = menu.findItem(R$id.edit_album)) != null) {
            findItem.setVisible(this.I0 & (!this.n0));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        M4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        COUIToolbar cOUIToolbar;
        TemplateFragment.G2(this);
        if (!this.n0 && (cOUIToolbar = this.F) != null) {
            cOUIToolbar.setTitle(K4());
        }
        COUIToolbar cOUIToolbar2 = this.F;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setIsTitleCenterStyle(false);
        }
    }
}
