package com.coui.appcompat.opensource;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIOpenSourceStatementAdapter.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/coui/appcompat/opensource/StatementSegment;", "", "content", "", "id", "", "(Ljava/lang/String;I)V", "getContent", "()Ljava/lang/String;", "getId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StatementSegment {
    private final String content;
    private final int id;

    public StatementSegment(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "content");
        this.content = str;
        this.id = i;
    }

    public static /* synthetic */ StatementSegment copy$default(StatementSegment statementSegment, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = statementSegment.content;
        }
        if ((i2 & 2) != 0) {
            i = statementSegment.id;
        }
        return statementSegment.copy(str, i);
    }

    public final String component1() {
        return this.content;
    }

    public final int component2() {
        return this.id;
    }

    public final StatementSegment copy(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "content");
        return new StatementSegment(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatementSegment)) {
            return false;
        }
        StatementSegment statementSegment = (StatementSegment) obj;
        if (Intrinsics.areEqual(this.content, statementSegment.content) && this.id == statementSegment.id) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return Integer.hashCode(this.id) + (this.content.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatementSegment(content=");
        sb.append(this.content);
        sb.append(", id=");
        return kj1.a(sb, this.id, ')');
    }
}
