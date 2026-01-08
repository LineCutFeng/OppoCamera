package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class s9m extends Lambda implements Function0<String> {
    final /* synthetic */ int $countViewTotalHeight;
    final /* synthetic */ int $currentHeight;
    final /* synthetic */ boolean $isHideToShow;
    final /* synthetic */ int $newHeight;
    final /* synthetic */ View $newSyncView;
    final /* synthetic */ int $totalHeightChange;
    final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s9m(int i, int i2, View view, boolean z, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i3, int i4) {
        super(0);
        this.$currentHeight = i;
        this.$newHeight = i2;
        this.$newSyncView = view;
        this.$isHideToShow = z;
        this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        this.$countViewTotalHeight = i3;
        this.$totalHeightChange = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[generateViewHeightAnim]:currentH->");
        sb.append(this.$currentHeight);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$newHeight);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        View view = this.$newSyncView;
        sb.append(view != null ? Integer.valueOf(view.getHeight()) : null);
        sb.append(",isHideToShow->");
        sb.append(this.$isHideToShow);
        sb.append(",isCloudShowOnTop=");
        sb.append(this.this$0.u);
        sb.append(",countViewTotalHeight=");
        sb.append(this.$countViewTotalHeight);
        sb.append(" totalHeightChange=");
        sb.append(this.$totalHeightChange);
        return sb.toString();
    }
}
