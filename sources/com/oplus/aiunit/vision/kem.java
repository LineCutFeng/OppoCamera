package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class kem extends Lambda implements Function1<View, Boolean> {
    final /* synthetic */ TimelineHeaderLayout $headerView;
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kem(TimelineHeaderLayout timelineHeaderLayout, TimelineTabFragment timelineTabFragment) {
        super(1);
        this.$headerView = timelineHeaderLayout;
        this.this$0 = timelineTabFragment;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(android.view.View r3) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r0 = r2.$headerView
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r0 = 1
            if (r3 == 0) goto L_0x002c
            com.oplus.gallery.timelinepage.TimelineTabFragment r2 = r2.this$0
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r2 = r2.i1
            r3 = 0
            if (r2 == 0) goto L_0x0027
            boolean r1 = r2.s()
            if (r1 == 0) goto L_0x0022
            boolean r2 = r2.s
            if (r2 == 0) goto L_0x0022
            r2 = r0
            goto L_0x0023
        L_0x0022:
            r2 = r3
        L_0x0023:
            if (r2 != r0) goto L_0x0027
            r2 = r0
            goto L_0x0028
        L_0x0027:
            r2 = r3
        L_0x0028:
            if (r2 != 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r0 = r3
        L_0x002c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kem.invoke(android.view.View):java.lang.Boolean");
    }
}
