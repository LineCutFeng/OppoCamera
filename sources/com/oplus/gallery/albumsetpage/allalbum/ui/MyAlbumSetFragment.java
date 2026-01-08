package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.ffd;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gfd;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ifd;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kfd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xda;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.R$menu;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.drag.CardItemDragHelper;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuCheckButton;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MyAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "Lcom/oplus/aiunit/vision/xda;", "Lcom/oplus/aiunit/vision/dae;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,831:1\n1#2:832\n162#3,8:833\n162#3,8:841\n*S KotlinDebug\n*F\n+ 1 MyAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetFragment\n*L\n542#1:833,8\n550#1:841,8\n*E\n"})
/* loaded from: classes8.dex */
public final class MyAlbumSetFragment extends BaseAlbumSetFragment implements xda, dae {
    public static final /* synthetic */ int P0 = 0;
    public MyAlbumSetViewModel H0;
    public MenuCheckButton J0;
    public SidePaneWithAlbumAnimation K0;
    public gfd N0;
    public dj0 O0;
    public final boolean G0 = true;
    public final boolean I0 = true;
    public boolean L0 = true;
    public int M0 = -1;

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ MyAlbumSetFragment this$0;

        /* compiled from: MyAlbumSetFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0620a extends Lambda implements Function0<String> {
            final /* synthetic */ Boolean $clear;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0620a(Boolean bool) {
                super(0);
                this.$clear = bool;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "afterViewCreated clearDraggingPositionMap=" + this.$clear;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MyAlbumSetFragment myAlbumSetFragment) {
            super(1);
            this.this$0 = myAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            kg8.c("MyAlbumSetFragment", 3, new C0620a(bool));
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                BaseListAdapter<AlbumViewData> O3 = this.this$0.O3();
                DraggableListAdapter draggableListAdapter = O3 instanceof DraggableListAdapter ? (DraggableListAdapter) O3 : null;
                if (draggableListAdapter != null) {
                    draggableListAdapter.H.clear();
                }
            }
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ MyAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MyAlbumSetFragment myAlbumSetFragment) {
            super(1);
            this.this$0 = myAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            MyAlbumSetFragment myAlbumSetFragment = this.this$0;
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            int i = MyAlbumSetFragment.P0;
            myAlbumSetFragment.v4(intValue);
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MyAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MyAlbumSetFragment myAlbumSetFragment) {
            super(0);
            this.this$0 = myAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            MyAlbumSetFragment myAlbumSetFragment = this.this$0;
            int i = MyAlbumSetFragment.P0;
            return Boolean.valueOf(myAlbumSetFragment.B4());
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MyAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MyAlbumSetFragment myAlbumSetFragment) {
            super(0);
            this.this$0 = myAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            MyAlbumSetFragment myAlbumSetFragment = this.this$0;
            int i = MyAlbumSetFragment.P0;
            return Boolean.valueOf(myAlbumSetFragment.z4());
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nMyAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetFragment$getSystemBarStyle$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,831:1\n162#2,8:832\n162#2,8:840\n*S KotlinDebug\n*F\n+ 1 MyAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetFragment$getSystemBarStyle$1\n*L\n785#1:832,8\n787#1:840,8\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends n58 {
        public final /* synthetic */ MyAlbumSetFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MyAlbumSetFragment myAlbumSetFragment) {
            super(myAlbumSetFragment);
            this.b = myAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            MyAlbumSetFragment myAlbumSetFragment = this.b;
            boolean z2 = false;
            myAlbumSetFragment.y(0);
            qol.d(windowInsetsCompat, true);
            BottomNavigationView Q2 = myAlbumSetFragment.Q2();
            if (Q2 != null && Q2.a()) {
                z2 = true;
            }
            if (z2) {
                RecyclerView recyclerView = myAlbumSetFragment.j0;
                if (recyclerView != null) {
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), myAlbumSetFragment.R2());
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = myAlbumSetFragment.j0;
            if (recyclerView2 != null) {
                recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), myAlbumSetFragment.Q3());
            }
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ MyAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MyAlbumSetFragment myAlbumSetFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = myAlbumSetFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            MyAlbumSetFragment myAlbumSetFragment = this.this$0;
            int i = MyAlbumSetFragment.P0;
            sb.append(myAlbumSetFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStatusBarClicked. isDragging. skip";
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13322a;

        public j(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13322a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13322a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13322a;
        }

        public final int hashCode() {
            return this.f13322a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13322a.invoke(obj);
        }
    }

    /* compiled from: MyAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment$updateMenuItemVisibility$1$1", f = "MyAlbumSetFragment.kt", i = {}, l = {524}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Menu $menu;
        int label;

        /* compiled from: MyAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment$updateMenuItemVisibility$1$1$1", f = "MyAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isAlbumSafeBoxSupported;
            final /* synthetic */ Menu $menu;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Menu menu, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$menu = menu;
                this.$isAlbumSafeBoxSupported = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$menu, this.$isAlbumSafeBoxSupported, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    MenuItem findItem = this.$menu.findItem(R$id.action_encrypt_album);
                    if (findItem != null) {
                        findItem.setVisible(this.$isAlbumSafeBoxSupported);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Menu menu, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$menu = menu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.$menu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean e = bq4.e("feature_is_support_album_safe_box", false, 6);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(this.$menu, e, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MyAlbumSetFragment() {
        dj0 dj0;
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.O0 = dj0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i2;
        RecyclerView.LayoutManager layoutManager2;
        GridLayoutManager gridLayoutManager2;
        int i3;
        RecyclerView.LayoutManager layoutManager3;
        View childAt;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c("MyAlbumSetFragment", 3, new h(this, sidePaneState));
        if (isResumed() && sidePaneState.isFlat()) {
            RecyclerView recyclerView = this.j0;
            GridLayoutManager gridLayoutManager3 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            int i4 = 1;
            if (gridLayoutManager != null) {
                i2 = gridLayoutManager.getSpanCount();
            } else {
                i2 = 1;
            }
            RecyclerView recyclerView2 = this.j0;
            if (recyclerView2 != null) {
                layoutManager2 = recyclerView2.getLayoutManager();
            } else {
                layoutManager2 = null;
            }
            if (layoutManager2 instanceof GridLayoutManager) {
                gridLayoutManager2 = (GridLayoutManager) layoutManager2;
            } else {
                gridLayoutManager2 = null;
            }
            if (gridLayoutManager2 == null || (childAt = gridLayoutManager2.getChildAt(0)) == null) {
                i3 = 0;
            } else {
                i3 = childAt.getWidth();
            }
            Context context = getContext();
            if (context != null) {
                p4(context);
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.K0;
            if (sidePaneWithAlbumAnimation != null) {
                RecyclerView recyclerView3 = this.j0;
                if (recyclerView3 != null) {
                    layoutManager3 = recyclerView3.getLayoutManager();
                } else {
                    layoutManager3 = null;
                }
                if (layoutManager3 instanceof GridLayoutManager) {
                    gridLayoutManager3 = (GridLayoutManager) layoutManager3;
                }
                if (gridLayoutManager3 != null) {
                    i4 = gridLayoutManager3.getSpanCount();
                }
                sidePaneWithAlbumAnimation.c(new ilk(i2, i4, i3, K3().h, hma.f(Z2()), getResources().getDimensionPixelOffset(R$dimen.my_album_recyclerView_gap), sidePaneState));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004d, code lost:
        if (r0 != false) goto L_0x004f;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(int r18, int r19, android.view.View r20, com.oplus.gallery.basebiz.uikit.AlbumViewData r21) {
        /*
        // Method dump skipped, instructions count: 406
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment.o(int, int, android.view.View, com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, this.k0, new c(this), new d(this), 0, 34)));
        }
        return arrayList;
    }

    public final void G4(boolean z, MenuItem menuItem) {
        if (menuItem.isEnabled() != z) {
            menuItem.setEnabled(z);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Context context;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.K0;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.b(sidePaneState);
        }
        if (!isResumed() && sidePaneState.isFlat() && (context = getContext()) != null) {
            p4(context);
        }
    }

    public final boolean H4() {
        if (this.M0 != 4 || !hma.k(Z2())) {
            return true;
        }
        return false;
    }

    public final void I4() {
        Menu menu;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && (menu = Q2.getMenu()) != null) {
            MenuItem findItem = menu.findItem(R$id.action_move_to_sidepane);
            if (findItem != null) {
                fma Z2 = Z2();
                boolean z = false;
                if (Z2 != null && hma.k(Z2)) {
                    z = true;
                }
                findItem.setVisible(z);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new k(menu, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return this.I0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        super.O(ju5, ju52);
        MyAlbumSetViewModel myAlbumSetViewModel = this.H0;
        if (myAlbumSetViewModel != null) {
            myAlbumSetViewModel.notifyUserOrderUpdated(ju5, ju52);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.my_album_set_bottom_menu;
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

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean T3() {
        return this.G0;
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
        this.O0 = dj0;
        l99.a aVar = new l99.a();
        aVar.f(S2());
        aVar.d = context.getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.card_album_recyclerView_edge);
        aVar.e(this.O0.e(context));
        aVar.g(this.O0.f());
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_bottom_gap);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        MyAlbumSetViewModel myAlbumSetViewModel;
        Resources resources;
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        DraggableListAdapter draggableListAdapter = null;
        if (listViewModel instanceof MyAlbumSetViewModel) {
            myAlbumSetViewModel = (MyAlbumSetViewModel) listViewModel;
        } else {
            myAlbumSetViewModel = null;
        }
        this.H0 = myAlbumSetViewModel;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData("", 0, "/local/MyAlbumSet", false, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        int i2 = 0;
        u4(false);
        this.E0 = true;
        MyAlbumSetViewModel myAlbumSetViewModel2 = this.H0;
        if (myAlbumSetViewModel2 != null) {
            myAlbumSetViewModel2.isClearDraggingPositionMap().observe(this, new j(new a(this)));
            myAlbumSetViewModel2.getExtraFixHeadListCount().observe(this, new j(new b(this)));
            Context context = getContext();
            if (context != null) {
                MyAlbumSetViewModel myAlbumSetViewModel3 = this.H0;
                BottomMenuHelper bottomMenuHelper = this.D0;
                Intrinsics.checkNotNull(context);
                Lifecycle lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                this.N0 = new gfd(myAlbumSetViewModel3, bottomMenuHelper, context, lifecycle);
            }
        }
        fma Z2 = Z2();
        if (Z2 != null) {
            if (!g3()) {
                Z2 = null;
            }
            if (Z2 != null) {
                RecyclerView recyclerView = this.j0;
                if (recyclerView != null) {
                    sidePaneWithAlbumAnimation = new SidePaneWithAlbumAnimation(this, recyclerView);
                } else {
                    sidePaneWithAlbumAnimation = null;
                }
                this.K0 = sidePaneWithAlbumAnimation;
            }
        }
        RecyclerView recyclerView2 = this.j0;
        if (recyclerView2 != null) {
            BaseListAdapter<AlbumViewData> O3 = O3();
            if (O3 instanceof DraggableListAdapter) {
                draggableListAdapter = (DraggableListAdapter) O3;
            }
            if (draggableListAdapter != null) {
                Context context2 = getContext();
                if (!(context2 == null || (resources = context2.getResources()) == null)) {
                    i2 = resources.getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.base_album_item_sub_cover_image_corner_radius);
                }
                CardItemDragHelper cardItemDragHelper = new CardItemDragHelper(i2, draggableListAdapter);
                cardItemDragHelper.a(recyclerView2);
                this.t0 = cardItemDragHelper;
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.my_album_set_layout;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        ActionBar supportActionBar;
        MyAlbumSetViewModel myAlbumSetViewModel;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        AppUiResponder.c<Integer> cVar = bVar.f14055a;
        AppCompatActivity appCompatActivity = null;
        if (cVar.b() && !c4()) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof MyAlbumSetViewModel) {
                myAlbumSetViewModel = (MyAlbumSetViewModel) androidViewModel;
            } else {
                myAlbumSetViewModel = null;
            }
            if (myAlbumSetViewModel != null) {
                if (StyleData.getFloat$default(myAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE), StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null) == this.O0.c(myAlbumSetViewModel.getContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (!(!z)) {
                    myAlbumSetViewModel = null;
                }
                if (myAlbumSetViewModel != null) {
                    l4(myAlbumSetViewModel);
                    myAlbumSetViewModel.updateThumbnailRadiusAsync();
                }
            }
        }
        if (cVar.b() || bVar.b.b() || bVar.g.b()) {
            I4();
            if (isResumed() && !this.n0) {
                FragmentActivity activity = getActivity();
                if (activity instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) activity;
                }
                if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
                    supportActionBar.setDisplayHomeAsUpEnabled(H4());
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void b3() {
        MyAlbumSetTabFragment myAlbumSetTabFragment;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            Q2.hide();
        }
        int themeAttrColor = COUIThemeUtils.getThemeAttrColor(getContext(), R$attr.gColorBackgroundWithCard);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof MyAlbumSetTabFragment) {
            myAlbumSetTabFragment = (MyAlbumSetTabFragment) parentFragment;
        } else {
            myAlbumSetTabFragment = null;
        }
        if (myAlbumSetTabFragment != null) {
            myAlbumSetTabFragment.N1(themeAttrColor);
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), Q3());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(MyAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            lfd lfd = new uim.a(this) { // from class: com.oplus.aiunit.vision.lfd
                public final /* synthetic */ MyAlbumSetFragment b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.uim.a
                public final void M() {
                    int i2 = MyAlbumSetFragment.P0;
                    uim uim = uim.this;
                    Intrinsics.checkNotNullParameter(uim, "$this_apply");
                    MyAlbumSetFragment myAlbumSetFragment = this.b;
                    Intrinsics.checkNotNullParameter(myAlbumSetFragment, "this$0");
                    int i3 = 0;
                    uim.b = false;
                    int i4 = R$string.base_title_select_album;
                    ListViewModel<Data, TViewData> listViewModel = myAlbumSetFragment.k0;
                    if (listViewModel != 0) {
                        i3 = listViewModel.getSelectedItemCount();
                    }
                    myAlbumSetFragment.F4(i4, i3);
                    FragmentActivity activity = myAlbumSetFragment.getActivity();
                    if (activity != null) {
                        activity.invalidateOptionsMenu();
                    }
                }
            };
            Intrinsics.checkNotNullParameter(lfd, "toolbarAnimationListener");
            a3.f10829a = lfd;
            a3.b();
        }
        O3().X(true);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "not_commonly_used_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        Menu menu;
        super.g4();
        if (this.L0) {
            uim a3 = a3();
            if (a3 != null) {
                a3.a();
                ifd ifd = new uim.a(this) { // from class: com.oplus.aiunit.vision.ifd
                    public final /* synthetic */ MyAlbumSetFragment b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.uim.a
                    public final void M() {
                        int i2 = MyAlbumSetFragment.P0;
                        uim uim = uim.this;
                        Intrinsics.checkNotNullParameter(uim, "$this_apply");
                        MyAlbumSetFragment myAlbumSetFragment = this.b;
                        Intrinsics.checkNotNullParameter(myAlbumSetFragment, "this$0");
                        uim.b = true;
                        COUIToolbar cOUIToolbar = myAlbumSetFragment.F;
                        if (cOUIToolbar != null) {
                            cOUIToolbar.setTitle(myAlbumSetFragment.getString(R$string.model_title_more_album));
                        }
                        FragmentActivity activity = myAlbumSetFragment.getActivity();
                        if (activity != null) {
                            activity.invalidateOptionsMenu();
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(ifd, "toolbarAnimationListener");
                a3.f10829a = ifd;
                a3.b();
            }
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
            this.L0 = true;
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
            MenuItem findItem = menu.findItem(R$id.action_rename_album);
            Intrinsics.checkNotNullExpressionValue(findItem, "findItem(...)");
            G4(false, findItem);
            MenuItem findItem2 = menu.findItem(R$id.action_recycle_album);
            Intrinsics.checkNotNullExpressionValue(findItem2, "findItem(...)");
            G4(false, findItem2);
            MenuItem findItem3 = menu.findItem(R$id.action_move_to_sidepane);
            Intrinsics.checkNotNullExpressionValue(findItem3, "findItem(...)");
            G4(false, findItem3);
            MenuItem findItem4 = menu.findItem(R$id.action_encrypt_album);
            Intrinsics.checkNotNullExpressionValue(findItem4, "findItem(...)");
            G4(false, findItem4);
            MenuItem findItem5 = menu.findItem(R$id.action_more_info);
            Intrinsics.checkNotNullExpressionValue(findItem5, "findItem(...)");
            G4(false, findItem5);
        }
        O3().X(false);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new e(this);
    }

    @Override // com.oplus.aiunit.vision.dae
    public final void j0(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.n0 && !z) {
            this.L0 = z;
            exitSelectionMode();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        String str;
        gfd gfd;
        BottomNavigationItemView bottomNavigationItemView;
        boolean z;
        boolean z2;
        COUIPopupListWindow cOUIPopupListWindow;
        BottomMenuHelper bottomMenuHelper;
        fue fue;
        Set<fue> selectedItems;
        List list;
        String str2;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        if (this.D0 != null && !e8k.g()) {
            String str3 = this.n;
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                str = listViewModel.getTrackPath();
            } else {
                str = null;
            }
            g2("2006002");
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str3, str, null, null, "not_commonly_used_album_set_page", 12, null);
            int itemId = menuItem.getItemId();
            if (itemId == R$id.action_recycle_album) {
                gfd gfd2 = this.N0;
                if (gfd2 != null) {
                    f fVar = new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment.f
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i2) {
                            int i3 = MyAlbumSetFragment.P0;
                            ((MyAlbumSetFragment) this.receiver).i4(i2, list2);
                        }
                    };
                    Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                    Intrinsics.checkNotNullParameter(fVar, "onRemoveActionCallback");
                    BottomMenuHelper bottomMenuHelper2 = gfd2.b;
                    if (bottomMenuHelper2 != null) {
                        MyAlbumSetViewModel myAlbumSetViewModel = gfd2.f4563a;
                        if (myAlbumSetViewModel != null) {
                            str2 = myAlbumSetViewModel.getSelectSingleAlbumName();
                        } else {
                            str2 = null;
                        }
                        BottomMenuHelper.D(bottomMenuHelper2, "action_recycle_album", 0, null, trackCallerEntry, false, str2, null, new BottomMenuHelper.LifecycleCallbackWrapper(gfd2.d, fVar), 174);
                    }
                }
            } else if (itemId == R$id.action_rename_album) {
                gfd gfd3 = this.N0;
                if (gfd3 != null) {
                    Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                    fn0.g(null, null, "24", null, null, null, null, null, null, null, null, 8183);
                    BottomMenuHelper bottomMenuHelper3 = gfd3.b;
                    if (bottomMenuHelper3 != null) {
                        MyAlbumSetViewModel myAlbumSetViewModel2 = gfd3.f4563a;
                        if (!(myAlbumSetViewModel2 == null || (selectedItems = myAlbumSetViewModel2.getSelectedItems()) == null || (list = CollectionsKt.toList(selectedItems)) == null)) {
                            if (!(!list.isEmpty())) {
                                list = null;
                            }
                            if (list != null) {
                                fue = (fue) list.get(0);
                                Lazy<Integer> lazy = BottomMenuHelper.o;
                                bottomMenuHelper3.B(gfd3.c, trackCallerEntry, null, fue);
                            }
                        }
                        fue = null;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper3.B(gfd3.c, trackCallerEntry, null, fue);
                    }
                }
            } else if (itemId == R$id.action_move_to_sidepane) {
                gfd gfd4 = this.N0;
                if (gfd4 != null) {
                    Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                    MyAlbumSetViewModel myAlbumSetViewModel3 = gfd4.f4563a;
                    if (!(myAlbumSetViewModel3 == null || (bottomMenuHelper = gfd4.b) == null)) {
                        bottomMenuHelper.w(MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE, myAlbumSetViewModel3.getSelectedItems(), myAlbumSetViewModel3, trackCallerEntry, null);
                    }
                }
            } else if (itemId == R$id.action_encrypt_album) {
                gfd gfd5 = this.N0;
                if (gfd5 != null) {
                    Lifecycle lifecycle = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Lifecycle lifecycle2 = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                    BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle2, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment.g
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i2) {
                            int i3 = MyAlbumSetFragment.P0;
                            ((MyAlbumSetFragment) this.receiver).i4(i2, list2);
                        }
                    });
                    Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    BottomMenuHelper bottomMenuHelper4 = gfd5.b;
                    if (bottomMenuHelper4 != null) {
                        bottomMenuHelper4.n(gfd5.c, lifecycle, trackCallerEntry, lifecycleCallbackWrapper);
                    }
                }
            } else if (itemId == R$id.action_more_info && (gfd = this.N0) != null) {
                BottomNavigationView Q2 = Q2();
                if (Q2 != null) {
                    bottomNavigationItemView = (BottomNavigationItemView) Q2.findViewById(menuItem.getItemId());
                } else {
                    bottomNavigationItemView = null;
                }
                Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                COUIPopupListWindow cOUIPopupListWindow2 = gfd.f;
                if (cOUIPopupListWindow2 == null || !cOUIPopupListWindow2.isShowing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (cOUIPopupListWindow = gfd.f) != null) {
                    cOUIPopupListWindow.dismiss();
                }
                MyAlbumSetViewModel myAlbumSetViewModel4 = gfd.f4563a;
                if (myAlbumSetViewModel4 == null) {
                    return;
                }
                if (bottomNavigationItemView == null) {
                    kg8.s("MyAlbumBottomMenuHelper", 3, null, ffd.INSTANCE, 4);
                    return;
                }
                Set<fue> set = myAlbumSetViewModel4.getShortcutAlbumSetInfo().b;
                Set minus = SetsKt.minus((Set) myAlbumSetViewModel4.getSelectedItems(), (Iterable) set);
                ArrayList arrayList = new ArrayList();
                Pair c2 = gfd.c(myAlbumSetViewModel4.getSelectedItems());
                String string = myAlbumSetViewModel4.getContext().getResources().getString(R$string.action_pin_to_gallery_top);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                PopupListItem b2 = gfd.b(string, minus.isEmpty(), true);
                String string2 = myAlbumSetViewModel4.getContext().getResources().getString(R$string.base_album_hide_on_album_home_page);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean booleanValue = ((Boolean) c2.getFirst()).booleanValue();
                List<Number> listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(pr4.k()), Integer.valueOf(pr4.i()), Integer.valueOf(pr4.n()), Integer.valueOf(pr4.t())});
                if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
                    for (Number number : listOf) {
                        if (((List) c2.getSecond()).contains(Integer.valueOf(number.intValue()))) {
                            z2 = false;
                            break;
                        }
                    }
                }
                z2 = true;
                PopupListItem b3 = gfd.b(string2, booleanValue, z2);
                arrayList.add(b2);
                arrayList.add(b3);
                if (gfd.f == null) {
                    COUIPopupListWindow cOUIPopupListWindow3 = new COUIPopupListWindow(gfd.c);
                    cOUIPopupListWindow3.setDismissTouchOutside(true);
                    cOUIPopupListWindow3.setUseBackgroundBlur(false);
                    gfd.f = cOUIPopupListWindow3;
                }
                COUIPopupListWindow cOUIPopupListWindow4 = gfd.f;
                if (cOUIPopupListWindow4 != null) {
                    cOUIPopupListWindow4.setItemList(arrayList);
                    cOUIPopupListWindow4.setOnItemClickListener(new AdapterView.OnItemClickListener(cOUIPopupListWindow4, trackCallerEntry, minus, set) { // from class: com.oplus.aiunit.vision.yed
                        public final /* synthetic */ COUIPopupListWindow b;
                        public final /* synthetic */ TrackCallerEntry c;
                        public final /* synthetic */ Set d;
                        public final /* synthetic */ Set e;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
                            boolean z3;
                            String str4;
                            String str5;
                            TrackCallerEntry trackCallerEntry2 = this.c;
                            Set<fue> set2 = this.d;
                            gfd gfd6 = gfd.this;
                            Intrinsics.checkNotNullParameter(gfd6, "this$0");
                            COUIPopupListWindow cOUIPopupListWindow5 = this.b;
                            Intrinsics.checkNotNullParameter(cOUIPopupListWindow5, "$this_apply");
                            Intrinsics.checkNotNullParameter(trackCallerEntry2, "$trackCallerEntry");
                            Intrinsics.checkNotNullParameter(set2, "$needMoveAlbumPath");
                            Intrinsics.checkNotNullParameter(this.e, "$shortCutAlbumSetPaths");
                            PopupListItem popupListItem = cOUIPopupListWindow5.getItemList().get(i2);
                            Intrinsics.checkNotNullExpressionValue(popupListItem, "get(...)");
                            PopupListItem popupListItem2 = popupListItem;
                            gfd6.getClass();
                            String title = popupListItem2.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                            if (title.length() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            COUIPopupListWindow cOUIPopupListWindow6 = null;
                            if (!z3 && popupListItem2.isEnable()) {
                                String title2 = popupListItem2.getTitle();
                                Context context = gfd6.c;
                                Resources resources = context.getResources();
                                if (resources != null) {
                                    str4 = resources.getString(R$string.action_pin_to_gallery_top);
                                } else {
                                    str4 = null;
                                }
                                boolean areEqual = Intrinsics.areEqual(title2, str4);
                                BottomMenuHelper bottomMenuHelper5 = gfd6.b;
                                MyAlbumSetViewModel myAlbumSetViewModel5 = gfd6.f4563a;
                                if (areEqual) {
                                    boolean isChecked = popupListItem2.isChecked();
                                    Lifecycle lifecycle3 = gfd6.d;
                                    if (isChecked) {
                                        gfd6.e = 2;
                                        if (!(myAlbumSetViewModel5 == null || bottomMenuHelper5 == null)) {
                                            bottomMenuHelper5.w(MoveAlbumAction$OperationType.MOVE_OUT_SHORTCUT_ALBUMSET, myAlbumSetViewModel5.getSelectedItems(), myAlbumSetViewModel5, trackCallerEntry2, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0099: INVOKE  
                                                  (r3v2 'bottomMenuHelper5' com.oplus.gallery.business_lib.helper.BottomMenuHelper)
                                                  (wrap: com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType : 0x0085: SGET  (r8v11 com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType A[REMOVE]) =  com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType.MOVE_OUT_SHORTCUT_ALBUMSET com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType)
                                                  (wrap: java.util.Set<com.oplus.aiunit.vision.fue> : 0x0087: INVOKE  (r9v11 java.util.Set<com.oplus.aiunit.vision.fue> A[REMOVE]) = (r4v0 'myAlbumSetViewModel5' com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel) type: VIRTUAL call: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel.getSelectedItems():java.util.Set)
                                                  (r4v0 'myAlbumSetViewModel5' com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel)
                                                  (r10v1 'trackCallerEntry2' com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry)
                                                  (wrap: com.oplus.gallery.business_lib.helper.BottomMenuHelper$LifecycleCallbackWrapper : 0x0092: CONSTRUCTOR  (r11v6 com.oplus.gallery.business_lib.helper.BottomMenuHelper$LifecycleCallbackWrapper A[REMOVE]) = 
                                                  (r7v15 'lifecycle3' androidx.lifecycle.Lifecycle)
                                                  (wrap: com.oplus.aiunit.vision.bfd : 0x008f: CONSTRUCTOR  (r6v22 com.oplus.aiunit.vision.bfd A[REMOVE]) = (r0v0 'gfd6' com.oplus.aiunit.vision.gfd) call: com.oplus.aiunit.vision.bfd.<init>(java.lang.Object):void type: CONSTRUCTOR)
                                                 call: com.oplus.gallery.business_lib.helper.BottomMenuHelper.LifecycleCallbackWrapper.<init>(androidx.lifecycle.Lifecycle, kotlin.jvm.functions.Function2):void type: CONSTRUCTOR)
                                                 type: VIRTUAL call: com.oplus.gallery.business_lib.helper.BottomMenuHelper.w(com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType, java.util.Set, com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable, com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry, com.oplus.gallery.business_lib.helper.BottomMenuHelper$LifecycleCallbackWrapper):void in method: com.oplus.aiunit.vision.yed.onItemClick(android.widget.AdapterView, android.view.View, int, long):void, file: classes8.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.bfd, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:711)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                                	... 39 more
                                                */
                                            /*
                                            // Method dump skipped, instructions count: 367
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yed.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
                                        }
                                    });
                                    cOUIPopupListWindow4.dismiss();
                                    cOUIPopupListWindow4.show(bottomNavigationItemView);
                                }
                            }
                        }
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
                    public final void k4() {
                        int i2;
                        Menu menu;
                        MyAlbumSetViewModel myAlbumSetViewModel;
                        boolean z;
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        boolean z5;
                        Integer num;
                        FragmentActivity activity;
                        int i3;
                        ListViewModel<Data, TViewData> listViewModel = this.k0;
                        boolean z6 = false;
                        if (listViewModel != 0) {
                            i2 = listViewModel.getSelectedItemCount();
                        } else {
                            i2 = 0;
                        }
                        if (this.n0) {
                            F4(R$string.base_title_select_album, i2);
                            MenuCheckButton menuCheckButton = this.J0;
                            Integer num2 = null;
                            if (menuCheckButton != null) {
                                num = Integer.valueOf(menuCheckButton.getState());
                            } else {
                                num = null;
                            }
                            MenuCheckButton menuCheckButton2 = this.J0;
                            if (menuCheckButton2 != null) {
                                if (a4()) {
                                    i3 = 2;
                                } else {
                                    i3 = 0;
                                }
                                menuCheckButton2.setState(i3);
                            }
                            MenuCheckButton menuCheckButton3 = this.J0;
                            if (menuCheckButton3 != null) {
                                num2 = Integer.valueOf(menuCheckButton3.getState());
                            }
                            if (!Intrinsics.areEqual(num, num2) && (activity = getActivity()) != null) {
                                activity.invalidateOptionsMenu();
                            }
                        }
                        BottomNavigationView Q2 = Q2();
                        if (Q2 != null && (menu = Q2.getMenu()) != null && (myAlbumSetViewModel = this.H0) != null) {
                            if (i2 >= 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            MenuItem findItem = menu.findItem(R$id.action_rename_album);
                            Intrinsics.checkNotNullExpressionValue(findItem, "findItem(...)");
                            if (i2 == 1) {
                                MyAlbumSetViewModel myAlbumSetViewModel2 = this.H0;
                                if (myAlbumSetViewModel2 == null || !myAlbumSetViewModel2.isSupportRenameForSelectedAlbum()) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                if (z5) {
                                    z2 = true;
                                    G4(z2, findItem);
                                    MenuItem findItem2 = menu.findItem(R$id.action_recycle_album);
                                    Intrinsics.checkNotNullExpressionValue(findItem2, "findItem(...)");
                                    if (z || !myAlbumSetViewModel.isSelectAlbumSupportDelete()) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    G4(z3, findItem2);
                                    MenuItem findItem3 = menu.findItem(R$id.action_encrypt_album);
                                    Intrinsics.checkNotNullExpressionValue(findItem3, "findItem(...)");
                                    if (z || !myAlbumSetViewModel.isSelectAlbumSupportDelete()) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    G4(z4, findItem3);
                                    MenuItem findItem4 = menu.findItem(R$id.action_move_to_sidepane);
                                    Intrinsics.checkNotNullExpressionValue(findItem4, "findItem(...)");
                                    if (z && myAlbumSetViewModel.canMoveInSidePaneForSelectedAlbum()) {
                                        z6 = true;
                                    }
                                    G4(z6, findItem4);
                                    MenuItem findItem5 = menu.findItem(R$id.action_more_info);
                                    Intrinsics.checkNotNullExpressionValue(findItem5, "findItem(...)");
                                    G4(z, findItem5);
                                }
                            }
                            z2 = false;
                            G4(z2, findItem);
                            MenuItem findItem2 = menu.findItem(R$id.action_recycle_album);
                            Intrinsics.checkNotNullExpressionValue(findItem2, "findItem(...)");
                            if (z) {
                            }
                            z3 = false;
                            G4(z3, findItem2);
                            MenuItem findItem3 = menu.findItem(R$id.action_encrypt_album);
                            Intrinsics.checkNotNullExpressionValue(findItem3, "findItem(...)");
                            if (z) {
                            }
                            z4 = false;
                            G4(z4, findItem3);
                            MenuItem findItem4 = menu.findItem(R$id.action_move_to_sidepane);
                            Intrinsics.checkNotNullExpressionValue(findItem4, "findItem(...)");
                            if (z) {
                                z6 = true;
                            }
                            G4(z6, findItem4);
                            MenuItem findItem5 = menu.findItem(R$id.action_more_info);
                            Intrinsics.checkNotNullExpressionValue(findItem5, "findItem(...)");
                            G4(z, findItem5);
                        }
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
                    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
                        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
                        Context context = getContext();
                        if (context != null) {
                            StyleData styleData = new StyleData();
                            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
                            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.O0.c(context)));
                            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.label_album_set_item_cover_width))));
                            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
                            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
                            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
                            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
                            listViewModel.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, styleData);
                        }
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
                    public final void m0() {
                        onStatusBarClicked();
                    }

                    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
                    public final boolean o2() {
                        List<String> list = zu5.f13140a;
                        return true;
                    }

                    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
                    public final void onCreate(Bundle bundle) {
                        super.onCreate(bundle);
                        Bundle arguments = getArguments();
                        if (arguments != null) {
                            this.M0 = arguments.getInt("from_page", -1);
                        }
                    }

                    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
                    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
                        ActionBar supportActionBar;
                        ActionBar supportActionBar2;
                        MenuButton menuButton;
                        MenuCheckButton menuCheckButton;
                        int i2;
                        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
                        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
                        super.onCreateOptionsMenu(menu, menuInflater);
                        if (isResumed()) {
                            menu.clear();
                            AppCompatActivity appCompatActivity = null;
                            this.J0 = null;
                            if (this.n0) {
                                menuInflater.inflate(com.oplus.gallery.basebiz.R$menu.base_opt_album_selection, menu);
                                MenuItem findItem = menu.findItem(R$id.action_select_all);
                                if (findItem != null) {
                                    View actionView = findItem.getActionView();
                                    if (actionView instanceof MenuCheckButton) {
                                        menuCheckButton = (MenuCheckButton) actionView;
                                    } else {
                                        menuCheckButton = null;
                                    }
                                    this.J0 = menuCheckButton;
                                    if (menuCheckButton != null) {
                                        if (a4()) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        menuCheckButton.setState(i2);
                                        menuCheckButton.setOnClickListener(new View.OnClickListener(findItem) { // from class: com.oplus.aiunit.vision.jfd
                                            public final /* synthetic */ MenuItem b;

                                            {
                                                this.b = r2;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i3 = MyAlbumSetFragment.P0;
                                                MyAlbumSetFragment myAlbumSetFragment = MyAlbumSetFragment.this;
                                                Intrinsics.checkNotNullParameter(myAlbumSetFragment, "this$0");
                                                MenuItem menuItem = this.b;
                                                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                                                if (!e8k.g()) {
                                                    myAlbumSetFragment.onOptionsItemSelected(menuItem);
                                                }
                                            }
                                        });
                                    }
                                }
                                MenuItem findItem2 = menu.findItem(R$id.action_cancel);
                                if (findItem2 != null) {
                                    View actionView2 = findItem2.getActionView();
                                    if (actionView2 instanceof MenuButton) {
                                        menuButton = (MenuButton) actionView2;
                                    } else {
                                        menuButton = null;
                                    }
                                    if (menuButton != null) {
                                        menuButton.setOnClickListener(new kfd(0, this, findItem2));
                                    }
                                }
                            } else {
                                menuInflater.inflate(R$menu.my_album_set_toolbar_menu, menu);
                            }
                            if (this.n0) {
                                COUIToolbar cOUIToolbar = this.F;
                                if (cOUIToolbar != null) {
                                    cOUIToolbar.setIsTitleCenterStyle(true);
                                }
                                FragmentActivity activity = getActivity();
                                if (activity instanceof AppCompatActivity) {
                                    appCompatActivity = (AppCompatActivity) activity;
                                }
                                if (appCompatActivity != null && (supportActionBar2 = appCompatActivity.getSupportActionBar()) != null) {
                                    supportActionBar2.setDisplayHomeAsUpEnabled(false);
                                    return;
                                }
                                return;
                            }
                            COUIToolbar cOUIToolbar2 = this.F;
                            if (cOUIToolbar2 != null) {
                                cOUIToolbar2.setTitle(getText(R$string.model_title_more_album));
                                cOUIToolbar2.setIsTitleCenterStyle(false);
                            }
                            FragmentActivity activity2 = getActivity();
                            if (activity2 instanceof AppCompatActivity) {
                                appCompatActivity = (AppCompatActivity) activity2;
                            }
                            if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
                                supportActionBar.setDisplayHomeAsUpEnabled(H4());
                            }
                            if (H4()) {
                                E4();
                            }
                        }
                    }

                    @Override // androidx.fragment.app.Fragment
                    public final boolean onOptionsItemSelected(MenuItem menuItem) {
                        String str;
                        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
                        if (!isResumed()) {
                            return false;
                        }
                        int itemId = menuItem.getItemId();
                        if (itemId == com.oplus.gallery.albumsetpage.R$id.edit_album) {
                            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
                            D3();
                        } else if (itemId == com.oplus.gallery.albumsetpage.R$id.action_add_new_album) {
                            String str2 = this.n;
                            ListViewModel<Data, TViewData> listViewModel = this.k0;
                            if (listViewModel != 0) {
                                str = listViewModel.getTrackPath();
                            } else {
                                str = null;
                            }
                            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str2, str, null, null, null, 28, null);
                            BottomMenuHelper bottomMenuHelper = this.D0;
                            if (bottomMenuHelper != null) {
                                bottomMenuHelper.p(this, trackCallerEntry);
                            }
                        } else if (itemId == R$id.action_cancel) {
                            exitSelectionMode();
                        } else if (itemId == R$id.action_select_all) {
                            if (!a4()) {
                                ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                                if (listViewModel2 != 0) {
                                    listViewModel2.selectAll();
                                    Unit unit = Unit.INSTANCE;
                                }
                            } else {
                                ListViewModel<Data, TViewData> listViewModel3 = this.k0;
                                if (listViewModel3 != 0) {
                                    listViewModel3.unselectAll();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                        }
                        return super.onOptionsItemSelected(menuItem);
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
                    public final void onResume() {
                        super.onResume();
                        setHasOptionsMenu(true);
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
                    public final void onStatusBarClicked() {
                        DraggableListAdapter draggableListAdapter;
                        BaseListAdapter<AlbumViewData> O3 = O3();
                        if (O3 instanceof DraggableListAdapter) {
                            draggableListAdapter = (DraggableListAdapter) O3;
                        } else {
                            draggableListAdapter = null;
                        }
                        boolean z = false;
                        if (draggableListAdapter != null && draggableListAdapter.O) {
                            z = true;
                        }
                        if (z) {
                            kg8.c("MyAlbumSetFragment", 3, i.INSTANCE);
                        } else {
                            super.onStatusBarClicked();
                        }
                    }

                    @Override // com.oplus.aiunit.vision.xda
                    public final void r(COUIToolbar cOUIToolbar) {
                        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
                        this.F = cOUIToolbar;
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
                    public final void r4() {
                        TemplateFragment.a aVar;
                        if (R3() && (aVar = this.T) != null) {
                            aVar.h(this.n0);
                        }
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
                    public final void x3() {
                        MyAlbumSetTabFragment myAlbumSetTabFragment = null;
                        J2(null);
                        BottomNavigationView Q2 = Q2();
                        if (Q2 != null) {
                            Q2.show();
                            BottomMenuHelper bottomMenuHelper = this.D0;
                            if (bottomMenuHelper != null) {
                                bottomMenuHelper.k(Q2);
                            }
                            Context context = getContext();
                            int i2 = com.support.appcompat.R$attr.couiColorBackgroundElevated;
                            Q2.setBackgroundColor(COUIThemeUtils.getThemeAttrColor(context, i2));
                            int themeAttrColor = COUIThemeUtils.getThemeAttrColor(getContext(), i2);
                            Fragment parentFragment = getParentFragment();
                            if (parentFragment instanceof MyAlbumSetTabFragment) {
                                myAlbumSetTabFragment = (MyAlbumSetTabFragment) parentFragment;
                            }
                            if (myAlbumSetTabFragment != null) {
                                myAlbumSetTabFragment.N1(themeAttrColor);
                            }
                            RecyclerView recyclerView = this.j0;
                            if (recyclerView != null) {
                                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), R2());
                            }
                        }
                        I4();
                    }

                    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
                    public final void y1(SidePaneState sidePaneState, float f2) {
                        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
                        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.K0;
                        if (sidePaneWithAlbumAnimation != null) {
                            sidePaneWithAlbumAnimation.d(sidePaneState, f2);
                        }
                    }
                }
