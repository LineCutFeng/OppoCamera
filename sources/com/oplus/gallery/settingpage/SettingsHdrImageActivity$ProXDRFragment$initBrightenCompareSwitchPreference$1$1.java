package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.e2k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.settingpage.SettingsHdrImageActivity;
import kotlin.Metadata;

/* compiled from: SettingsHdrImageActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/settingpage/SettingsHdrImageActivity$ProXDRFragment$initBrightenCompareSwitchPreference$1$1", "Lcom/oplus/gallery/settingpage/SettingsActivity$PreferenceChangeListener;", "", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingsHdrImageActivity$ProXDRFragment$initBrightenCompareSwitchPreference$1$1 extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsHdrImageActivity.ProXDRFragment f15400a;

    public SettingsHdrImageActivity$ProXDRFragment$initBrightenCompareSwitchPreference$1$1(SettingsHdrImageActivity.ProXDRFragment proXDRFragment) {
        this.f15400a = proXDRFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        kg8.e("SettingsLocalHdrActivity", "Brighten compare switch onPreferenceChanged new value: " + bool, null);
        if (bool == null) {
            return true;
        }
        boolean booleanValue = bool.booleanValue();
        yla yla = this.f15400a.i;
        if (yla != null) {
            yla.i0(booleanValue);
        }
        ynm.c(kom.b, "2006003001", "2006003", null, false, new e2k(booleanValue), 12);
        return true;
    }
}
