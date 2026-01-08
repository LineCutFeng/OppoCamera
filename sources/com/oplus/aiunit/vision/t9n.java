package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import java.io.Closeable;

/* compiled from: Utils.java */
/* loaded from: classes11.dex */
public final class t9n {

    /* renamed from: a  reason: collision with root package name */
    public static final long[] f10261a = new long[256];

    static {
        long j;
        for (int i = 0; i < 256; i++) {
            long j2 = (long) i;
            for (int i2 = 0; i2 < 8; i2++) {
                if ((((int) j2) & 1) != 0) {
                    j = -7661587058870466123L;
                } else {
                    j = 0;
                }
                j2 = (j2 >> 1) ^ j;
            }
            f10261a[i] = j2;
        }
    }

    public static void a(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception e) {
                kg8.j(3, "Utils", "close fail" + e.getMessage());
            }
        }
    }

    public static void b(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception e) {
                kg8.j(3, "Utils", "close fail" + e.getMessage());
            }
        }
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                kg8.j(3, "Utils", "close fail" + e.getMessage());
            }
        }
    }
}
