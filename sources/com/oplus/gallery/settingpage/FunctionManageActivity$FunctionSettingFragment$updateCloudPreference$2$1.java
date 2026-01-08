package com.oplus.gallery.settingpage;

import androidx.preference.Preference;
import com.oplus.aiunit.vision.e01;
import kotlin.Metadata;

/* compiled from: FunctionManageActivity.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/settingpage/FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$2$1", "Landroidx/preference/Preference$OnPreferenceChangeListener;", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$2$1 implements Preference.OnPreferenceChangeListener {
    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        Boolean bool;
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool == null) {
            return false;
        }
        e01.c().r(bool.booleanValue());
        return true;
    }
}
