package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xgb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12109a;

    public /* synthetic */ xgb(int i) {
        this.f12109a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f12109a) {
            case 0:
                return "run, load is null";
            case 1:
                return GalleryOpenProvider.D();
            default:
                int i = SettingsActivity.SettingFragment.R;
                return "initTravelLocatePref. context is null.";
        }
    }
}
