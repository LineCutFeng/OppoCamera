package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.bri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.s8d;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* compiled from: MoveFileHelper.java */
/* loaded from: classes8.dex */
public final class z8d {
    public static final boolean d = fo7.h("debug.gallery.backup.data", true);
    public static final Uri e = MediaStore.Files.getContentUri("external");

    /* renamed from: a  reason: collision with root package name */
    public final Context f12890a;
    public final int b;
    public final a c;

    /* compiled from: MoveFileHelper.java */
    /* loaded from: classes8.dex */
    public interface a {
        void c(OplusEnvironment.StorageType storageType, StorageLimitHelper.State state);
    }

    static {
        new HashMap();
    }

    public z8d(Context context, int i, a aVar) {
        this.c = null;
        this.f12890a = context;
        this.b = i;
        this.c = aVar;
    }

    public static ArrayList a(Cursor cursor, String str, fue fue, String str2) {
        String str3;
        boolean z;
        ArrayList<zj1> arrayList = new ArrayList<>();
        if (cursor != null && cursor.getCount() > 0) {
            HashMap<Long, zj1> hashMap = new HashMap<>();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            if (fue != null) {
                z = t1l.T0.equals(fue);
                if (z) {
                    str3 = oj5.i.e();
                } else {
                    str3 = zj1.d(fue);
                }
            } else {
                str3 = null;
                z = false;
            }
            int i2 = 0;
            String str4 = "";
            int i3 = 0;
            while (cursor.moveToNext()) {
                s8d.a aVar = new s8d.a();
                aVar.f9799a = i;
                aVar.d = str;
                aVar.e = str3;
                aVar.f = z;
                aVar.g = str2;
                zj1 c = zj1.c(cursor, new s8d(aVar));
                if (TextUtils.isEmpty(str4) && !TextUtils.isEmpty(c.n)) {
                    String str5 = c.n;
                    str4 = str5.substring(i, str5.lastIndexOf(tt7.c));
                }
                o(c, str4, hashMap2);
                if (d(c.d) || d(c.n)) {
                    i2++;
                } else if (c.d.equalsIgnoreCase(c.n)) {
                    i3++;
                } else {
                    arrayList.add(c);
                    if (m65.I(c.l)) {
                        if (!hashMap.containsKey(Long.valueOf(c.l))) {
                            hashMap.put(Long.valueOf(c.l), c);
                        } else {
                            x63.b(new StringBuilder("buildBackupEntrys, repeat cshot? "), c.l, "MoveFileHelper", null);
                        }
                    }
                }
                i = 0;
            }
            if (!hashMap.isEmpty()) {
                s8d.a aVar2 = new s8d.a();
                aVar2.f9799a = 0;
                aVar2.b = hashMap;
                aVar2.c = arrayList;
                aVar2.d = str;
                aVar2.e = str3;
                aVar2.f = z;
                aVar2.g = str2;
                e(new s8d(aVar2));
            }
            StringBuilder a2 = bl2.a("buildBackupEntrys, errorCount: ", i2, ", repeatCount: ", i3, ", cursor count: ");
            a2.append(cursor.getCount());
            kg8.e("MoveFileHelper", a2.toString(), null);
        }
        return arrayList;
    }

    public static ArrayList b(fue fue, String str, String str2, List list) {
        boolean z;
        String str3;
        ArrayList<zj1> arrayList = new ArrayList<>();
        if (list != null && list.size() > 0) {
            HashMap<Long, zj1> hashMap = new HashMap<>();
            HashMap hashMap2 = new HashMap();
            if (fue != null) {
                z = t1l.T0.equals(fue);
                if (z) {
                    str3 = oj5.i.e();
                } else {
                    str3 = zj1.d(fue);
                }
            } else {
                str3 = null;
                z = false;
            }
            Iterator it = list.iterator();
            String str4 = "";
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                s8d.a aVar = new s8d.a();
                aVar.f9799a = 0;
                aVar.d = str;
                aVar.e = str3;
                aVar.f = z;
                aVar.g = str2;
                zj1 h = zj1.h((qlc) it.next(), new s8d(aVar));
                if (TextUtils.isEmpty(str4) && !TextUtils.isEmpty(h.n)) {
                    String str5 = h.n;
                    str4 = str5.substring(0, str5.lastIndexOf(tt7.c));
                }
                o(h, str4, hashMap2);
                if (d(h.d) || d(h.n)) {
                    i2++;
                } else if (h.d.equalsIgnoreCase(h.n)) {
                    i++;
                } else {
                    arrayList.add(h);
                    if (m65.I(h.l) && !hashMap.containsKey(Long.valueOf(h.l))) {
                        hashMap.put(Long.valueOf(h.l), h);
                    }
                }
            }
            if (!hashMap.isEmpty()) {
                s8d.a aVar2 = new s8d.a();
                aVar2.f9799a = 0;
                aVar2.b = hashMap;
                aVar2.c = arrayList;
                aVar2.d = str;
                aVar2.e = str3;
                aVar2.f = z;
                aVar2.g = str2;
                e(new s8d(aVar2));
            }
            StringBuilder a2 = bl2.a("buildBackupEntrys, errorCount: ", i2, ", repeatCount: ", i, ", cShotMediaItemList count: ");
            a2.append(list.size());
            kg8.e("MoveFileHelper", a2.toString(), null);
        }
        return arrayList;
    }

    public static Cursor c(ArrayList<Integer> arrayList) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = zj1.y;
        aVar.g = m65.E("_id", arrayList) + " AND media_type IN (1 , 3)";
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    public static boolean d(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void e(s8d s8d) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        ArrayList<zj1> arrayList = s8d.b;
        Cursor cursor2 = null;
        HashMap<Long, zj1> hashMap = s8d.f9798a;
        if (hashMap != null) {
            try {
                if (!hashMap.isEmpty()) {
                    try {
                        HashMap hashMap2 = new HashMap();
                        StringBuilder sb = new StringBuilder();
                        sb.append("cshot_id IN (");
                        for (zj1 zj1 : hashMap.values()) {
                            sb.append(zj1.l);
                            sb.append(",");
                            hashMap2.put(zj1.d, zj1);
                        }
                        sb.deleteCharAt(sb.length() - 1);
                        sb.append(")");
                        ebi.a aVar = new ebi.a();
                        int i = 0;
                        aVar.f6623a = 0;
                        aVar.b = 0;
                        aVar.f = zj1.y;
                        aVar.g = sb.toString();
                        aVar.m = new e93();
                        cursor = (Cursor) new ebi(aVar).a();
                        if (cursor != null) {
                            int i2 = 0;
                            while (cursor.moveToNext()) {
                                try {
                                    zj1 c = zj1.c(cursor, s8d);
                                    if (c.d.isEmpty() || d(c.n)) {
                                        i++;
                                    } else if (c.d.equalsIgnoreCase(c.n)) {
                                        i2++;
                                    } else if (!hashMap2.containsKey(c.d)) {
                                        arrayList.add(c);
                                    }
                                } catch (Exception e3) {
                                    e2 = e3;
                                    cursor2 = cursor;
                                    kg8.M("MoveFileHelper", e2);
                                    yfa.a(cursor2);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    yfa.a(cursor);
                                    throw th;
                                }
                            }
                            kg8.e("MoveFileHelper", "loadCshotSubEntry, errorCount: " + i + ", repeatCount: " + i2, null);
                        }
                        yfa.a(cursor);
                        return;
                    } catch (Exception e4) {
                        e2 = e4;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        }
        kg8.K("MoveFileHelper", "loadCshotSubEntry, list is empty!", null);
    }

    public static boolean j(Context context, tt7 tt7, tt7 tt72, zj1 zj1) {
        boolean z;
        if (!tt7.e()) {
            kg8.K("MoveFileHelper", "moveOneFile, srcFile is not exists!", null);
            return false;
        } else if (tt7.p()) {
            kg8.K("MoveFileHelper", "moveOneFile, srcFile is a directory!", null);
            return false;
        } else {
            int i = 3;
            boolean z2 = false;
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    return false;
                }
                try {
                    pv7.r(tt72.n());
                    long t = tt72.t();
                    tt7 d2 = pv7.d(tt7, tt72);
                    if (t != d2.t()) {
                        zj1.i(d2.f());
                    }
                    ContentValues b = zj1.b(zj1);
                    bri.a aVar = new bri.a();
                    aVar.f2485a = tt7;
                    aVar.c = d2;
                    aVar.d = String.valueOf(zj1.b);
                    if (zj1.k == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    aVar.b = Boolean.valueOf(z);
                    aVar.e = b;
                    bw7 c = ut7.j().c(context, new bri(aVar));
                    if (c != null) {
                        z2 = c.f2552a;
                    }
                } catch (Exception e2) {
                    r6o.a("moveOneFile error!", e2, "MoveFileHelper", null);
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                try {
                    Thread.sleep(10);
                } catch (InterruptedException unused) {
                    kg8.e("MoveFileHelper", "moveOneFile error!", null);
                }
                i = i2;
            }
        }
    }

    public static void k(Context context) {
        if (context != null) {
            context.getContentResolver().notifyChange(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null);
            context.getContentResolver().notifyChange(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null);
        }
    }

    public static void l(zj1 zj1, String str, String str2, HashMap<String, Integer> hashMap) {
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf >= 0) {
            String p = com.oplus.gallery.standard_lib.file.utils.a.p(str);
            int i = 0;
            String substring = str.substring(0, lastIndexOf);
            while (i < 5) {
                int i2 = i + 1;
                String valueOf = String.valueOf(i2);
                if (i == 4) {
                    valueOf = String.valueOf(System.currentTimeMillis());
                }
                String a2 = fq.a(fq.a(substring, "_", valueOf), ".", p);
                String a3 = vdo.a(wdo.a(str2), tt7.c, a2);
                if (hashMap.containsKey(a2) || pv7.w(a3)) {
                    i = i2;
                } else {
                    zj1.n = a3;
                    zj1.t = a2;
                    hashMap.put(a2, Integer.valueOf(zj1.f13019a));
                    return;
                }
            }
        }
    }

    public static void n(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            kg8.K("MoveFileHelper", "updateLocalDb, entries.isEmpty", null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zj1 zj1 = (zj1) it.next();
            cq1 cq1 = new cq1();
            cq1.i = zj1.n;
            cq1.f = zj1.d;
            cq1.b = (long) zj1.b;
            cq1.e = zj1.f;
            arrayList2.add(cq1);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.e.put("no-notify", "1");
            aVar.g = "_data = ? ";
            aVar.h = new String[]{String.valueOf(zj1.d)};
            aVar.f = new t8d(zj1, 0);
            arrayList3.add(new h6n(aVar));
        }
        ArrayList m = e01.i().m(arrayList2);
        if (m != null && !m.isEmpty()) {
            arrayList3.addAll(m);
        }
        nz1.a aVar2 = new nz1.a();
        aVar2.f6623a = 0;
        aVar2.b(arrayList3);
        new nz1(aVar2).a();
        u7n.b(null, 0, 0);
        ra3.b(arrayList, new StringBuilder("updateLocalDb, total: "), "MoveFileHelper", null);
    }

    public static void o(zj1 zj1, String str, HashMap<String, Integer> hashMap) {
        if (!TextUtils.isEmpty(str) && !m65.I(zj1.l)) {
            String o = com.oplus.gallery.standard_lib.file.utils.a.o(zj1.n);
            String a2 = vdo.a(wdo.a(str), tt7.c, o);
            boolean equals = zj1.d.equals(a2);
            if (!equals && pv7.w(a2)) {
                l(zj1, o, str, hashMap);
            }
            if (!equals && hashMap.containsKey(o)) {
                if (!a2.equals(zj1.n)) {
                    o = com.oplus.gallery.standard_lib.file.utils.a.o(zj1.n);
                }
                l(zj1, o, str, hashMap);
            }
            hashMap.put(o, Integer.valueOf(zj1.f13019a));
        }
    }

    public final int f(ArrayList<zj1> arrayList) {
        int i = 0;
        if (arrayList.isEmpty()) {
            kg8.e("MoveFileHelper", "moveFileByFuse userFuseList is isEmpty ", null);
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int size = arrayList.size();
        HashMap hashMap = new HashMap();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            zj1 zj1 = arrayList.get(i4);
            String str = zj1.d;
            tt7 tt7 = new tt7(str);
            String str2 = pv7.v(zj1.n).f8703a;
            zj1.n = str2;
            tt7 tt72 = new tt7(str2);
            int i5 = zj1.b;
            Pattern pattern = m65.f7057a;
            boolean z = true;
            if (i5 <= 0) {
                z = false;
            }
            boolean z2 = !z;
            if (tt7.e()) {
                if (!Objects.equals(com.oplus.gallery.standard_lib.file.utils.a.B(str), com.oplus.gallery.standard_lib.file.utils.a.B(str2))) {
                    z2 = j(this.f12890a, tt7, tt72, zj1);
                } else {
                    z2 = tt7.b.renameTo(tt72.b);
                }
            }
            if (z2) {
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = "_data = ? ";
                aVar.h = new String[]{String.valueOf(zj1.d)};
                aVar.d = com.oplus.gallery.standard_lib.file.utils.a.B(zj1.n);
                aVar.f = new u8d(zj1, 0);
                i3 = new h6n(aVar).a().intValue();
                if (i3 > 0) {
                    i2++;
                }
            } else {
                kg8.o("MoveFileHelper", "moveFileByFuse renameTo result is false", null);
            }
        }
        if (!hashMap.isEmpty()) {
            long currentTimeMillis2 = System.currentTimeMillis();
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            for (Map.Entry entry : hashMap.entrySet()) {
                h6n.a aVar3 = new h6n.a();
                aVar3.g = "_id = " + entry.getKey();
                aVar3.f6623a = i;
                aVar3.b = i;
                aVar3.e.put("no-notify", "1");
                aVar3.f = new x8d(entry, 0);
                aVar2.a(new h6n(aVar3));
                i = 0;
            }
            try {
                j35.b.a(new nz1(aVar2));
                u7n.b(null, 0, 0);
                kg8.e("MoveFileHelper", "updateCardCaseType, operations.size: " + hashMap.size() + ", time: " + (System.currentTimeMillis() - currentTimeMillis2), null);
            } catch (Exception e2) {
                kg8.e("MoveFileHelper", "updateCardCaseType error: " + e2, null);
            }
        }
        StringBuilder a2 = bl2.a("moveFileByFuse successCount = ", i2, ", updateLocalMediaCount = ", i3, ", deleteMediaStoreCount = 0, deleteLocalMedia = 0, totalCount = ");
        a2.append(size);
        a2.append(", successCount = ");
        a2.append(i2);
        a2.append(", cost time  = ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("MoveFileHelper", a2.toString(), null);
        return i2;
    }

    public final int g(ArrayList<zj1> arrayList) {
        Context context;
        boolean z;
        if (arrayList.isEmpty()) {
            kg8.e("MoveFileHelper", "moveFileByMediaStore userMediaStoreList is null", null);
            return 0;
        }
        kg8.e("MoveFileHelper", "moveFileByMediaStore", null);
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<ContentProviderOperation> arrayList2 = new ArrayList<>();
        Iterator<zj1> it = arrayList.iterator();
        int i = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            context = this.f12890a;
            if (!hasNext) {
                break;
            }
            zj1 next = it.next();
            tt7 tt7 = new tt7(next.d);
            String valueOf = String.valueOf(next.b);
            boolean z2 = true;
            if (next.k == 1) {
                z = true;
            } else {
                z = false;
            }
            Boolean valueOf2 = Boolean.valueOf(z);
            String f = tt7.f();
            Uri i2 = wnc.i(context, f, valueOf, wnc.q(context, valueOf2, f));
            kg8.b("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getUri RenameToFileRequest uri = " + i2);
            int i3 = next.b;
            Pattern pattern = m65.f7057a;
            if (i3 <= 0) {
                z2 = false;
            }
            if (!z2) {
                i++;
            } else if (i2 != null && new tt7(next.d).e()) {
                arrayList2.add(ContentProviderOperation.newUpdate(i2).withValues(zj1.b(next)).build());
            }
        }
        int i4 = 0;
        for (ContentProviderResult contentProviderResult : context.getContentResolver().applyBatch("media", arrayList2)) {
            i4 += contentProviderResult.count.intValue();
        }
        StringBuilder a2 = be8.a("moveFileByMediaStore update MediaStore successCount = ", i4, ", totalCount = ");
        a2.append(arrayList.size());
        a2.append(", onlyCloudCount = ");
        a2.append(i);
        a2.append(", total cost time = ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("MoveFileHelper", a2.toString(), null);
        m(arrayList);
        n(arrayList);
        return i4 + i;
    }

    public final int h(ArrayList arrayList, Uri uri) {
        boolean z;
        StorageLimitHelper.State state;
        a aVar;
        if (arrayList.isEmpty()) {
            return 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zj1 zj1 = (zj1) it.next();
            tt7 tt7 = new tt7(zj1.d);
            tt7 tt72 = new tt7(zj1.n);
            Context context = this.f12890a;
            if (!j(context, tt7, tt72, zj1)) {
                boolean z2 = true;
                if (tt7.e() && tt7.q()) {
                    long t = tt7.t();
                    OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
                    String str = OplusEnvironment.f14065a;
                    if (OplusEnvironment.m(tt72.f())) {
                        storageType = OplusEnvironment.StorageType.SDCARD_STORAGE;
                    }
                    long j = (long) ((int) t);
                    long e2 = StorageLimitHelper.e(zj1.n);
                    if (!StorageLimitHelper.f14066a && e2 > j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        state = StorageLimitHelper.State.NO_SPACE;
                    } else if (StorageLimitHelper.a(context, storageType)) {
                        state = StorageLimitHelper.State.BROKEN;
                    } else {
                        state = StorageLimitHelper.State.OK;
                    }
                    if (!state.equals(StorageLimitHelper.State.OK) && (aVar = this.c) != null) {
                        aVar.c(storageType, state);
                    }
                }
                int i = zj1.b;
                Pattern pattern = m65.f7057a;
                if (i <= 0) {
                    z2 = false;
                }
                if (z2 || tt7.e()) {
                    arrayList3.add(zj1);
                }
            } else {
                ContentProviderOperation.Builder newUpdate = ContentProviderOperation.newUpdate(uri);
                newUpdate.withValues(zj1.b(zj1));
                newUpdate.withSelection("_id = " + zj1.b, null);
                arrayList2.add(newUpdate.build());
            }
        }
        arrayList.removeAll(arrayList3);
        if (!arrayList3.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("_id IN (");
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    sb.append(((zj1) it2.next()).b);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
                ld5.a aVar2 = new ld5.a();
                aVar2.f6623a = 0;
                aVar2.b = 14;
                aVar2.f = sb.toString();
                kg8.e("MoveFileHelper", "deleteBackupData, size: " + arrayList3.size() + ", count = " + new ld5(aVar2).a().intValue(), null);
            } catch (Exception e3) {
                kg8.M("MoveFileHelper", e3);
            }
        }
        return arrayList.size();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:171:0x0183 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v15, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r0v73, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r7v16, types: [int] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0312  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x037f  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0250 A[Catch: Exception -> 0x0272, all -> 0x0274, TryCatch #2 {all -> 0x0274, blocks: (B:54:0x01e5, B:55:0x01f4, B:57:0x01fa, B:60:0x020d, B:62:0x0219, B:64:0x0220, B:68:0x022b, B:70:0x0237, B:72:0x023e, B:74:0x0244, B:80:0x0250, B:81:0x0254, B:83:0x025d), top: B:173:0x01e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0254 A[Catch: Exception -> 0x0272, all -> 0x0274, TryCatch #2 {all -> 0x0274, blocks: (B:54:0x01e5, B:55:0x01f4, B:57:0x01fa, B:60:0x020d, B:62:0x0219, B:64:0x0220, B:68:0x022b, B:70:0x0237, B:72:0x023e, B:74:0x0244, B:80:0x0250, B:81:0x0254, B:83:0x025d), top: B:173:0x01e5 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(java.util.ArrayList<com.oplus.aiunit.vision.zj1> r24) {
        /*
        // Method dump skipped, instructions count: 1188
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z8d.i(java.util.ArrayList):int");
    }

    @VisibleForTesting
    public final void m(ArrayList arrayList) {
        Context context = this.f12890a;
        h7a h7a = (h7a) ((GalleryApplication) context.getApplicationContext()).a(h7a.class);
        if (h7a == null) {
            kg8.K("MoveFileHelper", "updateFileCache, configAbility is null, return", null);
            return;
        }
        Boolean l6 = h7a.l6("feature_is_support_super_text_v2", false);
        h7a.close();
        if (l6 == null || !l6.booleanValue()) {
            kg8.K("MoveFileHelper", "updateFileCache, isSupportSuperTextV2 is null or don't support super text, return", null);
            return;
        }
        com.oplus.gallery.business_lib.supertext.a aVar = new com.oplus.gallery.business_lib.supertext.a(context);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zj1 zj1 = (zj1) it.next();
            if ((zj1.s & 1) != 1) {
                kg8.e("MoveFileHelper", "updateFileCache, image text is not available", null);
            } else {
                aVar.o(mu2.e(zj1.e, zj1.i, zj1.q, zj1.d), mu2.e(zj1.e, zj1.i, zj1.q, zj1.n), null);
            }
        }
        aVar.j();
        ra3.b(arrayList, new StringBuilder("updateFileCache, size = "), "MoveFileHelper", null);
    }
}
