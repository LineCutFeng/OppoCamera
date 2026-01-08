package com.heytap.okhttp.trace;

import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.eeb;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SampleRatioEntity.kt */
@eeb
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/okhttp/trace/SampleRatioEntity;", "", "sampleRatio", "", "updatePeriod", "uploadUrl", "", "(IILjava/lang/String;)V", "getSampleRatio", "()I", "getUpdatePeriod", "getUploadUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class SampleRatioEntity {
    @FieldIndex(index = 1)
    private final int sampleRatio;
    @FieldIndex(index = 2)
    private final int updatePeriod;
    @FieldIndex(index = 3)
    private final String uploadUrl;

    public SampleRatioEntity() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ SampleRatioEntity copy$default(SampleRatioEntity sampleRatioEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sampleRatioEntity.sampleRatio;
        }
        if ((i3 & 2) != 0) {
            i2 = sampleRatioEntity.updatePeriod;
        }
        if ((i3 & 4) != 0) {
            str = sampleRatioEntity.uploadUrl;
        }
        return sampleRatioEntity.copy(i, i2, str);
    }

    public final int component1() {
        return this.sampleRatio;
    }

    public final int component2() {
        return this.updatePeriod;
    }

    public final String component3() {
        return this.uploadUrl;
    }

    public final SampleRatioEntity copy(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "uploadUrl");
        return new SampleRatioEntity(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SampleRatioEntity)) {
            return false;
        }
        SampleRatioEntity sampleRatioEntity = (SampleRatioEntity) obj;
        if (this.sampleRatio == sampleRatioEntity.sampleRatio && this.updatePeriod == sampleRatioEntity.updatePeriod && Intrinsics.areEqual(this.uploadUrl, sampleRatioEntity.uploadUrl)) {
            return true;
        }
        return false;
    }

    public final int getSampleRatio() {
        return this.sampleRatio;
    }

    public final int getUpdatePeriod() {
        return this.updatePeriod;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.updatePeriod, Integer.hashCode(this.sampleRatio) * 31, 31);
        String str = this.uploadUrl;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return a2 + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SampleRatioEntity(sampleRatio=");
        sb.append(this.sampleRatio);
        sb.append(", updatePeriod=");
        sb.append(this.updatePeriod);
        sb.append(", uploadUrl=");
        return vdo.a(sb, this.uploadUrl, ")");
    }

    public SampleRatioEntity(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "uploadUrl");
        this.sampleRatio = i;
        this.updatePeriod = i2;
        this.uploadUrl = str;
    }

    public /* synthetic */ SampleRatioEntity(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str);
    }
}
