package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.baidu.platform.comapi.map.MapBundleKey;

/* compiled from: UrlFileMapEntity.java */
@Entity(tableName = "tb_url_file_map")
/* loaded from: classes9.dex */
public final class h8n {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")

    /* renamed from: a  reason: collision with root package name */
    public int f4968a;
    @NonNull
    @ColumnInfo(name = MapBundleKey.MapObjKey.OBJ_URL)
    public String b;
    @NonNull
    @ColumnInfo(name = "filePath")
    public String c;
    @NonNull
    @ColumnInfo(name = "mContentLength")
    public long d;
}
