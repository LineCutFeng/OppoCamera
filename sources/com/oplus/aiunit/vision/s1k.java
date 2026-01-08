package com.oplus.aiunit.vision;

import androidx.preference.Preference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.gallery.settingpage.SettingCompatibleFormatActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class s1k implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISwitchPreference f9723a;

    public /* synthetic */ s1k(COUISwitchPreference cOUISwitchPreference) {
        this.f9723a = cOUISwitchPreference;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i = SettingCompatibleFormatActivity.SettingCompatibleFormatFragment.j;
        COUISwitchPreference cOUISwitchPreference = this.f9723a;
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "$imagePrefCategory");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        kg8.e("SettingCompatibleFormatActivity", "initConvertImage, image category switch changed, is checked:$" + booleanValue, null);
        cOUISwitchPreference.setChecked(booleanValue);
        tcd.d(Boolean.valueOf(booleanValue), "use_enable_heif_convert");
        ax9.c = booleanValue;
        ynm.c(kom.b, "2006003001", "2006003", null, false, new d2k(booleanValue), 12);
        return false;
    }
}
