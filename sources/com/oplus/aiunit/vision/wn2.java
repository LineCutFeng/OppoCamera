package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotDataHelper.kt */
@SourceDebugExtension({"SMAP\nCShotDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/cshot/CShotDataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1855#2,2:210\n1#3:212\n*S KotlinDebug\n*F\n+ 1 CShotDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/cshot/CShotDataHelper\n*L\n153#1:210,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wn2 {

    /* renamed from: a  reason: collision with root package name */
    public static final wn2 f11773a = new wn2();

    /* compiled from: CShotDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f11774a;
        public final int b;
        public final String c;
        public final long d;
        public final int e;
        public final int f;

        public a(long j, String str, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.f11774a = i;
            this.b = i2;
            this.c = str;
            this.d = j;
            this.e = i3;
            this.f = i4;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f11774a == (aVar = (a) obj).f11774a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f) + l65.a(this.e, u8b.a(this.d, nl.b(this.c, l65.a(this.b, Integer.hashCode(this.f11774a) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CShotEntry(galleryId=");
            sb.append(this.f11774a);
            sb.append(", mediaId=");
            sb.append(this.b);
            sb.append(", filePath=");
            sb.append(this.c);
            sb.append(", cshotId=");
            sb.append(this.d);
            sb.append(", width=");
            sb.append(this.e);
            sb.append(", height=");
            return kj1.a(sb, this.f, ')');
        }
    }

    /* compiled from: CShotDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f11775a;
        public final String b;

        public b(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.f11775a = z;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f11775a == (bVar = (b) obj).f11775a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Boolean.hashCode(this.f11775a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CShotInfo(isFavorite=");
            sb.append(this.f11775a);
            sb.append(", filePath=");
            return q15.a(sb, this.b, ')');
        }
    }

    public static final int a(wn2 wn2, List list, List list2, List list3) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            String str = aVar.c;
            int i2 = aVar.e;
            int i3 = aVar.f;
            long j = aVar.d;
            boolean e = rr2.e(i2, i3, j, str);
            int i4 = aVar.f11774a;
            if (e) {
                i++;
                list2.remove(Integer.valueOf(i4));
            } else if (m65.I(j) && !list3.contains(Long.valueOf(j))) {
                list3.add(Long.valueOf(j));
                list2.remove(Integer.valueOf(i4));
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0097, code lost:
        r0 = (com.oplus.aiunit.vision.wn2.a) r0.get(0);
        r2 = r0.c;
        r3 = r0.d;
        r6 = r0.e;
        r0 = r0.f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a9, code lost:
        if (com.oplus.aiunit.vision.m65.I(r3) == false) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00af, code lost:
        if (com.oplus.aiunit.vision.rr2.e(r6, r0, r3, r2) == false) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b1, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b9, code lost:
        r3 = com.oplus.aiunit.vision.kr7.a(r6, r0, r3, r2);
     */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int b(com.oplus.aiunit.vision.fue r11) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.gallery.business_lib.model.data.base.MediaObject r0 = com.oplus.aiunit.vision.j45.g(r11)
            r1 = 0
            if (r0 == 0) goto L_0x0012
            java.lang.String r2 = r0.g()
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            java.lang.Class<com.oplus.aiunit.vision.uvb> r3 = com.oplus.aiunit.vision.uvb.class
            java.lang.String r3 = r3.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r3 = 0
            if (r2 != 0) goto L_0x0021
            return r3
        L_0x0021:
            java.lang.String r2 = "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.LocalImage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            com.oplus.aiunit.vision.uvb r0 = (com.oplus.aiunit.vision.uvb) r0
            java.lang.String r2 = r0.j
            r4 = 1
            if (r2 == 0) goto L_0x0037
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r2 = r3
            goto L_0x0038
        L_0x0037:
            r2 = r4
        L_0x0038:
            r5 = 2
            com.oplus.aiunit.vision.wn2 r6 = com.oplus.aiunit.vision.wn2.f11773a
            if (r2 != 0) goto L_0x0063
            long r7 = r0.V
            r9 = -1
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x0046
            goto L_0x0063
        L_0x0046:
            java.lang.String r11 = r0.j
            int r1 = r0.x
            int r0 = r0.y
            r6.getClass()
            boolean r2 = com.oplus.aiunit.vision.m65.I(r7)
            if (r2 == 0) goto L_0x005d
            boolean r2 = com.oplus.aiunit.vision.rr2.e(r1, r0, r7, r11)
            if (r2 == 0) goto L_0x005d
            goto L_0x00cb
        L_0x005d:
            int r5 = com.oplus.aiunit.vision.kr7.a(r1, r0, r7, r11)
            goto L_0x00cb
        L_0x0063:
            java.lang.String r11 = r11.b
            java.lang.String r0 = "getSuffix(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            int r11 = java.lang.Integer.parseInt(r11)
            r6.getClass()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.util.List r11 = kotlin.collections.CollectionsKt.listOf(r11)
            android.database.Cursor r11 = g(r11)
            if (r11 == 0) goto L_0x00ca
            java.io.Closeable r11 = (java.io.Closeable) r11
            r0 = r11
            android.database.Cursor r0 = (android.database.Cursor) r0     // Catch: all -> 0x00b3
            java.util.List r0 = d(r0)     // Catch: all -> 0x00b3
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: all -> 0x00b3
            if (r2 == 0) goto L_0x0095
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x00b3
            if (r2 == 0) goto L_0x0094
            goto L_0x0095
        L_0x0094:
            r4 = r3
        L_0x0095:
            if (r4 != 0) goto L_0x00be
            java.lang.Object r0 = r0.get(r3)     // Catch: all -> 0x00b3
            com.oplus.aiunit.vision.wn2$a r0 = (com.oplus.aiunit.vision.wn2.a) r0     // Catch: all -> 0x00b3
            java.lang.String r2 = r0.c     // Catch: all -> 0x00b3
            long r3 = r0.d     // Catch: all -> 0x00b3
            int r6 = r0.e     // Catch: all -> 0x00b3
            int r0 = r0.f     // Catch: all -> 0x00b3
            boolean r7 = com.oplus.aiunit.vision.m65.I(r3)     // Catch: all -> 0x00b3
            if (r7 == 0) goto L_0x00b5
            boolean r7 = com.oplus.aiunit.vision.rr2.e(r6, r0, r3, r2)     // Catch: all -> 0x00b3
            if (r7 == 0) goto L_0x00b5
            r3 = r5
            goto L_0x00ba
        L_0x00b3:
            r0 = move-exception
            goto L_0x00c4
        L_0x00b5:
            int r0 = com.oplus.aiunit.vision.kr7.a(r6, r0, r3, r2)     // Catch: all -> 0x00b3
            r3 = r0
        L_0x00ba:
            kotlin.io.CloseableKt.closeFinally(r11, r1)
            goto L_0x00ca
        L_0x00be:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00b3
            kotlin.io.CloseableKt.closeFinally(r11, r1)
            goto L_0x00ca
        L_0x00c4:
            throw r0     // Catch: all -> 0x00c5
        L_0x00c5:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r11, r0)
            throw r1
        L_0x00ca:
            r5 = r3
        L_0x00cb:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wn2.b(com.oplus.aiunit.vision.fue):int");
    }

    public static int c(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        Intrinsics.checkNotNullParameter(arrayList2, "cshotIds");
        Ref.IntRef intRef = new Ref.IntRef();
        xn2 xn2 = new xn2(intRef, arrayList, arrayList2);
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(xn2, "onBatch");
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(xn2, "onBatch");
        new lz1(arrayList, 999, xn2).a();
        return intRef.element;
    }

    public static List d(Cursor cursor) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor.getCount() > 0) {
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("cshot_id");
            int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex4 = cursor.getColumnIndex("_data");
            int columnIndex5 = cursor.getColumnIndex("width");
            int columnIndex6 = cursor.getColumnIndex("height");
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                int i = cursor.getInt(columnIndex);
                int i2 = cursor.getInt(columnIndex3);
                String string = cursor.getString(columnIndex4);
                long j = cursor.getLong(columnIndex2);
                int i3 = cursor.getInt(columnIndex5);
                int i4 = cursor.getInt(columnIndex6);
                Intrinsics.checkNotNull(string);
                arrayList.add(new a(j, string, i, i2, i3, i4));
            }
            return arrayList;
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.K("CShotDataHelper", "getCshotEntriesFromCursor, failed! thr: ", r0);
        }
        return CollectionsKt.emptyList();
    }

    public static b e(int i) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            boolean z = false;
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.m = new e93();
            aVar.f = new String[]{"is_favorite", "_data"};
            aVar.g = "media_id  = ? ";
            aVar.h = new String[]{String.valueOf(i)};
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    if (cursor3.getInt(cursor3.getColumnIndexOrThrow("is_favorite")) == 1) {
                        z = true;
                    }
                    String string = cursor3.getString(cursor3.getColumnIndexOrThrow("_data"));
                    if (string != null) {
                        Intrinsics.checkNotNull(string);
                        b bVar = new b(z, string);
                        CloseableKt.closeFinally(cursor2, null);
                        return bVar;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.K("CShotDataHelper", "getInfoForReleaseCShot: cursor = null", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            jq.a("getInfoForReleaseCShot, ", r8, "CShotDataHelper", null);
        }
        return null;
    }

    @JvmStatic
    public static final int f(long j, boolean z) {
        if (!m65.I(j)) {
            return 0;
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"count(*)"};
        aVar.g = "cshot_id = ?  AND " + m65.A(z);
        aVar.h = new String[]{String.valueOf(j)};
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    public static Cursor g(List list) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id", "cshot_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "width", "height"};
        aVar.g = m65.G(list.size(), "_id");
        aVar.h = m65.C(list);
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }
}
