package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivateEntry.kt */
@Entity(tableName = "andes_private_entry")
/* loaded from: classes7.dex */
public final class j4i {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")

    /* renamed from: a  reason: collision with root package name */
    public final Integer f5747a;
    @ColumnInfo(name = "type")
    public final String b;
    @ColumnInfo(name = "value")
    public final String c;
    @ColumnInfo(name = "literal")
    public final String d;

    public j4i(Integer num, String str, String str2, String str3) {
        this.f5747a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(j4i.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.andes.photos.kit.search.db.model.PrivateEntry");
        j4i j4i = (j4i) obj;
        if (Intrinsics.areEqual(this.b, j4i.b) && Intrinsics.areEqual(this.c, j4i.c) && Intrinsics.areEqual(this.d, j4i.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivateEntry(id=");
        sb.append(this.f5747a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", value=");
        sb.append(this.c);
        sb.append(", literal=");
        return vdo.a(sb, this.d, ")");
    }
}
