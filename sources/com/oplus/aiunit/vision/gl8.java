package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gl8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4627a;

    public /* synthetic */ gl8(int i) {
        this.f4627a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4627a) {
            case 0:
                return GalleryOpenProvider.A();
            default:
                int i = SettingsActivity.SettingFragment.R;
                return "initTravelLocatePref, travel preference is null!";
        }
    }
}
