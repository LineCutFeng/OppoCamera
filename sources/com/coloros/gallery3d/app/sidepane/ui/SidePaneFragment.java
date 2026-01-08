package com.coloros.gallery3d.app.sidepane.ui;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.providers.downloads.Downloads;
import com.coloros.gallery3d.C1083R$dimen;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.C1086R$layout;
import com.coloros.gallery3d.R;
import com.coloros.gallery3d.app.sidepane.SidePaneEventType;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coloros.gallery3d.app.sidepane.ui.a;
import com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dmk;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gei;
import com.oplus.aiunit.vision.glk;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.hlk;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jma;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.oc8;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qlk;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rlk;
import com.oplus.aiunit.vision.slk;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tlk;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.ulk;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.v7c;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wlk;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.ylk;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ExpandItemAnimator;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.PerformanceCoordinatorLayout;
import com.oplus.gallery.business_lib.drag.DragItemTouchHelperCallback;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SidePaneSetModel;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.a;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SidePaneFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/SidePaneFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseListFragment;", "Lcom/oplus/aiunit/vision/wmc;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/t9e;", "<init>", "()V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class SidePaneFragment extends BaseListFragment<wmc, AlbumViewData> {
    public static final /* synthetic */ int X0 = 0;
    public jma C0;
    public SidePaneAdapter<AlbumViewData> D0;
    public SidePaneSetViewModel E0;
    public TextView F0;
    public ImageView G0;
    public ImageView H0;
    public RelativeLayout I0;
    public COUICollapsableAppBarLayout J0;
    public COUICollapsingToolbarLayout K0;
    public SidePaneLayout L0;
    public EditIconVisibilityAdjust M0;
    public ItemTouchHelper O0;
    public boolean Q0;
    public dmk R0;
    public AlbumViewData S0;
    public boolean T0;
    public int U0;
    public final ActivityResultLauncher<Intent> V0;
    public final gei N0 = new gei();
    public int P0 = -1;
    public final SidePaneFragment$rvDisableItemTouchListener$1 W0 = new SidePaneFragment$rvDisableItemTouchListener$1(this);

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SidePaneFragment sidePaneFragment) {
            super(0);
            this.this$0 = sidePaneFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.n0);
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SidePaneFragment sidePaneFragment) {
            super(1);
            this.this$0 = sidePaneFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(int r4) {
            /*
                r3 = this;
                com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment r0 = r3.this$0
                com.coloros.gallery3d.app.sidepane.ui.SidePaneAdapter<com.oplus.gallery.basebiz.uikit.AlbumViewData> r0 = r0.D0
                r1 = 1
                if (r0 == 0) goto L_0x000d
                boolean r0 = r0.S
                if (r0 != r1) goto L_0x000d
                r0 = r1
                goto L_0x000e
            L_0x000d:
                r0 = 0
            L_0x000e:
                if (r0 != 0) goto L_0x002f
                boolean r0 = com.oplus.aiunit.vision.e8k.g()
                if (r0 != 0) goto L_0x002f
                if (r4 == 0) goto L_0x0025
                if (r4 == r1) goto L_0x0023
                r4 = 0
                java.lang.String r0 = "SidePaneFragment"
                java.lang.String r2 = "onHeaderItemClickCallback, selectedPosition unknown"
                com.oplus.aiunit.vision.kg8.e(r0, r2, r4)
                goto L_0x0025
            L_0x0023:
                r4 = -2
                goto L_0x0026
            L_0x0025:
                r4 = -1
            L_0x0026:
                com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment r3 = r3.this$0
                com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel r3 = r3.E0
                if (r3 == 0) goto L_0x002f
                r3.selectItem(r4, r1)
            L_0x002f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment.b.invoke(int):void");
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SidePaneFragment sidePaneFragment) {
            super(0);
            this.this$0 = sidePaneFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            SidePaneFragment sidePaneFragment = this.this$0;
            SidePaneAdapter<AlbumViewData> sidePaneAdapter = sidePaneFragment.D0;
            Boolean bool = null;
            RecyclerView.ItemAnimator itemAnimator = null;
            if (sidePaneAdapter != null) {
                boolean z = !sidePaneFragment.Q0;
                RecyclerView recyclerView = sidePaneAdapter.e;
                boolean z2 = false;
                if (((recyclerView == null || !recyclerView.isAnimating()) ? null : 1) == null) {
                    RecyclerView recyclerView2 = sidePaneAdapter.e;
                    if (((recyclerView2 == null || !recyclerView2.isComputingLayout()) ? null : 1) == null) {
                        sidePaneAdapter.S = true;
                        RecyclerView recyclerView3 = sidePaneAdapter.e;
                        if (recyclerView3 != null) {
                            itemAnimator = recyclerView3.getItemAnimator();
                        }
                        RecyclerView recyclerView4 = sidePaneAdapter.e;
                        if (recyclerView4 != null) {
                            ExpandItemAnimator expandItemAnimator = new ExpandItemAnimator();
                            expandItemAnimator.e = new hlk(sidePaneAdapter, itemAnimator);
                            recyclerView4.setItemAnimator(expandItemAnimator);
                        }
                        sidePaneAdapter.R = z;
                        if (z) {
                            sidePaneAdapter.notifyItemRangeRemoved(sidePaneAdapter.F(), sidePaneAdapter.Q);
                        } else {
                            sidePaneAdapter.notifyItemRangeInserted(sidePaneAdapter.F(), sidePaneAdapter.Q);
                        }
                        z2 = true;
                        bool = Boolean.valueOf(z2);
                    }
                }
                kg8.c("SidePaneAdapter", 3, new glk(sidePaneAdapter));
                bool = Boolean.valueOf(z2);
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                boolean z3 = !sidePaneFragment.Q0;
                sidePaneFragment.Q0 = z3;
                dmk dmk = sidePaneFragment.R0;
                if (dmk != null) {
                    float f = z3 ? 180.0f : 0.0f;
                    View view = dmk.k;
                    if (view != null) {
                        view.setRotation(f);
                    }
                }
            }
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SidePaneFragment sidePaneFragment) {
            super(0);
            this.this$0 = sidePaneFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.T0);
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class e implements a.AbstractC0069a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SidePaneFragment f1291a;

        public e(SidePaneFragment sidePaneFragment) {
            this.f1291a = sidePaneFragment;
        }

        @Override // com.coloros.gallery3d.app.sidepane.ui.a.AbstractC0069a
        public final void a(BaseListViewHolder<?> baseListViewHolder) {
            Intrinsics.checkNotNullParameter(baseListViewHolder, "holder");
            ItemTouchHelper itemTouchHelper = this.f1291a.O0;
            if (itemTouchHelper != null) {
                itemTouchHelper.startDrag(baseListViewHolder);
            }
        }

        @Override // com.coloros.gallery3d.app.sidepane.ui.a.AbstractC0069a
        public final void b(AlbumViewData albumViewData) {
            Intrinsics.checkNotNullParameter(albumViewData, "viewData");
            SidePaneSetViewModel sidePaneSetViewModel = this.f1291a.E0;
            if (sidePaneSetViewModel != null) {
                String id = albumViewData.getId();
                Intrinsics.checkNotNullParameter(id, "path");
                SidePaneSetModel sidePaneSetModel = sidePaneSetViewModel.d;
                if (sidePaneSetModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumSetModel");
                    sidePaneSetModel = null;
                }
                sidePaneSetModel.removeFromSidePane(id);
            }
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class f extends n58 {
        public final /* synthetic */ SidePaneFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SidePaneFragment sidePaneFragment) {
            super(sidePaneFragment);
            this.b = sidePaneFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SidePaneFragment sidePaneFragment = this.b;
            sidePaneFragment.O1(true);
            Context context = sidePaneFragment.getContext();
            if (context != null) {
                sidePaneFragment.N1(COUIThemeUtils.getThemeAttrColor(context, R.attr.gColorBackgroundWithCard));
            }
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SidePaneFragment sidePaneFragment = this.b;
            sidePaneFragment.y(0);
            Insets d = qol.d(windowInsetsCompat, true);
            sidePaneFragment.I0(d.left, 0, d.right, d.bottom);
        }
    }

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ActivityResult $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ActivityResult activityResult) {
            super(0);
            this.$it = activityResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resultLauncher privacy password result " + this.$it.getResultCode();
        }
    }

    public SidePaneFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.olk
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                int i = SidePaneFragment.X0;
                SidePaneFragment sidePaneFragment = SidePaneFragment.this;
                Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                kg8.c("SidePaneFragment", 3, new SidePaneFragment.g(activityResult));
                if (activityResult.getResultCode() == -1) {
                    jma jma = sidePaneFragment.C0;
                    if (jma != null) {
                        SidePaneEventType sidePaneEventType = SidePaneEventType.ITEM_CLICK;
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("viewData", sidePaneFragment.S0);
                        Unit unit = Unit.INSTANCE;
                        jma.c(sidePaneEventType, bundle);
                        return;
                    }
                    return;
                }
                jma jma2 = sidePaneFragment.C0;
                if (jma2 != null) {
                    SidePaneEventType sidePaneEventType2 = SidePaneEventType.HEADER_CLICK;
                    Bundle a2 = uic.a("position", 1);
                    SidePaneSetViewModel sidePaneSetViewModel = sidePaneFragment.E0;
                    if (sidePaneSetViewModel != null) {
                        sidePaneSetViewModel.selectItem(-2, true);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    jma2.c(sidePaneEventType2, a2);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.V0 = registerForActivityResult;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        B4(true);
    }

    public final void A4(int i) {
        String string = getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(string);
        }
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = this.K0;
        if (cOUICollapsingToolbarLayout != null) {
            cOUICollapsingToolbarLayout.setTitle(string);
        }
    }

    public final void B4(boolean z) {
        PerformanceCoordinatorLayout performanceCoordinatorLayout;
        View view = this.v;
        if (view instanceof PerformanceCoordinatorLayout) {
            performanceCoordinatorLayout = (PerformanceCoordinatorLayout) view;
        } else {
            performanceCoordinatorLayout = null;
        }
        if (performanceCoordinatorLayout != null) {
            performanceCoordinatorLayout.setSkipMeasureAndLayout(z);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C4() {
        /*
            r14 = this;
            com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout r0 = r14.L0
            if (r0 == 0) goto L_0x009e
            android.view.View r1 = r0.getRootView()
            int r1 = r1.getWidth()
            androidx.fragment.app.FragmentActivity r2 = r14.getActivity()
            boolean r2 = com.coui.appcompat.grid.COUIResponsiveUtils.isSmallScreen(r2, r1)
            r3 = 0
            if (r2 == 0) goto L_0x002e
            android.content.res.Resources r1 = r14.getResources()
            r2 = 2131165453(0x7f07010d, float:1.7945124E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            android.content.res.Resources r2 = r14.getResources()
            r4 = 2131165456(0x7f070110, float:1.794513E38)
            int r2 = r2.getDimensionPixelOffset(r4)
            goto L_0x006f
        L_0x002e:
            androidx.fragment.app.FragmentActivity r2 = r14.getActivity()
            boolean r2 = com.coui.appcompat.grid.COUIResponsiveUtils.isMediumScreen(r2, r1)
            if (r2 == 0) goto L_0x004f
            android.content.res.Resources r1 = r14.getResources()
            r2 = 2131165455(0x7f07010f, float:1.7945128E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            android.content.res.Resources r2 = r14.getResources()
            r4 = 2131165458(0x7f070112, float:1.7945134E38)
            int r2 = r2.getDimensionPixelOffset(r4)
            goto L_0x006f
        L_0x004f:
            androidx.fragment.app.FragmentActivity r2 = r14.getActivity()
            boolean r1 = com.coui.appcompat.grid.COUIResponsiveUtils.isLargeScreen(r2, r1)
            if (r1 == 0) goto L_0x0071
            android.content.res.Resources r1 = r14.getResources()
            r2 = 2131165454(0x7f07010e, float:1.7945126E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            android.content.res.Resources r2 = r14.getResources()
            r4 = 2131165457(0x7f070111, float:1.7945132E38)
            int r2 = r2.getDimensionPixelOffset(r4)
        L_0x006f:
            r7 = r2
            goto L_0x0073
        L_0x0071:
            r1 = r3
            r7 = r1
        L_0x0073:
            java.lang.Integer r2 = r0.getDrawerViewPaddingTop()
            if (r2 == 0) goto L_0x007d
            int r3 = r2.intValue()
        L_0x007d:
            r10 = r3
            boolean r0 = r0.isDrawerOpening()
            if (r0 == 0) goto L_0x0086
            r9 = r7
            goto L_0x0087
        L_0x0086:
            r9 = r1
        L_0x0087:
            android.widget.ImageView r8 = r14.H0
            if (r8 == 0) goto L_0x0092
            r11 = 0
            r12 = 0
            r13 = 12
            com.oplus.aiunit.vision.zln.r(r8, r9, r10, r11, r12, r13)
        L_0x0092:
            android.widget.RelativeLayout r4 = r14.I0
            if (r4 == 0) goto L_0x009e
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 11
            com.oplus.aiunit.vision.zln.r(r4, r5, r6, r7, r8, r9)
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment.C4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final TemplateFragment.b E3() {
        return new TemplateFragment.b();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            a aVar = new a(context, this.k0, this.N0, new d(this));
            e eVar = new e(this);
            Intrinsics.checkNotNullParameter(eVar, "listener");
            aVar.q = eVar;
            Unit unit = Unit.INSTANCE;
            arrayList.add(new dbb(SidePaneViewData.class, aVar));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        B4(false);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<AlbumViewData> L3() {
        SidePaneAdapter<AlbumViewData> sidePaneAdapter = new SidePaneAdapter<>(K3(), new wlk(this));
        this.D0 = sidePaneAdapter;
        sidePaneAdapter.C = this;
        return sidePaneAdapter;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        ju5.f6050a -= z4();
        ju52.f6050a -= z4();
        SidePaneSetViewModel sidePaneSetViewModel = this.E0;
        if (sidePaneSetViewModel != null) {
            sidePaneSetViewModel.D(ju5, ju52);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int P3() {
        return 2131429740;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        return 0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb jlb = new jlb();
        jlb.f5942a = 1;
        return jlb;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        int i;
        int i2;
        Resources resources;
        SidePaneSetViewModel sidePaneSetViewModel;
        SidePaneAdapter<AlbumViewData> sidePaneAdapter;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        fma Z2 = Z2();
        if (!(Z2 == null || (activity = getActivity()) == null)) {
            Intrinsics.checkNotNull(activity);
            this.M0 = new EditIconVisibilityAdjust(activity, this, Z2, new a(this));
        }
        this.J0 = (COUICollapsableAppBarLayout) view.findViewById(C1085R$id.appBarLayout);
        this.K0 = (COUICollapsingToolbarLayout) view.findViewById(C1085R$id.collapsingToolbarLayout);
        this.I0 = (RelativeLayout) view.findViewById(C1085R$id.editLayout);
        ImageView imageView = (ImageView) view.findViewById(C1085R$id.edit);
        this.G0 = imageView;
        if (imageView != null) {
            EditIconVisibilityAdjust editIconVisibilityAdjust = this.M0;
            if (editIconVisibilityAdjust != null) {
                editIconVisibilityAdjust.v(imageView);
            }
            imageView.setOnClickListener(new slk(this, 0));
        }
        TextView textView = (TextView) view.findViewById(C1085R$id.doneEdit);
        this.F0 = textView;
        if (textView != null) {
            textView.setOnClickListener(new tlk(this, 0));
            COUITextViewCompatUtil.setPressRippleDrawable(textView);
        }
        SidePaneSetViewModel sidePaneSetViewModel2 = this.E0;
        AlbumViewData albumViewData = null;
        if (sidePaneSetViewModel2 != null) {
            ListViewModel.setViewData$default(sidePaneSetViewModel2, new AlbumViewData("", 0, "", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        Context context = getContext();
        gei gei = this.N0;
        if (!(context == null || (sidePaneAdapter = this.D0) == null)) {
            dmk dmk = new dmk(context, gei);
            dmk.m = new b(this);
            dmk.l = new c(this);
            this.R0 = dmk;
            SidePaneSetViewModel sidePaneSetViewModel3 = this.E0;
            if (sidePaneSetViewModel3 != null) {
                albumViewData = sidePaneSetViewModel3.f;
            }
            Intrinsics.checkNotNullParameter(dmk, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
            a.b<uln, gy1<uln, ?>> G = sidePaneAdapter.G();
            G.getClass();
            Intrinsics.checkNotNullParameter(dmk, "viewDataBinding");
            G.a(G.b.size(), dmk, albumViewData);
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(-1);
        }
        RecyclerView recyclerView2 = this.j0;
        if (recyclerView2 != null) {
            recyclerView2.addOnItemTouchListener(this.W0);
        }
        RecyclerView recyclerView3 = this.j0;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment$doViewCreated$5

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ SidePaneFragment f1290a;

                {
                    this.f1290a = r1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView4, int i3) {
                    int i4;
                    Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                    super.onScrollStateChanged(recyclerView4, i3);
                    SidePaneFragment sidePaneFragment = this.f1290a;
                    COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = sidePaneFragment.K0;
                    if (cOUICollapsingToolbarLayout == null) {
                        i4 = sidePaneFragment.i1(true);
                    } else if ((!cOUICollapsingToolbarLayout.isExpanded() || cOUICollapsingToolbarLayout.isCollapsed()) && (cOUICollapsingToolbarLayout.isExpanded() || cOUICollapsingToolbarLayout.isCollapsed())) {
                        i4 = sidePaneFragment.i1(true);
                    } else {
                        i4 = sidePaneFragment.getResources().getDimensionPixelSize(C1083R$dimen.app_side_fragment_padding_bottom);
                    }
                    recyclerView4.setPadding(recyclerView4.getPaddingLeft(), recyclerView4.getPaddingTop(), recyclerView4.getPaddingRight(), i4);
                }
            });
        }
        SidePaneAdapter<AlbumViewData> sidePaneAdapter2 = this.D0;
        if (sidePaneAdapter2 != null) {
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new DragItemTouchHelperCallback(sidePaneAdapter2, gei));
            itemTouchHelper.attachToRecyclerView(this.j0);
            this.O0 = itemTouchHelper;
        }
        int i3 = this.P0;
        if (!(i3 == -1 || (sidePaneSetViewModel = this.E0) == null)) {
            sidePaneSetViewModel.selectItem(i3, true);
        }
        SidePaneLayout sidePaneLayout = this.L0;
        if (sidePaneLayout != null) {
            int statusBarHeight = UIUtil.getStatusBarHeight(sidePaneLayout.getContext());
            Context context2 = sidePaneLayout.getContext();
            if (context2 == null || (resources = context2.getResources()) == null) {
                i2 = 0;
            } else {
                i2 = resources.getDimensionPixelSize(C1083R$dimen.app_side_pane_icon_margin_top);
            }
            View drawerView = sidePaneLayout.getDrawerView();
            if (drawerView != null) {
                drawerView.setPadding(0, statusBarHeight + i2, 0, 0);
            }
            sidePaneLayout.i();
            sidePaneLayout.post(new oc8(sidePaneLayout, 1));
        }
        ImageView imageView2 = this.H0;
        if (imageView2 != null) {
            if (!hma.k(Z2()) || this.n0) {
                i = 8;
            } else {
                i = 0;
            }
            imageView2.setVisibility(i);
        }
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = this.K0;
        if (cOUICollapsingToolbarLayout != null) {
            cOUICollapsingToolbarLayout.setEditStyle(true);
            cOUICollapsingToolbarLayout.setIsInsideSideNavigationBar(true);
        }
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsInsideSideNavigationBar(true);
            cOUIToolbar.setIsTitleCenterStyle(true);
        }
        A4(2132017319);
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = this.J0;
        if (cOUICollapsableAppBarLayout != null) {
            cOUICollapsableAppBarLayout.addOnLayoutChangeListener(new ulk(this, 0));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return C1086R$layout.app_side_pane_fragment;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        int i;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (!hma.k(Z2()) && this.n0) {
            exitSelectionMode();
        }
        TextView textView = this.F0;
        int i2 = 0;
        if (textView != null) {
            if (!hma.k(Z2()) || !this.n0) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            if (!hma.k(Z2()) || this.n0) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        C4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(SidePaneSetViewModel.class);
        this.E0 = (SidePaneSetViewModel) viewModel;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        RelativeLayout relativeLayout;
        SidePaneLayout sidePaneLayout = this.L0;
        if (sidePaneLayout != null) {
            sidePaneLayout.setIsInEditState(true);
        }
        A4(R$string.common_text_edit);
        ImageView imageView = this.G0;
        this.N0.getClass();
        gei.d(imageView);
        gei.d(this.H0);
        gei.e(this.F0);
        dmk dmk = this.R0;
        if (dmk != null && (relativeLayout = dmk.j) != null) {
            relativeLayout.setClickable(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        RelativeLayout relativeLayout;
        SidePaneLayout sidePaneLayout = this.L0;
        if (sidePaneLayout != null) {
            sidePaneLayout.setIsInEditState(false);
        }
        A4(2132017319);
        ImageView imageView = this.G0;
        this.N0.getClass();
        gei.e(imageView);
        if (hma.h(Z2())) {
            gei.e(this.H0);
        }
        gei.d(this.F0);
        dmk dmk = this.R0;
        if (dmk != null && (relativeLayout = dmk.j) != null) {
            relativeLayout.setClickable(true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new f(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R.attr.gColorPressBackground)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(C1083R$dimen.app_side_pane_album_drawable_radius)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
            listViewModel.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, styleData);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i) {
        wmc wmc;
        SidePaneSetViewModel sidePaneSetViewModel = this.E0;
        if (sidePaneSetViewModel != null) {
            boolean z = false;
            MediaObject f2 = ((fue) CollectionsKt.last(sidePaneSetViewModel.q.p(false))).f();
            SidePaneSetModel sidePaneSetModel = null;
            if (f2 instanceof wmc) {
                wmc = (wmc) f2;
            } else {
                wmc = null;
            }
            if (wmc != null) {
                SidePaneSetModel sidePaneSetModel2 = sidePaneSetViewModel.d;
                if (sidePaneSetModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumSetModel");
                } else {
                    sidePaneSetModel = sidePaneSetModel2;
                }
                z = !sidePaneSetModel.isItemExist(wmc);
            }
            if (z) {
                sidePaneSetViewModel.selectItem(-2, true);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        String str;
        boolean z;
        AlbumViewData albumViewData = (AlbumViewData) uln;
        if (!this.n0 && i != 0) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if (albumViewData != null) {
                str = albumViewData.getModelType();
            } else {
                str = null;
            }
            boolean z2 = false;
            if (!Intrinsics.areEqual(str, "/Shared/SharedAlbumSet") || vid.d()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    er4.a aVar = new er4.a(activity);
                    qlk qlk = new DialogInterface.OnClickListener(i) { // from class: com.oplus.aiunit.vision.qlk
                        public final /* synthetic */ int b;

                        {
                            this.b = r2;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            int i4 = SidePaneFragment.X0;
                            SidePaneFragment sidePaneFragment = SidePaneFragment.this;
                            Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                            vid.h(true);
                            SidePaneSetViewModel sidePaneSetViewModel = sidePaneFragment.E0;
                            if (sidePaneSetViewModel != null) {
                                sidePaneSetViewModel.selectItem(this.b - sidePaneFragment.z4(), true);
                            }
                            dialogInterface.dismiss();
                        }
                    };
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                    cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow, (DialogInterface.OnClickListener) qlk);
                    cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new rlk());
                    cOUIAlertDialogBuilder.setMessage((CharSequence) activity.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_share_album));
                    aVar.i(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title);
                    aVar.e(false);
                    aVar.a().k();
                    return;
                }
                return;
            }
            if (albumViewData != null && albumViewData.getAlbumId() == pr4.n()) {
                z2 = true;
            }
            if (z2) {
                v7c.a(new v7c(), this, null, 0.0f, 0.0f, 16);
                return;
            }
            SidePaneSetViewModel sidePaneSetViewModel = this.E0;
            if (sidePaneSetViewModel != null) {
                sidePaneSetViewModel.selectItem(i - z4(), true);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ActivityResultLauncher<Intent> activityResultLauncher = this.V0;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        this.S0 = null;
        gei gei = this.N0;
        AnimatorSet animatorSet = gei.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = gei.f4553a;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        for (Map.Entry<View, AnimatorSet> entry : gei.i.entrySet()) {
            entry.getValue().cancel();
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.removeOnItemTouchListener(this.W0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002a, code lost:
        if (r1.getIsInEditState() == true) goto L_0x002e;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onResume() {
        /*
            r7 = this;
            super.onResume()
            r0 = 0
            r7.B4(r0)
            androidx.lifecycle.LifecycleCoroutineScope r1 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r7)
            kotlinx.coroutines.Dispatchers r2 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r2 = com.oplus.aiunit.vision.tfj.b(r2)
            r3 = 0
            com.oplus.aiunit.vision.xlk r4 = new com.oplus.aiunit.vision.xlk
            r5 = 0
            r4.<init>(r7, r5)
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            boolean r1 = r7.n0
            if (r1 != 0) goto L_0x0040
            com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout r1 = r7.L0
            if (r1 == 0) goto L_0x002d
            boolean r1 = r1.getIsInEditState()
            r2 = 1
            if (r1 != r2) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r2 = r0
        L_0x002e:
            if (r2 == 0) goto L_0x0040
            com.oplus.aiunit.vision.vlk r1 = com.oplus.aiunit.vision.vlk.INSTANCE
            java.lang.String r2 = "SidePaneFragment"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r2, r3, r1)
            com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout r7 = r7.L0
            if (r7 != 0) goto L_0x003d
            goto L_0x0040
        L_0x003d:
            r7.setIsInEditState(r0)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment.onResume():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
        boolean z2;
        int i2;
        fu1<wmc, AlbumViewData> fu1;
        String str;
        if (getContext() == null) {
            kg8.o("SidePaneFragment", "onSelectionChange. fragment not attached to a context.", null);
            return;
        }
        RecyclerView recyclerView = this.j0;
        int i3 = 1;
        if (recyclerView == null || !recyclerView.isComputingLayout()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.o("SidePaneFragment", "onSelectItemChange recyclerView.isComputingLayout", null);
            return;
        }
        if (i < 0) {
            i2 = 0;
        } else {
            i2 = z4() + i;
        }
        SidePaneAdapter<AlbumViewData> sidePaneAdapter = this.D0;
        if (sidePaneAdapter != null) {
            sidePaneAdapter.notifyItemChanged(i2);
        }
        if (!z) {
            return;
        }
        if (i < 0) {
            if (i != -2) {
                if (i != -1) {
                    kg8.e("SidePaneFragment", "onSelectItemChange, position unknown", null);
                }
                i3 = 0;
            }
            this.U0 = i3;
            jma jma = this.C0;
            if (jma != null) {
                SidePaneEventType sidePaneEventType = SidePaneEventType.HEADER_CLICK;
                Bundle a2 = uic.a("position", i3);
                Unit unit = Unit.INSTANCE;
                jma.c(sidePaneEventType, a2);
                return;
            }
            return;
        }
        SidePaneSetViewModel sidePaneSetViewModel = this.E0;
        if (sidePaneSetViewModel != null && (fu1 = sidePaneSetViewModel.g) != null) {
            AlbumViewData albumViewData = fu1.b[i % fu1.n];
            if (albumViewData != null) {
                str = albumViewData.getModelType();
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "/Local/RecycleAlbum")) {
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new ylk(this, albumViewData, null), 2, null);
                return;
            }
            jma jma2 = this.C0;
            if (jma2 != null) {
                SidePaneEventType sidePaneEventType2 = SidePaneEventType.ITEM_CLICK;
                Bundle bundle = new Bundle();
                bundle.putParcelable("viewData", albumViewData);
                Unit unit2 = Unit.INSTANCE;
                jma2.c(sidePaneEventType2, bundle);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean t4(int i, boolean z) {
        SidePaneSetViewModel sidePaneSetViewModel = this.E0;
        if (sidePaneSetViewModel != null) {
            return sidePaneSetViewModel.selectItem(i, true);
        }
        this.P0 = i;
        return true;
    }

    public final int z4() {
        SidePaneAdapter<AlbumViewData> sidePaneAdapter = this.D0;
        if (sidePaneAdapter != null) {
            return sidePaneAdapter.F();
        }
        return 0;
    }
}
