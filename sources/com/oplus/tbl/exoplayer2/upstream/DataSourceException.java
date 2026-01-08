package com.oplus.tbl.exoplayer2.upstream;

import java.io.IOException;

/* loaded from: classes5.dex */
public final class DataSourceException extends IOException {
    public static final int POSITION_OUT_OF_RANGE = 0;
    public final int reason;

    public DataSourceException(int i) {
        this.reason = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean isCausedByPositionOutOfRange(java.io.IOException r1) {
        /*
        L_0x0000:
            if (r1 == 0) goto L_0x0014
            boolean r0 = r1 instanceof com.oplus.tbl.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto L_0x000f
            r0 = r1
            com.oplus.tbl.exoplayer2.upstream.DataSourceException r0 = (com.oplus.tbl.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto L_0x000f
            r1 = 1
            return r1
        L_0x000f:
            java.lang.Throwable r1 = r1.getCause()
            goto L_0x0000
        L_0x0014:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.upstream.DataSourceException.isCausedByPositionOutOfRange(java.io.IOException):boolean");
    }
}
