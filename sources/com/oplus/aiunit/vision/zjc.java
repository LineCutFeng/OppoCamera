package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* compiled from: MediaEntry.java */
/* loaded from: classes9.dex */
public class zjc {
    public static final String[] u = {"_id", "_data", "datetaken", "width", "height", "media_type", "relative_path", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "mime_type", GalleryOpenProvider.COLUMN_DATE_ADD, "is_pending", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "orientation", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "title"};

    /* renamed from: a  reason: collision with root package name */
    public long f13024a;
    public long b;
    public String c;
    public long d;
    public int e;
    public int f;
    public String g;
    public String h;
    public int i;
    public String j;
    public String k;
    public long l;
    public long m;
    public int n;
    public long o;
    public int p;
    public String q;
    public String r;
    public int s;
    public String t;

    static {
        String str = tt7.c;
    }

    public static zjc d(Cursor cursor, boolean z) {
        zjc zjc = new zjc();
        zjc.b = cursor.getLong(0);
        if (!z) {
            zjc.b(cursor);
            zjc.a(cursor);
        }
        return zjc;
    }

    public void a(Cursor cursor) {
        this.g = cursor.getString(6);
        this.h = a.q(this.c);
        this.k = a.m(this.c);
        this.n = cursor.getInt(10);
        this.q = String.valueOf(a.d(this.c));
        this.r = cursor.getString(14);
        this.s = cursor.getInt(15);
        this.t = cursor.getString(16);
        this.d = cursor.getLong(2);
    }

    public void b(Cursor cursor) {
        String str;
        String string = cursor.getString(1);
        this.c = string;
        this.c = tad.a(string);
        this.l = cursor.getLong(7);
        this.m = cursor.getLong(9);
        this.o = cursor.getLong(11);
        this.e = cursor.getInt(3);
        this.f = cursor.getInt(4);
        this.i = cursor.getInt(5);
        String string2 = cursor.getString(8);
        String str2 = this.c;
        int i = this.i;
        String str3 = man.f7100a;
        if (!t0d.j(string2) && !t0d.n(string2) && (string2 = t0d.b(str2, null)) == null) {
            if (i == 3) {
                str = VideoUtils.VIDEO_UNSPECIFIED;
            } else {
                str = VideoUtils.IMAGE_UNSPECIFIED;
            }
            string2 = str;
        }
        this.j = string2;
        if (cursor.isNull(12)) {
            this.p = -1;
        } else {
            this.p = cursor.getInt(12);
        }
    }

    public final boolean c(zjc zjc) {
        if (zjc == null) {
            return false;
        }
        long j = this.l;
        if (j <= 0 || j != zjc.l) {
            long j2 = this.d;
            if (j2 <= 0 || j2 != zjc.d) {
                long j3 = this.o;
                if (j3 <= 0 || j3 != zjc.o) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zjc)) {
            return false;
        }
        zjc zjc = (zjc) obj;
        if (this.b == zjc.b && this.l == zjc.l && this.m == zjc.m && this.o == zjc.o && this.e == zjc.e && this.f == zjc.f && this.p == zjc.p && TextUtils.equals(this.c, zjc.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediaEntry, mMediaId: ");
        sb.append(this.b);
        sb.append(", mData: ");
        xr4.c(que.b, this.c, sb, ", mDisplayName: ");
        sb.append(gm5.f4648a.a(this.k));
        sb.append(", dataEndsWithDisplayName: ");
        sb.append(this.c.endsWith(this.k));
        sb.append(", dataContainRelativePath: ");
        sb.append(this.c.contains(this.g));
        sb.append(", mDateModified: ");
        sb.append(this.l);
        sb.append(", mDateTaken: ");
        sb.append(this.d);
        sb.append(", mDateAdded: ");
        sb.append(this.m);
        sb.append(", mSize: ");
        sb.append(this.o);
        return sb.toString();
    }
}
