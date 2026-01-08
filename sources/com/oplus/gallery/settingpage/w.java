package com.oplus.gallery.settingpage;

import android.os.Handler;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.e01;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class w extends dn9 {
    public final /* synthetic */ SettingsActivity.SettingFragment b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w(SettingsActivity.SettingFragment settingFragment, Handler handler) {
        super(handler);
        this.b = settingFragment;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        e01.c().n0();
        int i = SettingsActivity.SettingFragment.R;
        this.b.P1();
    }
}
