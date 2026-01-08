package com.oplus.aiunit.vision;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.logging.Logger;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: OLiveDecodeImpl.kt */
/* loaded from: classes9.dex */
public final class xod implements wod {
    public final t85 c;
    public final wcb d;
    public yvh e;
    public bad f;
    public npd g;
    public final Logger h;

    public xod(t85 t85) {
        Intrinsics.checkNotNullParameter(t85, "decodeSource");
        this.c = t85;
        this.d = new wcb(t85, true);
        Logger logger = Logger.getLogger("OLIVE.OLiveDecodeImpl");
        this.h = logger;
        logger.info("OLIVE.OLiveDecodeImpl, [OLiveDecodeImpl] object create v1.1.8.");
    }

    @Override // com.oplus.aiunit.vision.wod
    public final boolean a() {
        List<a1b> list;
        npd npd = this.g;
        if (npd == null || (list = npd.g) == null) {
            return false;
        }
        for (a1b a1b : list) {
            if (Intrinsics.areEqual(a1b.b, "Original")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:236:0x037b  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x0166 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x015e A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.wod
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.npd b() {
        /*
        // Method dump skipped, instructions count: 998
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xod.b():com.oplus.aiunit.vision.npd");
    }

    @Override // com.oplus.aiunit.vision.wod
    public final InputStream c() {
        i0d i0d;
        this.h.warning("OLIVE.OLiveDecodeImpl, [getVideoStream] start");
        InputStream a2 = this.c.a();
        if (a2 == null) {
            return null;
        }
        npd npd = this.g;
        if (npd == null) {
            i0d = null;
        } else {
            i0d = npd.h;
        }
        if (i0d != null && a2.skip(i0d.b) == i0d.b) {
            return a2;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wod
    public final InputStream e() {
        i0d i0d;
        a1b a1b;
        a1b b;
        InputStream a2 = this.c.a();
        if (a2 == null) {
            return null;
        }
        npd npd = this.g;
        if (npd == null) {
            i0d = null;
        } else {
            i0d = npd.h;
        }
        if (i0d == null) {
            return null;
        }
        if (!a()) {
            return new knb(a2, RangesKt.coerceAtMost(i0d.b, (long) a2.available()));
        }
        npd npd2 = this.g;
        if (npd2 == null) {
            a1b = null;
        } else {
            a1b = npd2.e();
        }
        if (a1b != null) {
            return new knb(a2, RangesKt.coerceAtMost(a1b.c, (long) a2.available()));
        }
        npd npd3 = this.g;
        if (npd3 == null || (b = npd3.b()) == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(a2, "livePhotoInputStream");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bx7.a(a2, b.c, (int) b.d));
        if (byteArrayInputStream instanceof BufferedInputStream) {
            return (BufferedInputStream) byteArrayInputStream;
        }
        return new BufferedInputStream(byteArrayInputStream, 8192);
    }

    @Override // com.oplus.aiunit.vision.wod
    public final boolean f(File file) {
        Intrinsics.checkNotNullParameter(file, "targetFile");
        InputStream e = e();
        boolean z = false;
        if (e == null) {
            this.h.warning("OLIVE.OLiveDecodeImpl, [extractCoverImage] coverStream is null");
            return false;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            if (ByteStreamsKt.copyTo$default(e, fileOutputStream, 0, 2, null) > 0) {
                z = true;
            }
            CloseableKt.closeFinally(e, null);
            CloseableKt.closeFinally(fileOutputStream, null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wod
    public final InputStream h() {
        i0d i0d;
        a1b a1b;
        InputStream a2 = this.c.a();
        if (a2 == null) {
            return null;
        }
        npd npd = this.g;
        if (npd == null) {
            i0d = null;
        } else {
            i0d = npd.h;
        }
        if (i0d == null) {
            return null;
        }
        if (!a()) {
            return new knb(a2, RangesKt.coerceAtMost(i0d.b, (long) a2.available()));
        }
        npd npd2 = this.g;
        if (npd2 == null) {
            a1b = null;
        } else {
            a1b = npd2.e();
        }
        if (a1b == null) {
            return null;
        }
        long skip = a2.skip(a1b.c);
        long coerceAtLeast = RangesKt.coerceAtLeast(i0d.b - skip, 0L);
        if (skip == a1b.c) {
            return new knb(a2, RangesKt.coerceAtMost(coerceAtLeast, (long) a2.available()));
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wod
    public final boolean j(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "targetOutputStream");
        InputStream a2 = this.c.a();
        boolean z = false;
        if (a2 != null) {
            try {
                npd npd = this.g;
                if (npd != null) {
                    z = npd.a(a2, outputStream);
                }
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return z;
    }

    public final boolean k() {
        return this.d.b();
    }
}
