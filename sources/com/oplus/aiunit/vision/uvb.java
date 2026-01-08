package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.fastcapture.a;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import org.apache.commons.io.FileUtils;

/* compiled from: LocalImage.java */
/* loaded from: classes8.dex */
public class uvb extends qwb {
    public static final fue q0 = t1l.M1;
    public long n0 = -1;
    public boolean o0 = false;
    public a p0;

    public uvb(Context context, fue fue, boolean z) {
        super(MediaObject.k());
        this.c = context;
        this.h0 = z;
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final Bundle N(Bundle bundle) {
        Bundle N = super.N(bundle);
        if (!N.getBoolean("key_require_param_valid")) {
            return N;
        }
        if (this.j0 == -1) {
            return N;
        }
        if ((bundle.getInt("key_require_specified_attrs", 0) & 1) != 0) {
            a l0 = l0();
            N.putBoolean("result_key_is_fast_capture_temporary", l0.e());
            N.putBoolean("result_key_is_fast_capture_temporary_tmp", l0.h());
            N.putBoolean("result_key_is_fast_capture_temporary_quick", l0.g());
            N.putBoolean("result_key_is_fast_capture_super_clear", l0.h.getCaptureMode().isSuperClear());
            N.putBoolean("result_key_is_fast_capture_super_resolution", l0.h.getCaptureMode().isSuperResolution());
            N.putBoolean("result_key_is_cshot_being_taken", this.o0);
            if (l0.g()) {
                kg8.e("LocalImage", "[getSpecifiedAttributes] fastCapture = " + l0, null);
            }
        }
        return N;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Uri uri = null;
        if (this.j0 == -1) {
            return null;
        }
        if (this.h0) {
            int i = this.g;
            if (i > 0) {
                String str = this.j;
                return Uri.withAppendedPath(MediaStore.Images.Media.getContentUri(com.oplus.gallery.standard_lib.file.utils.a.w(str)), String.valueOf(i));
            }
            tt7 tt7 = new tt7(this.j);
            if (tt7.e() && tt7.q()) {
                uri = GalleryFileProvider.fromFile(this.c, new tt7(this.j));
            }
            return uri;
        }
        a l0 = l0();
        if (l0.e()) {
            Uri b = l0.b(this.c);
            kg8.f("LocalImage", null, new tvb(b, 0));
            return b;
        }
        String str2 = this.j;
        return Uri.withAppendedPath(MediaStore.Images.Media.getContentUri(com.oplus.gallery.standard_lib.file.utils.a.w(str2)), String.valueOf(this.g));
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.qwb, com.oplus.gallery.business_lib.model.data.base.MediaObject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vjc f(android.content.Context r12) {
        /*
        // Method dump skipped, instructions count: 435
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uvb.f(android.content.Context):com.oplus.aiunit.vision.vjc");
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        long j;
        long j2 = this.n0;
        if (j2 != -1) {
            return j2;
        }
        if (kni.c(this.o)) {
            j = 783983;
        } else {
            j = 783919;
        }
        double[] dArr = {Double.NaN, Double.NaN};
        B(dArr);
        if (!ai8.d(dArr)) {
            j |= 16;
        }
        if (this.z || t0d.h(this.o)) {
            j &= -513;
        }
        if (this.z) {
            j &= -5;
        }
        if (this.k <= 100663296 && kni.b(this.o)) {
            j |= FileUtils.ONE_GB;
        }
        this.n0 = j;
        return j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0196  */
    @Override // com.oplus.aiunit.vision.qwb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i0(android.database.Cursor r11) {
        /*
        // Method dump skipped, instructions count: 663
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uvb.i0(android.database.Cursor):void");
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
        this.t = ((Integer) z95.a(cursor, 12, d6n, Integer.valueOf(this.t))).intValue();
        this.x = ((Integer) z95.a(cursor, 15, d6n, Integer.valueOf(this.x))).intValue();
        this.y = ((Integer) z95.a(cursor, 16, d6n, Integer.valueOf(this.y))).intValue();
        this.V = ((Long) d6n.a(Long.valueOf(this.V), Long.valueOf(cursor.getLong(17)))).longValue();
        this.h = ((Long) d6n.a(Long.valueOf(this.h), Long.valueOf(cursor.getLong(18)))).longValue();
        this.i = ((Long) d6n.a(Long.valueOf(this.i), Long.valueOf(cursor.getLong(27)))).longValue();
        this.W = ((Integer) z95.a(cursor, 19, d6n, Integer.valueOf(this.W))).intValue();
        this.X = ((Integer) z95.a(cursor, 21, d6n, Integer.valueOf(this.X))).intValue();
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
        this.i0 = ((Integer) z95.a(cursor, 20, d6n, Integer.valueOf(this.i0))).intValue();
        if (m65.I(this.V) && this.o0) {
            this.o0 = ((Boolean) d6n.a(Boolean.TRUE, Boolean.valueOf(l0().c(this.c)))).booleanValue();
        }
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
        this.z = e8k.f(this.c, this.j);
        boolean z2 = d6n.f3137a;
        if (z2) {
            this.n0 = -1;
            this.p0 = null;
            if (bi8.g()) {
                kg8.e("LocalImage", "local image update, media id = " + this.g + " mFilePath = " + que.b.a(this.j), null);
            }
        }
        this.b.d = this.j + this.k;
        g0();
        return z2;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final int l() {
        return this.i0;
    }

    public final a l0() {
        a aVar = this.p0;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this.j, this.V, this.k, this.x, this.y, this.h);
        aVar2.a();
        this.p0 = aVar2;
        return aVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0026 A[Catch: all -> 0x00f6, TryCatch #1 {, blocks: (B:4:0x0005, B:12:0x0014, B:14:0x001c, B:19:0x0026, B:24:0x0031, B:26:0x0038, B:27:0x003f, B:28:0x005a, B:38:0x00e0, B:39:0x00e3, B:41:0x00e6, B:43:0x00eb, B:44:0x00f2), top: B:50:0x0005, inners: #0 }] */
    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int m(int r9) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uvb.m(int):int");
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LocalImage{mediaId=");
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
        sb.append(", tagFlags=");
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
        sb.append(", filePath='");
        xr4.c(que.b, this.j, sb, "', cropRectSet='");
        sb.append(this.b0);
        sb.append("', localFileStatus=");
        return kj1.a(sb, this.T, '}');
    }
}
