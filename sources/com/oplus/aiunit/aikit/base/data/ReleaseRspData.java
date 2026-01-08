package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes6.dex */
public final class ReleaseRspData {
    private final String msg;
    private final boolean result;

    public ReleaseRspData(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.result = z;
        this.msg = str;
    }

    public static /* synthetic */ ReleaseRspData copy$default(ReleaseRspData releaseRspData, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = releaseRspData.result;
        }
        if ((i & 2) != 0) {
            str = releaseRspData.msg;
        }
        return releaseRspData.copy(z, str);
    }

    public final boolean component1() {
        return this.result;
    }

    public final String component2() {
        return this.msg;
    }

    public final ReleaseRspData copy(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return new ReleaseRspData(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReleaseRspData)) {
            return false;
        }
        ReleaseRspData releaseRspData = (ReleaseRspData) obj;
        if (this.result == releaseRspData.result && Intrinsics.areEqual(this.msg, releaseRspData.msg)) {
            return true;
        }
        return false;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.msg.hashCode() + (Boolean.hashCode(this.result) * 31);
    }

    public String toString() {
        boolean z = this.result;
        String str = this.msg;
        return "ReleaseRspData(result=" + z + ", msg=" + str + ")";
    }
}
