package com.oplus.aiunit.vision;

import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.settingpage.viewmodel.SettingViewModel;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class s2k implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f9739a;

    public /* synthetic */ s2k(SettingsActivity.SettingFragment settingFragment) {
        this.f9739a = settingFragment;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        SettingsActivity.SettingFragment settingFragment = this.f9739a;
        settingFragment.O = true;
        SettingViewModel settingViewModel = settingFragment.h;
        if (settingViewModel != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(settingViewModel, Dispatchers.getIO(), null, new p2k(settingViewModel, null), 2, null);
        }
    }
}
