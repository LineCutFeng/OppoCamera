package com.oplus.aiunit.vision;

import android.text.Editable;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.gallery.sharepage.moreshare.AllItemPanelFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gn5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4665a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ gn5(Fragment fragment, int i) {
        this.f4665a = i;
        this.b = fragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        rug rug;
        int i3 = this.f4665a;
        Fragment fragment = this.b;
        switch (i3) {
            case 0:
                DiySizePanelFragment diySizePanelFragment = (DiySizePanelFragment) fragment;
                int i4 = DiySizePanelFragment.o;
                Intrinsics.checkNotNullParameter(diySizePanelFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "it");
                DiySizeContentFragment N1 = diySizePanelFragment.N1();
                int i5 = 0;
                N1.T1(false, false);
                N1.O1(false, false);
                N1.Q1(false);
                N1.S1(false, false);
                if (N1.P1()) {
                    DiySizePanelFragment.a aVar = diySizePanelFragment.e;
                    if (aVar != null) {
                        DiySizeContentFragment N12 = diySizePanelFragment.N1();
                        String string = N12.getResources().getString(R$string.picture3d_aiidphoto_diy);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        COUIEditText cOUIEditText = N12.f;
                        if (cOUIEditText == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                            cOUIEditText = null;
                        }
                        Editable text = cOUIEditText.getText();
                        if (text == null || text.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            COUIEditText cOUIEditText2 = N12.f;
                            if (cOUIEditText2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                                cOUIEditText2 = null;
                            }
                            i = Integer.parseInt(String.valueOf(cOUIEditText2.getText()));
                        } else {
                            i = 0;
                        }
                        COUIEditText cOUIEditText3 = N12.g;
                        if (cOUIEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                            cOUIEditText3 = null;
                        }
                        Editable text2 = cOUIEditText3.getText();
                        if (text2 == null || text2.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            COUIEditText cOUIEditText4 = N12.g;
                            if (cOUIEditText4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                                cOUIEditText4 = null;
                            }
                            i2 = Integer.parseInt(String.valueOf(cOUIEditText4.getText()));
                        } else {
                            i2 = 0;
                        }
                        COUIEditText cOUIEditText5 = N12.h;
                        if (cOUIEditText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                            cOUIEditText5 = null;
                        }
                        Editable text3 = cOUIEditText5.getText();
                        if (text3 == null || text3.length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            COUIEditText cOUIEditText6 = N12.h;
                            if (cOUIEditText6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                                cOUIEditText6 = null;
                            }
                            i5 = Integer.parseInt(String.valueOf(cOUIEditText6.getText()));
                        }
                        if (N12.m) {
                            rug = new rug(string, 0, i, i2, i5, true, -1);
                        } else {
                            rug = new rug(string, 1, i, i2, i5, true, -1);
                        }
                        aVar.b(rug);
                    }
                    PanelFragment panelFragment = diySizePanelFragment.g;
                    if (panelFragment != null) {
                        panelFragment.dismiss();
                    }
                    diySizePanelFragment.e = null;
                }
                return true;
            default:
                return AllItemPanelFragment.initToolbar$lambda$3$lambda$2$lambda$1((AllItemPanelFragment) fragment, menuItem);
        }
    }
}
