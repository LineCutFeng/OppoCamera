package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class w2k implements OnCloudSwitchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f11536a;

    public /* synthetic */ w2k(SettingsActivity.SettingFragment settingFragment) {
        this.f11536a = settingFragment;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
    public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
        int i = SettingsActivity.SettingFragment.R;
        SettingsActivity.SettingFragment settingFragment = this.f11536a;
        settingFragment.getClass();
        if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC) {
            settingFragment.S1(new ti7(settingFragment));
        }
    }
}
