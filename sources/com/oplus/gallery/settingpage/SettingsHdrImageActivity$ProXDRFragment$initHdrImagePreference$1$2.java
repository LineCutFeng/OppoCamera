package com.oplus.gallery.settingpage;

import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.f2k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.settingpage.SettingsHdrImageActivity;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SettingsHdrImageActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/settingpage/SettingsHdrImageActivity$ProXDRFragment$initHdrImagePreference$1$2", "Lcom/oplus/gallery/settingpage/SettingsActivity$PreferenceChangeListener;", "", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingsHdrImageActivity$ProXDRFragment$initHdrImagePreference$1$2 extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsHdrImageActivity.ProXDRFragment f15401a;
    public final /* synthetic */ COUISwitchPreference b;

    public SettingsHdrImageActivity$ProXDRFragment$initHdrImagePreference$1$2(SettingsHdrImageActivity.ProXDRFragment proXDRFragment, COUISwitchPreference cOUISwitchPreference) {
        this.f15401a = proXDRFragment;
        this.b = cOUISwitchPreference;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        kg8.e("SettingsLocalHdrActivity", "Local HDR switch onPreferenceChanged new value: " + bool, null);
        if (bool == null) {
            return true;
        }
        boolean booleanValue = bool.booleanValue();
        SettingsHdrImageActivity.ProXDRFragment proXDRFragment = this.f15401a;
        yla yla = proXDRFragment.i;
        if (yla != null) {
            yla.x2(booleanValue);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new z(proXDRFragment, this.b, booleanValue, null), 2, null);
        ynm.c(kom.b, "2006003001", "2006003", null, false, new f2k(booleanValue), 12);
        return true;
    }
}
