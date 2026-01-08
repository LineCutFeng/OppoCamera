package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SafeBoxDataHelper.kt */
@SourceDebugExtension({"SMAP\nSafeBoxDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeBoxDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/safebox/SafeBoxDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
/* loaded from: classes8.dex */
public final class l9j {

    /* renamed from: a  reason: collision with root package name */
    public static final l9j f6673a = new l9j();

    /* compiled from: SafeBoxDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f6674a;
        public int[] b;
        public int c;
        public final Map<String, Integer> d;
        public final List<Integer> e;

        public a() {
            this(0);
        }

        public final a a() {
            List mutableList = CollectionsKt.toMutableList((Collection) this.f6674a);
            int[] iArr = this.b;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            return new a(mutableList, copyOf, this.c, MapsKt.toMutableMap(this.d), CollectionsKt.toMutableList((Collection) this.e));
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(a.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.safebox.SafeBoxDataHelper.SafeBoxTaskInfo");
            a aVar = (a) obj;
            if (this.c != aVar.c || !Arrays.equals(this.b, aVar.b)) {
                return false;
            }
            List<String> list = this.f6674a;
            if (list.size() != aVar.f6674a.size() || !Intrinsics.areEqual(list, aVar.f6674a)) {
                return false;
            }
            Map<String, Integer> map = this.d;
            if (map.size() != aVar.d.size() || !Intrinsics.areEqual(map, aVar.d)) {
                return false;
            }
            List<Integer> list2 = this.e;
            if (list2.size() == aVar.e.size() && Intrinsics.areEqual(list2, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = ra3.a(this.f6674a, this.c * 31, 31);
            int hashCode = this.d.hashCode();
            return this.e.hashCode() + ((hashCode + ((Arrays.hashCode(this.b) + a2) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SafeBoxTaskInfo(filePathList=");
            sb.append(this.f6674a);
            sb.append(", imageTypes=");
            dl2.b(this.b, sb, ", allFilterCount=");
            sb.append(this.c);
            sb.append(", filePathTypeMap=");
            sb.append(this.d);
            sb.append(", galleryIds=");
            return irl.a(sb, this.e, ')');
        }

        public a(List<String> list, int[] iArr, int i, Map<String, Integer> map, List<Integer> list2) {
            Intrinsics.checkNotNullParameter(list, "filePathList");
            Intrinsics.checkNotNullParameter(iArr, "imageTypes");
            Intrinsics.checkNotNullParameter(map, "filePathTypeMap");
            Intrinsics.checkNotNullParameter(list2, "galleryIds");
            this.f6674a = list;
            this.b = iArr;
            this.c = i;
            this.d = map;
            this.e = list2;
        }

        public /* synthetic */ a(int i) {
            this(new ArrayList(), new int[0], 0, new LinkedHashMap(), new ArrayList());
        }
    }

    /* compiled from: SafeBoxDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<List<? extends Integer>, List<? extends Integer>> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke(List<? extends Integer> list) {
            return invoke((List<Integer>) list);
        }

        public final List<Integer> invoke(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "batchIds");
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.e.put("no-notify", "1");
            aVar.f = m65.G(list.size(), "_id");
            aVar.g = m65.C(list);
            Integer a2 = new ld5(aVar).a();
            kg8.e("SafeBoxDataHelper", "deleteDBRecordInLocalMedia, delete count = " + a2, null);
            return CollectionsKt.emptyList();
        }
    }

    public static final Cursor a(l9j l9j, List list) {
        l9j.getClass();
        String[] strArr = {"_data", GalleryOpenProvider.COLUMN_MEDIA_ID, "media_type", "width", "height", "cshot_id"};
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = m65.G(list.size(), "_id");
        aVar.h = m65.C(list);
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    public static final void b(l9j l9j, Cursor cursor, a aVar) {
        boolean z;
        if (cursor.getCount() > 0) {
            int columnIndex = cursor.getColumnIndex("_data");
            int columnIndex2 = cursor.getColumnIndex("media_type");
            int columnIndex3 = cursor.getColumnIndex("width");
            int columnIndex4 = cursor.getColumnIndex("height");
            int columnIndex5 = cursor.getColumnIndex("cshot_id");
            while (cursor.moveToNext()) {
                String b2 = tad.b(cursor.getString(columnIndex));
                if (kr7.a(cursor.getInt(columnIndex3), cursor.getInt(columnIndex4), cursor.getLong(columnIndex5), b2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    aVar.c++;
                } else if (b2 != null) {
                    aVar.f6674a.add(b2);
                    aVar.d.put(b2, Integer.valueOf(cursor.getInt(columnIndex2)));
                }
            }
        }
    }

    public static void c(List list) {
        Intrinsics.checkNotNullParameter(list, "galleryIds");
        b bVar = b.INSTANCE;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bVar, "onBatch");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bVar, "onBatch");
        new lz1(list, 999, bVar).a();
        if (!list.isEmpty()) {
            u7n.b(null, 0, 0);
        }
    }

    public static void d(List list) {
        ArrayList a2 = k90.a(list, "filePathList");
        a2.addAll(list);
        c cVar = c.INSTANCE;
        Intrinsics.checkNotNullParameter(a2, "list");
        Intrinsics.checkNotNullParameter(cVar, "onBatch");
        new lz1(a2, 200, cVar).a();
    }

    public static void e(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList2.isEmpty()) {
            try {
                o9j o9j = new o9j(arrayList);
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(o9j, "onBatch");
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(o9j, "onBatch");
                new lz1(arrayList2, 999, o9j).a();
            } catch (Exception e) {
                kg8.l("SafeBoxDataHelper", 3, "retrieveMediaIdsFromCShotIds, e = ", e);
            }
            kg8.b("SafeBoxDataHelper", 3, "retrieveMediaIdsFromCShotIds, after add media id from cshotId, ids size = " + arrayList.size());
        }
    }

    public static void f(ArrayList arrayList, a aVar) {
        int i;
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        Intrinsics.checkNotNullParameter(aVar, "safeBoxTaskInfo");
        f6673a.getClass();
        ArrayList arrayList2 = new ArrayList();
        wn2.f11773a.getClass();
        aVar.c = wn2.c(arrayList, arrayList2);
        e(arrayList, arrayList2);
        List<Integer> list = aVar.e;
        list.addAll(arrayList);
        m9j m9j = new m9j(aVar);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(m9j, "onBatch");
        new lz1(list, 50, m9j).a();
        StringBuilder sb = new StringBuilder("getFilePathFromMediaIds, allFilterCount = ");
        sb.append(aVar);
        zr2.e(sb, ".allFilterCount", "SafeBoxDataHelper", null);
        List<String> list2 = aVar.f6674a;
        int size = list2.size();
        int[] iArr = new int[size];
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        aVar.b = iArr;
        for (int i2 = 0; i2 < size; i2++) {
            int[] iArr2 = aVar.b;
            Integer num = aVar.d.get(list2.get(i2));
            if (num != null && num.intValue() == 3) {
                i = 1;
            } else {
                i = 2;
            }
            iArr2[i2] = i;
        }
    }

    /* compiled from: SafeBoxDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final List<String> invoke(List<String> list) {
            Object obj;
            Intrinsics.checkNotNullParameter(list, "batchFilePaths");
            Intrinsics.checkNotNullParameter(list, "filePaths");
            List<String> list2 = list;
            if (list2.isEmpty()) {
                kg8.K("LabelDataHelper", "deleteLabelImageByMediaIdList, filePaths is empty!", null);
            } else {
                try {
                    xhb xhb = xhb.INSTANCE;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(xhb, "onBatch");
                    new lz1(list, 999, xhb).a();
                    u7n.b(null, 10, 0);
                } catch (Exception e) {
                    kg8.o("LabelDataHelper", "deleteLabelImageByMediaIdList, e = ", e);
                }
            }
            Intrinsics.checkNotNullParameter(list, "filePaths");
            if (list2.isEmpty()) {
                kg8.K("FaceDataHelper", "deleteFaceImageByMediaIdList, filePaths is empty!", null);
            } else {
                try {
                    kn7 kn7 = kn7.INSTANCE;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(kn7, "onBatch");
                    new lz1(list, 999, kn7).a();
                    u7n.b(null, 6, 0);
                } catch (Exception e2) {
                    kg8.K("FaceDataHelper", "deleteFaceImageByMediaIdList, e = ", e2);
                }
            }
            uwj.f11008a.getClass();
            Intrinsics.checkNotNullParameter(list, "filePaths");
            if (list.isEmpty()) {
                kg8.K("SeniorMediaDBOperation", "deleteSeniorMediaByFilePathList, filePaths is empty!", null);
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    vwj vwj = vwj.INSTANCE;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(vwj, "onBatch");
                    new lz1(list, 400, vwj).a();
                    u7n.b(null, 24, 0);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r9 = Result.m102exceptionOrNullimpl(obj);
                if (r9 != null) {
                    kg8.K("SeniorMediaDBOperation", "deleteSeniorMediaByFilePathList, e =", r9);
                }
            }
            return CollectionsKt.emptyList();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
            return invoke((List<String>) list);
        }
    }
}
