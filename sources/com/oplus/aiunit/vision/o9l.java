package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerCategory.kt */
@Entity(tableName = "sticker_category")
/* loaded from: classes10.dex */
public final class o9l {
    @PrimaryKey(autoGenerate = true)

    /* renamed from: a  reason: collision with root package name */
    public int f7951a;
    @ColumnInfo(name = "category_id")
    public String b;
    public String c;
    public int d;
    @ColumnInfo(name = "file_url")
    public String e;
    @ColumnInfo(name = "file_md5")
    public String f;
    @ColumnInfo(name = Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    public String g;
    @ColumnInfo(name = "file_highlight_url")
    public String h;
    @ColumnInfo(name = "file_highlight_md5")
    public String i;
    @ColumnInfo(name = "file_highlight_path")
    public String j;
    @ColumnInfo(defaultValue = "1", name = "is_valid")
    public int k = 1;
    @ColumnInfo(defaultValue = "0", name = "is_new")
    public int l;
    @ColumnInfo(name = "request_time")
    public Long m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9l)) {
            return false;
        }
        o9l o9l = (o9l) obj;
        if (o9l.f7951a != this.f7951a || !Intrinsics.areEqual(o9l.b, this.b) || !Intrinsics.areEqual(o9l.c, this.c) || o9l.d != this.d || !Intrinsics.areEqual(o9l.e, this.e) || !Intrinsics.areEqual(o9l.g, this.g) || !Intrinsics.areEqual(o9l.f, this.f) || !Intrinsics.areEqual(o9l.h, this.h) || !Intrinsics.areEqual(o9l.i, this.i) || !Intrinsics.areEqual(o9l.j, this.j) || o9l.k != this.k) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int hashCode = Integer.hashCode(this.f7951a) * 31;
        String str = this.b;
        int i8 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i9 = (hashCode + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = l65.a(this.d, (i9 + i2) * 31, 31);
        String str3 = this.g;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (a2 + i3) * 31;
        String str4 = this.e;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.f;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.h;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        String str7 = this.i;
        if (str7 != null) {
            i7 = str7.hashCode();
        } else {
            i7 = 0;
        }
        int i14 = (i13 + i7) * 31;
        String str8 = this.j;
        if (str8 != null) {
            i8 = str8.hashCode();
        }
        return Integer.hashCode(this.k) + ((i14 + i8) * 31);
    }
}
