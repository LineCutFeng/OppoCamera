package com.oplus.gallery.settingpage;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.z1k;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class r implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15406a;

    public r(SettingsActivity.SettingFragment settingFragment) {
        this.f15406a = settingFragment;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String str;
        kg8.e("SettingsActivity", "[onPreferenceChanged] editorSave newValue: " + obj.toString(), null);
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = "";
        }
        SettingsActivity.SettingFragment settingFragment = this.f15406a;
        FragmentActivity activity = settingFragment.getActivity();
        int i = 0;
        if (TextUtils.isEmpty(str) || activity == null || activity.isFinishing()) {
            kg8.K("SettingsActivity", "[onPreferenceChanged] cannot set value", null);
            return false;
        } else if (settingFragment.F == null || settingFragment.u.getAssignment() == str) {
            return false;
        } else {
            settingFragment.u.setAssignment(str);
            if (settingFragment.getString(R$string.setting_pref_editor_save_mode_new).equals(str)) {
                i = 1;
            } else if (!settingFragment.getString(R$string.setting_pref_editor_save_mode_overwrite).equals(str)) {
                i = 2;
            }
            settingFragment.F.k3(i);
            ynm.c(kom.b, "2006003001", "2006003", null, false, new z1k(i), 12);
            return true;
        }
    }
}
