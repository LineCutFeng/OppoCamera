package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.ym4;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class ProcessRspData {
    private final int clipIndex;
    private final float process;
    private final String type;

    public ProcessRspData(String str, float f, int i) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
        this.process = f;
        this.clipIndex = i;
    }

    public static /* synthetic */ ProcessRspData copy$default(ProcessRspData processRspData, String str, float f, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = processRspData.type;
        }
        if ((i2 & 2) != 0) {
            f = processRspData.process;
        }
        if ((i2 & 4) != 0) {
            i = processRspData.clipIndex;
        }
        return processRspData.copy(str, f, i);
    }

    public final String component1() {
        return this.type;
    }

    public final float component2() {
        return this.process;
    }

    public final int component3() {
        return this.clipIndex;
    }

    public final ProcessRspData copy(String str, float f, int i) {
        Intrinsics.checkNotNullParameter(str, "type");
        return new ProcessRspData(str, f, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessRspData)) {
            return false;
        }
        ProcessRspData processRspData = (ProcessRspData) obj;
        if (Intrinsics.areEqual(this.type, processRspData.type) && Float.compare(this.process, processRspData.process) == 0 && this.clipIndex == processRspData.clipIndex) {
            return true;
        }
        return false;
    }

    public final int getClipIndex() {
        return this.clipIndex;
    }

    public final float getProcess() {
        return this.process;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.clipIndex) + ym4.a(this.process, this.type.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.type;
        float f = this.process;
        int i = this.clipIndex;
        StringBuilder sb = new StringBuilder("ProcessRspData(type=");
        sb.append(str);
        sb.append(", process=");
        sb.append(f);
        sb.append(", clipIndex=");
        return cic.a(sb, i, ")");
    }
}
