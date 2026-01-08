package com.oplus.aiunit.vision;

import androidx.preference.Preference;
import com.oplus.gallery.cloudsyncpage.gcloud.GCloudSettingsActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class be8 implements Preference.OnPreferenceChangeListener {
    public static StringBuilder a(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        int i = GCloudSettingsActivity.GCloudSettingFragment.r;
        Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 1>");
        return false;
    }
}
