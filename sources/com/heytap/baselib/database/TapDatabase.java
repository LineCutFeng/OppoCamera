package com.heytap.baselib.database;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import com.heytap.baselib.database.utils.SQLiteDowngradeException;
import com.oplus.aiunit.vision.a75;
import com.oplus.aiunit.vision.b75;
import com.oplus.aiunit.vision.g8a;
import com.oplus.aiunit.vision.gd3;
import com.oplus.aiunit.vision.h75;
import com.oplus.aiunit.vision.h8a;
import com.oplus.aiunit.vision.k12;
import com.oplus.aiunit.vision.l0b;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.xai;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.z65;
import com.oplus.channel.client.utils.Constants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TapDatabase.kt */
/* loaded from: classes6.dex */
public final class TapDatabase {
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final z65 f1495a;
    public final SupportSQLiteOpenHelper b;
    public final b75 c;

    /* compiled from: TapDatabase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$Callback;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public class Callback extends SupportSQLiteOpenHelper.Callback {
        public Callback(int i) {
            super(i);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            int i;
            boolean z;
            String str;
            Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "db");
            TapDatabase tapDatabase = TapDatabase.this;
            z65 z65 = tapDatabase.f1495a;
            z65.getClass();
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<Class<?>, h75>> entrySet = z65.f12859a.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(entrySet, "mDbTableMap.entries");
            for (Map.Entry<Class<?>, h75> entry : entrySet) {
                String e = z65.e(entry.getKey());
                if (e != null) {
                    arrayList.add(e);
                }
            }
            int i2 = 0;
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                for (String str2 : (String[]) array) {
                    try {
                        supportSQLiteDatabase.execSQL(str2);
                    } catch (Exception e2) {
                        k12.g(null, e2, 3);
                    }
                }
                z65 z652 = tapDatabase.f1495a;
                z652.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<Class<?>, h75> entry2 : z652.f12859a.entrySet()) {
                    h75 value = entry2.getValue();
                    String str3 = value.b;
                    if (str3 != null) {
                        l0b[] l0bArr = value.c;
                        if (l0bArr.length == 0) {
                            i = 1;
                        } else {
                            i = i2;
                        }
                        if (i == 0) {
                            int length = l0bArr.length;
                            int i3 = i2;
                            while (i3 < length) {
                                l0b l0b = l0bArr[i3];
                                ArrayList arrayList3 = new ArrayList();
                                StringBuilder sb = new StringBuilder();
                                sb.append(TableInfo.Index.DEFAULT_PREFIX.concat(str3));
                                Intrinsics.checkExpressionValueIsNotNull(sb, "StringBuilder()\n        …end(\"index_${tableName}\")");
                                String[] value2 = l0b.value();
                                int length2 = value2.length;
                                for (int i4 = i2; i4 < length2; i4++) {
                                    String str4 = value2[i4];
                                    sb.append("_" + str4);
                                    arrayList3.add(str4);
                                }
                                String sb2 = sb.toString();
                                Intrinsics.checkExpressionValueIsNotNull(sb2, "indexNameBuilder.toString()");
                                Intrinsics.checkParameterIsNotNull(sb2, "indexName");
                                Intrinsics.checkParameterIsNotNull(str3, "tableName");
                                if (str3.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str = null;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("CREATE INDEX IF NOT EXISTS " + sb2 + " ON " + str3);
                                    Intrinsics.checkExpressionValueIsNotNull(sb3, "StringBuilder()\n        …indexName ON $tableName\")");
                                    if (!arrayList3.isEmpty()) {
                                        sb3.append("(");
                                        Iterator it = arrayList3.iterator();
                                        int i5 = 0;
                                        while (it.hasNext()) {
                                            Object next = it.next();
                                            int i6 = i5 + 1;
                                            if (i5 < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            String str5 = (String) next;
                                            if (i5 == 0) {
                                                sb3.append(str5);
                                            } else {
                                                sb3.append(", " + str5);
                                            }
                                            i5 = i6;
                                        }
                                        sb3.append(")");
                                    }
                                    str = sb3.toString();
                                }
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                i3++;
                                i2 = 0;
                            }
                        }
                    }
                    i2 = 0;
                }
                Object[] array2 = arrayList2.toArray(new String[i2]);
                if (array2 != null) {
                    String[] strArr = (String[]) array2;
                    int length3 = strArr.length;
                    while (i2 < length3) {
                        try {
                            supportSQLiteDatabase.execSQL(strArr[i2]);
                        } catch (Exception e3) {
                            k12.g(null, e3, 3);
                        }
                        i2++;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void onDowngrade(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
            TapDatabase.this.c.e.c(i, i2);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void onUpgrade(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
            String[] strArr;
            h75 h75;
            Map<String, a75> map;
            Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "db");
            if (i < i2) {
                z65 z65 = TapDatabase.this.f1495a;
                z65.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap<Class<?>, h75> hashMap = z65.f12859a;
                Set<Map.Entry<Class<?>, h75>> entrySet = hashMap.entrySet();
                Intrinsics.checkExpressionValueIsNotNull(entrySet, "mDbTableMap.entries");
                Iterator<Map.Entry<Class<?>, h75>> it = entrySet.iterator();
                while (true) {
                    ArrayList arrayList2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Class<?>, h75> next = it.next();
                    Class<?> key = next.getKey();
                    if (next.getValue().f4942a > i) {
                        String e = z65.e(key);
                        if (e != null) {
                            arrayList.add(e);
                        }
                    } else {
                        if (!(key == null || (h75 = hashMap.get(key)) == null)) {
                            Intrinsics.checkExpressionValueIsNotNull(h75, "mDbTableMap[dbClass] ?: return null");
                            String str = h75.b;
                            if (!TextUtils.isEmpty(str) && (map = z65.b.get(key)) != null) {
                                Intrinsics.checkExpressionValueIsNotNull(map, "mDbColumnMap[dbClass] ?: return null");
                                arrayList2 = new ArrayList();
                                for (Map.Entry<String, a75> entry : map.entrySet()) {
                                    a75 value = entry.getValue();
                                    if (!TextUtils.isEmpty(entry.getKey()) && value.f1813a > i) {
                                        StringBuilder a2 = yxh.a("alter table ", str, " add column ");
                                        a2.append(value.b);
                                        a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                                        a2.append(z65.d(value.c));
                                        if (value.d) {
                                            a2.append(" not null unique");
                                        }
                                        Object c = z65.c(value.c, value.e);
                                        if (c != null) {
                                            a2.append(" default ");
                                            a2.append(c);
                                        }
                                        arrayList2.add(a2.toString());
                                    }
                                }
                            }
                        }
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            arrayList.addAll(arrayList2);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    strArr = null;
                } else {
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        strArr = (String[]) array;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                if (strArr != null) {
                    for (String str2 : strArr) {
                        try {
                            supportSQLiteDatabase.execSQL(str2);
                        } catch (Exception e2) {
                            k12.g(null, e2, 3);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: TapDatabase.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ExecutorService> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    /* compiled from: TapDatabase.kt */
    /* loaded from: classes6.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public final SupportSQLiteDatabase f1497a;
        public final g8a b;

        public b(SupportSQLiteDatabase supportSQLiteDatabase, z65 z65) {
            Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "mDb");
            Intrinsics.checkParameterIsNotNull(z65, "mParser");
            this.f1497a = supportSQLiteDatabase;
            this.b = z65;
        }

        public final int a(Class cls, String str) {
            Intrinsics.checkParameterIsNotNull(cls, "classType");
            g8a g8a = this.b;
            Intrinsics.checkParameterIsNotNull(g8a, "parser");
            Intrinsics.checkParameterIsNotNull(cls, "dbClass");
            SupportSQLiteDatabase supportSQLiteDatabase = this.f1497a;
            Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "db");
            String b = g8a.b(cls);
            if (TextUtils.isEmpty(b)) {
                return 0;
            }
            return supportSQLiteDatabase.delete(b, str, null);
        }

        public final void b(String str) {
            Intrinsics.checkParameterIsNotNull(str, "sql");
            try {
                this.f1497a.execSQL(str);
            } catch (Exception e) {
                k12.g(null, e, 3);
            }
        }

        public final Long[] c(List<? extends Object> list, ITapDatabase$InsertType iTapDatabase$InsertType) {
            Intrinsics.checkParameterIsNotNull(list, "entityList");
            Intrinsics.checkParameterIsNotNull(iTapDatabase$InsertType, "insertType");
            return gd3.c(this.b, this.f1497a, list, iTapDatabase$InsertType);
        }

        public final ArrayList d(xai xai, Class cls) {
            Intrinsics.checkParameterIsNotNull(xai, "queryParam");
            Intrinsics.checkParameterIsNotNull(cls, "classType");
            return gd3.a(this.b, cls, this.f1497a, xai);
        }

        public final void e(ContentValues contentValues, String str, Class cls) {
            Intrinsics.checkParameterIsNotNull(contentValues, "values");
            Intrinsics.checkParameterIsNotNull(cls, "classType");
            SupportSQLiteDatabase supportSQLiteDatabase = this.f1497a;
            g8a g8a = this.b;
            Intrinsics.checkParameterIsNotNull(g8a, "parser");
            Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "db");
            Intrinsics.checkParameterIsNotNull(contentValues, "values");
            Intrinsics.checkParameterIsNotNull(cls, "classType");
            String b = g8a.b(cls);
            if (!TextUtils.isEmpty(b)) {
                try {
                    supportSQLiteDatabase.update(b, 5, contentValues, str, null);
                } catch (Exception e) {
                    k12.g(null, e, 3);
                }
            }
        }
    }

    public TapDatabase(Context context, b75 b75) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(b75, "dbConfig");
        this.c = b75;
        z65 z65 = new z65();
        this.f1495a = z65;
        context = context instanceof Activity ? ((Activity) context).getApplicationContext() : context;
        z65.f(b75.c);
        SupportSQLiteOpenHelper create = new FrameworkSQLiteOpenHelperFactory().create(SupportSQLiteOpenHelper.Configuration.builder(context).name(b75.f2236a).callback(new Callback(b75.b)).build());
        Intrinsics.checkExpressionValueIsNotNull(create, "factory.create(\n        …       .build()\n        )");
        this.b = create;
    }

    public final void a() {
        if (this.c.d && Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw new RuntimeException("should not run sqlite on main thread");
        }
    }

    public final int b(Class cls, String str) {
        Intrinsics.checkParameterIsNotNull(cls, "classType");
        a();
        try {
            SupportSQLiteDatabase writableDatabase = this.b.getWritableDatabase();
            z65 z65 = this.f1495a;
            Intrinsics.checkExpressionValueIsNotNull(writableDatabase, "db");
            Intrinsics.checkParameterIsNotNull(z65, "parser");
            Intrinsics.checkParameterIsNotNull(cls, "dbClass");
            Intrinsics.checkParameterIsNotNull(writableDatabase, "db");
            String b2 = z65.b(cls);
            if (TextUtils.isEmpty(b2)) {
                return 0;
            }
            writableDatabase.delete(b2, str, null);
            return 0;
        } catch (Exception e) {
            if (!(e instanceof SQLiteDowngradeException)) {
                k12.g(null, e, 3);
                return 0;
            }
            throw e;
        }
    }

    public final void c(h8a h8a) {
        Throwable th;
        SupportSQLiteDatabase supportSQLiteDatabase;
        Exception e;
        Intrinsics.checkParameterIsNotNull(h8a, Constants.METHOD_CALLBACK);
        SupportSQLiteDatabase supportSQLiteDatabase2 = null;
        try {
            supportSQLiteDatabase = this.b.getWritableDatabase();
            if (supportSQLiteDatabase != null) {
                try {
                    try {
                        supportSQLiteDatabase.beginTransaction();
                        h8a.a(new b(supportSQLiteDatabase, this.f1495a));
                        supportSQLiteDatabase.setTransactionSuccessful();
                    } catch (Exception e2) {
                        e = e2;
                        if (!(e instanceof SQLiteDowngradeException)) {
                            k12.g(null, e, 3);
                            if (supportSQLiteDatabase == null) {
                                return;
                            }
                            s6o.f(supportSQLiteDatabase);
                        }
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    supportSQLiteDatabase2 = supportSQLiteDatabase;
                    if (supportSQLiteDatabase2 != null) {
                        s6o.f(supportSQLiteDatabase2);
                    }
                    throw th;
                }
            }
            if (supportSQLiteDatabase == null) {
                return;
            }
        } catch (Exception e3) {
            e = e3;
            supportSQLiteDatabase = null;
        } catch (Throwable th3) {
            th = th3;
        }
        s6o.f(supportSQLiteDatabase);
    }

    public final void d(String str) {
        Intrinsics.checkParameterIsNotNull(str, "sql");
        a();
        try {
            this.b.getWritableDatabase().execSQL(str);
        } catch (Exception e) {
            if (!(e instanceof SQLiteDowngradeException)) {
                k12.g(null, e, 3);
                return;
            }
            throw e;
        }
    }

    public final Long[] e(List<? extends Object> list, ITapDatabase$InsertType iTapDatabase$InsertType) {
        Intrinsics.checkParameterIsNotNull(list, "entityList");
        Intrinsics.checkParameterIsNotNull(iTapDatabase$InsertType, "insertType");
        a();
        try {
            SupportSQLiteDatabase writableDatabase = this.b.getWritableDatabase();
            z65 z65 = this.f1495a;
            Intrinsics.checkExpressionValueIsNotNull(writableDatabase, "db");
            return gd3.c(z65, writableDatabase, list, iTapDatabase$InsertType);
        } catch (Exception e) {
            if (!(e instanceof SQLiteDowngradeException)) {
                k12.g(null, e, 3);
                return null;
            }
            throw e;
        }
    }

    public final ArrayList f(xai xai, Class cls) {
        Intrinsics.checkParameterIsNotNull(xai, "queryParam");
        Intrinsics.checkParameterIsNotNull(cls, "classType");
        a();
        try {
            SupportSQLiteDatabase readableDatabase = this.b.getReadableDatabase();
            z65 z65 = this.f1495a;
            Intrinsics.checkExpressionValueIsNotNull(readableDatabase, "db");
            return gd3.a(z65, cls, readableDatabase, xai);
        } catch (Exception e) {
            if (!(e instanceof SQLiteDowngradeException)) {
                k12.g(null, e, 3);
                return null;
            }
            throw e;
        }
    }

    public final int g(Class<?> cls, String str) {
        Intrinsics.checkParameterIsNotNull(cls, "classType");
        a();
        try {
            SupportSQLiteDatabase readableDatabase = this.b.getReadableDatabase();
            z65 z65 = this.f1495a;
            Intrinsics.checkExpressionValueIsNotNull(readableDatabase, "db");
            return gd3.e(readableDatabase, z65, cls, str);
        } catch (Exception e) {
            if (!(e instanceof SQLiteDowngradeException)) {
                k12.g(null, e, 3);
                return 0;
            }
            throw e;
        }
    }

    public final void h(ContentValues contentValues, String str, Class cls) {
        Intrinsics.checkParameterIsNotNull(contentValues, "values");
        Intrinsics.checkParameterIsNotNull(cls, "classType");
        a();
        try {
            SupportSQLiteDatabase writableDatabase = this.b.getWritableDatabase();
            z65 z65 = this.f1495a;
            Intrinsics.checkExpressionValueIsNotNull(writableDatabase, "db");
            Intrinsics.checkParameterIsNotNull(z65, "parser");
            Intrinsics.checkParameterIsNotNull(writableDatabase, "db");
            Intrinsics.checkParameterIsNotNull(contentValues, "values");
            Intrinsics.checkParameterIsNotNull(cls, "classType");
            String b2 = z65.b(cls);
            if (!TextUtils.isEmpty(b2)) {
                try {
                    writableDatabase.update(b2, 5, contentValues, str, null);
                } catch (Exception e) {
                    k12.g(null, e, 3);
                }
            }
        } catch (Exception e2) {
            if (!(e2 instanceof SQLiteDowngradeException)) {
                k12.g(null, e2, 3);
                return;
            }
            throw e2;
        }
    }
}
