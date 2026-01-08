package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wgb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11681a;

    public /* synthetic */ wgb(int i) {
        this.f11681a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11681a) {
            case 0:
                return "run, start";
            case 1:
                return GalleryOpenProvider.f();
            case 2:
                return "compositeDataList is null";
            default:
                int i = SettingsActivity.SettingFragment.R;
                return "initTravelLocatePref. travel feature not support";
        }
    }
}
