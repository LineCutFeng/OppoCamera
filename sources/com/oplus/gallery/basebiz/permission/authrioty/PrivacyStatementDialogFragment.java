package com.oplus.gallery.basebiz.permission.authrioty;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementDialogFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.d;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyStatementDialogFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/basebiz/permission/authrioty/PrivacyStatementDialogFragment;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "<init>", "()V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PrivacyStatementDialogFragment extends PanelDialog {
    public static final /* synthetic */ int s = 0;
    public final Lazy r = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PrivacyStatementDialogFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<PrivacyStatementContentFragment> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PrivacyStatementContentFragment invoke() {
            return new PrivacyStatementContentFragment();
        }
    }

    public final void U1(AppUiResponder.b bVar) {
        int i;
        Context context = getContext();
        if (context != null) {
            if (ogj.o(context)) {
                i = bVar.b.f14056a.intValue() - (context.getResources().getDimensionPixelSize(R$dimen.privacy_content_vertical_margin_screen) * 2);
            } else {
                i = Math.min(bVar.b.f14056a.intValue() - context.getResources().getDimensionPixelSize(R$dimen.privacy_content_vertical_margin_screen), context.getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_max_height));
            }
            setHeight(i);
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        U1(bVar);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.coui.appcompat.panel.COUIBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        kg8.e("PrivacyStatementDialogFragment", "dismiss.", null);
        FragmentActivity activity = getActivity();
        if (activity != null && (activity.isDestroyed() || activity.isFinishing())) {
            kg8.e("PrivacyStatementDialogFragment", "dismiss, activity is destroyed or finish", null);
        } else if (getFragmentManager() == null) {
            kg8.e("PrivacyStatementDialogFragment", "dismiss, fragmentManager is null", null);
        } else {
            super.dismiss();
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.l = false;
        setCanPullUp(false);
        setDraggable(false);
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment((PrivacyStatementContentFragment) this.r.getValue());
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(null);
        panelFragment.setNavColor(null);
        panelFragment.setDragViewVisibility(8);
        this.j = new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.r2i
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                int i = PrivacyStatementDialogFragment.s;
                PrivacyStatementDialogFragment privacyStatementDialogFragment = PrivacyStatementDialogFragment.this;
                Intrinsics.checkNotNullParameter(privacyStatementDialogFragment, "this$0");
                ((PrivacyStatementContentFragment) privacyStatementDialogFragment.r.getValue()).getClass();
            }
        };
        S1(panelFragment);
        d N1 = N1();
        if (N1 != null) {
            U1(N1.k());
        }
    }
}
