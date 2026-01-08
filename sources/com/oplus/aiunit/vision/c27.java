package com.oplus.aiunit.vision;

import android.os.Handler;

/* compiled from: EliminatePermissionObserver.kt */
/* loaded from: classes10.dex */
public final class c27 extends dn9 {
    public final /* synthetic */ a27 b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c27(a27 a27, Handler handler) {
        super(handler);
        this.b = a27;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        kg8.e("EliminatePermissionObserver", "onChange: privacy permission is changed", null);
        this.b.a();
    }
}
