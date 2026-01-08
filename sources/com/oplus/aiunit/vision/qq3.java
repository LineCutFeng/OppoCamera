package com.oplus.aiunit.vision;

import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qq3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSettingsActivity.CloudSettingFragment f9106a;
    public final /* synthetic */ OnCloudSwitchListener.SwitchType b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ qq3(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, OnCloudSwitchListener.SwitchType switchType, boolean z) {
        this.f9106a = cloudSettingFragment;
        this.b = switchType;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.f9106a;
        Intrinsics.checkNotNullParameter(cloudSettingFragment, "this$0");
        OnCloudSwitchListener.SwitchType switchType = this.b;
        Intrinsics.checkNotNullParameter(switchType, "$switchType");
        if (cloudSettingFragment.isAdded() && cloudSettingFragment.getContext() != null) {
            int i = CloudSettingsActivity.CloudSettingFragment.f.a.f14214a[switchType.ordinal()];
            boolean z = this.c;
            if (i == 1) {
                CloudSettingsActivity.CloudSettingFragment.p pVar = cloudSettingFragment.v;
                if (z) {
                    int i2 = CloudSettingsActivity.CloudSettingFragment.w;
                    a Q1 = cloudSettingFragment.Q1();
                    if (Q1 != null) {
                        Q1.a(pVar);
                    }
                } else {
                    int i3 = CloudSettingsActivity.CloudSettingFragment.w;
                    a Q12 = cloudSettingFragment.Q1();
                    if (Q12 != null) {
                        Q12.c(pVar);
                    }
                }
                cloudSettingFragment.S1();
                cloudSettingFragment.R1(z);
            } else if (i == 2) {
                COUISwitchPreference cOUISwitchPreference = cloudSettingFragment.o;
                if (cOUISwitchPreference != null) {
                    cOUISwitchPreference.setChecked(z);
                }
            } else if (i == 3) {
                boolean h = au3.d().h();
                int i4 = CloudSettingsActivity.CloudSettingFragment.w;
                cloudSettingFragment.T1(z, h);
            } else if (bi8.f2380a) {
                kg8.e("CloudSettingFragment", "onCloudSwitchChange type:" + switchType + ", open:" + z, null);
            }
        }
    }
}
