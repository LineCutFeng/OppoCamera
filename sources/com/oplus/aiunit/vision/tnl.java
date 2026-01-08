package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.framework.abilities.mediadbsync.sync.SyncOperation;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: SyncTask.java */
/* loaded from: classes9.dex */
public abstract class tnl extends tw1 {
    public dwb e;
    public tic f;
    public ArrayList<f6n> g;
    public ArrayList<zjc> h;
    public sc5 i;

    public static boolean h(ArrayList arrayList, ArrayList arrayList2) {
        boolean z;
        if (arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        kg8.e("SyncTask", "markInvalidUpdateRecord:" + arrayList2, null);
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, (Integer) 0);
        contentValues.put("invalid", (Integer) 1);
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new ut4(contentValues);
        aVar.g = m65.G(arrayList2.size(), GalleryOpenProvider.COLUMN_MEDIA_ID);
        aVar.h = m65.C(arrayList2);
        arrayList.add(0, new h6n(aVar));
        return true;
    }

    public static Cursor j(ArrayList arrayList) {
        int size = arrayList.size();
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < size; i++) {
            strArr[i] = ((zjc) arrayList.get(i)).c;
        }
        String str = "invalid IS NOT NULL AND " + m65.G(size, "_data") + " AND " + m65.q("local_media");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = mwb.E;
        aVar.g = str;
        aVar.h = strArr;
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    public static Cursor n(int i, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        if (i < Integer.MAX_VALUE) {
            sb.append("media_id<");
            sb.append(i);
            sb.append(" AND ");
        }
        sb.append("invalid IS NOT NULL AND _display_name IN (");
        String[] strArr = new String[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            sb.append("?,");
            strArr[i2] = ((zjc) it.next()).k;
            i2++;
        }
        sb.deleteCharAt(sb.length() - 1).append(")");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = mwb.E;
        aVar.g = sb.toString();
        aVar.h = strArr;
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final void f(Context context, dmb dmb) {
        super.f(context, dmb);
        this.f = new tic();
        this.e = new dwb();
        this.i = new sc5(this.b);
    }

    /* JADX WARNING: Removed duplicated region for block: B:120:0x021a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.h6n i(com.oplus.aiunit.vision.zjc r16, com.oplus.aiunit.vision.mwb r17, boolean r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 709
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnl.i(com.oplus.aiunit.vision.zjc, com.oplus.aiunit.vision.mwb, boolean, boolean):com.oplus.aiunit.vision.h6n");
    }

    public final int l() {
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.e.b(Integer.MAX_VALUE) || !this.f.b(this.e.f5707a)) {
            i = -1;
        } else {
            dwb dwb = this.e;
            tic tic = this.f;
            if (tic == null) {
                dwb.getClass();
            } else if (dwb.f5707a == tic.f5707a && dwb.c == tic.c && dwb.b == tic.b && dwb.d == tic.d) {
                i = 1;
            }
            i = 0;
        }
        if (bi8.f2380a) {
            StringBuilder a2 = be8.a("incrementCheck result:", i, " maxLocalId:2147483647 cost:");
            kg8 kg8 = kg8.f6299a;
            xn.c(currentTimeMillis, a2, "SyncTask", null);
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x01c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(java.util.ArrayList r19) {
        /*
        // Method dump skipped, instructions count: 610
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnl.o(java.util.ArrayList):void");
    }

    public final void p(ArrayList arrayList, HashSet hashSet) {
        if (arrayList != null && !arrayList.isEmpty()) {
            dmb dmb = this.c;
            SyncOperation syncOperation = SyncOperation.INSERT;
            if (syncOperation != null) {
                dmb.b.add(syncOperation);
            } else {
                dmb.getClass();
            }
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            dmb dmb2 = this.c;
            SyncOperation syncOperation2 = SyncOperation.DELETE;
            if (syncOperation2 != null) {
                dmb2.b.add(syncOperation2);
            } else {
                dmb2.getClass();
            }
        }
        q(arrayList, hashSet, Integer.MAX_VALUE);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0121 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [long] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x02ac A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x016f  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(java.util.ArrayList r24, java.util.HashSet r25, int r26) {
        /*
        // Method dump skipped, instructions count: 949
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnl.q(java.util.ArrayList, java.util.HashSet, int):void");
    }

    public final void r(ArrayList arrayList, boolean z) {
        boolean z2;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!(z2 || this.d)) {
                this.b.getClass();
                arrayList.size();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f6n f6n = (f6n) it.next();
                    h6n i = i(f6n.b, f6n.f4014a, true, z);
                    if (i != null) {
                        arrayList3.add(f6n);
                        arrayList2.add(i);
                    }
                }
                kg8.e("SyncTask", "safeUpdate, dataList.size = " + arrayList3.size() + ", operations.size = " + arrayList2.size(), null);
                if (!arrayList2.isEmpty()) {
                    oz1[] a2 = oml.a("safeUpdate", arrayList2);
                    if (a2 == null || a2.length == 0) {
                        kg8.o("SyncTask", "safeUpdate results is empty!", null);
                        return;
                    }
                    int length = a2.length;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < length; i2++) {
                        Integer num = a2[i2].b;
                        if (num == null || num.intValue() < 1) {
                            arrayList4.add(((f6n) arrayList3.get(i2)).b);
                        }
                    }
                    int size = arrayList4.size();
                    this.b.getClass();
                    if (size > 0) {
                        t(arrayList4);
                    }
                }
            }
        }
    }

    public final void t(ArrayList arrayList) {
        int i;
        kg8.e("SyncTask", "updateForDataDuplicated start", null);
        try {
            Cursor j = j(arrayList);
            if (j == null) {
                kg8.o("SyncTask", "updateForDataDuplicated findSameDataRecord cursor is null, failEntriesCount:" + arrayList.size(), null);
                if (j != null) {
                    j.close();
                }
            } else if (j.getCount() <= 0) {
                kg8.o("SyncTask", "updateForDataDuplicated findSameDataRecord not found, failEntriesCount:" + arrayList.size(), null);
                oml.c("query local not found", arrayList);
                j.close();
            } else {
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zjc zjc = (zjc) it.next();
                    hashMap.put(zjc.c.toLowerCase(Locale.ROOT), zjc);
                }
                ArrayList arrayList3 = new ArrayList();
                while (true) {
                    if (!j.moveToNext()) {
                        break;
                    }
                    mwb h = mwb.h(j, false);
                    zjc zjc2 = (zjc) hashMap.remove(h.c.toLowerCase(Locale.ROOT));
                    if (zjc2 == null) {
                        kg8.o("SyncTask", "updateForDataDuplicated find error, data=" + que.b.a(h.c), null);
                    } else {
                        String str = h.k;
                        if (str == null || !str.equalsIgnoreCase(a.m(h.c))) {
                            kg8.o("SyncTask", "updateForDataDuplicated exception:" + h, null);
                        }
                        long j2 = zjc2.b;
                        if (j2 != h.b) {
                            arrayList3.add(Long.valueOf(j2));
                        }
                        h6n i2 = i(zjc2, h, false, false);
                        if (i2 != null) {
                            arrayList2.add(i2);
                        }
                    }
                }
                if (!hashMap.isEmpty()) {
                    oml.c("query local count:" + j.getCount(), hashMap.values());
                }
                boolean h2 = h(arrayList2, arrayList3);
                if (arrayList2.isEmpty()) {
                    kg8.o("SyncTask", "updateForDataDuplicated operations is empty!", null);
                    j.close();
                    return;
                }
                oz1[] a2 = oml.a("updateForDataDuplicated", arrayList2);
                if (a2 == null) {
                    kg8.o("SyncTask", "handleUpdateResults fail!", null);
                } else {
                    int length = a2.length;
                    for (i = 0; i < length; i++) {
                        Integer num = a2[i].b;
                        if (num != null) {
                            if (i != 0 || !h2) {
                                this.b.getClass();
                                num.intValue();
                            } else {
                                this.b.getClass();
                                num.intValue();
                            }
                        }
                    }
                }
                j.close();
            }
        } catch (Exception e) {
            kg8.o("SyncTask", "updateForDataDuplicated error:", e);
        }
    }
}
