package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.ajd;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ofd;
import com.oplus.aiunit.vision.pfd;
import com.oplus.aiunit.vision.qfd;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rfd;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xda;
import com.oplus.aiunit.vision.yim;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyAlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetTabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
/* loaded from: classes8.dex */
public final class MyAlbumSetTabFragment extends TemplateFragment {
    public static final /* synthetic */ int p0 = 0;
    public AppBarLayout d0;
    public COUIChipGroup e0;
    public COUIViewPager2 g0;
    public int h0;
    public boolean k0;
    public Integer l0;
    public Integer m0;
    public final Lazy f0 = LazyKt.lazy(new b(this));
    public int i0 = -1;
    public int j0 = -1;
    public final Lazy n0 = LazyKt.lazy(new a(this));
    public final MyAlbumSetTabFragment$onPageChangeListener$1 o0 = new MyAlbumSetTabFragment$onPageChangeListener$1(this);

    /* compiled from: MyAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<COUIChipGroup.OnCheckedStateChangeListener> {
        final /* synthetic */ MyAlbumSetTabFragment this$0;

        /* compiled from: MyAlbumSetTabFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0621a extends Lambda implements Function0<String> {
            public static final C0621a INSTANCE = new C0621a();

            public C0621a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "chipGroupCheckedStateChangeListener checkedIds is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MyAlbumSetTabFragment myAlbumSetTabFragment) {
            super(0);
            this.this$0 = myAlbumSetTabFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2(MyAlbumSetTabFragment myAlbumSetTabFragment, COUIChipGroup cOUIChipGroup, List list) {
            Intrinsics.checkNotNullParameter(myAlbumSetTabFragment, "this$0");
            Intrinsics.checkNotNullParameter(cOUIChipGroup, "group");
            Intrinsics.checkNotNullParameter(list, "checkedIds");
            if (list.isEmpty()) {
                kg8.H("MyAlbumSetTabFragment", 3, C0621a.INSTANCE);
                return;
            }
            Integer num = (Integer) list.get(0);
            int i = MyAlbumSetTabFragment.p0;
            if (!Intrinsics.areEqual(myAlbumSetTabFragment.D3(), num) || vid.d()) {
                COUIViewPager2 cOUIViewPager2 = myAlbumSetTabFragment.g0;
                if (cOUIViewPager2 == null) {
                    return;
                }
                if (Intrinsics.areEqual(MyAlbumSetTabFragment.B3(myAlbumSetTabFragment), num)) {
                    cOUIViewPager2.setCurrentItem(0);
                } else {
                    cOUIViewPager2.setCurrentItem(1);
                }
            } else {
                Integer B3 = MyAlbumSetTabFragment.B3(myAlbumSetTabFragment);
                if (B3 != null) {
                    int intValue = B3.intValue();
                    COUIChipGroup cOUIChipGroup2 = myAlbumSetTabFragment.e0;
                    if (cOUIChipGroup2 != null) {
                        cOUIChipGroup2.check(intValue);
                    }
                }
                Context requireContext = myAlbumSetTabFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                er4.a aVar = new er4.a(requireContext);
                int i2 = R$string.authorizing_option_allow;
                ofd ofd = new ofd(myAlbumSetTabFragment, 0);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setPositiveButton(i2, (DialogInterface.OnClickListener) ofd);
                cOUIAlertDialogBuilder.setNegativeButton(R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new pfd(0));
                cOUIAlertDialogBuilder.setMessage((CharSequence) myAlbumSetTabFragment.getString(R$string.authorizing_request_network_share_album));
                aVar.i(R$string.authorizing_request_network_title);
                aVar.e(false);
                aVar.a().k();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIChipGroup.OnCheckedStateChangeListener invoke() {
            return new qfd(this.this$0);
        }
    }

    /* compiled from: MyAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<MyAlbumSetTabAdapter> {
        final /* synthetic */ MyAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MyAlbumSetTabFragment myAlbumSetTabFragment) {
            super(0);
            this.this$0 = myAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MyAlbumSetTabAdapter invoke() {
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            return new MyAlbumSetTabAdapter(childFragmentManager, lifecycle);
        }
    }

    /* compiled from: MyAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends n58 {
        public final /* synthetic */ MyAlbumSetTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MyAlbumSetTabFragment myAlbumSetTabFragment) {
            super(myAlbumSetTabFragment);
            this.b = myAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            MyAlbumSetTabFragment myAlbumSetTabFragment = this.b;
            myAlbumSetTabFragment.O1(true);
            myAlbumSetTabFragment.N1(COUIThemeUtils.getThemeAttrColor(myAlbumSetTabFragment.getContext(), R$attr.gColorBackgroundWithCard));
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            MyAlbumSetTabFragment myAlbumSetTabFragment = this.b;
            if (z) {
                myAlbumSetTabFragment.q(myAlbumSetTabFragment.h3());
                hma.d(myAlbumSetTabFragment.Z2(), myAlbumSetTabFragment.getContext(), myAlbumSetTabFragment.P);
            }
            Insets d = qol.d(windowInsetsCompat, true);
            myAlbumSetTabFragment.I0(d.left, d.top, d.right, d.bottom);
        }
    }

    /* compiled from: MyAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onClickSelectedTabAgain() is not implemented";
        }
    }

    public static final Integer B3(MyAlbumSetTabFragment myAlbumSetTabFragment) {
        Integer num;
        View childAt;
        if (myAlbumSetTabFragment.l0 == null) {
            COUIChipGroup cOUIChipGroup = myAlbumSetTabFragment.e0;
            if (cOUIChipGroup == null || (childAt = cOUIChipGroup.getChildAt(0)) == null) {
                num = null;
            } else {
                num = Integer.valueOf(childAt.getId());
            }
            myAlbumSetTabFragment.l0 = num;
        }
        return myAlbumSetTabFragment.l0;
    }

    public final MyAlbumSetTabAdapter C3() {
        return (MyAlbumSetTabAdapter) this.f0.getValue();
    }

    public final Integer D3() {
        Integer num;
        View childAt;
        if (this.m0 == null) {
            COUIChipGroup cOUIChipGroup = this.e0;
            if (cOUIChipGroup == null || (childAt = cOUIChipGroup.getChildAt(1)) == null) {
                num = null;
            } else {
                num = Integer.valueOf(childAt.getId());
            }
            this.m0 = num;
        }
        return this.m0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        boolean z;
        xda xda;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.d0 = (AppBarLayout) view.findViewById(R$id.my_album_appbar_layout);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.my_album_toolbar);
        this.F = cOUIToolbar;
        yim.b(this, false, 2, cOUIToolbar, this.d0, 16);
        COUIToolbar cOUIToolbar2 = this.F;
        if (cOUIToolbar2 != null) {
            int itemCount = C3().getItemCount();
            for (int i = 0; i < itemCount; i++) {
                BaseFragment z2 = C3().z(i);
                if (z2 instanceof xda) {
                    xda = (xda) z2;
                } else {
                    xda = null;
                }
                if (xda != null) {
                    xda.r(cOUIToolbar2);
                }
            }
            TemplateFragment.G2(this);
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            } else {
                appCompatActivity = null;
            }
            if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
                if (this.j0 != 4 || !hma.k(Z2())) {
                    z = true;
                } else {
                    z = false;
                }
                supportActionBar.setDisplayHomeAsUpEnabled(z);
            }
            cOUIToolbar2.setIsTitleCenterStyle(false);
            cOUIToolbar2.setTitle(getText(com.oplus.gallery.basebiz.R$string.model_title_more_album));
        }
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) view.findViewById(R$id.coui_viewpager2);
        cOUIViewPager2.setUserInputEnabled(false);
        cOUIViewPager2.registerOnPageChangeCallback(this.o0);
        MyAlbumSetTabAdapter C3 = C3();
        int itemCount2 = C3().getItemCount();
        for (int i2 = 0; i2 < itemCount2; i2++) {
            BaseFragment z3 = C3().z(i2);
            if (z3 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("show_dynamic_panel", this.k0);
                bundle2.putInt("from_page", this.j0);
                z3.setArguments(bundle2);
            }
        }
        cOUIViewPager2.setAdapter(C3);
        cOUIViewPager2.setSaveEnabled(false);
        cOUIViewPager2.setDuration(100);
        cOUIViewPager2.post(new ajd(1, cOUIViewPager2, this));
        this.g0 = cOUIViewPager2;
        if (e01.c().f()) {
            View findViewById = view.findViewById(R$id.chipLinearLayout);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            ViewStub viewStub = (ViewStub) findViewById;
            Intrinsics.checkNotNullParameter(viewStub, "viewStub");
            kg8.e("ViewStubExpand", "requireView: " + Thread.currentThread().getStackTrace()[3], null);
            View inflate = viewStub.inflate();
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type T of com.oplus.gallery.basebiz.widget.ViewStubExpand");
            Intrinsics.checkNotNull(inflate);
            COUIChipGroup cOUIChipGroup = (COUIChipGroup) inflate.findViewById(R$id.chipGroup);
            this.e0 = cOUIChipGroup;
            if (cOUIChipGroup != null) {
                cOUIChipGroup.setOnCheckedStateChangeListener((COUIChipGroup.OnCheckedStateChangeListener) this.n0.getValue());
                int i3 = this.h0;
                if (i3 < 0 || i3 >= cOUIChipGroup.getChipCount()) {
                    kg8.H("MyAlbumSetTabFragment", 3, new rfd(this));
                } else {
                    cOUIChipGroup.check(cOUIChipGroup.getChipAt(this.h0).getId());
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.my_album_tab_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new c(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        COUIViewPager2 cOUIViewPager2;
        c6a c6a;
        Unit unit;
        if (isAdded() && (cOUIViewPager2 = this.g0) != null) {
            BaseFragment z = C3().z(cOUIViewPager2.getCurrentItem());
            if (z instanceof c6a) {
                c6a = (c6a) z;
            } else {
                c6a = null;
            }
            if (c6a != null) {
                c6a.m0();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("MyAlbumSetTabFragment", 3, null, d.INSTANCE, 4);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h0 = arguments.getInt("selected_tab_index", 0);
            this.k0 = arguments.getBoolean("show_dynamic_panel", false);
            this.j0 = arguments.getInt("from_page", -1);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        super.onResume();
        if (this.j0 != 4 || !hma.k(Z2())) {
            z = true;
        } else {
            z = false;
        }
        TemplateFragment.t3(this, z);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        BaseFragment z;
        COUIViewPager2 cOUIViewPager2 = this.g0;
        if (cOUIViewPager2 == null || (z = C3().z(cOUIViewPager2.getCurrentItem())) == null) {
            return true;
        }
        return z.q2();
    }
}
