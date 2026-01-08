package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.recyclebinpage.fileoperation.FileOperationType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleOperationEntry.kt */
/* loaded from: classes10.dex */
public final class wli {

    /* renamed from: a  reason: collision with root package name */
    public final String f11752a;
    public String b;
    public final int c;
    public int d;
    public final int e;
    public final ContentValues f;
    public FileOperationType g;
    public boolean h = false;
    public final int i;

    public wli(String str, String str2, int i, int i2, int i3, ContentValues contentValues, FileOperationType fileOperationType, int i4) {
        Intrinsics.checkNotNullParameter(fileOperationType, "operationType");
        this.f11752a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = contentValues;
        this.g = fileOperationType;
        this.i = i4;
    }

    public final void a(FileOperationType fileOperationType) {
        Intrinsics.checkNotNullParameter(fileOperationType, "<set-?>");
        this.g = fileOperationType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wli)) {
            return false;
        }
        wli wli = (wli) obj;
        if (Intrinsics.areEqual(this.f11752a, wli.f11752a) && Intrinsics.areEqual(this.b, wli.b) && this.c == wli.c && this.d == wli.d && this.e == wli.e && Intrinsics.areEqual(this.f, wli.f) && this.g == wli.g && this.h == wli.h && this.i == wli.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        String str = this.f11752a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = l65.a(this.e, l65.a(this.d, l65.a(this.c, (i4 + i2) * 31, 31), 31), 31);
        ContentValues contentValues = this.f;
        if (contentValues != null) {
            i3 = contentValues.hashCode();
        }
        return Integer.hashCode(this.i) + rd5.a(this.h, (this.g.hashCode() + ((a2 + i3) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecycleOperationEntry(oldFilePath=");
        sb.append(this.f11752a);
        sb.append(", newFilePath=");
        sb.append(this.b);
        sb.append(", galleryId=");
        sb.append(this.c);
        sb.append(", mediaId=");
        sb.append(this.d);
        sb.append(", mediaType=");
        sb.append(this.e);
        sb.append(", contentValues=");
        sb.append(this.f);
        sb.append(", operationType=");
        sb.append(this.g);
        sb.append(", operationSuccessful=");
        sb.append(this.h);
        sb.append(", tagFlags=");
        return kj1.a(sb, this.i, ')');
    }
}
