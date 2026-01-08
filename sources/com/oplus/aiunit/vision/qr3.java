package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;

/* compiled from: CloudStatusHelper.java */
/* loaded from: classes6.dex */
public final class qr3 {

    /* compiled from: CloudStatusHelper.java */
    /* loaded from: classes6.dex */
    public static abstract class a extends ContentObserver {
        public a() {
            super(null);
        }

        public abstract void a(String str);

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            a(uri.getPath());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: android.content.ContentProviderClient */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: android.content.ContentProviderClient */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: android.content.ContentProviderClient */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0054, code lost:
        if (r5 == null) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.os.Bundle a(android.content.Context r5, android.net.Uri r6, java.lang.String r7, android.os.Bundle r8) {
        /*
            java.lang.String r0 = "get_cloud_status"
            java.lang.String r1 = "CloudStatusHelper"
            java.lang.String r2 = "doRemoteCall error : "
            r3 = 0
            if (r5 == 0) goto L_0x0060
            boolean r4 = com.oplus.aiunit.vision.qd3.a(r5)
            if (r4 != 0) goto L_0x0010
            goto L_0x0060
        L_0x0010:
            r4 = 5
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: Exception -> 0x003b, all -> 0x0038
            if (r5 != 0) goto L_0x001d
            java.lang.String r5 = "doRemoteCall error by contentResolver null"
            com.oplus.aiunit.vision.bw4.f(r4, r1, r5)     // Catch: Exception -> 0x003b, all -> 0x0038
            return r3
        L_0x001d:
            android.content.ContentProviderClient r5 = r5.acquireUnstableContentProviderClient(r6)     // Catch: Exception -> 0x003b, all -> 0x0038
            if (r5 != 0) goto L_0x0030
            java.lang.String r6 = "doRemoteCall error by ContentProviderClient null"
            com.oplus.aiunit.vision.bw4.f(r4, r1, r6)     // Catch: Exception -> 0x002e, all -> 0x0058
            if (r5 == 0) goto L_0x002d
            r5.close()
        L_0x002d:
            return r3
        L_0x002e:
            r6 = move-exception
            goto L_0x003e
        L_0x0030:
            android.os.Bundle r3 = r5.call(r0, r7, r8)     // Catch: Exception -> 0x002e, all -> 0x0058
        L_0x0034:
            r5.close()
            goto L_0x0057
        L_0x0038:
            r5 = move-exception
            r6 = r5
            goto L_0x005a
        L_0x003b:
            r5 = move-exception
            r6 = r5
            r5 = r3
        L_0x003e:
            r6.printStackTrace()     // Catch: all -> 0x0058
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x0058
            r7.<init>(r2)     // Catch: all -> 0x0058
            java.lang.String r6 = r6.getMessage()     // Catch: all -> 0x0058
            r7.append(r6)     // Catch: all -> 0x0058
            java.lang.String r6 = r7.toString()     // Catch: all -> 0x0058
            com.oplus.aiunit.vision.bw4.f(r4, r1, r6)     // Catch: all -> 0x0058
            if (r5 == 0) goto L_0x0057
            goto L_0x0034
        L_0x0057:
            return r3
        L_0x0058:
            r6 = move-exception
            r3 = r5
        L_0x005a:
            if (r3 == 0) goto L_0x005f
            r3.close()
        L_0x005f:
            throw r6
        L_0x0060:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qr3.a(android.content.Context, android.net.Uri, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    public static boolean b(Activity activity) {
        if (!qd3.a(activity)) {
            return false;
        }
        Uri parse = Uri.parse("content://ocloudstatus/cloud_status");
        if (parse == null) {
            Log.e("CloudStatusHelper", "hasAgreeUserAgreement uri invalidate");
            return false;
        }
        Bundle a2 = a(activity, parse, "has_agree_user_agreement", null);
        if (a2 == null) {
            return false;
        }
        return a2.getBoolean("key");
    }

    public static void c(Activity activity) {
        if (qd3.a(activity)) {
            if (!b(activity)) {
                ek3.b(activity);
            } else if (!qd3.a(activity)) {
                Log.e("CloudStatusHelper", "openModuleCloudSwitch context invalidate");
            } else {
                Uri parse = Uri.parse("content://ocloudstatus/cloud_status");
                if (parse == null) {
                    Log.e("CloudStatusHelper", "openModuleCloudSwitch uri invalidate");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("module", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
                a(activity, parse, "open_one_module_switch", bundle);
            }
        }
    }

    public static int d(Context context, String str, boolean z) {
        int i = -1;
        if (context == null || TextUtils.isEmpty(str) || !qd3.a(context)) {
            bw4.f(5, "CloudStatusHelper", "query context null or key null");
            return -1;
        }
        Uri parse = Uri.parse("content://ocloudstatus/cloud_status");
        if (parse == null) {
            return -1;
        }
        Bundle bundle = new Bundle();
        if (!str.equals("key_login_state") && !str.equals("key_space_state")) {
            bundle.putString("module", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        }
        bundle.putString("key", str);
        bundle.putBoolean("fromServer", z);
        Bundle a2 = a(context, parse, null, bundle);
        if (a2 != null) {
            i = a2.getInt(str);
        }
        bw4.f(2, "CloudStatusHelper", "query  key: " + str + " value : " + i);
        return i;
    }

    public static void e(Context context, a aVar) {
        if (context != null && !TextUtils.isEmpty(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM) && aVar != null && qd3.a(context)) {
            bw4.f(2, "CloudStatusHelper", "registerCloudStatusChange pkgName:" + context.getPackageName());
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                Uri withAppendedPath = Uri.withAppendedPath(Uri.parse("content://ocloudstatus"), FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
                Uri withAppendedPath2 = Uri.withAppendedPath(Uri.parse("content://ocloudstatus"), MeicamVideoClipEffect.JSON_TYPE_NAME);
                try {
                    contentResolver.registerContentObserver(withAppendedPath, true, aVar);
                    contentResolver.registerContentObserver(withAppendedPath2, true, aVar);
                } catch (Exception e) {
                    bw4.f(5, "CloudStatusHelper", "registerCloudStatusChange error : " + e.getMessage());
                }
            }
        }
    }

    public static void f(Context context, a aVar) {
        if (context != null && aVar != null && qd3.a(context)) {
            bw4.f(2, "CloudStatusHelper", "unRegisterCloudStatusChange pkgName:" + context.getPackageName());
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                try {
                    contentResolver.unregisterContentObserver(aVar);
                } catch (Exception e) {
                    bw4.f(5, "CloudStatusHelper", "unRegisterCloudStatusChange error : " + e.getMessage());
                }
            }
        }
    }
}
