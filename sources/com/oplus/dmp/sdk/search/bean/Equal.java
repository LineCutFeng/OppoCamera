package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.if3;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class Equal extends FilterCondition {
    private final String base;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public Equal(String str) {
        super(null);
        Intrinsics.checkNotNullParameter(str, TtmlNode.RUBY_BASE);
        this.base = str;
    }

    public static /* synthetic */ Equal copy$default(Equal equal, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = equal.base;
        }
        return equal.copy(str);
    }

    public final String component1() {
        return this.base;
    }

    public final Equal copy(String str) {
        Intrinsics.checkNotNullParameter(str, TtmlNode.RUBY_BASE);
        return new Equal(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Equal) && Intrinsics.areEqual(this.base, ((Equal) obj).base)) {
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
        return if3.a("Equal(base=", this.base, ")");
    }
}
