package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.zbn;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class u extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15409a;

    public u(SettingsActivity.SettingFragment settingFragment) {
        this.f15409a = settingFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = SettingsActivity.SettingFragment.R;
        SettingsActivity.SettingFragment settingFragment = this.f15409a;
        settingFragment.getClass();
        zbn.c(booleanValue);
        settingFragment.s.setChecked(booleanValue);
        return false;
    }
}
