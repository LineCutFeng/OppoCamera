package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: LocalMediaEntry.java */
/* loaded from: classes9.dex */
public final class mwb extends zjc {
    public static final String[] E = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, GalleryOpenProvider.COLUMN_DATE_ADD, "width", "height", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "orientation", "sync_status", "media_type", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "relative_path", GalleryOpenProvider.COLUMN_VOLUME_NAME, "mime_type", "is_pending", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "title", "invalid", "scan_error", "tagflags", "latitude", "longitude", "gps_key", "is_favorite", "media_score"};
    public int v;
    public int w;
    public int x;
    public int y = 0;
    public double z = 0.0d;
    public double A = 0.0d;
    public long B = 0;
    public boolean C = false;
    public float D = 0.0f;

    public static boolean f(String str, String str2) {
        if (str == null || str.equals(str2)) {
            return false;
        }
        return true;
    }

    public static mwb h(Cursor cursor, boolean z) {
        mwb mwb = new mwb();
        mwb.b = cursor.getLong(1);
        if (!z) {
            mwb.b(cursor);
            mwb.a(cursor);
        }
        return mwb;
    }

    @Override // com.oplus.aiunit.vision.zjc
    public final void a(Cursor cursor) {
        this.i = cursor.getInt(11);
        this.g = cursor.getString(13);
        this.h = cursor.getString(14);
        this.k = cursor.getString(12);
        this.n = cursor.getInt(16);
        this.q = cursor.getString(17);
        this.r = cursor.getString(18);
        this.s = cursor.getInt(19);
        this.t = cursor.getString(20);
        this.y = cursor.getInt(23);
        this.z = cursor.getDouble(24);
        this.A = cursor.getDouble(25);
        this.B = cursor.getLong(26);
        boolean z = true;
        if (cursor.getInt(27) != 1) {
            z = false;
        }
        this.C = z;
        this.D = cursor.getFloat(28);
    }

    @Override // com.oplus.aiunit.vision.zjc
    public final void b(Cursor cursor) {
        this.f13024a = cursor.getLong(0);
        this.c = cursor.getString(2);
        this.d = cursor.getLong(3);
        this.l = cursor.getLong(4);
        this.m = cursor.getLong(5);
        this.o = cursor.getLong(8);
        this.e = cursor.getInt(6);
        this.f = cursor.getInt(7);
        this.p = cursor.getInt(9);
        this.j = cursor.getString(15);
        this.v = cursor.getInt(10);
        this.w = cursor.getInt(21);
        this.x = cursor.getInt(22);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 0
            if (r4 == r0) goto L_0x0038
            int r0 = r3.p
            if (r0 == r4) goto L_0x0038
            int r4 = r3.x
            java.util.regex.Pattern r0 = com.oplus.aiunit.vision.m65.f7057a
            r0 = r4 & 1
            r2 = 1
            if (r0 != 0) goto L_0x0024
            r0 = r4 & 8
            if (r0 != 0) goto L_0x0024
            r0 = r4 & 2
            if (r0 != 0) goto L_0x001f
            r4 = r4 & 4
            if (r4 != 0) goto L_0x001f
            r4 = r2
            goto L_0x0020
        L_0x001f:
            r4 = r1
        L_0x0020:
            if (r4 == 0) goto L_0x0024
            r4 = r2
            goto L_0x0025
        L_0x0024:
            r4 = r1
        L_0x0025:
            if (r4 == 0) goto L_0x0038
            java.lang.String r4 = r3.j
            boolean r4 = com.oplus.aiunit.vision.t0d.k(r4)
            if (r4 != 0) goto L_0x0037
            java.lang.String r3 = r3.j
            boolean r3 = com.oplus.aiunit.vision.t0d.n(r3)
            if (r3 == 0) goto L_0x0038
        L_0x0037:
            r1 = r2
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mwb.e(int):boolean");
    }

    public final boolean g(zjc zjc) {
        if (this == zjc) {
            return false;
        }
        if (this.w != 0) {
            return true;
        }
        if (this.b == zjc.b && this.l == zjc.l && this.m == zjc.m && this.o == zjc.o && this.e == zjc.e && this.f == zjc.f && TextUtils.equals(this.c, zjc.c) && TextUtils.equals(this.j, zjc.j) && !e(zjc.p)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.zjc
    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalMediaEntry, mMediaId: ");
        sb.append(this.b);
        sb.append(", mData: ");
        xr4.c(que.b, this.c, sb, ", mDisplayName: ");
        sb.append(gm5.f4648a.a(this.k));
        sb.append(", mDateModified: ");
        sb.append(this.l);
        sb.append(", mDateTaken: ");
        sb.append(this.d);
        sb.append(", mDateAdded: ");
        sb.append(this.m);
        sb.append(", mSize: ");
        sb.append(this.o);
        sb.append(", invalid: ");
        sb.append(this.w);
        return sb.toString();
    }
}
