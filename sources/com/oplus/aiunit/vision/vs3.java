package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudSyncFileUtils.java */
/* loaded from: classes9.dex */
public final class vs3 extends pw1 {
    public static final /* synthetic */ int c = 0;

    /* compiled from: CloudSyncFileUtils.java */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11392a;

        static {
            int[] iArr = new int[DownloadSpec.values().length];
            f11392a = iArr;
            try {
                iArr[DownloadSpec.COMPRESSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11392a[DownloadSpec.ORIGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x009b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.bw7 h(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 504
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vs3.h(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a, boolean):com.oplus.aiunit.vision.bw7");
    }

    public static void i() {
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_file_download_status", (Integer) 0);
        contentValues.put("_sync_percent", (Integer) 0);
        int q = ixb.f5668a.q(contentValues, "_file_download_status=1 AND _global_id IS NOT NULL", null);
        if (bi8.n()) {
            kg8.C("CloudSyncFileUtils", null, new Function0(q, currentTimeMillis) { // from class: com.oplus.aiunit.vision.ms3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f7310a;
                public final /* synthetic */ long b;

                {
                    this.f7310a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb = new StringBuilder("clearErrorDownloadStatus, downloaded failed count=");
                    sb.append(this.f7310a);
                    sb.append(", cost time=");
                    kg8 kg8 = kg8.f6299a;
                    return gg8.a(System.currentTimeMillis(), this.b, sb);
                }
            });
        }
    }

    public static void j() {
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_file_upload_status", (Integer) 2);
        ixb ixb = ixb.f5668a;
        int q = ixb.q(contentValues, "_file_upload_status=1 AND _file_id IS NOT NULL", null);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("_file_upload_status", (Integer) 0);
        contentValues2.put("_sync_percent", (Integer) 0);
        contentValues2.put("_operation", (Integer) 1);
        int q2 = ixb.q(contentValues2, "_file_upload_status=1 AND _file_id IS NULL ", null);
        if (bi8.n()) {
            n4c.a(currentTimeMillis, bl2.a("clearErrorUploadStatus, uploaded failed count=", q2, ", sucess count=", q, ", cost time="), "CloudSyncFileUtils");
        }
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x018c A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x018f A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList k(long r21, int r23, com.oplus.gallery.business_lib.cloud.DownloadSpec r24, boolean r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 426
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vs3.k(long, int, com.oplus.gallery.business_lib.cloud.DownloadSpec, boolean, boolean):java.util.ArrayList");
    }

    public static ArrayList<us5> l(List<Integer> list, boolean z) {
        ArrayList<us5> arrayList = new ArrayList<>();
        us3 us3 = new Function1(z, arrayList) { // from class: com.oplus.aiunit.vision.us3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f10954a;
            public final /* synthetic */ ArrayList b;

            {
                this.f10954a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List list2 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list2);
                StringBuilder c2 = ut1.c(list2.size(), "_id");
                if (!this.f10954a) {
                    ydo.a(c2, " AND ", "(", "_file_download_status", " = ");
                    y8b.a(c2, 0, " OR ", "local_file_status", " != ");
                    c2.append(8);
                    c2.append(")");
                }
                Iterator it = ixb.o(0, -1, c2.toString(), null, m65.C(arrayList2)).iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (!aVar.F.isEmpty()) {
                        this.b.add(new us5(aVar, DownloadSpec.ORIGIN));
                    } else {
                        kg8.K("CloudSyncFileUtils", "getForegroundDownLoadFiles, not need download origin. file mData is Empty.", null);
                    }
                }
                return new ArrayList();
            }
        };
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(us3, "onBatch");
        new lz1(list, 500, us3).a();
        return arrayList;
    }

    public static String m(int i, boolean z) {
        StringBuilder sb = new StringBuilder("((_file_download_status=1 AND _auto_download_origin!=0 AND ");
        sb.append("local_file_status<" + i);
        sb.append(") OR (_file_upload_status=1)");
        if (z) {
            sb.append(" OR (_file_download_status!=2 AND _sync_percent>0 AND media_type=3 AND (_file_sync_count<5 OR _file_sync_count IS NULL))");
        }
        sb.append(" OR (((_file_download_status=0 AND ");
        sb.append("local_file_status<" + i);
        sb.append(") OR _file_upload_status=0) AND _file_sync_count>=5))");
        return sb.toString();
    }

    public static String n(int i, boolean z) {
        StringBuilder sb = new StringBuilder("_file_upload_status = 0");
        String o = o();
        if (!TextUtils.isEmpty(o)) {
            sb.append(" AND ");
            sb.append(o);
        }
        StringBuilder sb2 = new StringBuilder("((_file_download_status != 1 AND ");
        sb2.append("local_file_status<" + i);
        sb2.append(") OR ");
        sb2.append(w07.d(sb.toString()));
        sb2.append(") AND (_file_sync_count<5 OR _file_sync_count IS NULL)");
        if (z) {
            sb2.append(" AND (_sync_percent=0)");
        }
        return sb2.toString();
    }

    public static String o() {
        ArrayList h = nll.h(false);
        ArrayList arrayList = nll.c;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (h != null && h.size() > 0) {
            sb = ut1.d(h);
        } else if (arrayList != null && arrayList.size() > 0) {
            sb2 = ut1.d(arrayList);
        }
        if (sb.length() > 0) {
            return "(bucket_id NOT IN " + ((Object) sb) + ")";
        } else if (sb2.length() <= 0) {
            return "";
        } else {
            return "(bucket_id IN " + ((Object) sb2) + ")";
        }
    }

    public static p6n p(Context context) {
        boolean z;
        String str;
        String str2;
        boolean[] zArr = {au3.d().k(false), au3.d().n, au3.d().o};
        if (!au3.d().g(false, false) || !r8j.b(context, tr3.f10479a, "key_sync_state_download_origin", false)) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !au3.d().p();
        int i = 4;
        if (!z) {
            str2 = m(4, zArr[1]);
            str = n(4, zArr[1]);
        } else {
            if (z2) {
                i = 8;
            }
            str2 = m(i, zArr[1]);
            str = n(i, zArr[1]);
        }
        Pattern pattern = m65.f7057a;
        String a2 = if3.a("_operation != 6 AND is_trashed != 1 AND (invalid IN (0,4)) AND (", str, "))) GROUP BY (media_type),(_file_upload_status");
        String a3 = if3.a("_operation != 6 AND is_trashed != 1 AND (invalid IN (0,4)) AND (", str2, ")");
        if (bi8.f0()) {
            kg8.K("CloudSyncFileUtils", "getUploadInfo, whereStatusWait=(" + a2 + ")", null);
            kg8.K("CloudSyncFileUtils", "getUploadInfo, whereStatusDoing=(" + a3 + ")", null);
        }
        String[] strArr = (String[]) p6n.j.clone();
        try {
            ixb ixb = ixb.f5668a;
            Cursor c2 = ixb.c(strArr, a2, null, null);
            Cursor c3 = ixb.c((String[]) p6n.i.clone(), a3, null, "_file_download_status");
            try {
                p6n p6n = new p6n(context, c2, c3, zArr, z);
                if (c3 != null) {
                    c3.close();
                }
                if (c2 != null) {
                    c2.close();
                }
                return p6n;
            } catch (Throwable th) {
                if (c3 != null) {
                    try {
                        c3.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            mq1.b("getUploadInfo, e=", e, "CloudSyncFileUtils", null);
            return null;
        }
    }

    public static boolean q() {
        String str;
        StringBuilder sb = new StringBuilder("(");
        qkl.f9039a.getClass();
        if (qkl.i == 0) {
            str = "local_file_status < 8";
        } else {
            str = "local_file_status < 4";
        }
        Pattern pattern = m65.f7057a;
        sb.append("(local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2) AND ".concat(str));
        sb.append(") OR ((_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)");
        String o = o();
        if (!o.isEmpty()) {
            sb.append(" AND ".concat(o));
        }
        sb.append(")");
        Cursor c2 = ixb.f5668a.c(new String[]{"count(*)"}, sb.toString(), null, null);
        boolean z = true;
        if (c2 != null) {
            try {
                if (c2.moveToFirst()) {
                    int i = c2.getInt(0);
                    kg8.e("CloudSyncFileUtils", "hasDirtyFile: dirty size=" + i, null);
                    if (i <= 0) {
                        z = false;
                    }
                    c2.close();
                    return z;
                }
            } catch (Throwable th) {
                try {
                    c2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (c2 != null) {
            c2.close();
        }
        return true;
    }

    public static boolean r(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        boolean z;
        au3 d = au3.d();
        d.getClass();
        if (d.e.a(StatusType.PRIVATE_SAFE_CLOUD_SUPPORT) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Lazy lazy = aaj.f1841a;
            qka g = aaj.b().g(aVar.F, aVar.i(), aVar.s, aVar.l);
            if (g != null && (g.isDeleted() || aVar.r(g))) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_operation", (Integer) 6);
                ixb.f5668a.r(aVar.D, contentValues);
                kg8.e("CloudSyncFileUtils", "performOperationSafeBoxFile, SafeBox file.", null);
                return true;
            }
        }
        return false;
    }

    public static void s(us5 us5, ContentValues contentValues) {
        contentValues.put("_file_download_status", (Integer) 1);
        contentValues.put("_file_sync_count", (Integer) 1);
        contentValues.put("_file_sync_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("_sync_percent", (Integer) 0);
        int q = ixb.f5668a.q(contentValues, "_id=" + us5.f, null);
        if (bi8.n()) {
            kg8.F("CloudSyncFileUtils", "updateDownloadFileState, count=" + q);
        }
    }
}
