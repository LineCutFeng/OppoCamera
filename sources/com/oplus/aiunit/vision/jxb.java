package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.regex.Pattern;

/* compiled from: LocalTableColumnVerifier.java */
/* loaded from: classes9.dex */
public final class jxb {
    public static void a(ContentValues contentValues) {
        if (contentValues.containsKey("latitude") && contentValues.containsKey("longitude")) {
            Double asDouble = contentValues.getAsDouble("latitude");
            Double asDouble2 = contentValues.getAsDouble("longitude");
            if (asDouble == null || asDouble2 == null || ai8.c(asDouble.doubleValue(), asDouble2.doubleValue())) {
                contentValues.put("gps_key", (Integer) 0);
                return;
            }
            double doubleValue = asDouble.doubleValue();
            double doubleValue2 = asDouble2.doubleValue();
            Pattern pattern = m65.f7057a;
            contentValues.put("gps_key", Long.valueOf((long) (((((double) ((int) (doubleValue2 * 1000000.0d))) / 1000000.0d) + 180.0d + (((((double) ((int) (doubleValue * 1000000.0d))) / 1000000.0d) + 90.0d) * 2.0d * 90.0d)) * 6378137.0d)));
        }
    }

    public static void b(@NonNull ContentValues contentValues) {
        Integer asInteger;
        Integer asInteger2;
        if (!contentValues.containsKey(GalleryOpenProvider.COLUMN_MEDIA_ID) || contentValues.getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID) == null) {
            contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, (Integer) 0);
        }
        String asString = contentValues.getAsString("_data");
        if (!TextUtils.isEmpty(asString)) {
            if (!contentValues.containsKey("_original_data")) {
                contentValues.put("_original_data", contentValues.getAsString("_data"));
            }
            Integer asInteger3 = contentValues.getAsInteger("media_type");
            if (asInteger3 == null || !(asInteger3.intValue() == 1 || asInteger3.intValue() == 3)) {
                String asString2 = contentValues.getAsString("mime_type");
                if (t0d.j(asString2)) {
                    contentValues.put("media_type", (Integer) 1);
                } else if (t0d.n(asString2)) {
                    contentValues.put("media_type", (Integer) 3);
                } else {
                    contentValues.put("media_type", (Integer) 1);
                    kg8.K("g_db.LocalTableColumnVerifier", "checkAndFillMediaType, media type is invalid , set as media_type_image", null);
                }
            }
            if (TextUtils.isEmpty(contentValues.getAsString("bucket_id"))) {
                contentValues.put("bucket_id", a.d(asString));
            }
            if (TextUtils.isEmpty(contentValues.getAsString(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME))) {
                contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.h(asString));
            }
            if (TextUtils.isEmpty(contentValues.getAsString(GalleryOpenProvider.COLUMN_VOLUME_NAME))) {
                contentValues.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.B(asString));
            }
            Integer asInteger4 = contentValues.getAsInteger("media_type");
            if (asInteger4 != null && asInteger4.intValue() == 1 && ((asInteger2 = contentValues.getAsInteger("cshot_id")) == null || !m65.I((long) asInteger2.intValue()))) {
                String asString3 = contentValues.getAsString("relative_path");
                if (TextUtils.isEmpty(asString3)) {
                    asString3 = a.t(asString, true);
                }
                if (m65.L(asString3)) {
                    Integer asInteger5 = contentValues.getAsInteger("bucket_id");
                    if (asInteger5 == null) {
                        asInteger5 = a.d(asString);
                    }
                    if (!(asInteger5 == null || asInteger5.intValue() == 0)) {
                        contentValues.put("cshot_id", asInteger5);
                    }
                }
            }
            Integer asInteger6 = contentValues.getAsInteger("media_type");
            if (asInteger6 != null && asInteger6.intValue() == 1 && ((asInteger = contentValues.getAsInteger("cshot_id")) == null || !m65.I((long) asInteger.intValue()))) {
                String asString4 = contentValues.getAsString("relative_path");
                if (TextUtils.isEmpty(asString4)) {
                    asString4 = a.t(asString, true);
                }
                if (m65.M(asString4)) {
                    Integer valueOf = Integer.valueOf(m65.r(asString));
                    if (valueOf.intValue() != 0) {
                        contentValues.put("cshot_id", valueOf);
                    }
                }
            }
            if (contentValues.getAsInteger("sync_status") == null) {
                contentValues.put("sync_status", (Integer) 1);
            }
            contentValues.put("generation_modified", Long.valueOf(System.currentTimeMillis()));
            a(contentValues);
        }
    }
}
