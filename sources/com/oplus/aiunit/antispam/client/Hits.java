package com.oplus.aiunit.antispam.client;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.wr3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamResult.kt */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B=\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJP\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/antispam/client/Hits;", "", "match", "", "", "label", "", "label1", "label2", "label3", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getLabel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabel1", "getLabel2", "getLabel3", "getMatch", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/oplus/aiunit/antispam/client/Hits;", "equals", "", "other", "hashCode", "toString", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Hits {
    private final Integer label;
    private final Integer label1;
    private final Integer label2;
    private final Integer label3;
    private final List<String> match;

    public Hits(List<String> list, Integer num, Integer num2, Integer num3, Integer num4) {
        this.match = list;
        this.label = num;
        this.label1 = num2;
        this.label2 = num3;
        this.label3 = num4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.antispam.client.Hits */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Hits copy$default(Hits hits, List list, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hits.match;
        }
        if ((i & 2) != 0) {
            num = hits.label;
        }
        if ((i & 4) != 0) {
            num2 = hits.label1;
        }
        if ((i & 8) != 0) {
            num3 = hits.label2;
        }
        if ((i & 16) != 0) {
            num4 = hits.label3;
        }
        return hits.copy(list, num, num2, num3, num4);
    }

    public final List<String> component1() {
        return this.match;
    }

    public final Integer component2() {
        return this.label;
    }

    public final Integer component3() {
        return this.label1;
    }

    public final Integer component4() {
        return this.label2;
    }

    public final Integer component5() {
        return this.label3;
    }

    public final Hits copy(List<String> list, Integer num, Integer num2, Integer num3, Integer num4) {
        return new Hits(list, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Hits)) {
            return false;
        }
        Hits hits = (Hits) obj;
        if (Intrinsics.areEqual(this.match, hits.match) && Intrinsics.areEqual(this.label, hits.label) && Intrinsics.areEqual(this.label1, hits.label1) && Intrinsics.areEqual(this.label2, hits.label2) && Intrinsics.areEqual(this.label3, hits.label3)) {
            return true;
        }
        return false;
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final Integer getLabel1() {
        return this.label1;
    }

    public final Integer getLabel2() {
        return this.label2;
    }

    public final Integer getLabel3() {
        return this.label3;
    }

    public final List<String> getMatch() {
        return this.match;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        List<String> list = this.match;
        int i5 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i6 = i * 31;
        Integer num = this.label;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        Integer num2 = this.label1;
        if (num2 == null) {
            i3 = 0;
        } else {
            i3 = num2.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        Integer num3 = this.label2;
        if (num3 == null) {
            i4 = 0;
        } else {
            i4 = num3.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Integer num4 = this.label3;
        if (num4 != null) {
            i5 = num4.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Hits(match=");
        sb.append(this.match);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", label1=");
        sb.append(this.label1);
        sb.append(", label2=");
        sb.append(this.label2);
        sb.append(", label3=");
        return wr3.b(sb, this.label3, ')');
    }
}
