package com.oplus.gallery.settingpage;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.settingpage.SettingsPrivacyActivity;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SettingsPrivacyActivity.kt */
/* loaded from: classes10.dex */
public final class c0 implements mwe.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsPrivacyActivity.SettingsPrivacyFragment f15403a;
    public final /* synthetic */ Context b;

    public c0(SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment, Context context) {
        this.f15403a = settingsPrivacyFragment;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.mwe.a
    public final void a() {
        int i = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
        SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment = this.f15403a;
        settingsPrivacyFragment.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a0(settingsPrivacyFragment, this.b, null), 2, null);
    }
}
