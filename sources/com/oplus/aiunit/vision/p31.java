package com.oplus.aiunit.vision;

import com.oplus.aisubsystem.sdk.common.utils.SDKLog$logSwitchObserver$2;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class p31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8327a;

    public /* synthetic */ p31(int i) {
        this.f8327a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8327a) {
            case 0:
                ((CpuFrequencyManager.b) CpuFrequencyManager.f13298a.getValue()).a();
                ((CpuFrequencyManager.b) CpuFrequencyManager.b.getValue()).a();
                return;
            default:
                SDKLog$logSwitchObserver$2.AnonymousClass1.a();
                return;
        }
    }
}
