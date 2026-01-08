package com.oplus.aiunit.breakframe.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes6.dex */
public final class ProcessRspData {
    private final float process;
    private final String type;

    public ProcessRspData(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
        this.process = f;
    }

    public static /* synthetic */ ProcessRspData copy$default(ProcessRspData processRspData, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = processRspData.type;
        }
        if ((i & 2) != 0) {
            f = processRspData.process;
        }
        return processRspData.copy(str, f);
    }

    public final String component1() {
        return this.type;
    }

    public final float component2() {
        return this.process;
    }

    public final ProcessRspData copy(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "type");
        return new ProcessRspData(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessRspData)) {
            return false;
        }
        ProcessRspData processRspData = (ProcessRspData) obj;
        if (Intrinsics.areEqual(this.type, processRspData.type) && Float.compare(this.process, processRspData.process) == 0) {
            return true;
        }
        return false;
    }

    public final float getProcess() {
        return this.process;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.hashCode(this.process) + (this.type.hashCode() * 31);
    }

    public String toString() {
        String str = this.type;
        float f = this.process;
        return "ProcessRspData(type=" + str + ", process=" + f + ")";
    }
}
