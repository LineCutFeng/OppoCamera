package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class q9m extends Lambda implements Function0<String> {
    final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q9m(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        super(0);
        this.this$0 = timeLineHeaderCloudSyncTipsContainer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[createAndAddNewSyncView]: newSyncView->");
        boolean z = true;
        sb.append(this.this$0.i == null);
        sb.append(",newSyncViewContentView->");
        if (this.this$0.getSyncContentView() != null) {
            z = false;
        }
        sb.append(z);
        return sb.toString();
    }
}
