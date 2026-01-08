package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: QueryTuple.kt */
/* loaded from: classes10.dex */
public final class kal {
    @ColumnInfo(name = "name")

    /* renamed from: a  reason: collision with root package name */
    public final String f6250a;
    @ColumnInfo(name = "category_id")
    public final String b;

    public kal(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "categoryId");
        this.f6250a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kal)) {
            return false;
        }
        kal kal = (kal) obj;
        if (Intrinsics.areEqual(this.f6250a, kal.f6250a) && Intrinsics.areEqual(this.b, kal.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f6250a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.b.hashCode() + (i * 31);
    }

    public final String toString() {
        return this.b + Soundex.SILENT_MARKER + this.f6250a;
    }
}
