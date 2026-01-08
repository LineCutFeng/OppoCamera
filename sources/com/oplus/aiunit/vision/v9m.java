package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class v9m extends Lambda implements Function0<String> {
    final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v9m(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        super(0);
        this.this$0 = timeLineHeaderCloudSyncTipsContainer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[startSyncUpdateAnim] newSyncView empty-> ");
        boolean z = true;
        sb.append(this.this$0.i == null);
        sb.append(",currentSyncView empty-> ");
        if (this.this$0.h != null) {
            z = false;
        }
        sb.append(z);
        return sb.toString();
    }
}
