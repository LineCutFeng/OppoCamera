package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: AuthenticationDbBean.java */
@Entity(tableName = "a_e")
/* loaded from: classes6.dex */
public final class ee1 {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")

    /* renamed from: a  reason: collision with root package name */
    public int f3645a;
    @ColumnInfo(name = "auth_code")
    public final String b;
    @ColumnInfo(name = "is_enable")
    public final boolean c;
    @ColumnInfo(name = "uid")
    public final int d;
    @ColumnInfo(name = "packageName")
    public final String e;
    @ColumnInfo(name = "capability_name")
    public final String f;
    @ColumnInfo(name = "expiration")
    public final long g;
    @ColumnInfo(name = "permission")
    public final byte[] h;
    @ColumnInfo(name = "last_update_time")
    public final long i;
    @ColumnInfo(name = "cache_time")
    public final long j;

    public ee1(String str, boolean z, int i, String str2, String str3, long j, byte[] bArr, long j2, long j3) {
        this.b = str;
        this.c = z;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = j;
        this.h = bArr;
        this.i = j2;
        this.j = j3;
    }
}
