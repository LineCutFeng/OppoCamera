package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.preference.Preference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.gallery.settingpage.SettingSecurityShareActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class y1k implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISwitchPreference f12361a;

    public /* synthetic */ y1k(COUISwitchPreference cOUISwitchPreference) {
        this.f12361a = cOUISwitchPreference;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i = SettingSecurityShareActivity.SettingSecurityShareFragment.l;
        COUISwitchPreference cOUISwitchPreference = this.f12361a;
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "$it");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        ynm.c(kom.b, "2006003001", "2006003", null, false, new m2k(booleanValue), 12);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zn4.e(context, "pref_security_share_send_erase_take_photo", booleanValue);
        cOUISwitchPreference.setChecked(booleanValue);
        return false;
    }
}
