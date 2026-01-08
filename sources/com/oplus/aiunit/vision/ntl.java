package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gstartup.task.RunMode;

/* compiled from: TaskGroup.kt */
/* loaded from: classes9.dex */
public final class ntl extends ssl {
    public final /* synthetic */ Runnable n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ntl(String str, String[] strArr, RunMode runMode, ct ctVar) {
        super(str, strArr, runMode);
        this.n = ctVar;
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void h() {
        this.n.run();
    }
}
