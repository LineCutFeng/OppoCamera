package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.UILog;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k31 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        UILog.LogEnum logEnum;
        UILog.LogEnum logEnum2 = UILog.f13995a;
        if (bi8.f2380a) {
            logEnum = UILog.LogEnum.Debug;
        } else {
            logEnum = UILog.LogEnum.Release;
        }
        UILog.f13995a = logEnum;
    }
}
