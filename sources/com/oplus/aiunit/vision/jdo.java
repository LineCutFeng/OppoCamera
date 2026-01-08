package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* loaded from: classes4.dex */
public final class jdo {
    public static final String[] j = {"_id", "pkg_name", "type", "new_version_code", "new_version_name", "description", "can_use_old", "md5_patch", "md5_all", MapBundleKey.MapObjKey.OBJ_URL, "size", "all_size", "file_name", "old_file_dir", "download_finished", "patch_finished", "install_finished", "status_updating"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f5854a;
    public qdo b;
    public String c;
    public int d;
    public String e;
    public z7b f;
    public Float g;
    public Integer h;
    public final l8b i;

    /* loaded from: classes4.dex */
    public class a extends AsyncTask {
        public a() {
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            qdo qdo;
            String[] strArr = (String[]) objArr;
            jdo jdo = jdo.this;
            try {
                qdo = jdo.b(jdo, jdo.f5854a, jdo.e);
            } catch (Exception e) {
                StringBuilder d = h19.d("the errorInfo is ");
                d.append(e.getMessage());
                Log.i("SauJar", d.toString());
                qdo = null;
            }
            jdo.b = qdo;
            return qdo;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            qdo qdo = (qdo) obj;
            boolean z = false;
            jdo jdo = jdo.this;
            if (qdo != null) {
                try {
                    z = jdo.c(jdo, jdo.f5854a, qdo);
                } catch (Exception e) {
                    StringBuilder d = h19.d("the errorInfo is ");
                    d.append(e.getMessage());
                    Log.i("SauJar", d.toString());
                }
                z7b z7b = jdo.f;
                if (z7b != null) {
                    z7b.onCheckResultBack(1, qdo.c, z);
                    return;
                }
                return;
            }
            Log.i("SauJar", "pkgInfo = null");
            z7b z7b2 = jdo.f;
            if (z7b2 != null) {
                z7b2.onCheckResultBack(0, -1, false);
            }
        }
    }

    public jdo(Context context, l8b l8b) {
        this.f5854a = context;
        this.i = l8b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x009f A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.qdo b(com.oplus.aiunit.vision.jdo r8, android.content.Context r9, java.lang.String r10) {
        /*
            r8 = 0
            if (r9 == 0) goto L_0x00aa
            if (r10 != 0) goto L_0x0007
            goto L_0x00aa
        L_0x0007:
            java.lang.String r0 = "pkg_name='"
            java.lang.String r1 = "'"
            java.lang.String r5 = com.oplus.aiunit.vision.if3.a(r0, r10, r1)
            android.content.ContentResolver r2 = r9.getContentResolver()
            android.net.Uri r3 = com.oplus.aiunit.vision.fco.a.f4081a
            java.lang.String[] r4 = com.oplus.aiunit.vision.jdo.j
            r6 = 0
            r7 = 0
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)
            r10 = 1
            if (r9 == 0) goto L_0x009c
            boolean r0 = r9.moveToFirst()     // Catch: all -> 0x0097
            if (r0 == 0) goto L_0x009c
            com.oplus.aiunit.vision.qdo r0 = new com.oplus.aiunit.vision.qdo     // Catch: all -> 0x0097
            r0.<init>()     // Catch: all -> 0x0097
            java.lang.String r1 = r9.getString(r10)     // Catch: all -> 0x0097
            r0.f8940a = r1     // Catch: all -> 0x0097
            r1 = 2
            r9.getInt(r1)     // Catch: all -> 0x0097
            r1 = 3
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.c = r1     // Catch: all -> 0x0097
            r1 = 4
            java.lang.String r1 = r9.getString(r1)     // Catch: all -> 0x0097
            r0.d = r1     // Catch: all -> 0x0097
            r1 = 5
            java.lang.String r1 = r9.getString(r1)     // Catch: all -> 0x0097
            r0.e = r1     // Catch: all -> 0x0097
            r1 = 6
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.g = r1     // Catch: all -> 0x0097
            r1 = 7
            r9.getString(r1)     // Catch: all -> 0x0097
            r1 = 8
            r9.getString(r1)     // Catch: all -> 0x0097
            r1 = 9
            r9.getString(r1)     // Catch: all -> 0x0097
            r1 = 10
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.f = r1     // Catch: all -> 0x0097
            r1 = 11
            r9.getInt(r1)     // Catch: all -> 0x0097
            r1 = 12
            java.lang.String r1 = r9.getString(r1)     // Catch: all -> 0x0097
            r0.b = r1     // Catch: all -> 0x0097
            r1 = 13
            r9.getString(r1)     // Catch: all -> 0x0097
            r1 = 14
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.i = r1     // Catch: all -> 0x0097
            r1 = 15
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.h = r1     // Catch: all -> 0x0097
            r1 = 16
            r9.getInt(r1)     // Catch: all -> 0x0097
            r1 = 17
            int r1 = r9.getInt(r1)     // Catch: all -> 0x0097
            r0.j = r1     // Catch: all -> 0x0097
            goto L_0x009d
        L_0x0097:
            r8 = move-exception
            r9.close()
            throw r8
        L_0x009c:
            r0 = r8
        L_0x009d:
            if (r9 == 0) goto L_0x00a2
            r9.close()
        L_0x00a2:
            if (r0 == 0) goto L_0x00a9
            int r9 = r0.j
            if (r9 != r10) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r8 = r0
        L_0x00aa:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jdo.b(com.oplus.aiunit.vision.jdo, android.content.Context, java.lang.String):com.oplus.aiunit.vision.qdo");
    }

    public static boolean c(jdo jdo, Context context, qdo qdo) {
        boolean z;
        Integer num;
        if (qdo == null) {
            return false;
        }
        int i = qdo.g;
        int i2 = jdo.d;
        if (i2 != 0 || i != 0) {
            String str = qdo.f8940a;
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            int i3 = defaultSharedPreferences.getInt(str, 1);
            if (i2 == 0) {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
                    num = (Integer) loadClass.getMethod(CloudAcrossProcDataProvider.METHOD_GET_INT, String.class, Integer.TYPE).invoke(loadClass, new String("persist.sys.sau.launchcheck"), new Integer(2));
                } catch (IllegalArgumentException e) {
                    throw e;
                } catch (Exception unused) {
                    num = 2;
                }
                i2 = num.intValue();
                if (i2 <= 0) {
                    i2 = 2;
                }
            }
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            if (i3 == 0 || i3 < i2) {
                edit.putInt(str, i3 + 1);
                edit.commit();
                z = false;
            } else {
                edit.putInt(str, 1);
                edit.commit();
                z = true;
            }
            if (!z || jdo.a(context, qdo) != 1) {
                return false;
            }
        } else if (jdo.a(context, qdo) != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0193 A[LOOP:0: B:60:0x018d->B:62:0x0193, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0211  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0225  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x022b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(android.content.Context r18, com.oplus.aiunit.vision.qdo r19) {
        /*
        // Method dump skipped, instructions count: 562
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jdo.a(android.content.Context, com.oplus.aiunit.vision.qdo):int");
    }
}
