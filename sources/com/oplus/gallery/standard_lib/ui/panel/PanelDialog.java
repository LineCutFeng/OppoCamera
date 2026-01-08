package com.oplus.gallery.standard_lib.ui.panel;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import com.coui.appcompat.grid.COUIPercentUtils;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mk4;
import com.oplus.aiunit.vision.pf5;
import com.oplus.aiunit.vision.rf5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.support.grid.R$integer;

/* loaded from: classes10.dex */
public class PanelDialog extends COUIBottomSheetDialogFragment implements com.oplus.gallery.foundation.uikit.responsiveui.c {
    public COUIBottomSheetDialog d;
    public f f;
    public d g;
    public a h;
    public DialogInterface.OnCancelListener j;
    public e k;
    public c m;
    public COUIBottomSheetDialog.OnAnimationListener p;
    public boolean e = false;
    public boolean i = false;
    public boolean l = true;
    public final String n = getClass().getSimpleName();
    public Pair<String, FragmentResultListener> o = null;
    public Menu q = null;

    /* loaded from: classes10.dex */
    public class a implements OnBackInvokedCallback {
        public a() {
            PanelDialog.this = r1;
        }

        public final void onBackInvoked() {
            d dVar = PanelDialog.this.g;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    /* loaded from: classes10.dex */
    public class b implements d {
        public b() {
            PanelDialog.this = r1;
        }

        @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.d
        public final void a() {
            PanelDialog.this.dismiss();
        }
    }

    /* loaded from: classes10.dex */
    public interface c {
    }

    /* loaded from: classes10.dex */
    public interface d {
        void a();
    }

    /* loaded from: classes10.dex */
    public interface e {
    }

    /* loaded from: classes10.dex */
    public interface f {
        void onDismiss();
    }

    /* loaded from: classes10.dex */
    public interface g {
        void t0();
    }

    public static /* synthetic */ void M1(PanelDialog panelDialog) {
        panelDialog.getClass();
        try {
            super.backToFirstPanel();
        } catch (Exception e2) {
            kg8.o("PanelDialog", "backToFirstPanel", e2);
        }
    }

    @Nullable
    public final com.oplus.gallery.foundation.uikit.responsiveui.d N1() {
        if (getActivity() instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            return (com.oplus.gallery.foundation.uikit.responsiveui.d) getActivity();
        }
        return null;
    }

    @Nullable
    public final Integer O1() {
        com.oplus.gallery.foundation.uikit.responsiveui.d N1 = N1();
        if (N1 != null) {
            return Integer.valueOf((int) COUIPercentUtils.calculateWidth((float) N1.k().f14055a.f14056a.intValue(), getResources().getInteger(R$integer.grid_guide_column_bottom_sheet_dialog), COUIPercentUtils.getTotalGridSize(getContext()), 0, getContext()));
        }
        return null;
    }

    public final Window P1() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.d;
        if (cOUIBottomSheetDialog != null) {
            return cOUIBottomSheetDialog.getWindow();
        }
        return null;
    }

    @NonNull
    /* renamed from: Q1 */
    public COUIBottomSheetDialog onCreateDialog(@Nullable Bundle bundle) {
        boolean z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = (COUIBottomSheetDialog) super.onCreateDialog(bundle);
        this.d = cOUIBottomSheetDialog;
        cOUIBottomSheetDialog.setOnCancelListener(this.j);
        Window P1 = P1();
        if (getContext() != null) {
            new SystemBarController(P1).y(getContext().getColor(R$color.common_navbar_bg_color_panel));
        }
        mk4.f7211a.getClass();
        if (mk4.f) {
            P1.setColorMode(1);
        }
        e eVar = this.k;
        if (eVar != null) {
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.d;
            rf5 rf5 = (rf5) ((pf5) eVar).f8478a;
            rf5.getClass();
            Window window = cOUIBottomSheetDialog2.getWindow();
            if (window != null) {
                BaseActivity baseActivity = rf5.f9442a;
                if (1 == baseActivity.getResources().getConfiguration().orientation) {
                    z = true;
                } else {
                    z = false;
                }
                baseActivity.y(0);
                if (!z) {
                    window.setFlags(1024, 1024);
                    baseActivity.I(false);
                } else {
                    baseActivity.I(true);
                }
            }
        }
        this.d.setAnimationListener(this.p);
        return this.d;
    }

    public final void R1(String str, FragmentResultListener fragmentResultListener) {
        if (getContext() != null) {
            getParentFragmentManager().setFragmentResultListener(str, this, fragmentResultListener);
        } else {
            this.o = new Pair<>(str, fragmentResultListener);
        }
    }

    public final void S1(PanelFragment panelFragment) {
        super.setMainPanelFragment(panelFragment);
    }

    public final void T1(FragmentManager fragmentManager) {
        super.show(fragmentManager, (String) null);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment
    public final void backToFirstPanel() {
        View view = getView();
        if (view != null) {
            view.post(new d73(this, 6));
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!this.e) {
            this.e = true;
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (this.o != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Pair<String, FragmentResultListener> pair = this.o;
            parentFragmentManager.setFragmentResultListener((String) pair.first, this, (FragmentResultListener) pair.second);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
        if (!this.i) {
            this.i = true;
            DialogInterface.OnCancelListener onCancelListener = this.j;
            if (onCancelListener != null) {
                onCancelListener.onCancel(dialogInterface);
            }
            super.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && bundle.getBoolean("save_status_flag", false)) {
            dismiss();
        }
        com.oplus.gallery.foundation.uikit.responsiveui.d N1 = N1();
        if (N1 != null) {
            N1.w(this, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        this.q = menu;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.h = new a();
        this.g = new b();
        this.d.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, this.h);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        kg8.d("PanelDialog", "onDestroy: <" + this.n + ">");
        com.oplus.gallery.foundation.uikit.responsiveui.d N1 = N1();
        if (N1 != null) {
            N1.l(this);
        }
        this.k = null;
        this.f = null;
        this.j = null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Menu menu = this.q;
            if (menu != null) {
                activity.onCreatePanelMenu(0, menu);
            }
            ((AppCompatActivity) activity).setSupportActionBar(null);
        }
        this.q = null;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.d;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.h);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (!this.e) {
            this.e = true;
        }
        f fVar = this.f;
        if (fVar != null) {
            fVar.onDismiss();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        kg8.d("PanelDialog", "onPause: <" + this.n + ">");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        kg8.d("PanelDialog", "onResume: <" + this.n + ">");
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("save_status_flag", true);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Context context;
        c cVar = this.m;
        if (!(cVar == null || (context = com.oplus.gallery.videoeditorpage.memories.business.music.a.this.f1891a) == null || !(context instanceof MemoriesActivity))) {
            ((MemoriesActivity) context).l0();
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        Context context;
        c cVar = this.m;
        if (!(cVar == null || (context = com.oplus.gallery.videoeditorpage.memories.business.music.a.this.f1891a) == null || !(context instanceof MemoriesActivity))) {
            ((MemoriesActivity) context).n0();
        }
        super.onStop();
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment
    public final void dismiss(boolean z) {
        if (getDialog() instanceof COUIBottomSheetDialog) {
            ((COUIBottomSheetDialog) getDialog()).dismiss(z);
        } else {
            super.dismiss();
        }
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(@NonNull AppUiResponder.b bVar) {
    }
}
