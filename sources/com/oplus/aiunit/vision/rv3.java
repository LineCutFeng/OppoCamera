package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: CloudTransferRecordEntity.java */
@Entity(tableName = "CloudTransferRecordEntity")
/* loaded from: classes6.dex */
public final class rv3 {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "_key")

    /* renamed from: a  reason: collision with root package name */
    public final String f9643a;
    @ColumnInfo(name = "transfer_type")
    public final int b;
    @ColumnInfo(defaultValue = "0", name = "file_size")
    public final long c;
    @ColumnInfo(name = "data")
    public long d;
    @ColumnInfo(name = "success_count")
    public int e;
    @ColumnInfo(name = "fail_count")
    public int f;

    public rv3() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloudTransferRecordEntity{key='");
        sb.append(this.f9643a);
        sb.append("', transferType=");
        sb.append(this.b);
        sb.append(", fileSize=");
        sb.append(this.c);
        sb.append(", transferData=");
        sb.append(this.d);
        sb.append(", successCount=");
        sb.append(this.e);
        sb.append(", failCount=");
        return kj1.a(sb, this.f, '}');
    }

    public rv3(@NonNull String str, long j, long j2, int i, int i2, int i3) {
        this.f9643a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = i3;
    }
}
