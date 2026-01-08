package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveMigrateExifTask.kt */
/* loaded from: classes10.dex */
public final class p0e extends jv1 {
    public final String b = "OliveMigrateExifTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p0e(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        m1e m1e;
        Uri uri;
        b.c t;
        Unit unit;
        Unit unit2;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "OliveMigrateExifTask");
        if (context != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "OliveMigrateExifTask")) != null) {
            if (m1e.d) {
                uri = (Uri) laj.a("KEY_RESULT_URI", "OliveMigrateExifTask");
                if (uri == null) {
                    return;
                }
            } else {
                b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "OliveMigrateExifTask");
                if (b65 == null || (uri = b65.f2226a) == null) {
                    return;
                }
            }
            tt7 tt7 = (tt7) laj.a("KEY_TEMP_FILE", "OliveMigrateExifTask");
            if (tt7 != null) {
                GalleryFileProvider.Companion.getClass();
                Uri b = GalleryFileProvider.a.b(context, tt7);
                ParcelFileDescriptor d = oc7.d(context, uri, OpenFileMode.MODE_READ.getMode(), "OliveMigrateExifTask");
                if (d != null) {
                    try {
                        t = b.t(d.getFileDescriptor());
                        if (t == null) {
                            kg8.o("OliveMigrateExifTask", "[migrateExifData] readExif got null, migrate failed.", null);
                            CloseableKt.closeFinally(d, null);
                            laj.f6685a.put("KEY_RESULT_URI", b);
                        }
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(d, null);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(d, th);
                            throw th2;
                        }
                    }
                } else {
                    unit = null;
                    t = null;
                }
                if (unit == null) {
                    kg8.o("OliveMigrateExifTask", "[migrateExifData] srcUri fd is null, migrate failed.", null);
                } else {
                    ParcelFileDescriptor d2 = oc7.d(context, b, OpenFileMode.MODE_READ_AND_WRITE.getMode(), "OliveMigrateExifTask");
                    if (d2 != null) {
                        try {
                            b.D(d2.getFileDescriptor(), t);
                            Unit unit4 = Unit.INSTANCE;
                            CloseableKt.closeFinally(d2, null);
                            unit2 = Unit.INSTANCE;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(d2, th3);
                                throw th4;
                            }
                        }
                    } else {
                        unit2 = null;
                    }
                    if (unit2 == null) {
                        kg8.o("OliveMigrateExifTask", "[migrateExifData] dstCacheUri fd is null, migrate failed.", null);
                    }
                }
                laj.f6685a.put("KEY_RESULT_URI", b);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
