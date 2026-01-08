package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class t9m extends Lambda implements Function0<String> {
    final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t9m(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        super(0);
        this.this$0 = timeLineHeaderCloudSyncTipsContainer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isUpdateContentOnly:newHeight->");
        sb.append(this.this$0.getNewSyncViewHeight());
        sb.append(",currHeight:");
        ViewGroup viewGroup = this.this$0.h;
        sb.append(viewGroup != null ? Integer.valueOf(viewGroup.getHeight()) : null);
        return sb.toString();
    }
}
