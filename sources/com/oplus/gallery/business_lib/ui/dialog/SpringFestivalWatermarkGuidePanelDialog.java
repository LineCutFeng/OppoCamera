package com.oplus.gallery.business_lib.ui.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentKt;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.amk;
import com.oplus.aiunit.vision.p4l;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.vnk;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuidePanelDialog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.panel.R$styleable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpringFestivalWatermarkGuidePanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/SpringFestivalWatermarkGuidePanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SpringFestivalWatermarkGuidePanelDialog extends PanelDialog {
    public static final /* synthetic */ int s = 0;
    public String r;

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onCreate(Bundle bundle) {
        String str;
        int i;
        TypedArray obtainStyledAttributes;
        int i2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("request_key")) == null) {
            str = "";
        }
        this.r = str;
        SystemBarController systemBarController = new SystemBarController(P1());
        Context context = getContext();
        if (!(context == null || (obtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, 0, 0)) == null)) {
            int i3 = R$styleable.COUIBottomSheetDialog_panelBackgroundTintColor;
            SystemBarController.Impl impl = systemBarController.b;
            SystemBarController systemBarController2 = SystemBarController.this;
            qol.a(impl, systemBarController2.f14020a, "getNaviBarColor");
            Window window = systemBarController2.f14020a;
            if (window == null) {
                i2 = 0;
            } else {
                i2 = window.getNavigationBarColor();
            }
            int color = obtainStyledAttributes.getColor(i3, i2);
            obtainStyledAttributes.recycle();
            systemBarController.y(color);
            systemBarController.q(!COUIDarkModeUtil.isNightMode(getContext()));
        }
        SpringFestivalWatermarkGuideFragment springFestivalWatermarkGuideFragment = new SpringFestivalWatermarkGuideFragment();
        springFestivalWatermarkGuideFragment.D = new amk(this, 3);
        Integer O1 = O1();
        if (O1 == null) {
            i = 0;
        } else {
            Intrinsics.checkNotNull(O1);
            i = O1.intValue();
        }
        springFestivalWatermarkGuideFragment.C = i;
        PanelFragment panelFragment = new PanelFragment();
        PanelFragment.access$600(panelFragment, springFestivalWatermarkGuideFragment);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        PanelFragment.access$700(panelFragment, false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(null);
        panelFragment.setNavColor(null);
        panelFragment.setDragViewVisibility(4);
        panelFragment.setToolbarVisibility(8);
        panelFragment.setDialogOnKeyListener(new DialogInterface.OnKeyListener(panelFragment) { // from class: com.oplus.aiunit.vision.o4l
            public final /* synthetic */ PanelFragment b;

            {
                this.b = r2;
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
                int i5 = SpringFestivalWatermarkGuidePanelDialog.s;
                SpringFestivalWatermarkGuidePanelDialog springFestivalWatermarkGuidePanelDialog = SpringFestivalWatermarkGuidePanelDialog.this;
                Intrinsics.checkNotNullParameter(springFestivalWatermarkGuidePanelDialog, "this$0");
                if (i4 == 4 && keyEvent.getAction() == 1) {
                    String str2 = springFestivalWatermarkGuidePanelDialog.r;
                    if (str2 == null) {
                        str2 = "";
                    }
                    FragmentKt.setFragmentResult(springFestivalWatermarkGuidePanelDialog, str2, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1)));
                    this.b.dismiss();
                }
                return true;
            }
        });
        panelFragment.setOnTouchOutsideListener(new p4l());
        S1(panelFragment);
        setFirstShowCollapsed(false);
        setSkipCollapsed(false);
        setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
        setDraggable(false);
        this.g = new vnk(this);
    }
}
