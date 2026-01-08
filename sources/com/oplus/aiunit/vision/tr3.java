package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;

/* compiled from: CloudStatusPref.java */
/* loaded from: classes9.dex */
public final class tr3 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10479a = zt4.f13129a.getPackageName() + "_cloud_sync_info";
    public static final String[] b = {"need_fetch", "last_metadata_sync_success_time", "have_bulk_cloud_files_need_to_download"};

    public static boolean a(Context context, String str, boolean z) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null || !(applicationContext instanceof GalleryApplication)) {
            kg8.l("CloudStatusPref", 3, "getBooleanConfig, configId = $configId, app is null or not instanceof GalleryApplication", null);
        } else {
            m7a m7a = (m7a) ((GalleryApplication) applicationContext).a(m7a.class);
            if (m7a != null) {
                try {
                    boolean equals = Boolean.TRUE.equals(m7a.l6(str, z));
                    m7a.close();
                    return equals;
                } catch (Throwable th) {
                    try {
                        m7a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else if (m7a != null) {
                m7a.close();
            }
        }
        return z;
    }

    public static boolean b(Context context) {
        if (r8j.e(context, f10479a, "key_last_sync_time", 0) > 0) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context) {
        if (r8j.e(context, f10479a, "key_meta_data_recovery_anchor", 0) > 0) {
            return true;
        }
        return false;
    }

    public static void d(Context context, String str, boolean z) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null || !(applicationContext instanceof GalleryApplication)) {
            kg8.l("CloudStatusPref", 3, "setBooleanConfig, configId = $configId, app is null or not instanceof GalleryApplication", null);
            return;
        }
        m7a m7a = (m7a) ((GalleryApplication) applicationContext).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.w2(str, z);
            } catch (Throwable th) {
                try {
                    m7a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (m7a != null) {
            m7a.close();
        }
    }
}
