package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryMetadataSyncAgent.java */
/* loaded from: classes9.dex */
public final class rj8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9505a;
    public boolean c = false;
    public final d0d b = new d0d();

    public rj8(Context context) {
        this.f9505a = context.getApplicationContext();
        hs3 b = hs3.b();
        b.getClass();
        String str = tr3.f10479a;
        Context context2 = b.b;
        if (r8j.b(context2, str, "key_logout_clear_data_mark", false)) {
            kg8.A("CloudSyncDataManager", "resumeClearSyncInfo, Resume the interrupted process of deleting data.");
            h.c cVar = h.z;
            cVar.getClass();
            h.c.a().j();
            boolean b2 = r8j.b(context2, str, "key_logout_delete_files_mark", false);
            cVar.getClass();
            h a2 = h.c.a();
            gs3 gs3 = new gs3(b, b2);
            a2.getClass();
            Intrinsics.checkNotNullParameter(gs3, "runnable");
            a2.g.post(gs3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.e5i a(int r9, int r10, long r11, java.lang.String r13, java.lang.String r14) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r1 = 1
            java.lang.String r2 = "GalleryMetadataSyncAgent"
            r3 = 0
            if (r0 != 0) goto L_0x00ad
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L_0x00ad
            java.lang.String r0 = "_id=?"
            java.lang.String[] r4 = new java.lang.String[]{r14}
            com.oplus.aiunit.vision.ixb r5 = com.oplus.aiunit.vision.ixb.f5668a     // Catch: Exception -> 0x00a2
            r6 = 0
            android.database.Cursor r0 = r5.c(r6, r0, r4, r6)     // Catch: Exception -> 0x00a2
            if (r0 != 0) goto L_0x0030
            java.lang.String r9 = "processBackupResultAdd, cursor is null "
            com.oplus.aiunit.vision.kg8.K(r2, r9, r6)     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.e5i r9 = new com.oplus.aiunit.vision.e5i     // Catch: all -> 0x0096
            r9.<init>(r3, r3)     // Catch: all -> 0x0096
            if (r0 == 0) goto L_0x002f
            r0.close()     // Catch: Exception -> 0x00a2
        L_0x002f:
            return r9
        L_0x0030:
            java.lang.String r4 = "_md5"
            int r4 = r0.getColumnIndex(r4)     // Catch: all -> 0x0096
            boolean r6 = r0.moveToNext()     // Catch: all -> 0x0096
            if (r6 == 0) goto L_0x008e
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r6 = new com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a     // Catch: all -> 0x0096
            r6.<init>(r0, r1)     // Catch: all -> 0x0096
            r6.l = r13     // Catch: all -> 0x0096
            java.lang.String r4 = r0.getString(r4)     // Catch: all -> 0x0096
            r6.s = r4     // Catch: all -> 0x0096
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: all -> 0x0096
            r4.<init>()     // Catch: all -> 0x0096
            java.lang.String r7 = "_upload_data"
            java.lang.String r8 = r6.u(r3)     // Catch: all -> 0x0096
            r4.put(r7, r8)     // Catch: all -> 0x0096
            java.lang.String r7 = "_global_id"
            r4.put(r7, r13)     // Catch: all -> 0x0096
            java.lang.String r7 = "_sys_version"
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch: all -> 0x0096
            r4.put(r7, r11)     // Catch: all -> 0x0096
            java.lang.String r11 = "_cloud_data_status"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x0096
            r4.put(r11, r10)     // Catch: all -> 0x0096
            java.lang.String r10 = "_operation"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: all -> 0x0096
            r4.put(r10, r9)     // Catch: all -> 0x0096
            java.lang.String r9 = "_latest_file_usage_time"
            long r10 = r6.e     // Catch: all -> 0x0096
            r6 = 1000(0x3e8, double:4.94E-321)
            long r10 = r10 * r6
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch: all -> 0x0096
            r4.put(r9, r10)     // Catch: all -> 0x0096
            int r9 = java.lang.Integer.parseInt(r14)     // Catch: all -> 0x0096
            int r9 = r5.r(r9, r4)     // Catch: all -> 0x0096
            goto L_0x008f
        L_0x008e:
            r9 = r3
        L_0x008f:
            r0.close()     // Catch: Exception -> 0x0094
            r10 = r3
            goto L_0x00af
        L_0x0094:
            r10 = move-exception
            goto L_0x00a5
        L_0x0096:
            r9 = move-exception
            if (r0 == 0) goto L_0x00a1
            r0.close()     // Catch: all -> 0x009d
            goto L_0x00a1
        L_0x009d:
            r10 = move-exception
            r9.addSuppressed(r10)     // Catch: Exception -> 0x00a2
        L_0x00a1:
            throw r9     // Catch: Exception -> 0x00a2
        L_0x00a2:
            r9 = move-exception
            r10 = r9
            r9 = r3
        L_0x00a5:
            java.lang.String r11 = "[processBackupResultAdd] "
            com.oplus.aiunit.vision.kg8.o(r2, r11, r10)
            r10 = 128(0x80, float:1.8E-43)
            goto L_0x00af
        L_0x00ad:
            r10 = 2
            r9 = r3
        L_0x00af:
            boolean r11 = com.oplus.aiunit.vision.bi8.o()
            if (r11 == 0) goto L_0x00c6
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "[processBackupResultAdd] gid="
            r11.<init>(r12)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            com.oplus.aiunit.vision.kg8.F(r2, r11)
        L_0x00c6:
            com.oplus.aiunit.vision.e5i r11 = new com.oplus.aiunit.vision.e5i
            if (r9 <= 0) goto L_0x00cb
            goto L_0x00cc
        L_0x00cb:
            r1 = r3
        L_0x00cc:
            r11.<init>(r1, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rj8.a(int, int, long, java.lang.String, java.lang.String):com.oplus.aiunit.vision.e5i");
    }

    public static e5i b(String str, String str2, String str3, String str4) {
        int i;
        int i2 = 32;
        boolean z = true;
        boolean z2 = false;
        if ((!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str3)) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str4)) {
            if (d61.c(str4)) {
                z2 = qt3.h("_id = " + str2, null);
                i = 16;
            } else {
                if (ixb.f5668a.f(Integer.parseInt(str2)) <= 0) {
                    z = false;
                }
                i = i2;
                z2 = z;
            }
        } else if (TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNullParameter(str, "globalId");
            int b = ut1.b("_global_id = ?", 0, 51, new String[]{str});
            z2c.a("deleteAbandonList res:", b, "CloudSyncAbandonDataVisitor", null);
            if (b <= 0) {
                z = false;
            }
            if (z) {
                i2 = 0;
            }
            i = i2;
            z2 = z;
        } else {
            i = 0;
        }
        return new e5i(z2, i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:69:0x0179  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.e5i c(int r10, int r11, long r12, java.lang.String r14, java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 410
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rj8.c(int, int, long, java.lang.String, java.lang.String):com.oplus.aiunit.vision.e5i");
    }
}
