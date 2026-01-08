package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PersonPetGroupDataHelper.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/utils/PersonPetGroupDataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,498:1\n1855#2,2:499\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/utils/PersonPetGroupDataHelper\n*L\n459#1:499,2\n*E\n"})
/* loaded from: classes8.dex */
public final class u1f {

    /* renamed from: a  reason: collision with root package name */
    public static final u1f f10616a = new u1f();

    /* compiled from: PersonPetGroupDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10617a;
        public final long b;
        public final fue c;
        public f2f d = null;

        public a(int i, long j, fue fue) {
            Intrinsics.checkNotNullParameter(fue, "path");
            this.f10617a = i;
            this.b = j;
            this.c = fue;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f10617a == (aVar = (a) obj).f10617a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.c.hashCode() + u8b.a(this.b, Integer.hashCode(this.f10617a) * 31, 31)) * 31;
            f2f f2f = this.d;
            if (f2f == null) {
                i = 0;
            } else {
                i = f2f.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "PersonPetGroupDetailEntry(cursorPosition=" + this.f10617a + ", mediaId=" + this.b + ", path=" + this.c + ", item=" + this.d + ')';
        }
    }

    /* compiled from: PersonPetGroupDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long f10618a;
        public final String b;
        public final List<String> c;
        public final List<String> d;
        public final int e;
        public final int f;
        public final int g;

        public b(long j, String str, List<String> list, List<String> list2, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(list, "personNames");
            Intrinsics.checkNotNullParameter(list2, "petNames");
            this.f10618a = j;
            this.b = str;
            this.c = list;
            this.d = list2;
            this.e = i;
            this.f = i2;
            this.g = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f10618a == bVar.f10618a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Long.hashCode(this.f10618a) * 31;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, ra3.a(this.d, ra3.a(this.c, (hashCode + i) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PersonPetGroupEntry(groupId=");
            sb.append(this.f10618a);
            sb.append(", groupName=");
            sb.append(this.b);
            sb.append(", personNames=");
            sb.append(this.c);
            sb.append(", petNames=");
            sb.append(this.d);
            sb.append(", count=");
            sb.append(this.e);
            sb.append(", imageCount=");
            sb.append(this.f);
            sb.append(", videoCount=");
            return kj1.a(sb, this.g, ')');
        }
    }

    public static List a(String str, Map map) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || map.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) {
            arrayList.add(map.get(Integer.valueOf(Integer.parseInt(str2))));
        }
        return arrayList;
    }

    public static Cursor b(ArrayList arrayList) {
        StringJoiner stringJoiner = new StringJoiner(",");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wmc wmc = (wmc) it.next();
            if (wmc instanceof n0f) {
                stringJoiner.add(String.valueOf(((n0f) wmc).C));
            }
        }
        String[] strArr = f2f.z0;
        StringJoiner stringJoiner2 = new StringJoiner(",");
        for (int i = 0; i < 14; i++) {
            stringJoiner2.add(strArr[i]);
        }
        String str = " SELECT " + stringJoiner2 + ", MAX ( CASE  WHEN is_chosen = 1  THEN 100 WHEN is_default_cover = 1  THEN 10 ELSE 0 END + score) FROM person_pet_group_detail_view WHERE merge_group_id IN (" + stringJoiner + ") GROUP BY merge_group_id";
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = str;
        aVar.h = new e93();
        return (Cursor) j35.b.d(new gfi(aVar));
    }

    @JvmStatic
    public static final String c(boolean z, boolean z2) {
        String str;
        String str2 = " DESC ";
        if (z) {
            str = " ASC ";
        } else {
            str = str2;
        }
        if (z2) {
            if (!Intrinsics.areEqual(str, " ASC ")) {
                str2 = " ASC ";
            }
            str = str2;
        }
        return k03.b("person_pet_group_detail_view.datetaken", str, ",local_id", str);
    }

    @JvmStatic
    public static final ArrayList d(Map map, Map map2) {
        Object obj;
        Intrinsics.checkNotNullParameter(map, "personNameMap");
        Intrinsics.checkNotNullParameter(map2, "petNameMap");
        String[] strArr = {"merge_group_id", "merge_group_name", "person_group_ids", "pet_group_ids", "num_all_faces", "num_image_faces", "num_video_faces"};
        ArrayList arrayList = new ArrayList();
        u1f u1f = f10616a;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 46;
            aVar.f = strArr;
            aVar.g = "person_group_ids IS NOT NULL AND person_group_ids IS NOT '' OR pet_group_ids IS NOT NULL AND pet_group_ids IS NOT ''";
            aVar.k = "merge_group_create_date DESC ,merge_group_name IS NOT NULL AND merge_group_name IS NOT '' DESC ,num_all_faces DESC ,merge_group_id ASC ";
            aVar.m = new e93();
            Closeable closeable = (Closeable) new ebi(aVar).a();
            u1f.getClass();
            e((Cursor) closeable, arrayList, map, map2);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s("PersonPetGroupDataHelper", 3, null, c2f.INSTANCE, 4);
        }
        return arrayList;
    }

    public static void e(Cursor cursor, ArrayList arrayList, Map map, Map map2) {
        if (cursor != null && cursor.getCount() > 0) {
            int columnIndex = cursor.getColumnIndex("merge_group_id");
            int columnIndex2 = cursor.getColumnIndex("merge_group_name");
            int columnIndex3 = cursor.getColumnIndex("person_group_ids");
            int columnIndex4 = cursor.getColumnIndex("pet_group_ids");
            int columnIndex5 = cursor.getColumnIndex("num_all_faces");
            int columnIndex6 = cursor.getColumnIndex("num_image_faces");
            int columnIndex7 = cursor.getColumnIndex("num_video_faces");
            while (cursor.moveToNext()) {
                arrayList.add(new b(cursor.getLong(columnIndex), cursor.getString(columnIndex2), a(cursor.getString(columnIndex3), map), a(cursor.getString(columnIndex4), map2), cursor.getInt(columnIndex5), cursor.getInt(columnIndex6), cursor.getInt(columnIndex7)));
            }
        }
    }

    @JvmStatic
    public static final LinkedHashMap f(int i) {
        Object obj;
        Unit unit;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = i;
            aVar.f = new String[]{"DISTINCT group_id", "group_name"};
            aVar.g = "group_name IS NOT NULL AND group_name IS NOT '' AND group_id < 1073741823 AND group_id >= 3";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    CloseableKt.closeFinally(cursor2, null);
                    return linkedHashMap;
                }
                int columnIndex = cursor3.getColumnIndex("group_id");
                int columnIndex2 = cursor3.getColumnIndex("group_name");
                while (cursor3.moveToNext()) {
                    int i2 = cursor3.getInt(columnIndex);
                    String string = cursor3.getString(columnIndex2);
                    Integer valueOf = Integer.valueOf(i2);
                    Intrinsics.checkNotNull(string);
                    linkedHashMap.put(valueOf, string);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s("PersonPetGroupDataHelper", 3, null, new d2f(r7), 4);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final Cursor g(int i, int i2, String str, String str2, boolean z, String[] strArr) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(strArr, "projection");
        Intrinsics.checkNotNullParameter(str, "where");
        Intrinsics.checkNotNullParameter(str2, "order");
        try {
            Result.Companion companion = Result.Companion;
            String sb = m65.P(null, strArr).toString();
            Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
            if (z) {
                i4 = -1;
                i3 = -1;
            } else {
                i4 = i;
                i3 = i2;
            }
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = m65.t(sb, new Pair("person_pet_group_detail_view", "local_media"), new Pair(GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID), str, "person_pet_group_detail_view.media_id", str2, i4, i3);
            aVar.g = null;
            aVar.h = new e93();
            return (Cursor) new gfi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s("PersonPetGroupDataHelper", 3, null, new e2f(c), 4);
            }
            return null;
        }
    }
}
