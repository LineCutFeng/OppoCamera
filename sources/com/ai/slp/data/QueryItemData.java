package com.ai.slp.data;

import com.oplus.aiunit.vision.tue;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\t\u0010\b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ai/slp/data/QueryItemData;", "", "id", "", "score", "", "(JF)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clipsdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class QueryItemData {
    @JvmField
    public final long id;
    @JvmField
    public final float score;

    public QueryItemData(long j, float f) {
        this.id = j;
        this.score = f;
    }

    public static /* synthetic */ QueryItemData copy$default(QueryItemData queryItemData, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = queryItemData.id;
        }
        if ((i & 2) != 0) {
            f = queryItemData.score;
        }
        return queryItemData.copy(j, f);
    }

    public final long component1() {
        return this.id;
    }

    public final float component2() {
        return this.score;
    }

    public final QueryItemData copy(long j, float f) {
        return new QueryItemData(j, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryItemData)) {
            return false;
        }
        QueryItemData queryItemData = (QueryItemData) obj;
        if (this.id == queryItemData.id && Float.compare(this.score, queryItemData.score) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.score) + (Long.hashCode(this.id) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryItemData(id=");
        sb.append(this.id);
        sb.append(", score=");
        return tue.b(sb, this.score, ')');
    }
}
