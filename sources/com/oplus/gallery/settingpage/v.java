package com.oplus.gallery.settingpage;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.b4b;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.c3k;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class v extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15410a;

    public v(SettingsActivity.SettingFragment settingFragment) {
        this.f15410a = settingFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        SettingsActivity.SettingFragment settingFragment = this.f15410a;
        if (booleanValue) {
            int i = SettingsActivity.SettingFragment.R;
            settingFragment.getClass();
            bja bja = (bja) ((GalleryApplication) zt4.f13129a).a(bja.class);
            if (bja != null) {
                Boolean A1 = bja.A1("authorize_share_album");
                yfa.b(bja);
                if (A1 == null || !A1.booleanValue()) {
                    FragmentActivity activity = settingFragment.getActivity();
                    if (activity != null) {
                        int i2 = mwe.f7357a;
                        mwe.h(activity, new mwe.c() { // from class: com.oplus.aiunit.vision.z2k
                            @Override // com.oplus.aiunit.vision.mwe.c
                            public final void b() {
                                int i3 = SettingsActivity.SettingFragment.R;
                                SettingsActivity.SettingFragment settingFragment2 = SettingsActivity.SettingFragment.this;
                                settingFragment2.getClass();
                                bja bja2 = (bja) ((GalleryApplication) zt4.f13129a).a(bja.class);
                                if (bja2 != null) {
                                    bja2.r8("authorize_share_album");
                                    yfa.b(bja2);
                                }
                                vid.h(true);
                                settingFragment2.Y1(true);
                                settingFragment2.O1(true);
                            }
                        }, null);
                    }
                }
            }
            if (!vid.d()) {
                FragmentActivity activity2 = settingFragment.getActivity();
                if (activity2 != null) {
                    er4.a aVar = new er4.a(activity2);
                    int i3 = R$string.authorizing_option_allow;
                    b4b b4b = new b4b(settingFragment, 2);
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                    cOUIAlertDialogBuilder.setPositiveButton(i3, (DialogInterface.OnClickListener) b4b);
                    cOUIAlertDialogBuilder.setNegativeButton(R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new c3k());
                    cOUIAlertDialogBuilder.setMessage((CharSequence) settingFragment.getString(R$string.authorizing_request_network_share_album));
                    aVar.i(R$string.authorizing_request_network_title);
                    aVar.e(false);
                    aVar.a().k();
                }
            } else {
                settingFragment.O1(true);
            }
        } else {
            int i4 = SettingsActivity.SettingFragment.R;
            settingFragment.O1(false);
        }
        return false;
    }
}
