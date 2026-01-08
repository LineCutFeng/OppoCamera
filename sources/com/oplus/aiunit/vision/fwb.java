package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalMediaDataHelper.kt */
@SourceDebugExtension({"SMAP\nLocalMediaDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/local/utils/LocalMediaDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,541:1\n1#2:542\n1855#3,2:543\n1855#3,2:545\n37#4,2:547\n37#4,2:549\n*S KotlinDebug\n*F\n+ 1 LocalMediaDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/local/utils/LocalMediaDataHelper\n*L\n200#1:543,2\n263#1:545,2\n278#1:547,2\n388#1:549,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fwb {

    /* compiled from: LocalMediaDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $forceReload;
        final /* synthetic */ List<fue> $paths;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<fue> list, boolean z) {
            super(0);
            this.$paths = list;
            this.$forceReload = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getLocalMediaItems] paths=" + this.$paths + " forceReload=" + this.$forceReload;
        }
    }

    public static ArrayList a(List list, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((fue) it.next()).b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            arrayList.add((qlc) linkedHashMap.get(Integer.valueOf(Integer.parseInt(str))));
        }
        return arrayList;
    }

    @JvmStatic
    public static final Cursor b(String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "projection");
        Intrinsics.checkNotNullParameter(str, "data");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = "_data = ?";
        aVar.h = new String[]{str};
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    @JvmStatic
    public static final Cursor c(String[] strArr, long j) {
        Intrinsics.checkNotNullParameter(strArr, "projection");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = "media_id = ?";
        aVar.h = new String[]{String.valueOf(j)};
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: com.oplus.aiunit.vision.qwb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.qwb] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.qwb d(com.oplus.aiunit.vision.fue r3, long r4) {
        /*
            java.lang.String[] r0 = com.oplus.aiunit.vision.qwb.h0()
            java.lang.String r1 = "getProjection(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = "projection"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.aiunit.vision.ebi$a r1 = new com.oplus.aiunit.vision.ebi$a
            r1.<init>()
            r2 = 0
            r1.f6623a = r2
            r1.b = r2
            r1.f = r0
            java.lang.String r0 = "_id = ?"
            r1.g = r0
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.h = r4
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93
            r4.<init>()
            r1.m = r4
            java.lang.Object r4 = com.oplus.aiunit.vision.qci.a(r1)
            android.database.Cursor r4 = (android.database.Cursor) r4
            r5 = 0
            java.lang.String r0 = "LocalMediaDataHelper"
            if (r4 == 0) goto L_0x006c
            java.io.Closeable r4 = (java.io.Closeable) r4
            r1 = r4
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: all -> 0x0065
            boolean r2 = r1.moveToFirst()     // Catch: all -> 0x0065
            if (r2 == 0) goto L_0x005a
            com.oplus.aiunit.vision.qwb r3 = com.oplus.aiunit.vision.qwb.j0(r3, r1)     // Catch: all -> 0x0065
            boolean r1 = r3.g0()     // Catch: all -> 0x0065
            if (r1 == 0) goto L_0x0054
            kotlin.io.CloseableKt.closeFinally(r4, r5)
            return r3
        L_0x0054:
            java.lang.String r1 = "getItemFromLocalMedia checkMediaType fail after loadOrUpdateItem"
            com.oplus.aiunit.vision.kg8.o(r0, r1, r5)     // Catch: all -> 0x0065
            goto L_0x0061
        L_0x005a:
            java.lang.String r3 = "getItemFromLocalMedia cursor is empty !"
            com.oplus.aiunit.vision.kg8.o(r0, r3, r5)     // Catch: all -> 0x0065
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0065
        L_0x0061:
            kotlin.io.CloseableKt.closeFinally(r4, r5)
            goto L_0x006d
        L_0x0065:
            r3 = move-exception
            throw r3     // Catch: all -> 0x0067
        L_0x0067:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r3)
            throw r5
        L_0x006c:
            r3 = r5
        L_0x006d:
            if (r3 != 0) goto L_0x0074
            java.lang.String r3 = "getItemFromLocalMedia cursor is null !"
            com.oplus.aiunit.vision.kg8.o(r0, r3, r5)
        L_0x0074:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fwb.d(com.oplus.aiunit.vision.fue, long):com.oplus.aiunit.vision.qwb");
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.qwb] */
    @JvmStatic
    public static final qwb e(fue fue, long j) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        String[] h0 = qwb.h0();
        int length = h0.length;
        String[] strArr = new String[length];
        System.arraycopy(h0, 0, strArr, 0, length);
        strArr[39] = "_id";
        strArr[40] = "date_recycled";
        aVar.f = strArr;
        aVar.g = "_id = ? AND " + m65.A(true);
        aVar.h = new String[]{String.valueOf(j)};
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        th = 0;
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.moveToFirst()) {
                    qwb j0 = qwb.j0(fue, cursor3);
                    if (j0.g0()) {
                        return j0;
                    }
                    kg8.o("LocalMediaDataHelper", "getRecycleItem checkMediaType fail after loadOrUpdateItem", th);
                } else {
                    kg8.o("LocalMediaDataHelper", "getRecycleItem cursor is empty !", th);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return th;
    }

    @JvmStatic
    public static final Cursor f(String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "projection");
        Intrinsics.checkNotNullParameter(str, "mediaIdList");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = lda.b("media_id IN ", str);
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    @JvmStatic
    public static final qlc g(Uri uri) {
        if (uri != null) {
            return h(j45.c(uri, null));
        }
        return null;
    }

    @JvmStatic
    public static final qlc h(fue fue) {
        return i(fue, false, false);
    }

    @JvmStatic
    public static final qlc i(fue fue, boolean z, boolean z2) {
        qwb qwb;
        if (fue == null) {
            return null;
        }
        synchronized (fue) {
            MediaObject g = j45.g(fue);
            if (!(g instanceof qwb)) {
                kg8.o("LocalMediaDataHelper", "getLocalMediaItem getMediaObject is null, path" + fue, null);
                return null;
            } else if (((qwb) g).j0 != 1 || z) {
                try {
                    String str = fue.b;
                    Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                    long parseLong = Long.parseLong(str);
                    if (z2) {
                        qwb = e(fue, parseLong);
                    } else {
                        qwb = d(fue, parseLong);
                    }
                    return qwb;
                } catch (Exception unused) {
                    kg8.o("LocalMediaDataHelper", "getLocalMediaItem id get fail, path:" + fue, null);
                    return null;
                }
            } else if (!((qwb) g).g0()) {
                kg8.o("LocalMediaDataHelper", "getLocalMediaItem checkMediaType fail after getMediaObject", null);
                return null;
            } else {
                return (qlc) g;
            }
        }
    }

    @JvmStatic
    @SuppressLint({HttpHeaders.RANGE})
    public static final List<qlc> j(List<fue> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "paths");
        kg8.i("LocalMediaDataHelper", new a(list, z), 2);
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        synchronized (list) {
            for (fue fue : list) {
                try {
                    String str = fue.b;
                    Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                    int parseInt = Integer.parseInt(str);
                    MediaObject g = j45.g(fue);
                    if (!(g instanceof qwb)) {
                        kg8.o("LocalMediaDataHelper", "getLocalMediaItems getMediaObject is null, path:" + fue, null);
                        linkedHashMap.put(Integer.valueOf(parseInt), null);
                        linkedHashMap2.put(Integer.valueOf(parseInt), fue);
                        arrayList.add(fue.b);
                    } else if (((qwb) g).j0 != 1 || z) {
                        linkedHashMap.put(Integer.valueOf(parseInt), null);
                        linkedHashMap2.put(Integer.valueOf(parseInt), fue);
                        arrayList.add(fue.b);
                    } else {
                        linkedHashMap.put(Integer.valueOf(parseInt), g);
                    }
                } catch (Exception unused) {
                    kg8.o("LocalMediaDataHelper", "getLocalMediaItems id get fail, path:" + fue, null);
                    return CollectionsKt.emptyList();
                }
            }
            if (arrayList.size() == 0) {
                kg8.e("LocalMediaDataHelper", "getLocalMediaItems queryGalleryIdList is empty", null);
                return a(list, linkedHashMap);
            }
            ewb ewb = new ewb(linkedHashMap2, linkedHashMap);
            Intrinsics.checkNotNullParameter(arrayList, "list");
            Intrinsics.checkNotNullParameter(ewb, "onBatch");
            new lz1(arrayList, 999, ewb).a();
            return a(list, linkedHashMap);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, com.oplus.aiunit.vision.fue] */
    @JvmStatic
    public static final fue k(String str) {
        fue fue;
        Intrinsics.checkNotNullParameter(str, "filePath");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id", "media_type"};
        aVar.g = "_data = ? ";
        aVar.h = new String[]{str};
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        th = 0;
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.moveToFirst()) {
                    long j = cursor3.getLong(0);
                    int i = cursor3.getInt(1);
                    if (i == 1) {
                        fue = uvb.q0.d(j);
                    } else if (i != 3) {
                        fue = th;
                    } else {
                        fue = lxb.n0.d(j);
                    }
                    return fue;
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return th;
    }

    @JvmStatic
    public static final long l(int i) {
        long j;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"sum(_size)"};
        aVar.g = bic.a("media_type = ", i);
        aVar.m = new t0c("sum(_size)");
        Long l = (Long) qci.a(aVar);
        if (l != null) {
            j = l.longValue() / 1024;
        } else {
            j = 0;
        }
        kg8.e("LocalMediaDataHelper", "[getTotalSizeByMediaType]  mediaType = " + i + ", size = " + j, null);
        return j;
    }

    @JvmStatic
    public static final boolean m() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"count(*)"};
        aVar.m = new gw4();
        Integer num = (Integer) aVar.b().a();
        Intrinsics.checkNotNull(num);
        if (num.intValue() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final qwb n(Uri uri) {
        Object obj;
        Unit unit;
        fue fue;
        Intrinsics.checkNotNullParameter(uri, "uri");
        long i = oc7.i(uri);
        if (i < 0) {
            kg8.K("LocalMediaDataHelper", "preLoadMediaItem, uri is not media type,so cannot parseId", null);
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            String[] h0 = qwb.h0();
            Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
            Cursor c = c(h0, i);
            if (c != null) {
                Cursor cursor = c;
                Cursor cursor2 = cursor;
                kg8.u("LocalMediaDataHelper", null, new gwb(cursor2), 2);
                if (cursor2.moveToFirst()) {
                    int i2 = cursor2.getInt(14);
                    int i3 = cursor2.getInt(0);
                    if (i2 == 1) {
                        fue = uvb.q0.c(i3);
                    } else {
                        fue = lxb.n0.c(i3);
                    }
                    qwb j0 = qwb.j0(fue, cursor2);
                    kg8.i("LocalMediaDataHelper", new hwb(j0), 2);
                    CloseableKt.closeFinally(cursor, null);
                    return j0;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("LocalMediaDataHelper", null, new iwb(i), 2);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.o("LocalMediaDataHelper", "preLoadMediaItem, Exception: ", r7);
        }
        return null;
    }

    @JvmStatic
    public static final qwb o(String str) {
        Object obj;
        Unit unit;
        fue fue;
        Intrinsics.checkNotNullParameter(str, "filePath");
        try {
            Result.Companion companion = Result.Companion;
            String[] h0 = qwb.h0();
            Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
            Cursor b = b(str, h0);
            if (b != null) {
                Cursor cursor = b;
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int i = cursor2.getInt(14);
                    int i2 = cursor2.getInt(0);
                    if (i == 1) {
                        fue = uvb.q0.c(i2);
                    } else {
                        fue = lxb.n0.c(i2);
                    }
                    qwb j0 = qwb.j0(fue, cursor2);
                    kg8.e("LocalMediaDataHelper", "preLoadMediaItem, mediaItem = " + j0, null);
                    CloseableKt.closeFinally(cursor, null);
                    return j0;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("LocalMediaDataHelper", "preLoadMediaItem, getItemCursor failed!!!, filePath = " + str + ", return null", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.o("LocalMediaDataHelper", "preLoadMediaItem, Exception: ", r7);
        }
        return null;
    }
}
