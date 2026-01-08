package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.q5b;
import com.oplus.aiunit.vision.t28;
import com.oplus.aiunit.vision.u5b;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class s extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q5b f15407a;

    public s(q5b q5b) {
        this.f15407a = q5b;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean booleanValue = bool.booleanValue();
        q5b q5b = this.f15407a;
        if (!booleanValue || !t28.a(q5b.a())) {
            q5b.b(booleanValue);
        } else {
            ogc.a((zfi) q5b.c.getValue());
        }
        ynm.c(kom.b, "2006003001", "2006003", null, false, new u5b(bool.booleanValue()), 12);
        return false;
    }
}
