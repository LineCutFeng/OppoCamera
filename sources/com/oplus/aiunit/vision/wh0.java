package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumRenameItem.kt */
/* loaded from: classes9.dex */
public final class wh0 {
    public static final String[] e = {"bucket_id", "custom_name", "rename_time", "folder_path"};
    @SerializedName("bucket_id")
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f11691a;
    @SerializedName("custom_name")
    @JvmField
    public String b;
    @SerializedName("rename_time")
    @JvmField
    public long c;
    @SerializedName("folder_path")
    @JvmField
    public String d;

    public wh0(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.f11691a = cursor.getInt(0);
        this.b = cursor.getString(1);
        this.c = cursor.getLong(2);
        this.d = cursor.getString(3);
    }
}
