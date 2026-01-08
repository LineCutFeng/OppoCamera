package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.exif.raw.PhotoMetadata;
import com.oplus.gallery.foundation.exif.raw.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SecurityShareRawService.kt */
/* loaded from: classes8.dex */
public final class hpj extends loj {
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x020c  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x021c  */
    @Override // com.oplus.aiunit.vision.moj, com.oplus.aiunit.vision.ila
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.jpj a(com.oplus.aiunit.vision.ipj r24) {
        /*
        // Method dump skipped, instructions count: 577
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hpj.a(com.oplus.aiunit.vision.ipj):com.oplus.aiunit.vision.jpj");
    }

    @Override // com.oplus.aiunit.vision.hla
    public final String d(qlc qlc, boolean z) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return i(qlc, z);
    }

    @Override // com.oplus.aiunit.vision.loj, com.oplus.aiunit.vision.ila
    public final zwh f(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        boolean z = false;
        zwh zwh = new zwh(false, false);
        a h = w51.h(qlc.w());
        if (h != null) {
            if (h.b(PhotoMetadata.i) != null) {
                zwh.f13172a = true;
            }
            if (h.b(PhotoMetadata.l) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.c) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.h) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.m) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.f) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.d) != null) {
                zwh.b = true;
                return zwh;
            } else if (h.b(PhotoMetadata.e) != null) {
                zwh.b = true;
                return zwh;
            } else {
                String str = (String) h.b(PhotoMetadata.o);
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.startsWith(str, "Oplus_", true)) {
                        z = true;
                    }
                }
                if (z) {
                    zwh.b = true;
                }
            }
        }
        return zwh;
    }
}
