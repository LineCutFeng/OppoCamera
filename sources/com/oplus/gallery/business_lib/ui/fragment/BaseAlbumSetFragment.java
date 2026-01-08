package com.oplus.gallery.business_lib.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dvl;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.km1;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.lm1;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumSetManager;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.support.appcompat.R$drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumSetFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseListFragment;", "Lcom/oplus/aiunit/vision/wmc;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n162#2,8:365\n162#2,8:373\n1#3:381\n*S KotlinDebug\n*F\n+ 1 BaseAlbumSetFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment\n*L\n260#1:365,8\n267#1:373,8\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseAlbumSetFragment extends BaseListFragment<wmc, AlbumViewData> {
    public static final /* synthetic */ int F0 = 0;
    public final Lazy C0 = LazyKt.lazy(new e(this));
    public BottomMenuHelper D0;
    public boolean E0;

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13697a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            this.f13697a = BaseAlbumSetFragment.this.n0;
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            int i = BaseAlbumSetFragment.F0;
            BaseAlbumSetFragment baseAlbumSetFragment = BaseAlbumSetFragment.this;
            baseAlbumSetFragment.v3(baseAlbumSetFragment.F, new dvl(baseAlbumSetFragment));
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = BaseAlbumSetFragment.F0;
            COUIToolbar cOUIToolbar = BaseAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            this.f13697a = z;
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setSubtitle(CharSequence charSequence) {
            boolean z = this.f13697a;
            BaseAlbumSetFragment baseAlbumSetFragment = BaseAlbumSetFragment.this;
            if (z) {
                int i = BaseAlbumSetFragment.F0;
                COUIToolbar cOUIToolbar = baseAlbumSetFragment.F;
                if (cOUIToolbar != null) {
                    cOUIToolbar.setSubtitle("");
                    return;
                }
                return;
            }
            int i2 = BaseAlbumSetFragment.F0;
            COUIToolbar cOUIToolbar2 = baseAlbumSetFragment.F;
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setSubtitle(charSequence);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = BaseAlbumSetFragment.F0;
            COUIToolbar cOUIToolbar = BaseAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Long> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 100L;
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseAlbumSetFragment baseAlbumSetFragment) {
            super(0);
            this.this$0 = baseAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.B4());
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseAlbumSetFragment baseAlbumSetFragment) {
            super(0);
            this.this$0 = baseAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.z4());
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseAlbumSetFragment baseAlbumSetFragment) {
            super(0);
            this.this$0 = baseAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.base_album_set_recyclerview_padding_bottom));
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ BaseAlbumSetFragment $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseAlbumSetFragment baseAlbumSetFragment) {
            super(0);
            this.$this_runCatching = baseAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeAllItemDecorations] itemDecorationCount = ");
            RecyclerView recyclerView = this.$this_runCatching.j0;
            sb.append(recyclerView != null ? Integer.valueOf(recyclerView.getItemDecorationCount()) : null);
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[removeAllItemDecorations] e = "));
        }
    }

    public int A4(int i) {
        return m6m.d(i);
    }

    public final boolean B4() {
        if (Z3()) {
            return O3().w;
        }
        return false;
    }

    /* renamed from: C4 */
    public void o(int i, int i2, View view, AlbumViewData albumViewData) {
        boolean z;
        kg8.c("AlbumSetFragment", 3, new km1(albumViewData));
        if (albumViewData != null) {
            boolean z2 = false;
            if (this.n0) {
                Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                if (supportedAbilities != null) {
                    z2 = supportedAbilities.getBoolean("isSupportDelete");
                }
                if (!z2) {
                    kg8.c("AlbumSetFragment", 3, lm1.INSTANCE);
                    return;
                }
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    listViewModel.toggleItemSelection(albumViewData.getPosition());
                    return;
                }
                return;
            }
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            pkh pkh = new pkh("router://main/album_fragment");
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            if (supportedAbilities2 != null) {
                z = supportedAbilities2.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM);
            } else {
                z = false;
            }
            Bundle supportedAbilities3 = albumViewData.getSupportedAbilities();
            if (supportedAbilities3 != null) {
                z2 = supportedAbilities3.getBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM);
            }
            if (z) {
                bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "user_created_album");
            } else if (z2) {
                bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "non_system_app_album");
            }
            bundle.putParcelable("albumViewData.key", albumViewData);
            BaseFragment.D2(this, null, 0, pkh, null, null, bundle, iArr, 27);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0038 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0011, B:15:0x0020, B:18:0x0028, B:19:0x0032, B:22:0x0038, B:23:0x0040), top: B:30:0x0004 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D4() {
        /*
            r6 = this;
            java.lang.String r0 = "AlbumSetFragment"
            r1 = 3
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x0047
            androidx.recyclerview.widget.RecyclerView r3 = r6.j0     // Catch: all -> 0x0047
            if (r3 == 0) goto L_0x0035
            int r4 = r3.getItemDecorationCount()     // Catch: all -> 0x0047
            r5 = 1
            if (r4 <= 0) goto L_0x0019
            boolean r4 = r3.isComputingLayout()     // Catch: all -> 0x0047
            if (r4 != 0) goto L_0x0019
            r4 = r5
            goto L_0x001a
        L_0x0019:
            r4 = 0
        L_0x001a:
            if (r4 == 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            if (r3 == 0) goto L_0x0035
            int r4 = r3.getItemDecorationCount()     // Catch: all -> 0x0047
            int r4 = r4 - r5
        L_0x0025:
            r5 = -1
            if (r5 >= r4) goto L_0x0032
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r5 = r3.getItemDecorationAt(r4)     // Catch: all -> 0x0047
            r3.removeItemDecoration(r5)     // Catch: all -> 0x0047
            int r4 = r4 + -1
            goto L_0x0025
        L_0x0032:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0047
            goto L_0x0036
        L_0x0035:
            r3 = r2
        L_0x0036:
            if (r3 != 0) goto L_0x0040
            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment$f r3 = new com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment$f     // Catch: all -> 0x0047
            r3.<init>(r6)     // Catch: all -> 0x0047
            com.oplus.aiunit.vision.kg8.H(r0, r1, r3)     // Catch: all -> 0x0047
        L_0x0040:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0047
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x0047
            goto L_0x0052
        L_0x0047:
            r6 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
        L_0x0052:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x0061
            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment$g r3 = new com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment$g
            r3.<init>(r6)
            r6 = 4
            com.oplus.aiunit.vision.kg8.s(r0, r1, r2, r3, r6)
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment.D4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public TemplateFragment.b E3() {
        return new a();
    }

    public final void E4() {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        ActionBar supportActionBar2;
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity2 = null;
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

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, this.k0, new c(this), new d(this), 0, 34)));
        }
        return arrayList;
    }

    public final void F4(int i, int i2) {
        COUIToolbar cOUIToolbar;
        String str;
        uim a3 = a3();
        if ((a3 == null || !a3.b) && (cOUIToolbar = this.F) != null) {
            if (i2 == 0) {
                str = getResources().getString(i);
            } else {
                str = getResources().getQuantityString(R$plurals.base_title_has_select, i2, Integer.valueOf(i2));
            }
            cOUIToolbar.setTitle(str);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean N3() {
        return this instanceof PersonPetGroupAlbumSetFragment;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int P3() {
        return R$id.recycler_view;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public int Q3() {
        return ((Number) this.C0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int S2() {
        return k().f14055a.f14056a.intValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        aVar.f(S2());
        aVar.d = (int) context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_horizontal_page_margin);
        aVar.e((int) context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_horizontal_gap));
        aVar.g(context.getResources().getInteger(R$integer.base_album_set_list_column));
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_bottom_gap);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        BaseActivity baseActivity;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.q0 = (RecyclerViewFastScroller) view.findViewById(R$id.fastScroller);
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        this.D0 = new BottomMenuHelper(baseActivity, this.k0);
        fma Z2 = Z2();
        if (!(Z2 == null || !g3() || (view3 = this.v) == null)) {
            new PageLayoutDisabledAdjust(this, Z2, b.INSTANCE).v(view3);
        }
        if (o2() && (view2 = this.v) != null) {
            new DropAlbumSetManager(this).f(view2);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int Y2() {
        return R$string.base_no_photo_or_video_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.base_fragment_normal_album_set;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void b3() {
        k3(0);
        super.b3();
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), Q3());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean c4() {
        Object obj;
        StyleData style;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == 0 || (style = listViewModel.getStyle(StyleType.TYPE_THUMB_STYLE)) == null) {
            obj = null;
        } else {
            obj = style.get((Object) StyleData.KEY_THUMB_SIZE_TYPE);
        }
        int A4 = A4(K3().h);
        boolean z = false;
        if (obj != null && obj.equals(Integer.valueOf(A4))) {
            z = true;
        }
        return !z;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void f4() {
        x3();
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.h(true);
        }
        O3().X(true);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void g4() {
        b3();
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.h(false);
        }
        O3().X(false);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean i3() {
        return !(this instanceof PersonPetGroupAlbumSetFragment);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        BottomMenuHelper bottomMenuHelper = this.D0;
        if (bottomMenuHelper != null) {
            bottomMenuHelper.c = menuItem.getItemId();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void k3(int i) {
        boolean z;
        RecyclerView recyclerView;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            if (Q2.getVisibility() == 8 || !this.E0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Q2 = null;
            }
            if (!(Q2 == null || (recyclerView = this.j0) == null)) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i);
            }
        }
        RecyclerViewFastScroller recyclerViewFastScroller = this.q0;
        if (recyclerViewFastScroller != null) {
            recyclerViewFastScroller.setTrackMarginBottom(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void l3() {
        BottomMenuHelper bottomMenuHelper = this.D0;
        if (bottomMenuHelper != null) {
            bottomMenuHelper.k0();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            Resources resources = getResources();
            int i = R$dimen.base_album_item_sub_cover_image_corner_radius;
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(resources.getDimension(i)));
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(A4(K3().h)));
            Resources resources2 = getResources();
            int i2 = com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width;
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(resources2.getDimension(i2)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
            int i3 = R$attr.gColorPressBackground;
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i3)));
            StyleData copy = styleData.copy();
            copy.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(i2)));
            StyleData copy2 = styleData.copy();
            copy2.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_padding)));
            copy2.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(K3().h));
            copy2.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(K3().h));
            copy2.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_gap)));
            copy2.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i3)));
            StyleData copy3 = styleData.copy();
            copy3.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i3)));
            copy3.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(i)));
            copy2.put(StyleData.KEY_SUB_STYLE, copy3);
            StyleData styleData2 = new StyleData();
            styleData2.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(i)));
            styleData2.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i3)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
            listViewModel.addStyle(StyleType.TYPE_GRID_THUMB_STYLE, copy2);
            listViewModel.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, copy);
            listViewModel.addStyle(StyleType.TYPE_GRID_ITEM_MASK_THUMB_STYLE, styleData2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void m4(int i) {
        if (i == 0) {
            y4(-2);
            y3(false);
            if (isResumed() && N3()) {
                N2();
                return;
            }
            return;
        }
        y4(-1);
        c3();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BottomMenuHelper bottomMenuHelper = this.D0;
        if (bottomMenuHelper != null) {
            bottomMenuHelper.T();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void r4() {
        if (R3()) {
            TemplateFragment.a aVar = this.T;
            if (aVar != null) {
                aVar.h(this.n0);
            }
            TemplateFragment.a aVar2 = this.T;
            if (aVar2 != null) {
                aVar2.L0();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void x3() {
        super.x3();
        BottomMenuHelper bottomMenuHelper = this.D0;
        if (bottomMenuHelper != null) {
            bottomMenuHelper.k(Q2());
        }
        k3(R2());
    }

    public final boolean z4() {
        if (!Z3() || O3().v) {
            return false;
        }
        return true;
    }
}
