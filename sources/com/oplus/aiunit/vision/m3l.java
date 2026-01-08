package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.framework.abilities.mediadbsync.sync.SyncOperation;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: SpecifiedIdsSyncTask.java */
/* loaded from: classes9.dex */
public final class m3l extends tnl {
    public final HashSet j = new HashSet();

    /* compiled from: SpecifiedIdsSyncTask.java */
    /* loaded from: classes9.dex */
    public class a extends mz1<Long> {
        public a(ArrayList arrayList) {
            super(arrayList, 999);
        }

        @Override // com.oplus.aiunit.vision.mz1
        @NonNull
        public final List<Long> b(@NonNull List<? extends Long> list) {
            boolean z;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet(list);
            m3l m3l = m3l.this;
            m3l.getClass();
            try {
                ArrayList v = m3l.v(hashSet);
                if (!v.isEmpty()) {
                    HashSet hashSet2 = new HashSet();
                    Iterator it = v.iterator();
                    while (it.hasNext()) {
                        zjc zjc = (zjc) it.next();
                        hashSet2.add(Long.valueOf(zjc.b));
                        hashSet.remove(Long.valueOf(zjc.b));
                    }
                    HashMap u = m3l.u(hashSet2);
                    Iterator it2 = v.iterator();
                    while (it2.hasNext()) {
                        zjc zjc2 = (zjc) it2.next();
                        mwb mwb = (mwb) u.get(Long.valueOf(zjc2.b));
                        if (mwb == null) {
                            arrayList2.add(zjc2);
                        } else if (mwb.g(zjc2)) {
                            arrayList.add(new f6n(mwb, zjc2));
                        } else if (bi8.f2380a) {
                            kg8.e("SpecifiedIdsSyncTask", "parseCategory, update invalid ! id:" + mwb.b, null);
                        }
                    }
                }
            } catch (Exception e) {
                kg8.K("SpecifiedIdsSyncTask", "parseCategory error:", e);
            }
            dmb dmb = m3l.c;
            dmb.getClass();
            if (hashSet.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                dmb.f3333a.addAll(hashSet);
            }
            if (!arrayList.isEmpty()) {
                dmb dmb2 = m3l.c;
                SyncOperation syncOperation = SyncOperation.UPDATE;
                if (syncOperation != null) {
                    dmb2.b.add(syncOperation);
                } else {
                    dmb2.getClass();
                }
            }
            m3l.r(arrayList, false);
            m3l.p(arrayList2, hashSet);
            return Collections.emptyList();
        }
    }

    public m3l(@NonNull Collection<Long> collection) {
        for (Long l : collection) {
            if (l != null && l.longValue() > 0) {
                this.j.add(l);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int a() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int b() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final void e() {
        boolean z;
        kg8.e("SpecifiedIdsSyncTask", "onExecute", null);
        HashSet hashSet = this.j;
        if (hashSet == null || hashSet.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("SpecifiedIdsSyncTask", "parseUris ids no data !", null);
        } else {
            new a(new ArrayList(hashSet)).a();
        }
    }

    public final HashMap u(HashSet hashSet) {
        Cursor cursor;
        Throwable th;
        HashMap hashMap;
        Cursor cursor2;
        Exception e;
        try {
            hashMap = new HashMap();
            String G = m65.G(hashSet.size(), GalleryOpenProvider.COLUMN_MEDIA_ID);
            cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = mwb.E;
                aVar.g = G + " and invalid IS NOT NULL";
                aVar.h = m65.C(hashSet);
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = cursor2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            cursor2 = cursor;
            kg8.o("SpecifiedIdsSyncTask", "queryFromLocal error:", e);
            yfa.a(cursor2);
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor);
            throw th;
        }
        if (cursor == null) {
            kg8.K("SpecifiedIdsSyncTask", "parseCategory query local cursor is null !", null);
            yfa.a(cursor);
            return hashMap;
        }
        while (cursor.moveToNext() && !this.d) {
            mwb h = mwb.h(cursor, false);
            hashMap.put(Long.valueOf(h.b), h);
        }
        yfa.a(cursor);
        return hashMap;
    }

    public final ArrayList v(HashSet hashSet) {
        Cursor cursor;
        Exception e;
        String str = oml.b(0, Integer.MAX_VALUE) + " AND (" + m65.G(hashSet.size(), "_id") + ")";
        Cursor cursor2 = null;
        kg8.e("SpecifiedIdsSyncTask", "[queryFromMedia] selectionInMedia:" + str + ", ids:" + hashSet, null);
        ArrayList arrayList = new ArrayList();
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 3;
            aVar.b = 0;
            aVar.f = zjc.u;
            aVar.g = str;
            aVar.h = m65.C(hashSet);
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
            try {
            } catch (Exception e2) {
                e = e2;
                try {
                    kg8.o("SpecifiedIdsSyncTask", "queryFromMedia error:", e);
                    yfa.a(cursor);
                    ra3.b(arrayList, new StringBuilder("[queryFromMedia] count="), "SpecifiedIdsSyncTask", null);
                    return arrayList;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    cursor = cursor2;
                    yfa.a(cursor);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                yfa.a(cursor);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
            yfa.a(cursor);
            throw th;
        }
        if (cursor == null) {
            kg8.K("SpecifiedIdsSyncTask", "parseCategory query mediaStore fail !", null);
            yfa.a(cursor);
            return arrayList;
        }
        while (cursor.moveToNext() && !this.d) {
            arrayList.add(zjc.d(cursor, false));
        }
        yfa.a(cursor);
        ra3.b(arrayList, new StringBuilder("[queryFromMedia] count="), "SpecifiedIdsSyncTask", null);
        return arrayList;
    }

    public m3l(@NonNull long[] jArr) {
        for (long j : jArr) {
            Long valueOf = Long.valueOf(j);
            if (valueOf != null && valueOf.longValue() > 0) {
                this.j.add(valueOf);
            }
        }
    }
}
