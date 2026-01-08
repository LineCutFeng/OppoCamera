package com.oplus.gallery.timelinepage.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimeLineFooterCloudSyncTipsContainer.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/timelinepage/footer/TimeLineFooterCloudSyncTipsContainer;", "Lcom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer;", "", "getLogTag", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimeLineFooterCloudSyncTipsContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeLineFooterCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/footer/TimeLineFooterCloudSyncTipsContainer\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,116:1\n260#2:117\n*S KotlinDebug\n*F\n+ 1 TimeLineFooterCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/footer/TimeLineFooterCloudSyncTipsContainer\n*L\n107#1:117\n*E\n"})
/* loaded from: classes10.dex */
public final class TimeLineFooterCloudSyncTipsContainer extends BaseCloudSyncTipsContainer {
    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineFooterCloudSyncTipsContainer(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer
    public final void c() {
        kg8.e("TimeLineFooterCloudSyncTipsContainer", "[hideSyncState]", null);
        setVisibility(8);
        View syncContentView = getSyncContentView();
        if (syncContentView != null) {
            removeView(syncContentView);
            f(syncContentView);
        }
        setSyncContentView(null);
        setCurrentSyncStateInfo(null);
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer
    public String getLogTag() {
        return "TimeLineFooterCloudSyncTipsContainer";
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineFooterCloudSyncTipsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineFooterCloudSyncTipsContainer(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TimeLineFooterCloudSyncTipsContainer(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.footer.TimeLineFooterCloudSyncTipsContainer.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
