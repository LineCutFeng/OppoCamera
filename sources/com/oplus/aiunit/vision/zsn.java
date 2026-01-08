package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMasterDbDao.kt */
/* loaded from: classes9.dex */
public final class zsn implements z7a {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedHashMap f13125a = new LinkedHashMap();
    public static ContentProviderClient b;

    public zsn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Uri.Builder authority = new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.watermark_master");
        Intrinsics.checkNotNullExpressionValue(authority, "authority(...)");
        b = contentResolver.acquireContentProviderClient(authority.build());
        LinkedHashMap linkedHashMap = f13125a;
        linkedHashMap.put(1, "watermark_master_series");
        linkedHashMap.put(2, "watermark_type_button");
        linkedHashMap.put(3, "watermark_guide_pop");
        linkedHashMap.put(4, "watermark_master_style");
        linkedHashMap.put(5, "watermark_style_resource");
        linkedHashMap.put(6, "watermark_greeting");
        linkedHashMap.put(7, "watermark_corner_mark");
        linkedHashMap.put(8, "watermark_multiLanguage_word");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0070  */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result a(com.oplus.aiunit.vision.gfi<Result> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.oplus.aiunit.vision.s6o.b()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = r6.f
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x0019
            java.lang.String r3 = "gallery3d:query-raw-sql"
            r1.putString(r3, r2)
        L_0x0019:
            java.lang.String[] r2 = r6.g
            if (r2 == 0) goto L_0x0022
            java.lang.String r3 = "android:query-arg-sql-selection-args"
            r1.putStringArray(r3, r2)
        L_0x0022:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x004f
            android.content.ContentProviderClient r2 = com.oplus.aiunit.vision.zsn.b     // Catch: all -> 0x004f
            if (r2 == 0) goto L_0x0031
            android.net.Uri r5 = r5.g(r6)     // Catch: all -> 0x004f
            android.database.Cursor r5 = r2.query(r5, r0, r1, r0)     // Catch: all -> 0x004f
            goto L_0x0032
        L_0x0031:
            r5 = r0
        L_0x0032:
            if (r5 == 0) goto L_0x0044
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r6 = r6.h     // Catch: all -> 0x0042
            if (r6 == 0) goto L_0x003c
            java.lang.Object r0 = r6.convert(r5)     // Catch: all -> 0x0042
        L_0x003c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0042
            r4 = r0
            r0 = r6
            r6 = r4
            goto L_0x0045
        L_0x0042:
            r6 = move-exception
            goto L_0x0052
        L_0x0044:
            r6 = r0
        L_0x0045:
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x004a
            goto L_0x005f
        L_0x004a:
            r0 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L_0x0052
        L_0x004f:
            r5 = move-exception
            r6 = r5
            r5 = r0
        L_0x0052:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
            r4 = r0
            r0 = r6
            r6 = r4
        L_0x005f:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x006e
            java.lang.String r1 = "query: "
            java.lang.String r2 = "WatermarkMasterDbDao"
            r3 = 3
            com.oplus.aiunit.vision.kg8.l(r2, r3, r1, r0)
        L_0x006e:
            if (r6 == r5) goto L_0x0075
            java.io.Closeable r5 = (java.io.Closeable) r5
            com.oplus.aiunit.vision.yfa.a(r5)
        L_0x0075:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zsn.a(com.oplus.aiunit.vision.gfi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final Uri b(int i, String str) {
        LinkedHashMap linkedHashMap = f13125a;
        if (TextUtils.isEmpty((String) linkedHashMap.get(Integer.valueOf(i)))) {
            kg8.G(3, "WatermarkMasterDbDao", "getDaoUri: tableType : " + i + "  map is null");
        }
        Uri.Builder authority = new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.watermark_master");
        Intrinsics.checkNotNullExpressionValue(authority, "authority(...)");
        Uri build = authority.appendPath((String) linkedHashMap.get(Integer.valueOf(i))).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [kotlin.Unit] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.net.Uri c(com.oplus.aiunit.vision.x2b r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.oplus.aiunit.vision.s6o.b()
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x002b
            android.content.ContentProviderClient r1 = com.oplus.aiunit.vision.zsn.b     // Catch: all -> 0x002b
            if (r1 == 0) goto L_0x0023
            android.net.Uri r4 = r4.g(r5)     // Catch: all -> 0x002b
            com.oplus.aiunit.vision.s7a<java.lang.Void, android.content.ContentValues> r5 = r5.f     // Catch: all -> 0x002b
            java.lang.Object r5 = r5.convert(r0)     // Catch: all -> 0x002b
            android.content.ContentValues r5 = (android.content.ContentValues) r5     // Catch: all -> 0x002b
            android.net.Uri r0 = r1.insert(r4, r5)     // Catch: all -> 0x002b
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002b
            r3 = r0
            r0 = r4
            r4 = r3
            goto L_0x0024
        L_0x0023:
            r4 = r0
        L_0x0024:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0029
            goto L_0x0038
        L_0x0029:
            r5 = move-exception
            goto L_0x002e
        L_0x002b:
            r4 = move-exception
            r5 = r4
            r4 = r0
        L_0x002e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0038:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x0046
            java.lang.String r0 = "insert: "
            java.lang.String r1 = "WatermarkMasterDbDao"
            r2 = 3
            com.oplus.aiunit.vision.kg8.l(r1, r2, r0, r5)
        L_0x0046:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zsn.c(com.oplus.aiunit.vision.x2b):android.net.Uri");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int d(ld5 ld5) {
        Object obj;
        Unit unit;
        int i = -1;
        if (ld5 == null) {
            return -1;
        }
        s6o.b();
        try {
            Result.Companion companion = Result.Companion;
            ContentProviderClient contentProviderClient = b;
            if (contentProviderClient != null) {
                i = contentProviderClient.delete(g(ld5), ld5.f, ld5.g);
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
            kg8.l("WatermarkMasterDbDao", 3, "delete: ", r3);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int e(tg2 tg2) {
        Object obj;
        int i = -1;
        if (tg2 == null) {
            return -1;
        }
        s6o.b();
        try {
            Result.Companion companion = Result.Companion;
            ContentProviderClient contentProviderClient = b;
            Unit unit = null;
            if (contentProviderClient != null) {
                i = contentProviderClient.bulkInsert(g(tg2), tg2.f.convert(null));
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.l("WatermarkMasterDbDao", 3, "bulkInsert: ", r3);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final String f(int i) {
        String str = (String) f13125a.get(Integer.valueOf(i));
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final <Result> Uri g(l55<Result> l55) {
        Intrinsics.checkNotNullParameter(l55, "req");
        Uri b2 = b(l55.b, l55.d);
        LinkedHashMap<String, String> linkedHashMap = l55.e;
        if (linkedHashMap.size() <= 0) {
            return b2;
        }
        Uri.Builder buildUpon = b2.buildUpon();
        Intrinsics.checkNotNullExpressionValue(linkedHashMap, "getParameters(...)");
        for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri build = buildUpon.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int h(h6n h6n) {
        Object obj;
        int i = -1;
        if (h6n == null) {
            return -1;
        }
        s6o.b();
        try {
            Result.Companion companion = Result.Companion;
            ContentProviderClient contentProviderClient = b;
            Unit unit = null;
            ContentValues contentValues = null;
            if (contentProviderClient != null) {
                Uri g = g(h6n);
                s7a<Void, ContentValues> s7a = h6n.f;
                if (s7a != null) {
                    contentValues = s7a.convert(null);
                }
                i = contentProviderClient.update(g, contentValues, h6n.g, h6n.h);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("WatermarkMasterDbDao", 3, "update: ", r4);
        }
        return i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: Result */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: Result */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fd  */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result i(com.oplus.aiunit.vision.ebi<Result> r11) {
        /*
        // Method dump skipped, instructions count: 259
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zsn.i(com.oplus.aiunit.vision.ebi):java.lang.Object");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x006a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0009 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.aiunit.vision.oz1[]] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.oz1[] j(com.oplus.aiunit.vision.nz1 r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.s6o.b()
            r0 = 0
            com.oplus.aiunit.vision.oz1[] r1 = new com.oplus.aiunit.vision.oz1[r0]
            if (r8 != 0) goto L_0x0009
            return r1
        L_0x0009:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0073
            android.content.ContentProviderClient r2 = com.oplus.aiunit.vision.zsn.b     // Catch: all -> 0x0073
            if (r2 == 0) goto L_0x006d
            java.util.ArrayList r8 = r8.f     // Catch: all -> 0x0073
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0073
            r3.<init>()     // Catch: all -> 0x0073
            java.util.Iterator r8 = r8.iterator()     // Catch: all -> 0x0073
        L_0x001a:
            boolean r4 = r8.hasNext()     // Catch: all -> 0x0073
            if (r4 == 0) goto L_0x0030
            java.lang.Object r4 = r8.next()     // Catch: all -> 0x0073
            com.oplus.aiunit.vision.l55 r4 = (com.oplus.aiunit.vision.l55) r4     // Catch: all -> 0x0073
            java.lang.Object r4 = r4.convert(r7)     // Catch: all -> 0x0073
            android.content.ContentProviderOperation r4 = (android.content.ContentProviderOperation) r4     // Catch: all -> 0x0073
            r3.add(r4)     // Catch: all -> 0x0073
            goto L_0x001a
        L_0x0030:
            java.lang.String r7 = "convert(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r7)     // Catch: all -> 0x0073
            int r7 = r3.size()     // Catch: all -> 0x0073
            int r7 = r7 + -1
            r8 = 500(0x1f4, float:7.0E-43)
            int r7 = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(r0, r7, r8)     // Catch: all -> 0x0073
            if (r7 < 0) goto L_0x006a
        L_0x0043:
            java.lang.String r8 = "com.oplus.gallery.database.provider.cache"
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: all -> 0x0073
            int r5 = r0 + 500
            int r6 = r3.size()     // Catch: all -> 0x0073
            int r6 = java.lang.Math.min(r5, r6)     // Catch: all -> 0x0073
            java.util.List r6 = r3.subList(r0, r6)     // Catch: all -> 0x0073
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: all -> 0x0073
            r4.<init>(r6)     // Catch: all -> 0x0073
            android.content.ContentProviderResult[] r8 = r2.applyBatch(r8, r4)     // Catch: all -> 0x0073
            com.oplus.aiunit.vision.oz1[] r8 = com.oplus.aiunit.vision.oz1.a(r8)     // Catch: all -> 0x0073
            java.lang.Object[] r1 = com.oplus.aiunit.vision.x65.a(r1, r8)     // Catch: all -> 0x0073
            if (r0 == r7) goto L_0x006a
            r0 = r5
            goto L_0x0043
        L_0x006a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0073
            goto L_0x006e
        L_0x006d:
            r7 = 0
        L_0x006e:
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x0073
            goto L_0x007e
        L_0x0073:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x007e:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x008c
            java.lang.String r8 = "applyBatch: "
            java.lang.String r0 = "WatermarkMasterDbDao"
            r2 = 3
            com.oplus.aiunit.vision.kg8.l(r0, r2, r8, r7)
        L_0x008c:
            com.oplus.aiunit.vision.oz1[] r1 = (com.oplus.aiunit.vision.oz1[]) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zsn.j(com.oplus.aiunit.vision.nz1):com.oplus.aiunit.vision.oz1[]");
    }
}
