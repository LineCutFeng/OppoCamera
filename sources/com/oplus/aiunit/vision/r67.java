package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyInfo.kt */
/* loaded from: classes9.dex */
public final class r67 extends SyncStateInfo {
    public final SyncStateInfo.Importance g = SyncStateInfo.Importance.LOW;

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
    public final int a() {
        return 0;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
    public final SyncStateInfo.Importance c() {
        return this.g;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
    public final String g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }
}
