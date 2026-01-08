package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.init.CloudInitManager;
import com.oplus.aiunit.vision.i87;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5329a;

    public /* synthetic */ i31(int i) {
        this.f5329a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5329a) {
            case 0:
                mnc.c = new x31();
                e01.f().b(new y31());
                return;
            case 1:
                CloudInitManager.a();
                return;
            default:
                Iterator it = i87.f.iterator();
                while (it.hasNext()) {
                    ((i87.d) it.next()).a();
                }
                return;
        }
    }
}
