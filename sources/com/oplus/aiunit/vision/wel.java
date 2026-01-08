package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StudyDBTableHelper.kt */
@SourceDebugExtension({"SMAP\nStudyDBTableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/study/utils/StudyDBTableHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,582:1\n1855#2,2:583\n1855#2,2:585\n37#3,2:587\n*S KotlinDebug\n*F\n+ 1 StudyDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/study/utils/StudyDBTableHelper\n*L\n183#1:583,2\n464#1:585,2\n237#1:587,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wel {

    /* renamed from: a  reason: collision with root package name */
    public static final wel f11668a = new wel();
    public static final String b = m65.m("scan_study") + " AND scan_study.is_study = 1  AND scan_study.is_recycled = 0  AND scan_study.is_manual = 0 ";

    /* compiled from: StudyDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f11669a;
        public long b;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f11669a == aVar.f11669a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Integer.hashCode(this.f11669a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("StudyLabel(count=");
            sb.append(this.f11669a);
            sb.append(", galleryId=");
            return mu7.a(sb, this.b, ')');
        }

        public a(int i) {
            this.f11669a = -1;
            this.b = -1;
        }
    }

    /* compiled from: StudyDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getStudyLabelData exception, " + this.$it;
        }
    }

    /* compiled from: StudyDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ a $studyLabel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, long j) {
            super(0);
            this.$studyLabel = aVar;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getStudyLabelData, data:");
            sb.append(this.$studyLabel);
            sb.append(", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public static h6n a(qlc qlc) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_manual", (Integer) 1);
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 50;
        aVar.e.put("no-notify", "1");
        aVar.f = new s7a(contentValues) { // from class: com.oplus.aiunit.vision.uel

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ContentValues f10777a;

            {
                this.f10777a = r1;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r1 = (Void) obj;
                ContentValues contentValues2 = this.f10777a;
                Intrinsics.checkNotNullParameter(contentValues2, "$value");
                return contentValues2;
            }
        };
        aVar.g = "_data = ? ";
        String w = qlc.w();
        Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
        aVar.h = new String[]{w};
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
        return h6n;
    }

    public static String b(int i, int i2, String str, String str2, String[] strArr) {
        StringBuilder a2 = wdo.a(" SELECT DISTINCT ");
        boolean z = false;
        for (String str3 : strArr) {
            a2.append("local_media.");
            a2.append(str3);
            a2.append(",");
        }
        if (a2.lastIndexOf(",") == a2.length() - 1) {
            a2.deleteCharAt(a2.length() - 1);
        }
        ydo.a(a2, " FROM ", "scan_study INNER JOIN local_media", " ON local_media._data", " = scan_study._data");
        a2.append(" WHERE ");
        a2.append(str);
        if (str2.length() > 0) {
            z = true;
        }
        if (z) {
            a2.append(" ORDER BY ");
            a2.append(str2);
        }
        if (i2 > 0) {
            a2.append(" LIMIT ");
            a2.append(i);
            a2.append(",");
            a2.append(i2);
        }
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    public static a c() {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        a aVar = new a(0);
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar2 = new gfi.a();
            aVar2.f6623a = 0;
            aVar2.b = 20;
            StringBuilder sb = new StringBuilder(" SELECT ( SELECT count(1) FROM scan_study INNER JOIN local_media ON scan_study._data = local_media._data WHERE ");
            String str = b;
            sb.append(str);
            sb.append(" AND local_media.is_trashed = 0 ) AS study_count,( SELECT local_media._id FROM scan_study INNER JOIN local_media ON scan_study._data = local_media._data WHERE ");
            sb.append(str);
            sb.append(" AND local_media.is_trashed = 0  ORDER BY  CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC LIMIT  1 ) AS id");
            aVar2.f = sb.toString();
            aVar2.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar2).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("study_count");
                int columnIndex2 = cursor3.getColumnIndex("id");
                while (cursor3.moveToNext()) {
                    aVar.f11669a = cursor3.getInt(columnIndex);
                    aVar.b = cursor3.getLong(columnIndex2);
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
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s("StudyDBTableHelper", 3, null, new b(r3), 4);
        }
        kg8.c("StudyDBTableHelper", 3, new c(aVar, currentTimeMillis));
        return aVar;
    }

    public static String d(String str, String str2, String str3) {
        String[] h0 = qwb.h0();
        Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
        StringBuilder a2 = yxh.a(" SELECT ", str, ",count(1), MIN (datetaken), MAX (datetaken) FROM (");
        ydo.a(a2, b(0, -1, str2, str3, h0), ") AS local_media GROUP BY ", str, " ORDER BY ");
        a2.append(str3);
        return a2.toString();
    }

    @JvmStatic
    public static final int e(ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "mediaList");
        long currentTimeMillis = System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        if (t65.b(arrayList)) {
            kg8.H("StudyDBTableHelper", 3, nfl.INSTANCE);
            return intRef.element;
        }
        wel wel = f11668a;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                wel.getClass();
                arrayList2.add(a((qlc) it.next()));
            }
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b(arrayList2);
            oz1[] a2 = new nz1(aVar).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                intRef.element = a2.length;
            }
            if (intRef.element > 0) {
                u7n.b(null, 50, 0);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("StudyDBTableHelper", 3, null, new ofl(r9), 4);
        }
        kg8.c("StudyDBTableHelper", 3, new pfl(intRef, currentTimeMillis));
        return intRef.element;
    }
}
