package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.StringJoiner;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetDataHelper.kt */
@SourceDebugExtension({"SMAP\nPersonPetDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/personpet/utils/PersonPetDataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1855#2,2:308\n*S KotlinDebug\n*F\n+ 1 PersonPetDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/personpet/utils/PersonPetDataHelper\n*L\n185#1:308,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uze {

    /* renamed from: a  reason: collision with root package name */
    public static final uze f11039a = new uze();
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final AtomicInteger c = new AtomicInteger(0);

    /* compiled from: PersonPetDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f11040a;
        public final String b;
        public final String c;
        public final int d;
        public final int e;
        public final int f;

        public a(long j, int i, int i2, int i3, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "groupName");
            Intrinsics.checkNotNullParameter(str2, "roleType");
            this.f11040a = j;
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = i2;
            this.f = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f11040a == aVar.f11040a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f) + l65.a(this.e, l65.a(this.d, nl.b(this.c, nl.b(this.b, Long.hashCode(this.f11040a) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PetEntry: groupId[");
            sb.append(this.f11040a);
            sb.append("], groupName[");
            sb.append(this.b);
            sb.append("], roleType[");
            sb.append(this.c);
            sb.append("], count[");
            sb.append(this.d);
            sb.append("], imageCount[");
            sb.append(this.e);
            sb.append("], videoCount[");
            return kj1.a(sb, this.f, ']');
        }
    }

    public static Cursor a(ArrayList arrayList) {
        StringJoiner stringJoiner = new StringJoiner(",");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wmc wmc = (wmc) it.next();
            if (wmc instanceof l3f) {
                stringJoiner.add(String.valueOf(((l3f) wmc).E));
            }
        }
        String[] strArr = h4f.z0;
        StringJoiner stringJoiner2 = new StringJoiner(",");
        for (int i = 0; i < 14; i++) {
            stringJoiner2.add(strArr[i]);
        }
        String str = " SELECT " + stringJoiner2 + ", MAX ( CASE  WHEN is_chosen = 1  THEN 100 WHEN is_default_cover = 1  THEN 10 ELSE 0 END + final_score) FROM pet_view WHERE group_id IN (" + stringJoiner + ") GROUP BY group_id";
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = str;
        aVar.h = new e93();
        return (Cursor) j35.b.d(new gfi(aVar));
    }

    @JvmStatic
    public static final boolean b() {
        if (b.get() > 0 || c.get() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean c() {
        if (b.get() <= 0 || c.get() > 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final ArrayList d() {
        Object obj;
        int i;
        String[] strArr = {"group_id", "group_name", "role_type", "num_all_faces", "num_image_faces", "num_video_faces"};
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            int i2 = 0;
            aVar.f6623a = 0;
            aVar.b = 44;
            aVar.f = strArr;
            aVar.g = "num_all_faces >= 4";
            aVar.k = "group_name IS NOT NULL AND group_name IS NOT '' DESC , num_all_faces DESC , group_id ASC ";
            aVar.m = new e93();
            Closeable closeable = (Closeable) new ebi(aVar).a();
            Cursor cursor = (Cursor) closeable;
            if (cursor == null || cursor.getCount() <= 0) {
                i = 0;
            } else {
                int columnIndex = cursor.getColumnIndex("group_id");
                int columnIndex2 = cursor.getColumnIndex("group_name");
                int columnIndex3 = cursor.getColumnIndex("role_type");
                int columnIndex4 = cursor.getColumnIndex("num_all_faces");
                int columnIndex5 = cursor.getColumnIndex("num_image_faces");
                int columnIndex6 = cursor.getColumnIndex("num_video_faces");
                int i3 = 0;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(columnIndex);
                    String string = cursor.getString(columnIndex2);
                    if (string == null) {
                        string = "";
                    } else {
                        Intrinsics.checkNotNull(string);
                    }
                    String string2 = cursor.getString(columnIndex3);
                    int i4 = cursor.getInt(columnIndex4);
                    int i5 = cursor.getInt(columnIndex5);
                    int i6 = cursor.getInt(columnIndex6);
                    if (Intrinsics.areEqual("pet", string2)) {
                        i3++;
                    } else {
                        i2++;
                    }
                    Intrinsics.checkNotNull(string2);
                    arrayList.add(new a(j, i4, i5, i6, string, string2));
                }
                i = i2;
                i2 = i3;
            }
            b.set(i2);
            c.set(i);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s("PersonPetDataHelper", 3, null, wze.INSTANCE, 4);
        }
        return arrayList;
    }
}
