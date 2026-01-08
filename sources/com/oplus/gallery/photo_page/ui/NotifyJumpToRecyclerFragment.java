package com.oplus.gallery.photo_page.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bna;
import com.oplus.aiunit.vision.bpe;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.jm2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qim;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.z1l;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotifyJumpToRecyclerFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/NotifyJumpToRecyclerFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NotifyJumpToRecyclerFragment extends BaseFragment {
    public static final /* synthetic */ int E = 0;
    public COUIToolbar C;
    public final ActivityResultLauncher<Intent> D;

    /* compiled from: NotifyJumpToRecyclerFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a extends bpe {
        public final /* synthetic */ NotifyJumpToRecyclerFragment b;

        /* compiled from: NotifyJumpToRecyclerFragment.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0834a extends Lambda implements Function0<String> {
            public static final C0834a INSTANCE = new C0834a();

            public C0834a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onSystemBarChanged showStatusBar";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment) {
            super(notifyJumpToRecyclerFragment);
            this.b = notifyJumpToRecyclerFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Fragment fragment = this.f7440a;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IFragmentSystemBarController");
            com.oplus.gallery.foundation.ui.systembar.b bVar = (com.oplus.gallery.foundation.ui.systembar.b) fragment;
            boolean z2 = true;
            Insets d = qol.d(windowInsetsCompat, true);
            int B = ((bna) fragment).B(true);
            if (bVar.W()) {
                i = d.bottom;
            } else {
                i = 0;
            }
            bVar.I0(d.left, B, d.right, i);
            NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment = this.b;
            SystemBarController.Impl impl = notifyJumpToRecyclerFragment.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "isStatusBarVisible");
            Window window = systemBarController.f14020a;
            if (window != null) {
                View decorView = window.getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
                Intrinsics.checkNotNullParameter(decorView, "<this>");
                qol.f(decorView, "isStatusBarVisible");
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
                if (rootWindowInsets != null) {
                    z2 = rootWindowInsets.isVisible(WindowInsetsCompat.Type.statusBars());
                }
            }
            if (!z2) {
                kg8.c("NotifyJumpToRecyclerFragment", 3, C0834a.INSTANCE);
                notifyJumpToRecyclerFragment.R1();
            }
        }
    }

    /* compiled from: NotifyJumpToRecyclerFragment.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ActivityResult $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivityResult activityResult) {
            super(0);
            this.$it = activityResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resultLauncher privacy password result " + this.$it.getResultCode();
        }
    }

    public NotifyJumpToRecyclerFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.kmd
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                int i = NotifyJumpToRecyclerFragment.E;
                NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment = NotifyJumpToRecyclerFragment.this;
                Intrinsics.checkNotNullParameter(notifyJumpToRecyclerFragment, "this$0");
                kg8.c("NotifyJumpToRecyclerFragment", 3, new NotifyJumpToRecyclerFragment.b(activityResult));
                if (activityResult.getResultCode() == -1) {
                    notifyJumpToRecyclerFragment.G2();
                } else {
                    notifyJumpToRecyclerFragment.q2();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.D = registerForActivityResult;
    }

    public final void G2() {
        String str;
        Bundle bundle = new Bundle();
        bundle.putString("media-path", z1l.f12809a.toString());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            str = activity.getString(R$string.main_title_recycle);
        } else {
            str = null;
        }
        bundle.putString("album_title", str);
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        int i = R$id.base_fragment_container;
        pkh pkh = new pkh("router://main/recycle_fragment");
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        i58.e(parentFragmentManager, 1, i, pkh, null, null, bundle, (BaseActivity) activity2, true, null, 0, 792);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.C = (COUIToolbar) view.findViewById(com.oplus.gallery.photo_page.R$id.toolbar);
        setHasOptionsMenu(true);
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.setSupportActionBar(this.C);
            ActionBar supportActionBar = baseActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
            COUIToolbar cOUIToolbar = this.C;
            if (cOUIToolbar != null) {
                cOUIToolbar.setNavigationOnClickListener(new jm2(baseActivity, 1));
            }
        }
        COUIToolbar cOUIToolbar2 = this.C;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.postDelayed(new qim(this, 5), 200);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_notify_jump_to_recycle;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}
