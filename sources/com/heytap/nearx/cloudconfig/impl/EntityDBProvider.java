package com.heytap.nearx.cloudconfig.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.net.HttpHeaders;
import com.heytap.nearx.cloudconfig.api.EntityProvider;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.bean.ConfigTraceKt;
import com.heytap.nearx.cloudconfig.bean.CoreEntity;
import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.heytap.nearx.cloudconfig.db.CloudSQLiteDbHelper;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.mu4;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityDBProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0002J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001eH\u0003¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0016J*\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010#\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0%H\u0002J\u0012\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b*\u00020\"H\u0002R\u000e\u0010\b\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntityDBProvider;", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "Lcom/heytap/nearx/cloudconfig/bean/CoreEntity;", "context", "Landroid/content/Context;", "configTrace", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;)V", "TAG", "", "configName", "db", "Landroid/database/sqlite/SQLiteDatabase;", "queryingCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "clearDatabase", "", "path", "ensureDatabase", "hasInit", "", "onConfigChanged", "configId", "version", "", "openDatabase", "queryConfig", "", "selection", "selectionArgs", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", "queryEntities", AIAskManager.KEY_QUERY_PARAMS, "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "selectorKey", "selectorValue", "", "buildQueryParam", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class EntityDBProvider implements EntityProvider<CoreEntity> {
    private String configName;
    private final ConfigTrace configTrace;
    private final Context context;
    private volatile SQLiteDatabase db;
    private final String TAG = "EntityDBProvider";
    private final AtomicInteger queryingCount = new AtomicInteger(0);

    public EntityDBProvider(Context context, ConfigTrace configTrace) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(configTrace, "configTrace");
        this.context = context;
        this.configTrace = configTrace;
        this.configName = configName(configTrace.getConfigPath());
    }

    private final List<CoreEntity> buildQueryParam(EntityQueryParams entityQueryParams) {
        boolean z;
        Map<String, String> queryMap = entityQueryParams.getQueryMap();
        boolean z2 = false;
        if (queryMap == null || queryMap.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return queryParams("=", entityQueryParams.getQueryMap());
        }
        Map<String, String> queryLike = entityQueryParams.getQueryLike();
        if (queryLike == null || queryLike.isEmpty()) {
            z2 = true;
        }
        if (z2) {
            return queryConfig(null, null);
        }
        return queryParams("LIKE", entityQueryParams.getQueryLike());
    }

    private final void clearDatabase() {
        SQLiteDatabase sQLiteDatabase = this.db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.db = null;
    }

    private final String configName(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        String name = new File(str).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "File(it).name");
        return name;
    }

    private final void ensureDatabase() {
        boolean z;
        if (this.db == null && ConfigTraceKt.isExist(this.configTrace.getState())) {
            String configName = configName(this.configTrace.getConfigPath());
            this.configName = configName;
            if (configName == null || configName.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                File databasePath = this.context.getDatabasePath(this.configName);
                if (databasePath == null || databasePath.exists()) {
                    openDatabase();
                }
            }
        }
    }

    private final void openDatabase() {
        if (this.db == null) {
            synchronized (this) {
                if (this.db == null) {
                    this.db = new CloudSQLiteDbHelper(this.context, this.configName, 1).getWritableDatabase();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @SuppressLint({HttpHeaders.RANGE})
    private final List<CoreEntity> queryConfig(String str, String[] strArr) {
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = this.db;
        if (sQLiteDatabase != null) {
            cursor = sQLiteDatabase.query(CoreEntity.TABLE, null, str, strArr, null, null, null);
        } else {
            cursor = null;
        }
        if (cursor == null) {
            return arrayList;
        }
        while (cursor.moveToNext()) {
            arrayList.add(new CoreEntity(0, mu4.a(cursor, CoreEntity.DATA1, "cursor.getString(cursor.…nIndex(CoreEntity.DATA1))"), mu4.a(cursor, CoreEntity.DATA2, "cursor.getString(cursor.…nIndex(CoreEntity.DATA2))"), mu4.a(cursor, CoreEntity.DATA3, "cursor.getString(cursor.…nIndex(CoreEntity.DATA3))"), mu4.a(cursor, CoreEntity.DATA4, "cursor.getString(cursor.…nIndex(CoreEntity.DATA4))"), mu4.a(cursor, CoreEntity.DATA5, "cursor.getString(cursor.…nIndex(CoreEntity.DATA5))"), mu4.a(cursor, CoreEntity.DATA6, "cursor.getString(cursor.…nIndex(CoreEntity.DATA6))"), mu4.a(cursor, CoreEntity.DATA7, "cursor.getString(cursor.…nIndex(CoreEntity.DATA7))"), mu4.a(cursor, CoreEntity.DATA8, "cursor.getString(cursor.…nIndex(CoreEntity.DATA8))"), mu4.a(cursor, CoreEntity.DATA9, "cursor.getString(cursor.…nIndex(CoreEntity.DATA9))"), mu4.a(cursor, CoreEntity.DATA10, "cursor.getString(cursor.…Index(CoreEntity.DATA10))"), mu4.a(cursor, CoreEntity.DATA11, "cursor.getString(cursor.…Index(CoreEntity.DATA11))"), mu4.a(cursor, CoreEntity.DATA12, "cursor.getString(cursor.…Index(CoreEntity.DATA12))"), mu4.a(cursor, CoreEntity.DATA13, "cursor.getString(cursor.…Index(CoreEntity.DATA13))"), mu4.a(cursor, CoreEntity.DATA14, "cursor.getString(cursor.…Index(CoreEntity.DATA14))"), mu4.a(cursor, CoreEntity.DATA15, "cursor.getString(cursor.…Index(CoreEntity.DATA15))"), mu4.a(cursor, CoreEntity.DATA16, "cursor.getString(cursor.…Index(CoreEntity.DATA16))"), mu4.a(cursor, CoreEntity.DATA17, "cursor.getString(cursor.…Index(CoreEntity.DATA17))"), mu4.a(cursor, CoreEntity.DATA18, "cursor.getString(cursor.…Index(CoreEntity.DATA18))"), mu4.a(cursor, CoreEntity.DATA19, "cursor.getString(cursor.…Index(CoreEntity.DATA19))"), mu4.a(cursor, CoreEntity.DATA20, "cursor.getString(cursor.…Index(CoreEntity.DATA20))")));
        }
        cursor.close();
        return arrayList;
    }

    private final List<CoreEntity> queryParams(String str, Map<String, String> map) {
        String str2 = CollectionsKt___CollectionsKt.joinToString$default(map.keySet(), if3.a(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str, " ? and "), null, null, 0, null, EntityDBProvider$queryParams$where$1.INSTANCE, 30, null) + ' ' + str + " ?";
        if (Intrinsics.areEqual(str, "LIKE")) {
            Collection<String> values = map.values();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                arrayList.add("%" + ((String) it.next()) + '%');
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return queryConfig(str2, (String[]) array);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Object[] array2 = map.values().toArray(new String[0]);
        if (array2 != null) {
            return queryConfig(str2, (String[]) array2);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.heytap.nearx.cloudconfig.api.EntityProvider
    public boolean hasInit() {
        return ConfigTraceKt.isExist(this.configTrace.getState());
    }

    @Override // com.heytap.nearx.cloudconfig.api.EntityProvider
    public void onConfigChanged(String str, int i, String str2) {
        boolean z;
        File databasePath;
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(str2, "path");
        String configName = configName(str2);
        if (configName.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (!Intrinsics.areEqual(configName, this.configName)) && (databasePath = this.context.getDatabasePath(configName)) != null && databasePath.exists()) {
            this.configName = configName;
        } else if (i == -1) {
            Scheduler.Companion.executeIO(new Runnable(this, str, str2) { // from class: com.heytap.nearx.cloudconfig.impl.EntityDBProvider$onConfigChanged$1
                final /* synthetic */ String $configId;
                final /* synthetic */ String $path;
                final /* synthetic */ EntityDBProvider this$0;

                {
                    this.this$0 = r1;
                    this.$configId = r2;
                    this.$path = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.configTrace.getDirConfig().clearConfig$com_heytap_nearx_cloudconfig(this.$configId, 1, new File(this.$path));
                }
            });
        }
        if (this.configTrace.getConfigVersion() != i || (!Intrinsics.areEqual(this.configTrace.getConfigPath(), str2))) {
            this.configTrace.setConfigVersion(i);
            this.configTrace.setConfigPath(str2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003b A[Catch: Exception -> 0x0052, all -> 0x0050, TRY_LEAVE, TryCatch #1 {Exception -> 0x0052, blocks: (B:7:0x001d, B:9:0x002e, B:16:0x003b), top: B:33:0x001d, outer: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    @Override // com.heytap.nearx.cloudconfig.api.EntityProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.heytap.nearx.cloudconfig.bean.CoreEntity> queryEntities(com.heytap.nearx.cloudconfig.bean.EntityQueryParams r11) {
        /*
            r10 = this;
            java.lang.String r0 = "queryEntities error ,message : "
            java.lang.String r1 = "queryParams"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r11, r1)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            com.heytap.nearx.cloudconfig.bean.ConfigTrace r2 = r10.configTrace
            int r2 = r2.getState()
            boolean r2 = com.heytap.nearx.cloudconfig.bean.ConfigTraceKt.isExist(r2)
            if (r2 != 0) goto L_0x001c
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            return r10
        L_0x001c:
            r2 = 0
            java.util.concurrent.atomic.AtomicInteger r3 = r10.queryingCount     // Catch: Exception -> 0x0052, all -> 0x0050
            r3.incrementAndGet()     // Catch: Exception -> 0x0052, all -> 0x0050
            r10.ensureDatabase()     // Catch: Exception -> 0x0052, all -> 0x0050
            java.util.List r11 = r10.buildQueryParam(r11)     // Catch: Exception -> 0x0052, all -> 0x0050
            r3 = r11
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: Exception -> 0x0052, all -> 0x0050
            if (r3 == 0) goto L_0x0037
            boolean r3 = r3.isEmpty()     // Catch: Exception -> 0x0052, all -> 0x0050
            if (r3 == 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r3 = r2
            goto L_0x0038
        L_0x0037:
            r3 = 1
        L_0x0038:
            if (r3 != 0) goto L_0x003b
            goto L_0x003f
        L_0x003b:
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()     // Catch: Exception -> 0x0052, all -> 0x0050
        L_0x003f:
            java.util.concurrent.atomic.AtomicInteger r0 = r10.queryingCount
            r0.decrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r0 = r10.queryingCount
            int r0 = r0.get()
            if (r0 > 0) goto L_0x004f
            r10.clearDatabase()
        L_0x004f:
            return r11
        L_0x0050:
            r11 = move-exception
            goto L_0x0080
        L_0x0052:
            r11 = move-exception
            com.heytap.nearx.cloudconfig.util.LogUtils r3 = com.heytap.nearx.cloudconfig.util.LogUtils.INSTANCE     // Catch: all -> 0x0050
            java.lang.String r4 = r10.TAG     // Catch: all -> 0x0050
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0050
            r5.<init>(r0)     // Catch: all -> 0x0050
            java.lang.String r11 = r11.getMessage()     // Catch: all -> 0x0050
            r5.append(r11)     // Catch: all -> 0x0050
            java.lang.String r5 = r5.toString()     // Catch: all -> 0x0050
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: all -> 0x0050
            r8 = 4
            r9 = 0
            com.heytap.nearx.cloudconfig.util.LogUtils.e$default(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x0050
            java.util.concurrent.atomic.AtomicInteger r11 = r10.queryingCount
            r11.decrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r11 = r10.queryingCount
            int r11 = r11.get()
            if (r11 > 0) goto L_0x007f
            r10.clearDatabase()
        L_0x007f:
            return r1
        L_0x0080:
            java.util.concurrent.atomic.AtomicInteger r0 = r10.queryingCount
            r0.decrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r0 = r10.queryingCount
            int r0 = r0.get()
            if (r0 > 0) goto L_0x0090
            r10.clearDatabase()
        L_0x0090:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.EntityDBProvider.queryEntities(com.heytap.nearx.cloudconfig.bean.EntityQueryParams):java.util.List");
    }
}
