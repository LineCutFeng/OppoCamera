package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class gf0 extends Lambda implements Function2<OperationType, ContentValues, Boolean> {
    final /* synthetic */ long $validDeletedRowMinTime;
    final /* synthetic */ long $validMinGenTime;
    final /* synthetic */ bf0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gf0(bf0 bf0, long j, long j2) {
        super(2);
        this.this$0 = bf0;
        this.$validDeletedRowMinTime = j;
        this.$validMinGenTime = j2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0044, code lost:
        if (r1 <= r3.$validMinGenTime) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0029, code lost:
        if (r1 <= r3.$validDeletedRowMinTime) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(com.oplus.gallery.foundation.database.trigger.operator.OperationType r4, android.content.ContentValues r5) {
        /*
            r3 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.gallery.foundation.database.trigger.operator.OperationType r0 = com.oplus.gallery.foundation.database.trigger.operator.OperationType.DELETE_LOCAL
            r1 = 0
            if (r4 != r0) goto L_0x002c
            com.oplus.aiunit.vision.bf0 r4 = r3.this$0
            int r0 = com.oplus.aiunit.vision.bf0.x
            r4.getClass()
            java.lang.String r4 = "opRowTime"
            java.lang.Long r4 = r5.getAsLong(r4)
            if (r4 != 0) goto L_0x0021
            goto L_0x0025
        L_0x0021:
            long r1 = r4.longValue()
        L_0x0025:
            long r3 = r3.$validDeletedRowMinTime
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0048
            goto L_0x0046
        L_0x002c:
            com.oplus.aiunit.vision.bf0 r4 = r3.this$0
            int r0 = com.oplus.aiunit.vision.bf0.x
            r4.getClass()
            java.lang.String r4 = "generation_modified"
            java.lang.Long r4 = r5.getAsLong(r4)
            if (r4 != 0) goto L_0x003c
            goto L_0x0040
        L_0x003c:
            long r1 = r4.longValue()
        L_0x0040:
            long r3 = r3.$validMinGenTime
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0048
        L_0x0046:
            r3 = 1
            goto L_0x0049
        L_0x0048:
            r3 = 0
        L_0x0049:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gf0.invoke(com.oplus.gallery.foundation.database.trigger.operator.OperationType, android.content.ContentValues):java.lang.Boolean");
    }
}
