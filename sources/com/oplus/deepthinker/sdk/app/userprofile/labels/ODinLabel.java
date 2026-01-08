package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ODinLabel.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/ODinLabel;", "", "updateTimeMills", "", "keyId", "", "valueId", "", "(JLjava/lang/String;I)V", "getKeyId", "()Ljava/lang/String;", "setKeyId", "(Ljava/lang/String;)V", "getUpdateTimeMills", "()J", "setUpdateTimeMills", "(J)V", "getValueId", "()I", "setValueId", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ODinLabel {
    private String keyId;
    private long updateTimeMills;
    private int valueId;

    public ODinLabel(long j, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "keyId");
        this.updateTimeMills = j;
        this.keyId = str;
        this.valueId = i;
    }

    public static /* synthetic */ ODinLabel copy$default(ODinLabel oDinLabel, long j, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = oDinLabel.updateTimeMills;
        }
        if ((i2 & 2) != 0) {
            str = oDinLabel.keyId;
        }
        if ((i2 & 4) != 0) {
            i = oDinLabel.valueId;
        }
        return oDinLabel.copy(j, str, i);
    }

    public final long component1() {
        return this.updateTimeMills;
    }

    public final String component2() {
        return this.keyId;
    }

    public final int component3() {
        return this.valueId;
    }

    public final ODinLabel copy(long j, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "keyId");
        return new ODinLabel(j, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ODinLabel)) {
            return false;
        }
        ODinLabel oDinLabel = (ODinLabel) obj;
        if (this.updateTimeMills == oDinLabel.updateTimeMills && Intrinsics.areEqual(this.keyId, oDinLabel.keyId) && this.valueId == oDinLabel.valueId) {
            return true;
        }
        return false;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final long getUpdateTimeMills() {
        return this.updateTimeMills;
    }

    public final int getValueId() {
        return this.valueId;
    }

    public int hashCode() {
        return Integer.hashCode(this.valueId) + nl.b(this.keyId, Long.hashCode(this.updateTimeMills) * 31, 31);
    }

    public final void setKeyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyId = str;
    }

    public final void setUpdateTimeMills(long j) {
        this.updateTimeMills = j;
    }

    public final void setValueId(int i) {
        this.valueId = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ODinLabel(updateTimeMills=");
        sb.append(this.updateTimeMills);
        sb.append(", keyId=");
        sb.append(this.keyId);
        sb.append(", valueId=");
        return kj1.a(sb, this.valueId, ')');
    }
}
