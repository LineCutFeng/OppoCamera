package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;

/* compiled from: AlbumSetSyncUtil.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSyncUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSyncUtil.kt\ncom/oplus/gallery/foundation/database/album/AlbumSetSyncUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,740:1\n1#2:741\n1855#3,2:742\n1855#3,2:744\n1855#3,2:746\n*S KotlinDebug\n*F\n+ 1 AlbumSetSyncUtil.kt\ncom/oplus/gallery/foundation/database/album/AlbumSetSyncUtilKt\n*L\n658#1:742,2\n670#1:744,2\n690#1:746,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dm0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3326a = LazyKt.lazy(k.INSTANCE);
    public static final Lazy b = LazyKt.lazy(h.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final Lazy d = LazyKt.lazy(i.INSTANCE);
    public static final Lazy e = LazyKt.lazy(g.INSTANCE);
    public static final Lazy f = LazyKt.lazy(e.INSTANCE);
    public static final Lazy g = LazyKt.lazy(f.INSTANCE);

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<Integer>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.n()));
            arrayList.add(Integer.valueOf(pr4.e()));
            return arrayList;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.foundation.database.album.entry.a $albumEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.foundation.database.album.entry.a aVar) {
            super(0);
            this.$albumEntry = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildAlbumContentValues: bucketId empty " + this.$albumEntry;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.foundation.database.album.entry.a $albumEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.oplus.gallery.foundation.database.album.entry.a aVar) {
            super(0);
            this.$albumEntry = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildAlbumContentValues: bucketPath empty " + this.$albumEntry;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $bucketIdsJson;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$bucketIdsJson = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("getBucketIds:;"), this.$bucketIdsJson, ';');
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<HashSet<Integer>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<Integer> invoke() {
            HashSet<Integer> hashSet = new HashSet<>();
            hashSet.add(Integer.valueOf(pr4.h()));
            hashSet.add(Integer.valueOf(pr4.o()));
            hashSet.add(Integer.valueOf(pr4.l()));
            hashSet.add(Integer.valueOf(pr4.q()));
            hashSet.add(Integer.valueOf(pr4.r()));
            hashSet.add(Integer.valueOf(pr4.g()));
            hashSet.add(Integer.valueOf(pr4.p()));
            hashSet.add(Integer.valueOf(pr4.j()));
            hashSet.add(Integer.valueOf(pr4.x()));
            hashSet.add(Integer.valueOf(pr4.m()));
            return hashSet;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<HashSet<Integer>> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<Integer> invoke() {
            HashSet<Integer> hashSet = new HashSet<>();
            hashSet.add(Integer.valueOf(pr4.u()));
            hashSet.add(Integer.valueOf(pr4.f()));
            hashSet.add(Integer.valueOf(pr4.s()));
            return hashSet;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<List<Integer>> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.h()));
            arrayList.add(Integer.valueOf(pr4.o()));
            arrayList.add(Integer.valueOf(pr4.l()));
            arrayList.add(Integer.valueOf(pr4.q()));
            arrayList.add(Integer.valueOf(pr4.r()));
            arrayList.add(Integer.valueOf(pr4.g()));
            arrayList.add(Integer.valueOf(pr4.p()));
            arrayList.add(Integer.valueOf(pr4.j()));
            arrayList.add(Integer.valueOf(pr4.x()));
            arrayList.add(Integer.valueOf(pr4.m()));
            arrayList.add(Integer.valueOf(pr4.s()));
            return arrayList;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<List<Integer>> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.a()));
            arrayList.add(Integer.valueOf(pr4.c()));
            arrayList.add(Integer.valueOf(pr4.b()));
            arrayList.add(Integer.valueOf(pr4.v()));
            arrayList.add(Integer.valueOf(pr4.k()));
            arrayList.add(Integer.valueOf(pr4.o()));
            return arrayList;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<List<Integer>> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.a()));
            arrayList.add(Integer.valueOf(pr4.c()));
            arrayList.add(Integer.valueOf(pr4.b()));
            arrayList.add(Integer.valueOf(pr4.v()));
            arrayList.add(Integer.valueOf(pr4.k()));
            return arrayList;
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveCShotAlbumMap  exception,";
        }
    }

    /* compiled from: AlbumSetSyncUtil.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<HandlerThread> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("AlbumSetSync");
        }
    }

    public static final ContentValues a(com.oplus.gallery.foundation.database.album.entry.a aVar, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(aVar, "albumEntry");
        ContentValues contentValues = new ContentValues();
        contentValues.put("album_id", Integer.valueOf(aVar.f13970a));
        contentValues.put("album_path", aVar.c);
        contentValues.put(GalleryOpenProvider.COLUMN_DISPLAY_NAME, aVar.b);
        contentValues.put("item_sort_type", Integer.valueOf(aVar.p));
        ArrayList arrayList = aVar.e;
        if (!arrayList.isEmpty()) {
            contentValues.put("bucket_ids", ydb.h(arrayList));
        } else if (z) {
            kg8.c("AlbumSetSyncUtil", 3, new b(aVar));
        }
        LinkedHashSet linkedHashSet = aVar.f;
        if (!linkedHashSet.isEmpty()) {
            contentValues.put("bucket_paths", ydb.h(linkedHashSet));
        } else if (z) {
            kg8.c("AlbumSetSyncUtil", 3, new c(aVar));
        }
        contentValues.put("total_count", Integer.valueOf(aVar.i));
        contentValues.put("trashed_count", Integer.valueOf(aVar.h));
        contentValues.put(Downloads.Impl.COLUMN_FLAGS, Integer.valueOf(aVar.d));
        contentValues.put("ordered_position", Integer.valueOf(aVar.j));
        contentValues.put("ordered_sub_position", Integer.valueOf(aVar.k));
        contentValues.put("date_taken", Long.valueOf(aVar.l));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(aVar.m));
        CoverItem coverItem = aVar.n;
        if (coverItem != null) {
            str = coverItem.buildCoverJsonArr();
        } else {
            str = null;
        }
        contentValues.put("cover_info", str);
        return contentValues;
    }

    public static final ContentValues b(com.oplus.gallery.foundation.database.album.entry.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, TrackHelper.KEY_ENTRY);
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_id", Integer.valueOf(bVar.f13971a));
        contentValues.put("bucket_path", bVar.c);
        contentValues.put(GalleryOpenProvider.COLUMN_COUNT, Integer.valueOf(bVar.g));
        contentValues.put("image", Integer.valueOf(bVar.h));
        contentValues.put("local_image", Integer.valueOf(bVar.i));
        contentValues.put("local_video", Integer.valueOf(bVar.j));
        contentValues.put("gif", Integer.valueOf(bVar.k));
        contentValues.put("jpeg", Integer.valueOf(bVar.l));
        contentValues.put("heif", Integer.valueOf(bVar.m));
        return contentValues;
    }

    public static final List<Integer> c(String str) {
        boolean z;
        Object obj;
        if (str == null) {
            return CollectionsKt.emptyList();
        }
        boolean z2 = true;
        if (StringsKt.trim((CharSequence) str).toString().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                z2 = false;
            }
            Unit unit = null;
            if (!z2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(Integer.valueOf(jSONArray.getInt(i2)));
                }
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.m("AlbumSetSyncUtil", 3, r1, new d(str));
        }
        return arrayList;
    }

    public static final LinkedHashMap d(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("album_id", Integer.valueOf(cursor.getColumnIndex("album_id")));
        linkedHashMap.put("cover_info", cm0.a(linkedHashMap, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, cm0.a(linkedHashMap, "date_taken", cm0.a(linkedHashMap, "ordered_sub_position", cm0.a(linkedHashMap, "ordered_position", cm0.a(linkedHashMap, Downloads.Impl.COLUMN_FLAGS, cm0.a(linkedHashMap, "trashed_count", cm0.a(linkedHashMap, "total_count", cm0.a(linkedHashMap, "item_sort_type", cm0.a(linkedHashMap, "bucket_paths", cm0.a(linkedHashMap, "bucket_ids", cm0.a(linkedHashMap, GalleryOpenProvider.COLUMN_DISPLAY_NAME, cm0.a(linkedHashMap, "album_path", Integer.valueOf(cursor.getColumnIndex("album_path")), cursor, GalleryOpenProvider.COLUMN_DISPLAY_NAME), cursor, "bucket_ids"), cursor, "bucket_paths"), cursor, "item_sort_type"), cursor, "total_count"), cursor, "trashed_count"), cursor, Downloads.Impl.COLUMN_FLAGS), cursor, "ordered_position"), cursor, "ordered_sub_position"), cursor, "date_taken"), cursor, GalleryOpenProvider.COLUMN_ITEM_MODIFIED), cursor, "cover_info"));
        return linkedHashMap;
    }

    public static final LinkedHashMap e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bucket_id", Integer.valueOf(cursor.getColumnIndex("bucket_id")));
        linkedHashMap.put("heif", cm0.a(linkedHashMap, "jpeg", cm0.a(linkedHashMap, "gif", cm0.a(linkedHashMap, "local_video", cm0.a(linkedHashMap, "local_image", cm0.a(linkedHashMap, "image", cm0.a(linkedHashMap, GalleryOpenProvider.COLUMN_COUNT, cm0.a(linkedHashMap, "bucket_path", Integer.valueOf(cursor.getColumnIndex("bucket_path")), cursor, GalleryOpenProvider.COLUMN_COUNT), cursor, "image"), cursor, "local_image"), cursor, "local_video"), cursor, "gif"), cursor, "jpeg"), cursor, "heif"));
        return linkedHashMap;
    }

    public static final String f(String str, String[] strArr) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(strArr, "cShotInAlbumDirPaths");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (String str3 : strArr) {
            if (str3 != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null)) {
                    str2 = str3;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str3;
                }
            }
        }
        return null;
    }

    public static final LinkedHashMap g(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("trashedCount", Integer.valueOf(cursor.getColumnIndex("trashedCount")));
        linkedHashMap.put("is_trashed", cm0.a(linkedHashMap, "datetaken", cm0.a(linkedHashMap, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, cm0.a(linkedHashMap, "_data", cm0.a(linkedHashMap, "_id", cm0.a(linkedHashMap, "heifCount", cm0.a(linkedHashMap, "jpegCount", cm0.a(linkedHashMap, "gifCount", cm0.a(linkedHashMap, "videoLocalCount", cm0.a(linkedHashMap, "imgLocalCount", cm0.a(linkedHashMap, "imgCount", cm0.a(linkedHashMap, "totalCount", Integer.valueOf(cursor.getColumnIndex("totalCount")), cursor, "imgCount"), cursor, "imgLocalCount"), cursor, "videoLocalCount"), cursor, "gifCount"), cursor, "jpegCount"), cursor, "heifCount"), cursor, "_id"), cursor, "_data"), cursor, GalleryOpenProvider.COLUMN_ITEM_MODIFIED), cursor, "datetaken"), cursor, "is_trashed"));
        return linkedHashMap;
    }

    public static final String h(CoverItem coverItem) {
        String m = com.oplus.gallery.standard_lib.file.utils.a.m(coverItem.getFilePath());
        Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
        return m;
    }

    public static final long i(CoverItem coverItem, int i2) {
        long j2;
        if (i2 == 1 || i2 == 2) {
            if (coverItem.getDateTakenInMs() <= 0) {
                j2 = coverItem.getDateModifiedInSec() * ((long) 1000);
            } else {
                j2 = coverItem.getDateTakenInMs();
            }
            return j2;
        } else if (i2 == 3 || i2 == 4) {
            return coverItem.getDateModifiedInSec();
        } else {
            kg8.G(5, "AlbumSetSyncUtil", "[getCoverOrderTime] itemSortType is error:" + i2);
            return 0;
        }
    }

    public static final String j(String str) {
        Intrinsics.checkNotNullParameter("bucket_ids", "column");
        Intrinsics.checkNotNullParameter(str, "inputArg");
        eu2.f3847a.getClass();
        return "EXISTS (SELECT 1 FROM JSON_EACH(bucket_ids) AS item WHERE item.value=" + str + ')';
    }

    public static final boolean k(String str) {
        Intrinsics.checkNotNullParameter(str, "rootPath");
        oj5 oj5 = oj5.i;
        if ((StringsKt__StringsJVMKt.equals(str, oj5.e(), true)) || (StringsKt__StringsJVMKt.equals(str, oj5.d(), true))) {
            return true;
        }
        return false;
    }

    public static final boolean l(long j2, long j3) {
        if (j2 <= 0 || (j2 & j3) != j3) {
            return false;
        }
        return true;
    }

    public static int m(int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (i2 == pr4.a() || i2 == pr4.i()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 != pr4.k()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i2 != pr4.b()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            return 2;
        }
        if (i2 == pr4.h() || i2 == pr4.o()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4 && i2 != pr4.l()) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 && i2 != pr4.q()) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z6 && i2 != pr4.r()) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!z7 && i2 != pr4.g()) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (!z8 && i2 != pr4.p()) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9 && i2 != pr4.j()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && i2 != pr4.x()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11 || i2 == pr4.m()) {
            z12 = true;
        }
        if (z12) {
            return 34;
        }
        if (i2 == pr4.s()) {
            return 258;
        }
        return 1;
    }

    public static final void n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(arrayList, "newNormalAlbums");
        Intrinsics.checkNotNullParameter(arrayList2, "outTopOrderedAlbums");
        Intrinsics.checkNotNullParameter(arrayList3, "outBottomOrderedAlbums");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            lazy = b;
            lazy2 = c;
            boolean z = false;
            if (!hasNext) {
                break;
            }
            com.oplus.gallery.foundation.database.album.entry.a aVar = (com.oplus.gallery.foundation.database.album.entry.a) it.next();
            boolean contains = ((List) lazy2.getValue()).contains(Integer.valueOf(aVar.f13970a));
            int i2 = aVar.f13970a;
            if (contains) {
                linkedHashMap.put(Integer.valueOf(i2), aVar);
            } else if (i2 == pr4.o()) {
                arrayList3.add(aVar);
            } else if (((List) lazy.getValue()).contains(Integer.valueOf(i2))) {
                arrayList4.add(aVar);
            } else {
                String str = aVar.c;
                if (str != null && (StringsKt.startsWith(str, oj5.k.c(), true) || StringsKt.startsWith(str, oj5.l.c(), true))) {
                    z = true;
                }
                if (z) {
                    arrayList2.add(aVar);
                } else {
                    arrayList3.add(aVar);
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            ArrayList arrayList5 = new ArrayList();
            for (Number number : (List) lazy2.getValue()) {
                com.oplus.gallery.foundation.database.album.entry.a aVar2 = (com.oplus.gallery.foundation.database.album.entry.a) linkedHashMap.get(Integer.valueOf(number.intValue()));
                if (aVar2 != null) {
                    arrayList5.add(aVar2);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(arrayList5);
            } else {
                arrayList2.addAll(0, arrayList5);
            }
        }
        if (!arrayList4.isEmpty()) {
            Intrinsics.checkNotNullParameter(arrayList4, "shortcutAlbums");
            ArrayList arrayList6 = new ArrayList(arrayList4.size());
            Iterator it2 = ((List) lazy.getValue()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    arrayList4.removeIf(new iv8(new hm0(((Number) it2.next()).intValue(), arrayList6), 3));
                    if (arrayList4.isEmpty()) {
                        break;
                    }
                } else if (!arrayList4.isEmpty()) {
                    kg8.s("AlbumSetSyncUtil", 3, null, new im0(arrayList4), 4);
                }
            }
            arrayList2.addAll(0, arrayList6);
        }
    }

    @WorkerThread
    public static final void o(boolean z) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, "albumCacheSync", "interruptAlbumsSync", z);
    }

    @WorkerThread
    public static final void p(Map<Integer, CShotAlbum> map) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(map, "cShotMap");
        try {
            Result.Companion companion = Result.Companion;
            String h2 = ydb.h(map);
            Unit unit = null;
            Context context = null;
            unit = null;
            if (h2 != null) {
                Intrinsics.checkNotNull(h2);
                if (h2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    h2 = null;
                }
                if (h2 != null) {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    r8j.l(context, "CShotCacheSPName", "cshotCache", h2);
                    unit = Unit.INSTANCE;
                }
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.m("AlbumSetSyncUtil", 3, r3, j.INSTANCE);
        }
    }

    public static final boolean q(CoverItem coverItem, CoverItem coverItem2, int i2, int i3) {
        boolean z;
        Intrinsics.checkNotNullParameter(coverItem, "<this>");
        if (coverItem.isCustom()) {
            return false;
        }
        if (i2 <= 0) {
            if (i3 != pr4.a()) {
                if (i3 == pr4.c() || i3 == pr4.k()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || !(!h01.f())) {
                    i2 = 2;
                }
            }
            i2 = 4;
        }
        if (coverItem2 == null) {
            return false;
        }
        switch (i2) {
            case 1:
            case 3:
                int i4 = (i(coverItem, i2) > i(coverItem2, i2) ? 1 : (i(coverItem, i2) == i(coverItem2, i2) ? 0 : -1));
                if (i4 <= 0 && (i4 != 0 || coverItem.getId() <= coverItem2.getId())) {
                    return false;
                }
                break;
            case 2:
            case 4:
                int i5 = (i(coverItem, i2) > i(coverItem2, i2) ? 1 : (i(coverItem, i2) == i(coverItem2, i2) ? 0 : -1));
                if (i5 >= 0 && (i5 != 0 || coverItem.getId() >= coverItem2.getId())) {
                    return false;
                }
                break;
            case 5:
                if (h(coverItem).compareTo(h(coverItem2)) <= 0) {
                    return false;
                }
                break;
            case 6:
                if (h(coverItem).compareTo(h(coverItem2)) >= 0) {
                    return false;
                }
                break;
            default:
                return false;
        }
        return true;
    }

    public static final void r(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, SmartOpenProvider.TABLE_ALL_RECOMMEND_ALBUMS);
        if (arrayList.size() <= 1) {
            kg8.c("AlbumSetSyncUtil", 3, new jm0(arrayList));
            return;
        }
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.foundation.database.album.entry.a aVar = (com.oplus.gallery.foundation.database.album.entry.a) it.next();
            CoverItem coverItem = aVar.n;
            if (coverItem != null) {
                hashMap.put(aVar, coverItem);
            }
        }
        Collections.sort(arrayList, new Comparator(hashMap) { // from class: com.oplus.aiunit.vision.bm0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Map f2425a;

            {
                this.f2425a = r1;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Map map = this.f2425a;
                Intrinsics.checkNotNullParameter(map, "$coverMap");
                CoverItem coverItem2 = (CoverItem) map.get((a) obj);
                CoverItem coverItem3 = (CoverItem) map.get((a) obj2);
                if (Intrinsics.areEqual(coverItem2, coverItem3)) {
                    return 0;
                }
                if (coverItem2 == null) {
                    return 1;
                }
                if (coverItem3 == null) {
                    return -1;
                }
                return Intrinsics.compare(CoverItem.getCoverTime$default(coverItem3, 0, 1, null), CoverItem.getCoverTime$default(coverItem2, 0, 1, null));
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (q(r12, r0, r11.p, r11.f13970a) == true) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void s(com.oplus.aiunit.vision.cge r11, com.oplus.aiunit.vision.y6j r12) {
        /*
            java.lang.String r0 = "album"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "newRowMediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = r12.d
            if (r0 != 0) goto L_0x003a
            boolean r0 = r12.h
            if (r0 == 0) goto L_0x0013
            goto L_0x003a
        L_0x0013:
            com.oplus.gallery.foundation.database.album.entry.CoverItem r0 = new com.oplus.gallery.foundation.database.album.entry.CoverItem
            int r2 = r12.q
            java.lang.String r3 = r12.f12431a
            long r4 = r12.n
            long r6 = r12.m
            r8 = 0
            r9 = 16
            r10 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r6, r8, r9, r10)
            com.oplus.gallery.foundation.database.album.entry.CoverItem r12 = r11.n
            if (r12 == 0) goto L_0x0035
            int r1 = r11.p
            int r2 = r11.f13970a
            boolean r12 = q(r12, r0, r1, r2)
            r1 = 1
            if (r12 != r1) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            if (r1 == 0) goto L_0x003a
            r11.n = r0
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dm0.s(com.oplus.aiunit.vision.cge, com.oplus.aiunit.vision.y6j):void");
    }
}
