package com.oplus.gallery.addon.oshare;

import android.os.Process;
import kotlin.Metadata;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/oplus/gallery/addon/oshare/OShareServiceManager$Companion$SINGLE_UN_BUSY$2$1$newThread$1", "Ljava/lang/Thread;", "run", "", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OShareServiceManager$Companion$SINGLE_UN_BUSY$2$1$newThread$1 extends Thread {
    public OShareServiceManager$Companion$SINGLE_UN_BUSY$2$1$newThread$1(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        super.run();
    }
}
