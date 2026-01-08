package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.if3;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class GreaterThan extends FilterCondition {
    private final String base;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GreaterThan(String str) {
        super(null);
        Intrinsics.checkNotNullParameter(str, TtmlNode.RUBY_BASE);
        this.base = str;
    }

    public static /* synthetic */ GreaterThan copy$default(GreaterThan greaterThan, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = greaterThan.base;
        }
        return greaterThan.copy(str);
    }

    public final String component1() {
        return this.base;
    }

    public final GreaterThan copy(String str) {
        Intrinsics.checkNotNullParameter(str, TtmlNode.RUBY_BASE);
        return new GreaterThan(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof GreaterThan) && Intrinsics.areEqual(this.base, ((GreaterThan) obj).base)) {
            return true;
        }
        return false;
    }

    public final String getBase() {
        return this.base;
    }

    public int hashCode() {
        return this.base.hashCode();
    }

    public String toString() {
        return if3.a("GreaterThan(base=", this.base, ")");
    }
}
