package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class q extends SettingsActivity.PreferenceChangeListener<Boolean> {
    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        yla yla = (yla) ((GalleryApplication) zt4.f13129a).a(yla.class);
        if (yla != null) {
            yla.P(bool.booleanValue());
            yla.s5();
        }
        yfa.b(yla);
        q9j.f();
        return true;
    }
}
