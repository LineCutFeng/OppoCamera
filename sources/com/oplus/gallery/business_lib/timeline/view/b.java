package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncStateHelper.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ SyncStateInfo.b $action;
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(SyncStateInfo.b bVar, Context context) {
        super(0);
        this.$action = bVar;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$action.a(this.$context);
    }
}
