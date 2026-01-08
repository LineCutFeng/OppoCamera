package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCloudSyncTipsContainer.kt */
/* loaded from: classes8.dex */
public final class ao1 extends SyncStateInfo.b {
    public final /* synthetic */ SyncStateInfo c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao1(SyncStateInfo syncStateInfo, String str) {
        super(str);
        this.c = syncStateInfo;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Function0<Unit> b = this.c.b();
        if (b != null) {
            b.invoke();
        }
    }
}
