package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;

/* compiled from: LocalVideo.java */
/* loaded from: classes8.dex */
public class lxb extends qwb {
    public static final fue n0 = t1l.N1;

    public lxb(Context context, fue fue, boolean z) {
        super(MediaObject.k());
        this.c = context;
        this.h0 = z;
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        return 3;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public Uri e() {
        if (!this.h0) {
            return wnc.i(zt4.f13129a, this.j, String.valueOf(this.g), false);
        }
        int i = this.g;
        if (i > 0) {
            return wnc.p(this.j, String.valueOf(i));
        }
        tt7 tt7 = new tt7(this.j);
        if (!tt7.e() || !tt7.q()) {
            return null;
        }
        return GalleryFileProvider.fromFile(this.c, new tt7(this.j));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0109 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:79:0x015f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.gallery.business_lib.model.data.base.MediaObject, com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.qwb] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f6, code lost:
        if (r6 != null) goto L_0x0121;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x011f, code lost:
        if (r6 != null) goto L_0x0121;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0121, code lost:
        r6.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0124, code lost:
        r0 = r1.j;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0128, code lost:
        r6 = new android.media.MediaMetadataRetriever();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x012d, code lost:
        r6.setDataSource(r0);
        r4.b(15, r6.extractMetadata(1001));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0139, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0149, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x014a, code lost:
        r4.b(15, "");
        com.oplus.aiunit.vision.kg8.l("MediaDetails", 3, "setVideoUserData, exception: " + r0, null);
     */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // com.oplus.aiunit.vision.qwb, com.oplus.gallery.business_lib.model.data.base.MediaObject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vjc f(android.content.Context r18) {
        /*
        // Method dump skipped, instructions count: 439
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lxb.f(android.content.Context):com.oplus.aiunit.vision.vjc");
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        long j;
        double[] dArr = {Double.NaN, Double.NaN};
        B(dArr);
        if (!ai8.d(dArr)) {
            j = 70368746382997L;
        } else {
            j = 70368746382981L;
        }
        if (this.z) {
            return j & -5 & -513;
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final void i0(Cursor cursor) {
        boolean z = false;
        this.f = cursor.getInt(0);
        this.g = cursor.getInt(1);
        this.k = cursor.getLong(3);
        this.l = cursor.getLong(4);
        this.m = cursor.getLong(5);
        this.n = cursor.getLong(6);
        this.o = cursor.getString(7);
        this.p = cursor.getString(8);
        this.q = cursor.getInt(9);
        this.r = cursor.getInt(10);
        this.s = cursor.getString(11);
        int i = cursor.getInt(12);
        this.t = i;
        int round = Math.round(((float) i) / 1000.0f);
        this.u = round;
        if (round <= 0 && this.t % 1000 > 0) {
            this.u = round + 1;
        }
        this.v = cursor.getString(13);
        this.w = cursor.getInt(14);
        this.x = cursor.getInt(15);
        this.y = cursor.getInt(16);
        this.h = (long) cursor.getInt(18);
        this.i = cursor.getLong(27);
        this.W = cursor.getInt(19);
        this.X = cursor.getInt(21);
        this.Y = cursor.getDouble(22);
        this.Z = cursor.getDouble(23);
        this.a0 = cursor.getInt(24);
        this.E = cursor.getInt(28);
        this.b0 = cursor.getString(25);
        this.c0 = cursor.getInt(26);
        this.F = cursor.getString(29);
        f0(cursor.getString(30), null);
        if (this.h0) {
            this.g0 = cursor.getLong(40);
        } else {
            this.d0 = cursor.getInt(39);
            this.e0 = cursor.getInt(40);
            this.f0 = cursor.getInt(41);
        }
        this.j = cursor.getString(2);
        this.G = cursor.getString(31);
        this.H = cursor.getString(32);
        this.O = cursor.getString(33);
        this.P = cursor.getLong(34);
        this.Q = cursor.getInt(35);
        this.R = cursor.getInt(36);
        if (cursor.getInt(37) == 1) {
            z = true;
        }
        this.S = z;
        this.T = cursor.getInt(38);
        this.z = e8k.f(this.c, this.j);
        m0();
        this.b.d = this.j + this.k;
        this.j0 = 1;
        g0();
        l0(this.x, this.y, this.v);
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final boolean k0(Cursor cursor) {
        d6n d6n = new d6n();
        boolean z = false;
        this.f = ((Integer) z95.a(cursor, 0, d6n, Integer.valueOf(this.f))).intValue();
        this.g = ((Integer) z95.a(cursor, 1, d6n, Integer.valueOf(this.g))).intValue();
        this.k = ((Long) d6n.a(Long.valueOf(this.k), Long.valueOf(cursor.getLong(3)))).longValue();
        this.l = ((Long) d6n.a(Long.valueOf(this.l), Long.valueOf(cursor.getLong(4)))).longValue();
        this.m = ((Long) d6n.a(Long.valueOf(this.m), Long.valueOf(cursor.getLong(5)))).longValue();
        this.n = ((Long) d6n.a(Long.valueOf(this.n), Long.valueOf(cursor.getLong(6)))).longValue();
        this.o = (String) d6n.a(this.o, cursor.getString(7));
        this.p = (String) d6n.a(this.p, cursor.getString(8));
        this.q = ((Integer) z95.a(cursor, 9, d6n, Integer.valueOf(this.q))).intValue();
        this.r = ((Integer) z95.a(cursor, 10, d6n, Integer.valueOf(this.r))).intValue();
        this.s = (String) d6n.a(this.s, cursor.getString(11));
        int intValue = ((Integer) z95.a(cursor, 12, d6n, Integer.valueOf(this.t))).intValue();
        this.t = intValue;
        int round = Math.round(((float) intValue) / 1000.0f);
        if (round <= 0 && this.t % 1000 > 0) {
            round++;
        }
        this.u = ((Integer) d6n.a(Integer.valueOf(this.u), Integer.valueOf(round))).intValue();
        this.v = (String) d6n.a(this.v, cursor.getString(13));
        this.h = ((Long) d6n.a(Long.valueOf(this.h), Long.valueOf(cursor.getLong(18)))).longValue();
        this.i = ((Long) d6n.a(Long.valueOf(this.i), Long.valueOf(cursor.getLong(27)))).longValue();
        this.W = ((Integer) z95.a(cursor, 19, d6n, Integer.valueOf(this.W))).intValue();
        this.Y = ((Double) d6n.a(Double.valueOf(this.Y), Double.valueOf(cursor.getDouble(22)))).doubleValue();
        this.Z = ((Double) d6n.a(Double.valueOf(this.Z), Double.valueOf(cursor.getDouble(23)))).doubleValue();
        this.a0 = ((Integer) z95.a(cursor, 24, d6n, Integer.valueOf(this.a0))).intValue();
        this.E = ((Integer) z95.a(cursor, 28, d6n, Integer.valueOf(this.E))).intValue();
        if (this.h0) {
            this.g0 = ((Long) d6n.a(Long.valueOf(this.g0), Long.valueOf(cursor.getLong(40)))).longValue();
        } else {
            this.d0 = ((Integer) z95.a(cursor, 39, d6n, Integer.valueOf(this.d0))).intValue();
            this.e0 = ((Integer) z95.a(cursor, 40, d6n, Integer.valueOf(this.e0))).intValue();
            this.f0 = ((Integer) z95.a(cursor, 41, d6n, Integer.valueOf(this.f0))).intValue();
        }
        this.j = (String) d6n.a(this.j, cursor.getString(2));
        this.b0 = (String) d6n.a(this.b0, cursor.getString(25));
        this.c0 = ((Integer) z95.a(cursor, 26, d6n, Integer.valueOf(this.c0))).intValue();
        this.z = e8k.f(this.c, this.j);
        this.x = ((Integer) z95.a(cursor, 15, d6n, Integer.valueOf(this.x))).intValue();
        this.y = ((Integer) z95.a(cursor, 16, d6n, Integer.valueOf(this.y))).intValue();
        this.X = ((Integer) z95.a(cursor, 21, d6n, Integer.valueOf(this.X))).intValue();
        this.F = (String) d6n.a(this.F, cursor.getString(29));
        f0(cursor.getString(30), d6n);
        this.G = (String) d6n.a(this.G, cursor.getString(31));
        this.H = (String) d6n.a(this.H, cursor.getString(32));
        this.O = (String) d6n.a(this.O, cursor.getString(33));
        this.P = ((Long) d6n.a(Long.valueOf(this.P), Long.valueOf(cursor.getLong(34)))).longValue();
        this.Q = ((Integer) z95.a(cursor, 35, d6n, Integer.valueOf(this.Q))).intValue();
        this.R = ((Integer) z95.a(cursor, 36, d6n, Integer.valueOf(this.R))).intValue();
        Boolean valueOf = Boolean.valueOf(this.S);
        if (cursor.getInt(37) == 1) {
            z = true;
        }
        this.S = ((Boolean) d6n.a(valueOf, Boolean.valueOf(z))).booleanValue();
        this.T = ((Integer) z95.a(cursor, 38, d6n, Integer.valueOf(this.T))).intValue();
        m0();
        this.b.d = this.j + this.k;
        g0();
        l0(this.x, this.y, this.v);
        return d6n.f3137a;
    }

    public final void l0(int i, int i2, String str) {
        String[] split;
        if ((i <= 0 || i2 <= 0) && str != null && (split = str.split("x")) != null && split.length == 2) {
            try {
                if (!TextUtils.isEmpty(split[0])) {
                    this.x = Integer.parseInt(split[0]);
                }
                if (!TextUtils.isEmpty(split[1])) {
                    this.y = Integer.parseInt(split[1]);
                }
            } catch (Exception e) {
                kg8.o("LocalVideo", "setWidthHeight, failed!", e);
            }
        }
    }

    public final void m0() {
        boolean z;
        this.A = jkn.g(this.p);
        String str = this.p;
        String str2 = this.j;
        boolean z2 = true;
        boolean z3 = false;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.startsWith("Story_") || !str2.endsWith(".mp4")) {
            z = false;
        } else {
            z = true;
        }
        this.B = z;
        if ((this.h & 8) == 0) {
            z2 = false;
        }
        this.C = z2;
        String str3 = this.p;
        if (!TextUtils.isEmpty(str3)) {
            z3 = str3.contains("0master_video_log_");
        }
        this.D = z3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocalVideo{mediaId=");
        sb.append(this.g);
        sb.append(", hashCode=");
        sb.append(System.identityHashCode(this));
        sb.append(", pathHashCode=");
        sb.append(System.identityHashCode(this.b));
        sb.append(", path='");
        sb.append(this.b);
        sb.append("', cShotID=");
        sb.append(this.V);
        sb.append(", scanError=");
        sb.append(this.a0);
        sb.append(", scanState=");
        sb.append(this.E);
        sb.append(", tagflags=");
        sb.append(this.h);
        sb.append(", extTagFlags=");
        sb.append(this.i);
        sb.append(", fileSize=");
        sb.append(this.k);
        sb.append(", dateAddedInSec=");
        sb.append(this.l);
        sb.append(", dateModifiedInSec=");
        sb.append(this.m);
        sb.append(", dateTakenInMs=");
        sb.append(this.n);
        sb.append(", mimeType='");
        sb.append(this.o);
        sb.append("', rotation=");
        sb.append(this.q);
        sb.append(", mediaType=");
        sb.append(this.w);
        sb.append(", isMemoryVideo=");
        sb.append(this.B);
        sb.append(", filePath='");
        xr4.c(que.b, this.j, sb, "', localFileStatus=");
        sb.append(this.T);
        sb.append(", codecType='");
        return vdo.a(sb, this.F, "'}");
    }
}
