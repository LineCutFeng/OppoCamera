package com.oplus.aiunit.vision;

import androidx.preference.Preference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.gallery.settingpage.SettingCompatibleFormatActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class t1k implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISwitchPreference f10179a;

    public /* synthetic */ t1k(COUISwitchPreference cOUISwitchPreference) {
        this.f10179a = cOUISwitchPreference;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i = SettingCompatibleFormatActivity.SettingCompatibleFormatFragment.j;
        COUISwitchPreference cOUISwitchPreference = this.f10179a;
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "$videoPrefCategory");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        nl.f("initConvertVideo, video category switch changed, is checked:", booleanValue, "SettingCompatibleFormatActivity", null);
        Boolean bool = xl9.f12172a;
        tcd.d(Boolean.valueOf(booleanValue), "pref_video_auto_convert_key");
        cOUISwitchPreference.setChecked(booleanValue);
        ynm.c(kom.b, "2006003001", "2006003", null, false, new c2k(booleanValue), 12);
        return false;
    }
}
