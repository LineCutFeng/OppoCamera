package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.provider.BaseColumns;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AppSettings.java */
/* loaded from: classes11.dex */
public final class a51 implements BaseColumns {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1785a;

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static final class a {
        @GuardedBy("mLock")
        public final Uri b;

        /* renamed from: a  reason: collision with root package name */
        public final Object f1786a = new Object();
        @GuardedBy("mLock")
        public final ConcurrentHashMap<Integer, ContentProviderClient> c = new ConcurrentHashMap<>();

        public a(Uri uri) {
            this.b = uri;
        }

        public final ContentProviderClient a(ContentResolver contentResolver) {
            synchronized (this.f1786a) {
                ContentProviderClient contentProviderClient = this.c.get(-100);
                if (contentProviderClient == null) {
                    contentProviderClient = contentResolver.acquireUnstableContentProviderClient(this.b.getAuthority());
                    if (contentProviderClient == null) {
                        Log.e("AppSettings", "getProviderForUser contentProvider == null,uid:-100 ,uri: " + this.b.getAuthority());
                        return null;
                    }
                    this.c.put(-100, contentProviderClient);
                }
                return contentProviderClient;
            }
        }

        public final ContentProviderClient b(ContentResolver contentResolver) {
            synchronized (this.f1786a) {
                if (this.c.containsKey(-100)) {
                    this.c.remove(-100);
                }
            }
            return a(contentResolver);
        }
    }

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        public static final Uri f1787a;
        public static final c b;

        static {
            Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + a51.f1785a + "/global");
            f1787a = parse;
            b = new c(parse, "GET_global", "PUT_global", new a(parse));
        }

        public static int a(ContentResolver contentResolver) {
            String a2 = b.a(contentResolver, "o_car_connection_state");
            if (a2 != null) {
                try {
                    return Integer.parseInt(a2);
                } catch (NumberFormatException e) {
                    Log.e("AppSettings", "Global getInt has Exception: " + e.getMessage());
                }
            }
            return 0;
        }
    }

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static class c {
        public static final String[] e = {"value"};

        /* renamed from: a  reason: collision with root package name */
        public final Uri f1788a;
        public final a b;
        public final String c;
        public final String d;

        public c(Uri uri, String str, String str2, a aVar) {
            this.f1788a = uri;
            this.c = str;
            this.d = str2;
            this.b = aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:110:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00d9 A[Catch: RemoteException -> 0x013e, all -> 0x003c, TRY_LEAVE, TryCatch #5 {RemoteException -> 0x013e, blocks: (B:48:0x00d3, B:50:0x00d9, B:54:0x00e4), top: B:108:0x00d3 }] */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00e4 A[Catch: RemoteException -> 0x013e, all -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {RemoteException -> 0x013e, blocks: (B:48:0x00d3, B:50:0x00d9, B:54:0x00e4), top: B:108:0x00d3 }] */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0176  */
        @android.annotation.SuppressLint({"NewApi"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String a(android.content.ContentResolver r23, java.lang.String r24) {
            /*
            // Method dump skipped, instructions count: 386
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a51.c.a(android.content.ContentResolver, java.lang.String):java.lang.String");
        }

        @SuppressLint({"NewApi"})
        public final boolean b(ContentResolver contentResolver, String str, String str2) {
            a aVar = this.b;
            ContentProviderClient a2 = aVar.a(contentResolver);
            Uri uri = this.f1788a;
            if (a2 == null) {
                Log.w("AppSettings", "Can't get provider for " + uri + " ,due to ContentProviderClient == null");
                return false;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("value", str2);
            try {
                a2.insert(uri, contentValues);
                return true;
            } catch (RemoteException unused) {
                Log.w("AppSettings", "insert Can't set key " + str + " in " + uri);
                try {
                    try {
                        ContentProviderClient b = aVar.b(contentResolver);
                        if (b == null) {
                            Log.w("AppSettings", "retry reacquireProviderForUser failed");
                            return false;
                        }
                        b.insert(uri, contentValues);
                        return true;
                    } catch (RemoteException unused2) {
                        Bundle bundle = new Bundle();
                        bundle.putString("value", str2);
                        a2.call(this.d, str, bundle);
                        return true;
                    }
                } catch (RemoteException unused3) {
                    Log.w("AppSettings", "RemoteException call Can't set key " + str + " in " + uri);
                    return false;
                }
            }
        }
    }

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static class d implements BaseColumns {
    }

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static final class e extends d {

        /* renamed from: a  reason: collision with root package name */
        public static final Uri f1789a;
        public static final c b;

        static {
            Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + a51.f1785a + "/secure");
            f1789a = parse;
            b = new c(parse, "GET_secure", "PUT_secure", new a(parse));
        }
    }

    /* compiled from: AppSettings.java */
    /* loaded from: classes11.dex */
    public static final class f extends d {

        /* renamed from: a  reason: collision with root package name */
        public static final Uri f1790a;
        public static final c b;

        static {
            Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + a51.f1785a + "/system");
            f1790a = parse;
            b = new c(parse, "GET_system", "PUT_system", new a(parse));
        }
    }

    static {
        String str;
        if (kie.f6334a) {
            str = "com.oplus.appplatform.settings";
        } else {
            str = "com.heytap.appplatform.settings";
        }
        f1785a = str;
        Settings.System.getUriFor("video_call");
        Settings.System.getUriFor("sip_call");
        Settings.System.getUriFor("mms_notification");
        Settings.System.getUriFor("ringtone_sim2");
        Settings.System.getUriFor("notification_sim2");
        Settings.System.getUriFor("calendar_sound");
    }
}
