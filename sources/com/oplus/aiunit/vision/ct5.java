package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: DownloadInfoEntity.java */
@Entity(tableName = "tb_download_info")
/* loaded from: classes9.dex */
public final class ct5 {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")

    /* renamed from: a  reason: collision with root package name */
    public int f2979a;
    @NonNull
    @ColumnInfo(name = "filePath")
    public String b;
    @NonNull
    @ColumnInfo(name = "partIndex")
    public long c;
    @NonNull
    @ColumnInfo(name = "startPos")
    public long d;
    @NonNull
    @ColumnInfo(name = "endPos")
    public long e;
    @NonNull
    @ColumnInfo(name = "downloadSize")
    public long f;
    @ColumnInfo(name = "mFinish")
    public boolean g;
}
