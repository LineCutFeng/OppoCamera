package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class y2k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f12382a;

    public /* synthetic */ y2k(SettingsActivity.SettingFragment settingFragment) {
        this.f12382a = settingFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        int i = SettingsActivity.SettingFragment.R;
        SettingsActivity.SettingFragment settingFragment = this.f12382a;
        settingFragment.getClass();
        settingFragment.S1(new ui7(settingFragment));
        return null;
    }
}
