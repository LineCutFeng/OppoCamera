package com.oplus.gallery.business_lib.cloudsync;

import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.framework.datatmp.R$drawable;

/* compiled from: ErrorInfo.kt */
/* loaded from: classes8.dex */
public abstract class a extends SyncStateInfo {
    public final int g = R$drawable.icon_warning;
    public final SyncStateInfo.Importance h = SyncStateInfo.Importance.HIGH;

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
    public int a() {
        return this.g;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
    public SyncStateInfo.Importance c() {
        return this.h;
    }
}
