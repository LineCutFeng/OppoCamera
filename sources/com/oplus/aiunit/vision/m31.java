package com.oplus.aiunit.vision;

import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.Lazy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class m31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7023a;

    public /* synthetic */ m31(int i) {
        this.f7023a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7023a) {
            case 0:
                Lazy lazy = ps7.f8669a;
                return;
            default:
                CpuFrequencyManager.Action action = muc.k;
                kim.g(R$string.videoeditor_memories_toast_export_fail);
                return;
        }
    }
}
