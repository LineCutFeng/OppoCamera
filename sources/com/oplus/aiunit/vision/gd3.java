package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: CloudAccountAgentDelegate.java */
/* loaded from: classes6.dex */
public final class gd3 {
    public gd3(CompletableFuture completableFuture) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList a(com.oplus.aiunit.vision.g8a r7, java.lang.Class r8, androidx.sqlite.db.SupportSQLiteDatabase r9, com.oplus.aiunit.vision.xai r10) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            java.lang.String r0 = "db"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0)
            r0 = 0
            if (r7 != 0) goto L_0x000e
            return r0
        L_0x000e:
            java.lang.String r1 = "_id"
            java.util.Map r2 = r7.a(r8)
            if (r2 == 0) goto L_0x00d8
            java.lang.String r7 = r7.b(r8)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            androidx.sqlite.db.SupportSQLiteQueryBuilder r7 = androidx.sqlite.db.SupportSQLiteQueryBuilder.builder(r7)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            boolean r3 = r10.f12034a     // Catch: Exception -> 0x00c3, all -> 0x00c1
            if (r3 == 0) goto L_0x0025
            r7.distinct()     // Catch: Exception -> 0x00c3, all -> 0x00c1
        L_0x0025:
            java.lang.String[] r3 = r10.b     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.columns(r3)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String r3 = r10.c     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String[] r4 = r10.d     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.selection(r3, r4)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String r3 = r10.e     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.groupBy(r3)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String r3 = r10.f     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.having(r3)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String r3 = r10.g     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.orderBy(r3)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            java.lang.String r10 = r10.h     // Catch: Exception -> 0x00c3, all -> 0x00c1
            r7.limit(r10)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            androidx.sqlite.db.SupportSQLiteQuery r7 = r7.create()     // Catch: Exception -> 0x00c3, all -> 0x00c1
            android.database.Cursor r7 = r9.query(r7)     // Catch: Exception -> 0x00c3, all -> 0x00c1
            if (r7 == 0) goto L_0x00be
            boolean r9 = r7.moveToFirst()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r9 != 0) goto L_0x0057
            goto L_0x00be
        L_0x0057:
            java.util.Set r9 = r2.entrySet()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: Exception -> 0x00bc, all -> 0x00ba
            r10.<init>()     // Catch: Exception -> 0x00bc, all -> 0x00ba
        L_0x0060:
            java.lang.Object r2 = com.oplus.aiunit.vision.umi.f10884a     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r8 == 0) goto L_0x0069
            java.lang.Object r2 = r8.newInstance()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            goto L_0x006a
        L_0x0069:
            r2 = r0
        L_0x006a:
            if (r2 == 0) goto L_0x00af
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.Object r3 = b(r7, r1, r3)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r3 == 0) goto L_0x00af
            if (r8 == 0) goto L_0x00a7
            com.oplus.aiunit.vision.umi.d(r8, r2, r1, r3)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.util.Iterator r3 = r9.iterator()     // Catch: Exception -> 0x00bc, all -> 0x00ba
        L_0x007d:
            boolean r4 = r3.hasNext()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r4 == 0) goto L_0x00a3
            java.lang.Object r4 = r3.next()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.Object r5 = r4.getKey()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.String r5 = (java.lang.String) r5     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.Object r4 = r4.getValue()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            com.oplus.aiunit.vision.a75 r4 = (com.oplus.aiunit.vision.a75) r4     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.String r6 = r4.b     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.Class<?> r4 = r4.c     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.Object r4 = b(r7, r6, r4)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r4 == 0) goto L_0x007d
            com.oplus.aiunit.vision.umi.d(r8, r2, r5, r4)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            goto L_0x007d
        L_0x00a3:
            r10.add(r2)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            goto L_0x00af
        L_0x00a7:
            kotlin.TypeCastException r8 = new kotlin.TypeCastException     // Catch: Exception -> 0x00bc, all -> 0x00ba
            java.lang.String r9 = "null cannot be cast to non-null type java.lang.Class<*>"
            r8.<init>(r9)     // Catch: Exception -> 0x00bc, all -> 0x00ba
            throw r8     // Catch: Exception -> 0x00bc, all -> 0x00ba
        L_0x00af:
            boolean r2 = r7.moveToNext()     // Catch: Exception -> 0x00bc, all -> 0x00ba
            if (r2 != 0) goto L_0x0060
            r7.close()
            r0 = r10
            goto L_0x00d8
        L_0x00ba:
            r8 = move-exception
            goto L_0x00d0
        L_0x00bc:
            r8 = move-exception
            goto L_0x00c6
        L_0x00be:
            if (r7 == 0) goto L_0x00d8
            goto L_0x00cc
        L_0x00c1:
            r7 = move-exception
            goto L_0x00d2
        L_0x00c3:
            r7 = move-exception
            r8 = r7
            r7 = r0
        L_0x00c6:
            r9 = 3
            com.oplus.aiunit.vision.k12.g(r0, r8, r9)     // Catch: all -> 0x00ba
            if (r7 == 0) goto L_0x00d8
        L_0x00cc:
            r7.close()
            goto L_0x00d8
        L_0x00d0:
            r0 = r7
            r7 = r8
        L_0x00d2:
            if (r0 == 0) goto L_0x00d7
            r0.close()
        L_0x00d7:
            throw r7
        L_0x00d8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gd3.a(com.oplus.aiunit.vision.g8a, java.lang.Class, androidx.sqlite.db.SupportSQLiteDatabase, com.oplus.aiunit.vision.xai):java.util.ArrayList");
    }

    public static Object b(Cursor cursor, String str, Class cls) {
        int columnIndex;
        Class cls2;
        List list;
        boolean z;
        try {
            columnIndex = cursor.getColumnIndex(str);
            cls2 = Integer.TYPE;
        } catch (Exception e) {
            k12.g(null, e, 3);
        }
        if (!Intrinsics.areEqual(cls2, cls) && !Intrinsics.areEqual(cls2, cls)) {
            Class cls3 = Long.TYPE;
            if (!Intrinsics.areEqual(cls3, cls) && !Intrinsics.areEqual(cls3, cls)) {
                if (!Intrinsics.areEqual(Double.TYPE, cls) && !Intrinsics.areEqual(Double.TYPE, cls)) {
                    Class cls4 = Float.TYPE;
                    if (!Intrinsics.areEqual(cls4, cls) && !Intrinsics.areEqual(cls4, cls)) {
                        if (Intrinsics.areEqual(String.class, cls)) {
                            return cursor.getString(columnIndex);
                        }
                        Class cls5 = Boolean.TYPE;
                        boolean z2 = false;
                        if (!Intrinsics.areEqual(cls5, cls) && !Intrinsics.areEqual(cls5, cls)) {
                            if (Intrinsics.areEqual(byte[].class, cls)) {
                                return cursor.getBlob(columnIndex);
                            }
                            if (Intrinsics.areEqual(List.class, cls)) {
                                String string = cursor.getString(columnIndex);
                                if (TextUtils.isEmpty(string)) {
                                    return null;
                                }
                                Intrinsics.checkExpressionValueIsNotNull(string, "data");
                                List<String> split = new Regex(Constants.DataMigration.SPLIT_TAG).split(string, 0);
                                if (!split.isEmpty()) {
                                    ListIterator<String> listIterator = split.listIterator(split.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() == 0) {
                                            z = true;
                                            continue;
                                        } else {
                                            z = false;
                                            continue;
                                        }
                                        if (!z) {
                                            list = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                }
                                list = CollectionsKt.emptyList();
                                Object[] array = list.toArray(new String[0]);
                                if (array != null) {
                                    String[] strArr = (String[]) array;
                                    return CollectionsKt.listOf((Object[]) ((String[]) Arrays.copyOf(strArr, strArr.length)));
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            return null;
                        }
                        if (cursor.getInt(columnIndex) == 1) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    }
                    return Float.valueOf(cursor.getFloat(columnIndex));
                }
                return Double.valueOf(cursor.getDouble(columnIndex));
            }
            return Long.valueOf(cursor.getLong(columnIndex));
        }
        return Integer.valueOf(cursor.getInt(columnIndex));
    }

    public static Long[] c(g8a g8a, SupportSQLiteDatabase supportSQLiteDatabase, List list, ITapDatabase$InsertType iTapDatabase$InsertType) {
        long j;
        Intrinsics.checkParameterIsNotNull(g8a, "parser");
        Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "db");
        Intrinsics.checkParameterIsNotNull(list, "entityList");
        Intrinsics.checkParameterIsNotNull(iTapDatabase$InsertType, "insertType");
        if (list.isEmpty()) {
            return null;
        }
        int i = 0;
        Object obj = list.get(0);
        if (obj != null) {
            Class<?> cls = obj.getClass();
            Map<String, a75> a2 = g8a.a(cls);
            String b = g8a.b(cls);
            if (a2 != null && !TextUtils.isEmpty(b)) {
                Set<Map.Entry<String, a75>> entrySet = a2.entrySet();
                int size = list.size();
                Long[] lArr = new Long[size];
                for (int i2 = 0; i2 < size; i2++) {
                    lArr[i2] = -1L;
                }
                try {
                    for (Object obj2 : list) {
                        ContentValues contentValues = new ContentValues();
                        for (Map.Entry<String, a75> entry : entrySet) {
                            if (obj2 != null) {
                                d(contentValues, entry.getValue().b, umi.c(cls, obj2, entry.getKey()));
                            }
                        }
                        int i3 = f75.f4018a[iTapDatabase$InsertType.ordinal()];
                        if (i3 == 1) {
                            j = supportSQLiteDatabase.insert(b, 4, contentValues);
                        } else if (i3 == 2) {
                            j = supportSQLiteDatabase.insert(b, 5, contentValues);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        lArr[i] = Long.valueOf(j);
                        i++;
                    }
                } catch (Exception e) {
                    k12.g(null, e, 3);
                }
                return lArr;
            }
        }
        return null;
    }

    public static void d(ContentValues contentValues, String str, Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Long) {
                    contentValues.put(str, (Long) obj);
                } else if (obj instanceof Integer) {
                    contentValues.put(str, (Integer) obj);
                } else if (obj instanceof Double) {
                    contentValues.put(str, (Double) obj);
                } else if (obj instanceof Float) {
                    contentValues.put(str, (Float) obj);
                } else if (obj instanceof String) {
                    contentValues.put(str, (String) obj);
                } else if (obj instanceof Boolean) {
                    contentValues.put(str, (Boolean) obj);
                } else if (obj instanceof byte[]) {
                    contentValues.put(str, (byte[]) obj);
                } else if (obj instanceof List) {
                    List<Object> list = (List) obj;
                    StringBuilder sb = new StringBuilder();
                    int size = list.size();
                    int i = 0;
                    for (Object obj2 : list) {
                        i++;
                        sb.append(obj2);
                        if (i < size) {
                            sb.append(Constants.DataMigration.SPLIT_TAG);
                        }
                    }
                    contentValues.put(str, sb.toString());
                }
            } catch (Exception e) {
                k12.g(null, e, 3);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0034, code lost:
        if (r1 != null) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        if (r1 == null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0041, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        return r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int e(androidx.sqlite.db.SupportSQLiteDatabase r1, com.oplus.aiunit.vision.z65 r2, java.lang.Class r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "parser"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            java.lang.String r0 = "db"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0)
            java.lang.String r2 = r2.b(r3)
            java.lang.String r3 = "select count(*) from "
            java.lang.String r0 = " where "
            java.lang.String r2 = com.oplus.aiunit.vision.k03.b(r3, r2, r0, r4)
            r3 = 0
            r4 = -1
            android.database.Cursor r1 = r1.query(r2)     // Catch: Exception -> 0x0039, all -> 0x0037
            if (r1 == 0) goto L_0x0034
            boolean r2 = r1.moveToFirst()     // Catch: Exception -> 0x0032, all -> 0x002f
            if (r2 == 0) goto L_0x0034
            r2 = 0
            int r4 = r1.getInt(r2)     // Catch: Exception -> 0x0032, all -> 0x002f
            goto L_0x0034
        L_0x002f:
            r2 = move-exception
            r3 = r1
            goto L_0x0045
        L_0x0032:
            r2 = move-exception
            goto L_0x003b
        L_0x0034:
            if (r1 == 0) goto L_0x0044
            goto L_0x0041
        L_0x0037:
            r1 = move-exception
            goto L_0x0046
        L_0x0039:
            r2 = move-exception
            r1 = r3
        L_0x003b:
            r0 = 3
            com.oplus.aiunit.vision.k12.g(r3, r2, r0)     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x0044
        L_0x0041:
            r1.close()
        L_0x0044:
            return r4
        L_0x0045:
            r1 = r2
        L_0x0046:
            if (r3 == 0) goto L_0x004b
            r3.close()
        L_0x004b:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gd3.e(androidx.sqlite.db.SupportSQLiteDatabase, com.oplus.aiunit.vision.z65, java.lang.Class, java.lang.String):int");
    }
}
