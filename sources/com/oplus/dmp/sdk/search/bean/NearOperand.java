package com.oplus.dmp.sdk.search.bean;

import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.l65;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class NearOperand implements Operand {
    private final int distance;
    private final boolean keepOrder;
    private final List<SearchTerm> searchTerms;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.dmp.sdk.search.bean.SearchTerm> */
    /* JADX WARN: Multi-variable type inference failed */
    public NearOperand(List<? extends SearchTerm> list, int i, boolean z) {
        Intrinsics.checkNotNullParameter(list, "searchTerms");
        this.searchTerms = list;
        this.distance = i;
        this.keepOrder = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.dmp.sdk.search.bean.NearOperand */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NearOperand copy$default(NearOperand nearOperand, List list, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = nearOperand.searchTerms;
        }
        if ((i2 & 2) != 0) {
            i = nearOperand.distance;
        }
        if ((i2 & 4) != 0) {
            z = nearOperand.keepOrder;
        }
        return nearOperand.copy(list, i, z);
    }

    public final List<SearchTerm> component1() {
        return this.searchTerms;
    }

    public final int component2() {
        return this.distance;
    }

    public final boolean component3() {
        return this.keepOrder;
    }

    public final NearOperand copy(List<? extends SearchTerm> list, int i, boolean z) {
        Intrinsics.checkNotNullParameter(list, "searchTerms");
        return new NearOperand(list, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearOperand)) {
            return false;
        }
        NearOperand nearOperand = (NearOperand) obj;
        if (Intrinsics.areEqual(this.searchTerms, nearOperand.searchTerms) && this.distance == nearOperand.distance && this.keepOrder == nearOperand.keepOrder) {
            return true;
        }
        return false;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final boolean getKeepOrder() {
        return this.keepOrder;
    }

    public final List<SearchTerm> getSearchTerms() {
        return this.searchTerms;
    }

    public int hashCode() {
        return Boolean.hashCode(this.keepOrder) + l65.a(this.distance, this.searchTerms.hashCode() * 31, 31);
    }

    public String toString() {
        List<SearchTerm> list = this.searchTerms;
        int i = this.distance;
        boolean z = this.keepOrder;
        StringBuilder sb = new StringBuilder("NearOperand(searchTerms=");
        sb.append(list);
        sb.append(", distance=");
        sb.append(i);
        sb.append(", keepOrder=");
        return c21.b(sb, z, ")");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public NearOperand(List<? extends SearchTerm> list, int i) {
        this(list, i, true);
        Intrinsics.checkNotNullParameter(list, "searchTerms");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public NearOperand(List<? extends SearchTerm> list) {
        this(list, list.size(), true);
        Intrinsics.checkNotNullParameter(list, "searchTerms");
    }
}
