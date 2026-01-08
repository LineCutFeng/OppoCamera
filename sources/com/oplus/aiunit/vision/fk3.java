package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: CloudKeyValue.java */
@Entity(tableName = "CloudKeyValue")
/* loaded from: classes6.dex */
public final class fk3 {
    @NonNull
    @PrimaryKey
    @ColumnInfo(defaultValue = "", name = "cloudkey")

    /* renamed from: a  reason: collision with root package name */
    public String f4176a;
    @ColumnInfo(defaultValue = "", name = "cloudvalue")
    public String b;

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f4176a = "";
        }
        this.f4176a = str;
    }
}
