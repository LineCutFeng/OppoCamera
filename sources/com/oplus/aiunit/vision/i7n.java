package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.exif.raw.b;
import java.io.InputStream;

/* compiled from: UriImage.java */
/* loaded from: classes8.dex */
public final class i7n extends cy1 {
    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String H() {
        l0();
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long Q() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int R() {
        l0();
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final void e0(long j) {
        this.h = j;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final vjc f(Context context) {
        vjc vjc = new vjc();
        if (!(this.x == 0 || this.y == 0)) {
            vjc.b(10, this.x + " * " + this.y);
        }
        if (!TextUtils.isEmpty(this.o)) {
            vjc.b(9, this.o);
        }
        Uri uri = this.W;
        if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri.getScheme())) {
            String path = uri.getPath();
            vjc.b(100, path);
            vjc.c(vjc, path, uri);
        }
        return vjc;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r1 != false) goto L_0x0023;
     */
    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h() {
        /*
            r4 = this;
            r0 = 0
            android.net.Uri r1 = r4.W
            if (r1 != 0) goto L_0x0007
            r2 = r0
            goto L_0x0011
        L_0x0007:
            java.lang.String r2 = "content"
            java.lang.String r3 = r1.getScheme()
            boolean r2 = r2.equals(r3)
        L_0x0011:
            if (r2 != 0) goto L_0x0023
            if (r1 != 0) goto L_0x0017
            r1 = r0
            goto L_0x0021
        L_0x0017:
            java.lang.String r2 = "file"
            java.lang.String r1 = r1.getScheme()
            boolean r1 = r2.equals(r1)
        L_0x0021:
            if (r1 == 0) goto L_0x0024
        L_0x0023:
            r0 = 1
        L_0x0024:
            if (r0 == 0) goto L_0x002a
            r0 = 524836(0x80224, double:2.593034E-318)
            goto L_0x002d
        L_0x002a:
            r0 = 524832(0x80220, double:2.593015E-318)
        L_0x002d:
            java.lang.String r2 = r4.o
            boolean r2 = com.oplus.aiunit.vision.kni.c(r2)
            if (r2 == 0) goto L_0x0038
            r2 = 64
            long r0 = r0 | r2
        L_0x0038:
            boolean r2 = r4.z
            if (r2 != 0) goto L_0x0044
            java.lang.String r2 = r4.o
            boolean r2 = com.oplus.aiunit.vision.t0d.h(r2)
            if (r2 == 0) goto L_0x0047
        L_0x0044:
            r2 = -513(0xfffffffffffffdff, double:NaN)
            long r0 = r0 & r2
        L_0x0047:
            boolean r4 = r4.z
            if (r4 == 0) goto L_0x004e
            r2 = -5
            long r0 = r0 & r2
        L_0x004e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i7n.h():long");
    }

    @Override // com.oplus.aiunit.vision.cy1
    public final boolean h0() {
        return b.k(this.k, this.o);
    }

    @Override // com.oplus.aiunit.vision.cy1
    public final void j0() {
        InputStream g0 = g0();
        try {
            if (g0 == null) {
                kg8.j(3, "UriImage", "updateRotation inputStream is null.");
                return;
            }
            try {
                k0(g0);
            } catch (Exception e) {
                kg8.l("UriImage", 3, "updateRotation", e);
            }
        } finally {
            yfa.a(g0);
        }
    }

    @Override // com.oplus.aiunit.vision.cy1
    public final void k0(InputStream inputStream) {
        this.q = b.c(inputStream);
    }

    public final void l0() {
        if (this.x == 0 || this.y == 0 || this.o == null) {
            InputStream g0 = g0();
            BitmapFactory.Options options = null;
            try {
                if (g0 == null) {
                    kg8.o("UriImage", "updateFileSize inputStream is null.", null);
                    return;
                }
                try {
                    options = w85.i(g0);
                } catch (Exception e) {
                    kg8.o("UriImage", "getOptions", e);
                }
                if (options != null && !TextUtils.isEmpty(options.outMimeType)) {
                    this.x = options.outWidth;
                    this.y = options.outHeight;
                    this.o = options.outMimeType;
                }
            } finally {
                yfa.a(g0);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int y() {
        l0();
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.cy1
    public final void i0() {
    }
}
