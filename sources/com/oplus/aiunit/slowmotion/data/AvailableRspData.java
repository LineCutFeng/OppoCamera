package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.xr4;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class AvailableRspData {
    private final String backUri;
    private final int clipIndex;
    private final MetaData metaData;
    private final String resultType;

    public AvailableRspData(String str, int i, String str2, MetaData metaData) {
        Intrinsics.checkNotNullParameter(str, "backUri");
        Intrinsics.checkNotNullParameter(str2, "resultType");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.backUri = str;
        this.clipIndex = i;
        this.resultType = str2;
        this.metaData = metaData;
    }

    public static /* synthetic */ AvailableRspData copy$default(AvailableRspData availableRspData, String str, int i, String str2, MetaData metaData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = availableRspData.backUri;
        }
        if ((i2 & 2) != 0) {
            i = availableRspData.clipIndex;
        }
        if ((i2 & 4) != 0) {
            str2 = availableRspData.resultType;
        }
        if ((i2 & 8) != 0) {
            metaData = availableRspData.metaData;
        }
        return availableRspData.copy(str, i, str2, metaData);
    }

    public final String component1() {
        return this.backUri;
    }

    public final int component2() {
        return this.clipIndex;
    }

    public final String component3() {
        return this.resultType;
    }

    public final MetaData component4() {
        return this.metaData;
    }

    public final AvailableRspData copy(String str, int i, String str2, MetaData metaData) {
        Intrinsics.checkNotNullParameter(str, "backUri");
        Intrinsics.checkNotNullParameter(str2, "resultType");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        return new AvailableRspData(str, i, str2, metaData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvailableRspData)) {
            return false;
        }
        AvailableRspData availableRspData = (AvailableRspData) obj;
        if (Intrinsics.areEqual(this.backUri, availableRspData.backUri) && this.clipIndex == availableRspData.clipIndex && Intrinsics.areEqual(this.resultType, availableRspData.resultType) && Intrinsics.areEqual(this.metaData, availableRspData.metaData)) {
            return true;
        }
        return false;
    }

    public final String getBackUri() {
        return this.backUri;
    }

    public final int getClipIndex() {
        return this.clipIndex;
    }

    public final MetaData getMetaData() {
        return this.metaData;
    }

    public final String getResultType() {
        return this.resultType;
    }

    public int hashCode() {
        return this.metaData.hashCode() + nl.b(this.resultType, l65.a(this.clipIndex, this.backUri.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.backUri;
        int i = this.clipIndex;
        String str2 = this.resultType;
        MetaData metaData = this.metaData;
        StringBuilder b = xr4.b("AvailableRspData(backUri=", str, ", clipIndex=", i, ", resultType=");
        b.append(str2);
        b.append(", metaData=");
        b.append(metaData);
        b.append(")");
        return b.toString();
    }
}
