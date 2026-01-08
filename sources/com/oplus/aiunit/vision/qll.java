package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SyncAlbumDirDataCorrector.kt */
@SourceDebugExtension({"SMAP\nSyncAlbumDirDataCorrector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,423:1\n1855#2:424\n1856#2:426\n1054#2:427\n1855#2,2:428\n1855#2:431\n1855#2,2:432\n1856#2:434\n1855#2,2:444\n1855#2:447\n1855#2,2:448\n1856#2:450\n1855#2,2:451\n1#3:425\n215#4:430\n216#4:435\n215#4:443\n216#4:446\n526#5:436\n511#5,6:437\n*S KotlinDebug\n*F\n+ 1 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector\n*L\n76#1:424\n76#1:426\n168#1:427\n169#1:428,2\n195#1:431\n197#1:432,2\n195#1:434\n227#1:444,2\n240#1:447\n242#1:448,2\n240#1:450\n250#1:451,2\n194#1:430\n194#1:435\n224#1:443\n224#1:446\n223#1:436\n223#1:437,6\n*E\n"})
/* loaded from: classes9.dex */
public final class qll {

    /* compiled from: SyncAlbumDirDataCorrector.kt */
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nSyncAlbumDirDataCorrector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector$SyncAlbumDirEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f9052a;
        public final int b;
        public int c;
        public final long d;
        public final String e;

        public a(int i, int i2, long j, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "dirPath");
            Intrinsics.checkNotNullParameter(str2, "dirName");
            this.f9052a = str;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = str2;
        }

        public final List<String> a() {
            String str = this.f9052a;
            List<String> b = nll.b(str);
            if (b.isEmpty()) {
                b = CollectionsKt.arrayListOf(str);
            }
            Intrinsics.checkNotNullExpressionValue(b, "ifEmpty(...)");
            return b;
        }

        public final String toString() {
            Object obj;
            boolean m = bi8.m();
            String str = this.f9052a;
            if (!m) {
                str = que.b.a(str);
            }
            long j = this.d;
            if (j == 0) {
                obj = "0            ";
            } else {
                obj = Long.valueOf(j);
            }
            StringBuilder sb = new StringBuilder("SyncAlbumDirEntry=[dirType=");
            sb.append(this.b);
            sb.append(",switchState=");
            sb.append(this.c);
            sb.append(",dirModifyTime=");
            sb.append(obj);
            sb.append(",dirPath=");
            return q15.a(sb, str, ']');
        }
    }

    /* compiled from: SyncAlbumDirDataCorrector.kt */
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nSyncAlbumDirDataCorrector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector$SyncAlbumDirEntryGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1855#2,2:424\n1747#2,3:426\n766#2:429\n857#2,2:430\n1549#2:432\n1620#2,3:433\n2634#2:436\n2624#2,3:438\n766#2:441\n857#2,2:442\n766#2:444\n857#2,2:445\n1963#2,14:447\n1#3:437\n*S KotlinDebug\n*F\n+ 1 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector$SyncAlbumDirEntryGroup\n*L\n297#1:424,2\n305#1:426,3\n337#1:429\n337#1:430,2\n338#1:432\n338#1:433,3\n339#1:436\n352#1:438,3\n353#1:441\n353#1:442,2\n369#1:444\n369#1:445,2\n369#1:447,14\n339#1:437\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f9053a = new LinkedHashSet();
        public final ArrayList b = new ArrayList();

        public b(List<a> list) {
            Intrinsics.checkNotNullParameter(list, "syncAlbumDirEntryList");
            for (a aVar : list) {
                a(aVar);
            }
        }

        @VisibleForTesting
        public final void a(a aVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(aVar, "syncAlbumDirEntry");
            ArrayList<a> arrayList = this.b;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                for (a aVar2 : arrayList) {
                    if (Intrinsics.areEqual(aVar2.f9052a, aVar.f9052a)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (!z) {
                if (bi8.m()) {
                    kg8.e("SyncAlbumDirDataCorrector", "addEntry, add entry=" + aVar, null);
                }
                this.f9053a.addAll(aVar.a());
                arrayList.add(aVar);
            } else if (bi8.m()) {
                kg8.e("SyncAlbumDirDataCorrector", "addEntry, add failed, already contain entry=" + aVar, null);
            }
        }

        public final List<a> b() {
            boolean z;
            a c = c();
            if (c == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = this.b;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((a) next).c != c.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                a aVar = (a) it2.next();
                aVar.getClass();
                Intrinsics.checkNotNullParameter(aVar, "syncAlbumDirEntry");
                arrayList3.add(new a(aVar.b, aVar.c, aVar.d, aVar.f9052a, aVar.e));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((a) it3.next()).c = c.c;
            }
            return arrayList3;
        }

        @VisibleForTesting
        public final a c() {
            boolean z;
            Object obj;
            boolean z2;
            a aVar;
            boolean z3;
            boolean z4;
            ArrayList arrayList = this.b;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).d > 0) {
                        z4 = true;
                        continue;
                    } else {
                        z4 = false;
                        continue;
                    }
                    if (z4) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i = ((a) next).b;
                    if (i == 1 || i == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.isEmpty()) {
                    aVar = (a) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
                } else {
                    aVar = (a) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
                }
                if (bi8.m()) {
                    kg8.e("SyncAlbumDirDataCorrector", "getReferenceEntry, no modify, referenceEntry=" + aVar, null);
                }
                return aVar;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (((a) next2).d < currentTimeMillis) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList3.add(next2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            if (!it4.hasNext()) {
                obj = null;
            } else {
                obj = it4.next();
                if (it4.hasNext()) {
                    long j = ((a) obj).d;
                    do {
                        Object next3 = it4.next();
                        long j2 = ((a) next3).d;
                        if (j < j2) {
                            obj = next3;
                            j = j2;
                        }
                    } while (it4.hasNext());
                }
            }
            a aVar2 = (a) obj;
            if (bi8.m()) {
                kg8.e("SyncAlbumDirDataCorrector", "getReferenceEntry, modify   , referenceEntry=" + aVar2, null);
            }
            return aVar2;
        }
    }

    @VisibleForTesting
    public static ArrayList a() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_dir_path", "_dir_type", "_modify_time", "_switch_state", "_dir_name"};
        try {
            Result.Companion companion = Result.Companion;
            Unit unit = null;
            Cursor n = qt3.n(strArr, null, null);
            if (n != null) {
                Intrinsics.checkNotNull(n);
                Cursor cursor = n;
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_dir_path");
                int columnIndex2 = cursor2.getColumnIndex("_dir_type");
                int columnIndex3 = cursor2.getColumnIndex("_modify_time");
                int columnIndex4 = cursor2.getColumnIndex("_switch_state");
                int columnIndex5 = cursor2.getColumnIndex("_dir_name");
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(columnIndex);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int i = cursor2.getInt(columnIndex2);
                    int i2 = cursor2.getInt(columnIndex4);
                    long j = cursor2.getLong(columnIndex3);
                    String string2 = cursor2.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new a(i, i2, j, string, string2));
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("SyncAlbumDirDataCorrector", "getAllSyncAlbumDirEntry, failed! e=", r0);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0173, code lost:
        if (r4 != null) goto L_0x0175;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0165 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x011a A[SYNTHETIC] */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList b(java.util.ArrayList r15) {
        /*
        // Method dump skipped, instructions count: 702
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qll.b(java.util.ArrayList):java.util.ArrayList");
    }

    public static void c(String str, ArrayList arrayList) {
        if (bi8.m()) {
            StringBuilder a2 = yxh.a("printGroupList, entrance=", str, ", group size=");
            a2.append(arrayList.size());
            kg8.e("SyncAlbumDirDataCorrector", a2.toString(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                StringBuilder a3 = yxh.a("printGroupList, entrance=", str, ", pathSet=");
                a3.append(bVar.f9053a);
                kg8.e("SyncAlbumDirDataCorrector", a3.toString(), null);
                Iterator it2 = bVar.b.iterator();
                while (it2.hasNext()) {
                    kg8.e("SyncAlbumDirDataCorrector", "printGroupList, entrance=" + str + ", entry=" + ((a) it2.next()), null);
                }
            }
        }
    }

    public static void d(boolean z) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList b2 = b(a());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = b2.iterator();
            while (true) {
                CloudSyncTrackHelper.e eVar = null;
                if (!it.hasNext()) {
                    break;
                }
                b bVar = (b) it.next();
                List<a> b3 = bVar.b();
                if (!b3.isEmpty()) {
                    arrayList.addAll(b3);
                    if (z) {
                        a c = bVar.c();
                        if (c != null) {
                            eVar = new CloudSyncTrackHelper.e(bVar.b.size(), c.c, c.d, c.a().size(), c.e);
                        }
                        if (eVar != null) {
                            arrayList2.add(eVar);
                        }
                    }
                }
            }
            int e = e(arrayList);
            if (!arrayList2.isEmpty()) {
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter(arrayList2, "reportEntryList");
                do1.b("2006014029", new com.oplus.gallery.framework.abilities.ocloudsync.statistics.a(arrayList2));
            }
            kg8.e("SyncAlbumDirDataCorrector", "run, updateCount=" + e + ", costTime=" + (System.currentTimeMillis() - currentTimeMillis), null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("SyncAlbumDirDataCorrector", "run, failed! e=", r0);
        }
    }

    public static int e(ArrayList arrayList) {
        Object obj;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            try {
                Result.Companion companion = Result.Companion;
                ContentValues contentValues = new ContentValues();
                contentValues.put("_switch_state", Integer.valueOf(aVar.c));
                contentValues.put("_modify_time", Long.valueOf(aVar.d));
                contentValues.put("_operation", (Integer) 3);
                Unit unit = Unit.INSTANCE;
                String str = "_dir_path = ? ";
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                i += qt3.o(contentValues, str, new String[]{aVar.f9052a});
                kg8.e("SyncAlbumDirDataCorrector", "updateSyncAlbumDirEntry, updateEntry=" + aVar, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.e("SyncAlbumDirDataCorrector", "updateSyncAlbumDirEntry, updateDir failed! e=" + r3, null);
            }
        }
        return i;
    }
}
