package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.if3;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class MetaData {
    private final String modelVersion;

    public MetaData(String str) {
        Intrinsics.checkNotNullParameter(str, "modelVersion");
        this.modelVersion = str;
    }

    public static /* synthetic */ MetaData copy$default(MetaData metaData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metaData.modelVersion;
        }
        return metaData.copy(str);
    }

    public final String component1() {
        return this.modelVersion;
    }

    public final MetaData copy(String str) {
        Intrinsics.checkNotNullParameter(str, "modelVersion");
        return new MetaData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof MetaData) && Intrinsics.areEqual(this.modelVersion, ((MetaData) obj).modelVersion)) {
            return true;
        }
        return false;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public int hashCode() {
        return this.modelVersion.hashCode();
    }

    public String toString() {
        return if3.a("MetaData(modelVersion=", this.modelVersion, ")");
    }
}
