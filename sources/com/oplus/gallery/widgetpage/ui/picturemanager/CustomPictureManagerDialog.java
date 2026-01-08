package com.oplus.gallery.widgetpage.ui.picturemanager;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPictureManagerDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class CustomPictureManagerDialog extends PanelDialog {
    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CustomPictureManagerFragment customPictureManagerFragment = new CustomPictureManagerFragment();
        customPictureManagerFragment.setArguments(getArguments());
        Unit unit = Unit.INSTANCE;
        Context context = getContext();
        int i = R$attr.couiColorBackgroundElevatedWithCard;
        Integer valueOf = Integer.valueOf(COUIContextUtil.getAttrColor(context, i));
        Integer valueOf2 = Integer.valueOf(COUIContextUtil.getAttrColor(getContext(), i));
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment(customPictureManagerFragment);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(valueOf2);
        S1(panelFragment);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
