package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.k73;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class NotInRange extends FilterCondition {
    private final String begin;
    private final String end;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NotInRange(String str, String str2) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "begin");
        Intrinsics.checkNotNullParameter(str2, "end");
        this.begin = str;
        this.end = str2;
    }

    public static /* synthetic */ NotInRange copy$default(NotInRange notInRange, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = notInRange.begin;
        }
        if ((i & 2) != 0) {
            str2 = notInRange.end;
        }
        return notInRange.copy(str, str2);
    }

    public final String component1() {
        return this.begin;
    }

    public final String component2() {
        return this.end;
    }

    public final NotInRange copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "begin");
        Intrinsics.checkNotNullParameter(str2, "end");
        return new NotInRange(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotInRange)) {
            return false;
        }
        NotInRange notInRange = (NotInRange) obj;
        if (Intrinsics.areEqual(this.begin, notInRange.begin) && Intrinsics.areEqual(this.end, notInRange.end)) {
            return true;
        }
        return false;
    }

    public final String getBegin() {
        return this.begin;
    }

    public final String getEnd() {
        return this.end;
    }

    public int hashCode() {
        return this.end.hashCode() + (this.begin.hashCode() * 31);
    }

    public String toString() {
        return k73.b("NotInRange(begin=", this.begin, ", end=", this.end, ")");
    }
}
