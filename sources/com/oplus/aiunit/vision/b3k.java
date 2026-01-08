package com.oplus.aiunit.vision;

import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class b3k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f2209a;

    public /* synthetic */ b3k(SettingsActivity.SettingFragment settingFragment) {
        this.f2209a = settingFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f2209a.r.setChecked(((Boolean) obj).booleanValue());
        return null;
    }
}
