package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: FaceItem.java */
/* loaded from: classes8.dex */
public class co7 extends qwb {
    public static final String[] x0 = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "group_id", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "thumb_width", "thumb_height", "rect_left", "rect_top", "rect_right", "rect_bottom", "score", "roll", "yaw", "pitch", "media_type", "crop_rect", "codec_type"};
    public static final String[] y0 = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "group_id", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "thumb_width", "thumb_height", "rect_left", "rect_top", "rect_right", "rect_bottom", "score", "roll", "yaw", "pitch", "media_type", "crop_rect", "codec_type"};
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public qwb r0;
    public int s0;
    public int t0;
    public Rect u0;
    public long v0;
    public long w0 = -1;

    public co7(fue fue) {
        super(MediaObject.k());
        this.n0 = Integer.parseInt(fue.b);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final void B(double[] dArr) {
        qwb qwb = this.r0;
        if (qwb != null) {
            qwb.B(dArr);
        } else {
            super.B(dArr);
        }
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int D() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.D();
        }
        return 8;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int F() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.F();
        }
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.G();
        }
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String H() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.H();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String J() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.J();
        }
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int K() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.K();
        }
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final Bundle N(Bundle bundle) {
        qwb l0 = l0();
        if (l0 != null) {
            return l0.N(bundle);
        }
        return super.N(bundle);
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long O(long j) {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.O(j);
        }
        return super.O(j);
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final long Q() {
        qwb l0 = l0();
        if (l0 instanceof uvb) {
            return l0.Q();
        }
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public int R() {
        return this.u0.width();
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean T() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.T();
        }
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final boolean U() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.U();
        }
        return super.U();
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final boolean W() {
        qwb qwb = this.r0;
        if (qwb == null || !qwb.W()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.e();
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final vjc f(Context context) {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.f(context);
        }
        return super.f(context);
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final boolean g0() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.g0();
        }
        return super.g0();
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.h();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final void i0(Cursor cursor) {
        m0(cursor, Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.qwb
    public boolean k0(Cursor cursor) {
        long j;
        d6n d6n = new d6n();
        boolean z = false;
        this.n0 = ((Integer) z95.a(cursor, 0, d6n, Integer.valueOf(this.n0))).intValue();
        this.o0 = ((Integer) z95.a(cursor, 1, d6n, Integer.valueOf(this.o0))).intValue();
        this.p0 = cursor.getInt(14);
        this.q0 = ((Long) d6n.a(Long.valueOf(this.q0), Long.valueOf(cursor.getLong(2)))).longValue();
        this.v0 = ((Long) d6n.a(Long.valueOf(this.v0), Long.valueOf(cursor.getLong(3)))).longValue();
        this.s0 = ((Integer) z95.a(cursor, 4, d6n, Integer.valueOf(this.s0))).intValue();
        this.t0 = ((Integer) z95.a(cursor, 5, d6n, Integer.valueOf(this.t0))).intValue();
        this.u0 = (Rect) d6n.a(this.u0, new Rect(cursor.getInt(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9)));
        this.F = (String) d6n.a(this.F, cursor.getString(16));
        qwb qwb = this.r0;
        if (qwb != null) {
            j = qwb.f13572a;
        } else {
            j = this.w0;
        }
        if (j != this.w0) {
            z = true;
        }
        this.b0 = (String) d6n.a(this.b0, cursor.getString(15));
        if (d6n.f3137a || z) {
            this.f13572a = MediaObject.k();
            if (z) {
                this.w0 = j;
            }
        }
        this.j0 = 1;
        return d6n.f3137a;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final int l() {
        qwb l0 = l0();
        if (l0 != null) {
            return l0.l();
        }
        return this.i0;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0006 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0007 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.aiunit.vision.qwb] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qwb l0() {
        /*
            r5 = this;
            java.lang.String r0 = "getRefItem  fail!"
            com.oplus.aiunit.vision.qwb r1 = r5.r0
            if (r1 != 0) goto L_0x0050
            r1 = 0
            java.lang.String[] r2 = com.oplus.aiunit.vision.qwb.h0()     // Catch: Exception -> 0x0039, all -> 0x0037
            int r3 = r5.o0     // Catch: Exception -> 0x0039, all -> 0x0037
            long r3 = (long) r3     // Catch: Exception -> 0x0039, all -> 0x0037
            android.database.Cursor r1 = com.oplus.aiunit.vision.fwb.c(r2, r3)     // Catch: Exception -> 0x0039, all -> 0x0037
            if (r1 == 0) goto L_0x0033
            boolean r2 = r1.moveToNext()     // Catch: Exception -> 0x0039, all -> 0x0037
            if (r2 == 0) goto L_0x0033
            int r2 = r5.p0     // Catch: Exception -> 0x0039, all -> 0x0037
            r3 = 1
            if (r2 != r3) goto L_0x0022
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.uvb.q0     // Catch: Exception -> 0x0039, all -> 0x0037
            goto L_0x0024
        L_0x0022:
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.lxb.n0     // Catch: Exception -> 0x0039, all -> 0x0037
        L_0x0024:
            r3 = 0
            int r3 = r1.getInt(r3)     // Catch: Exception -> 0x0039, all -> 0x0037
            com.oplus.aiunit.vision.fue r2 = r2.c(r3)     // Catch: Exception -> 0x0039, all -> 0x0037
            com.oplus.aiunit.vision.qwb r2 = com.oplus.aiunit.vision.qwb.j0(r2, r1)     // Catch: Exception -> 0x0039, all -> 0x0037
            r5.r0 = r2     // Catch: Exception -> 0x0039, all -> 0x0037
        L_0x0033:
            com.oplus.aiunit.vision.yfa.a(r1)
            goto L_0x0050
        L_0x0037:
            r5 = move-exception
            goto L_0x004c
        L_0x0039:
            r2 = move-exception
            java.lang.String r3 = "FaceItem"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0037
            r4.<init>(r0)     // Catch: all -> 0x0037
            r4.append(r2)     // Catch: all -> 0x0037
            java.lang.String r0 = r4.toString()     // Catch: all -> 0x0037
            com.oplus.aiunit.vision.kg8.I(r3, r0)     // Catch: all -> 0x0037
            goto L_0x0033
        L_0x004c:
            com.oplus.aiunit.vision.yfa.a(r1)
            throw r5
        L_0x0050:
            com.oplus.aiunit.vision.qwb r5 = r5.r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.co7.l0():com.oplus.aiunit.vision.qwb");
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final int m(int i) {
        qwb l0 = l0();
        if (l0 != null) {
            return l0.m(i);
        }
        return this.i0;
    }

    public void m0(Cursor cursor, Boolean bool) {
        this.n0 = cursor.getInt(0);
        this.o0 = cursor.getInt(1);
        this.p0 = cursor.getInt(14);
        this.q0 = cursor.getLong(2);
        this.v0 = cursor.getLong(3);
        this.s0 = cursor.getInt(4);
        this.t0 = cursor.getInt(5);
        this.u0 = new Rect(cursor.getInt(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9));
        this.b0 = cursor.getString(15);
        this.F = cursor.getString(16);
        if (bool.booleanValue()) {
            this.r0 = l0();
        }
        this.j0 = 1;
    }

    public void n0(Cursor cursor, qwb qwb) {
        this.r0 = qwb;
        k0(cursor);
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long p() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.p();
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long q() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.q();
        }
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int s() {
        qwb qwb = this.r0;
        if (qwb instanceof lxb) {
            return ((lxb) qwb).t;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int t() {
        qwb qwb = this.r0;
        if (qwb instanceof lxb) {
            return ((lxb) qwb).u;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final long u() {
        qwb l0 = l0();
        if (l0 instanceof uvb) {
            return l0.u();
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.qlc
    @Nullable
    public final qlc.c v() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.v();
        }
        return super.v();
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String w() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.w();
        }
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long x() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.x();
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public int y() {
        return this.u0.height();
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int z() {
        qwb qwb = this.r0;
        if (qwb != null) {
            return qwb.z();
        }
        return this.f;
    }
}
