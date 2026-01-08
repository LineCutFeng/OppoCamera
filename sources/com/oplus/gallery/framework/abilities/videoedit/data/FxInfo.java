package com.oplus.gallery.framework.abilities.videoedit.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FxInfo.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/FxInfo;", "", "filePath", "", "type", "", "duration", "", "(Ljava/lang/String;IJ)V", "getDuration", "()J", "getFilePath", "()Ljava/lang/String;", "getType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FxInfo {
    private final long duration;
    private final String filePath;
    private final int type;

    public FxInfo(String str, int i, long j) {
        this.filePath = str;
        this.type = i;
        this.duration = j;
    }

    public static /* synthetic */ FxInfo copy$default(FxInfo fxInfo, String str, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fxInfo.filePath;
        }
        if ((i2 & 2) != 0) {
            i = fxInfo.type;
        }
        if ((i2 & 4) != 0) {
            j = fxInfo.duration;
        }
        return fxInfo.copy(str, i, j);
    }

    public final String component1() {
        return this.filePath;
    }

    public final int component2() {
        return this.type;
    }

    public final long component3() {
        return this.duration;
    }

    public final FxInfo copy(String str, int i, long j) {
        return new FxInfo(str, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FxInfo)) {
            return false;
        }
        FxInfo fxInfo = (FxInfo) obj;
        if (Intrinsics.areEqual(this.filePath, fxInfo.filePath) && this.type == fxInfo.type && this.duration == fxInfo.duration) {
            return true;
        }
        return false;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int i;
        String str = this.filePath;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Long.hashCode(this.duration) + l65.a(this.type, i * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FxInfo(filePath=");
        sb.append(this.filePath);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", duration=");
        return mu7.a(sb, this.duration, ')');
    }
}
