package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class BackEndData {
    private final int clipIndex;
    private final MetaData metaData;
    private final String result;

    public BackEndData(int i, String str, MetaData metaData) {
        Intrinsics.checkNotNullParameter(str, "result");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.clipIndex = i;
        this.result = str;
        this.metaData = metaData;
    }

    public static /* synthetic */ BackEndData copy$default(BackEndData backEndData, int i, String str, MetaData metaData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = backEndData.clipIndex;
        }
        if ((i2 & 2) != 0) {
            str = backEndData.result;
        }
        if ((i2 & 4) != 0) {
            metaData = backEndData.metaData;
        }
        return backEndData.copy(i, str, metaData);
    }

    public final int component1() {
        return this.clipIndex;
    }

    public final String component2() {
        return this.result;
    }

    public final MetaData component3() {
        return this.metaData;
    }

    public final BackEndData copy(int i, String str, MetaData metaData) {
        Intrinsics.checkNotNullParameter(str, "result");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        return new BackEndData(i, str, metaData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackEndData)) {
            return false;
        }
        BackEndData backEndData = (BackEndData) obj;
        if (this.clipIndex == backEndData.clipIndex && Intrinsics.areEqual(this.result, backEndData.result) && Intrinsics.areEqual(this.metaData, backEndData.metaData)) {
            return true;
        }
        return false;
    }

    public final int getClipIndex() {
        return this.clipIndex;
    }

    public final MetaData getMetaData() {
        return this.metaData;
    }

    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.metaData.hashCode() + nl.b(this.result, Integer.hashCode(this.clipIndex) * 31, 31);
    }

    public String toString() {
        int i = this.clipIndex;
        String str = this.result;
        MetaData metaData = this.metaData;
        StringBuilder b = s13.b("BackEndData(clipIndex=", i, ", result=", str, ", metaData=");
        b.append(metaData);
        b.append(")");
        return b.toString();
    }
}
