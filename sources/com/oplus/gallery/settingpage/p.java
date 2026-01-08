package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.k2k;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class p extends SettingsActivity.PreferenceChangeListener<Boolean> {
    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bq4.d("feature_is_support_user_custom_safe_box", false, false)) {
            kim.g(R$string.base_feature_is_disabled_tip);
            return false;
        }
        yla yla = (yla) ((GalleryApplication) zt4.f13129a).a(yla.class);
        if (yla != null) {
            yla.J(bool.booleanValue());
        }
        yfa.b(yla);
        q9j.f();
        ynm.c(kom.b, "2006003001", "2006003", null, false, new k2k(bool.booleanValue()), 12);
        return true;
    }
}
