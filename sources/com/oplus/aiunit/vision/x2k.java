package com.oplus.aiunit.vision;

import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class x2k implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11947a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x2k(Object obj, int i) {
        this.f11947a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11947a) {
            case 0:
                SettingsActivity.SettingFragment settingFragment = (SettingsActivity.SettingFragment) this.b;
                int i = SettingsActivity.SettingFragment.R;
                settingFragment.getClass();
                settingFragment.S1(new dt7(settingFragment));
                return null;
            default:
                b bVar = (b) this.b;
                int i2 = b.A;
                bVar.getClass();
                if (NetworkMonitor.d) {
                    bVar.w.B(true);
                } else {
                    kim.c(R$string.videoeditor_editor_no_network);
                    bVar.w.B(false);
                }
                return null;
        }
    }
}
