package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.it8;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* compiled from: FastCaptureHelper.kt */
/* loaded from: classes8.dex */
public final class yq7 {
    public static ContentValues b;

    /* renamed from: a  reason: collision with root package name */
    public static final yq7 f12670a = new yq7();
    public static final Lazy c = LazyKt.lazy(g.INSTANCE);
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<HashSet<String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<String> invoke() {
            HashSet<String> hashSet = new HashSet<>();
            hashSet.addAll(it8.b.f5627a);
            hashSet.addAll(it8.c.b);
            hashSet.addAll(it8.a.b);
            return hashSet;
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insert] final file is exists, not need to insert";
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num) {
            super(0);
            this.$mediaId = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insert] mediaId: " + this.$mediaId;
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef<Uri> $result;
        final /* synthetic */ ContentValues $values;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<Uri> objectRef, ContentValues contentValues) {
            super(0);
            this.$result = objectRef;
            this.$values = contentValues;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r10v7, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [T, java.util.HashMap] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 269
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yq7.d.invoke():void");
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef<Uri> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.ObjectRef<Uri> objectRef) {
            super(0);
            this.$result = objectRef;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, android.net.Uri, java.lang.Object] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
                r2 = this;
                kotlin.jvm.internal.Ref$ObjectRef<android.net.Uri> r2 = r2.$result
                com.oplus.aiunit.vision.yq7 r0 = com.oplus.aiunit.vision.yq7.f12670a
                android.net.Uri r0 = android.net.Uri.EMPTY
                java.lang.String r1 = "EMPTY"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                r2.element = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yq7.e.invoke():void");
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insert] filePath is null, return";
        }
    }

    /* compiled from: FastCaptureHelper.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<SingleScheduler<Integer>> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SingleScheduler<Integer> invoke() {
            return new SingleScheduler<>(0);
        }
    }

    public static void a(String str, StringBuilder sb) {
        boolean z;
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append("\n");
        }
        sb.append(str);
    }

    public static String b(String str, Cursor cursor) {
        if (cursor.getCount() == 0) {
            return str.concat(", cursor is empty");
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", count:" + cursor.getCount());
        while (cursor.moveToNext()) {
            sb.append(", {");
            int columnCount = cursor.getColumnCount();
            for (int i = 0; i < columnCount; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                String columnName = cursor.getColumnName(i);
                if (Intrinsics.areEqual(columnName, "_data")) {
                    StringBuilder a2 = d61.a(columnName, '=');
                    a2.append(que.b.a(cursor.getString(i)));
                    sb.append(a2.toString());
                } else if (Intrinsics.areEqual(columnName, GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME)) {
                    StringBuilder a3 = d61.a(columnName, '=');
                    a3.append(gm5.f4648a.a(cursor.getString(i)));
                    sb.append(a3.toString());
                } else {
                    StringBuilder a4 = d61.a(columnName, '=');
                    a4.append(cursor.getString(i));
                    sb.append(a4.toString());
                }
            }
            sb.append("}");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final int c(String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "selection");
        long currentTimeMillis = System.currentTimeMillis();
        qi8.d("FastCaptureHelper.delete");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = str;
        aVar.g = strArr;
        Integer a2 = new ld5(aVar).a();
        qi8.g();
        StringBuilder sb = new StringBuilder("delete, cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", delCount: ");
        sb.append(a2);
        sb.append(", selection: ");
        sb.append(str);
        kg8.e("FastCaptureHelper", sb.toString(), null);
        Intrinsics.checkNotNull(a2);
        return a2.intValue();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.net.Uri, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.net.Uri d(android.content.ContentValues r7) {
        /*
        // Method dump skipped, instructions count: 254
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yq7.d(android.content.ContentValues):android.net.Uri");
    }

    public static int e(ContentValues contentValues, String str, String[] strArr) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.g = str;
        aVar.h = strArr;
        aVar.f = new ut4(contentValues);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return a2.intValue();
    }

    @JvmStatic
    public static final Cursor f(String[] strArr, String str, String[] strArr2, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        qi8.d("FastCaptureHelper.query");
        ebi.a aVar = new ebi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = str;
        aVar.h = strArr2;
        aVar.k = str2;
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        qi8.g();
        StringBuilder sb = new StringBuilder("query, cost time:");
        kg8 kg8 = kg8.f6299a;
        edo.a(currentTimeMillis, sb, ", count: ");
        if (cursor != null) {
            i = cursor.getCount();
        }
        sb.append(i);
        sb.append(", selection: ");
        sb.append(str);
        kg8.e("FastCaptureHelper", sb.toString(), null);
        Intrinsics.checkNotNull(cursor);
        return cursor;
    }

    public static Cursor g(String str, boolean z, String[] strArr) {
        String str2;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "media_type", "is_pending", "invalid"};
        aVar.g = str;
        aVar.h = strArr;
        aVar.m = new e93();
        if (z) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        aVar.e.put("ignore-invalid", str2);
        return (Cursor) new ebi(aVar).a();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.lang.String[]] */
    public static void h(StringBuilder sb, long j, ContentValues contentValues, ContentValues contentValues2, String str, String[] strArr) {
        Cursor cursor;
        String asString = contentValues.getAsString("_data");
        String asString2 = contentValues2.getAsString("_data");
        a("data compare, equal:" + asString.equals(asString2) + ", equalIgnoreCase:" + StringsKt.k(asString, asString2), sb);
        Cursor g2 = g(str, false, strArr);
        yq7 yq7 = f12670a;
        th = 0;
        if (g2 != null) {
            cursor = g2;
            try {
                yq7.getClass();
                a(b("record-selection-notIgnore", cursor), sb);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g3 = g(str, true, strArr);
        if (g3 != null) {
            cursor = g3;
            try {
                yq7.getClass();
                a(b("record-selection-ignore", cursor), sb);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Intrinsics.checkNotNull(asString2);
        Cursor g4 = g("_data=?", false, new String[]{asString2});
        if (g4 != null) {
            cursor = g4;
            try {
                yq7.getClass();
                a(b("record-dataEqual-notIgnore", cursor), sb);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g5 = g("_data=?", true, new String[]{asString2});
        if (g5 != null) {
            cursor = g5;
            try {
                yq7.getClass();
                a(b("record-dataEqual-ignore", cursor), sb);
                Unit unit4 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g6 = g("_data in(?)", false, new String[]{asString2});
        if (g6 != null) {
            cursor = g6;
            try {
                yq7.getClass();
                a(b("record-dataIn-notIgnore", cursor), sb);
                Unit unit5 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g7 = g("_data in(?)", true, new String[]{asString2});
        if (g7 != null) {
            cursor = g7;
            try {
                yq7.getClass();
                a(b("record-dataIn-ignore", cursor), sb);
                Unit unit6 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g8 = g("media_id=" + j, true, th);
        if (g8 != null) {
            cursor = g8;
            try {
                yq7.getClass();
                a(b("record-mediaId-ignore", cursor), sb);
                Unit unit7 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g9 = g("invalid IS NOT NULL AND _data IN (?)", false, new String[]{asString2});
        if (g9 != null) {
            cursor = g9;
            try {
                yq7.getClass();
                a(b("record-syncTask", cursor), sb);
                Unit unit8 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Cursor g10 = g("invalid=4", false, th);
        if (g10 != null) {
            cursor = g10;
            try {
                yq7.getClass();
                a(b("record-tmp", cursor), sb);
                Unit unit9 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    public static void i(StringBuilder sb) {
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        kg8.e("FastCaptureHelper", "submitTraceMsg:" + sb2, null);
        e01.f().s(sb2);
    }

    public static int j(StringBuilder sb, long j, ContentValues contentValues, String str, String[] strArr) {
        long[] jArr = {j};
        e01.f().m(jArr);
        int e2 = e(contentValues, str, strArr);
        if (e2 > 0) {
            a("retry update success after sync", sb);
            return e2;
        }
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = str;
        aVar.g = strArr;
        Integer a2 = new ld5(aVar).a();
        e01.f().m(jArr);
        int e3 = e(contentValues, str, strArr);
        a("retry with mediaId, deleteCount:" + a2 + ", updateCount:" + e3, sb);
        if (e3 > 0) {
            return e3;
        }
        ld5.a aVar2 = new ld5.a();
        aVar2.f6623a = 0;
        aVar2.b = 0;
        aVar2.f = "invalid=4";
        Integer a3 = new ld5(aVar2).a();
        e01.f().m(jArr);
        int e4 = e(contentValues, str, strArr);
        a("retry success after delete tmp record, deleteCount:" + a3 + ", updateCount:" + e4, sb);
        return e4;
    }

    @JvmStatic
    public static final int k(ContentValues contentValues, String str, String[] strArr) {
        boolean z;
        boolean z2;
        int i;
        Integer num;
        ContentValues contentValues2;
        long longValue;
        if (contentValues == null || contentValues.size() <= 0) {
            kg8.o("FastCaptureHelper", "update values isNullOrEmpty", null);
            return 0;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("FastCaptureHelper", "update selection isNullOrEmpty", null);
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        qi8.d("FastCaptureHelper.update");
        if (bi8.f2380a) {
            z2 = ((Boolean) ci8.G.getValue()).booleanValue();
        } else {
            z2 = false;
        }
        yq7 yq7 = f12670a;
        if (z2) {
            i = 0;
        } else {
            yq7.getClass();
            i = e(contentValues, str, strArr);
        }
        qi8.g();
        if (i <= 0) {
            yq7.getClass();
            long currentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            try {
                Result.Companion companion = Result.Companion;
                a("selection:" + str + ", selectionArgs:" + Arrays.toString(strArr), sb);
                contentValues2 = b;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                num = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (contentValues2 == null) {
                a("checkParams insertCV is null!", sb);
                i(sb);
                return 0;
            }
            Long asLong = contentValues2.getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
            if (asLong == null) {
                longValue = -1;
            } else {
                Intrinsics.checkNotNull(asLong);
                longValue = asLong.longValue();
            }
            if (longValue < 1) {
                a("checkParams mediaId error:" + longValue, sb);
                i(sb);
                return 0;
            } else if (!StringsKt.e(str, String.valueOf(longValue))) {
                a("checkParams mediaId mismatch:" + longValue, sb);
                i(sb);
                return 0;
            } else {
                h(sb, longValue, contentValues2, contentValues, str, strArr);
                num = Result.m99constructorimpl(Integer.valueOf(j(sb, longValue, contentValues, str, strArr)));
                Throwable r1 = Result.m102exceptionOrNullimpl(num);
                if (r1 != null) {
                    a("error:" + r1, sb);
                }
                if (Result.m105isFailureimpl(num)) {
                    num = 0;
                }
                int intValue = ((Number) num).intValue();
                StringBuilder sb2 = new StringBuilder("cost:");
                kg8 kg8 = kg8.f6299a;
                sb2.append(System.currentTimeMillis() - currentTimeMillis2);
                a(sb2.toString(), sb);
                i(sb);
                return intValue;
            }
        } else {
            StringBuilder sb3 = new StringBuilder("update, cost time:");
            kg8 kg82 = kg8.f6299a;
            sb3.append(System.currentTimeMillis() - currentTimeMillis);
            sb3.append(", updateCount: ");
            sb3.append(i);
            sb3.append(", selection: ");
            sb3.append(str);
            kg8.e("FastCaptureHelper", sb3.toString(), null);
            return i;
        }
    }
}
