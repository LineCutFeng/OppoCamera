package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* compiled from: TrackCommonDaoImpl.kt */
/* loaded from: classes11.dex */
public final class wlm implements vlm {
    public static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(wlm.class), "appIdsCache", "getAppIdsCache()Ljava/util/concurrent/CopyOnWriteArraySet;"))};

    /* renamed from: a  reason: collision with root package name */
    public final Object f11755a = new Object();
    public final Lazy b = LazyKt.lazy(a.INSTANCE);
    public final TapDatabase c;

    /* compiled from: TrackCommonDaoImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<CopyOnWriteArraySet<Long>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArraySet<Long> invoke() {
            return new CopyOnWriteArraySet<>();
        }
    }

    public wlm(TapDatabase tapDatabase) {
        Intrinsics.checkParameterIsNotNull(tapDatabase, "database");
        this.c = tapDatabase;
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void a(AppIds appIds) {
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        synchronized (this.f11755a) {
            TapDatabase tapDatabase = this.c;
            if (tapDatabase.f(new xai("app_id=" + appIds.getAppId(), null, null, null, 251), AppIds.class) != null) {
                TapDatabase tapDatabase2 = this.c;
                ContentValues contentValues = new ContentValues();
                contentValues.put(AppIds.UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
                tapDatabase2.h(contentValues, "app_id=" + appIds.getAppId(), AppIds.class);
            } else {
                TapDatabase tapDatabase3 = this.c;
                appIds.setCreateTime(System.currentTimeMillis());
                appIds.setUpdateTime(appIds.getCreateTime());
                tapDatabase3.e(CollectionsKt.listOf(appIds), ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
            }
            KProperty kProperty = d[0];
            ((CopyOnWriteArraySet) this.b.getValue()).add(Long.valueOf(appIds.getAppId()));
        }
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [T, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.vlm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Long[] b() {
        /*
            r10 = this;
            kotlin.reflect.KProperty[] r0 = com.oplus.aiunit.vision.wlm.d
            r1 = 0
            r2 = r0[r1]
            kotlin.Lazy r2 = r10.b
            java.lang.Object r2 = r2.getValue()
            java.util.concurrent.CopyOnWriteArraySet r2 = (java.util.concurrent.CopyOnWriteArraySet) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x0032
            r0 = r0[r1]
            kotlin.Lazy r10 = r10.b
            java.lang.Object r10 = r10.getValue()
            java.util.concurrent.CopyOnWriteArraySet r10 = (java.util.concurrent.CopyOnWriteArraySet) r10
            java.lang.Long[] r0 = new java.lang.Long[r1]
            java.lang.Object[] r10 = r10.toArray(r0)
            if (r10 == 0) goto L_0x002a
            java.lang.Long[] r10 = (java.lang.Long[]) r10
            return r10
        L_0x002a:
            kotlin.TypeCastException r10 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r10.<init>(r0)
            throw r10
        L_0x0032:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            java.lang.Object r2 = r10.f11755a
            monitor-enter(r2)
            com.heytap.baselib.database.TapDatabase r10 = r10.c     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.xai r9 = new com.oplus.aiunit.vision.xai     // Catch: all -> 0x008f
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 255(0xff, float:3.57E-43)
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: all -> 0x008f
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.common.entity.AppIds> r3 = com.oplus.nearx.track.internal.storage.db.common.entity.AppIds.class
            java.util.ArrayList r10 = r10.f(r9, r3)     // Catch: all -> 0x008f
            if (r10 == 0) goto L_0x0088
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x008f
            int r4 = kotlin.collections.CollectionsKt.h(r10)     // Catch: all -> 0x008f
            r3.<init>(r4)     // Catch: all -> 0x008f
            java.util.Iterator r10 = r10.iterator()     // Catch: all -> 0x008f
        L_0x005d:
            boolean r4 = r10.hasNext()     // Catch: all -> 0x008f
            if (r4 == 0) goto L_0x0075
            java.lang.Object r4 = r10.next()     // Catch: all -> 0x008f
            com.oplus.nearx.track.internal.storage.db.common.entity.AppIds r4 = (com.oplus.nearx.track.internal.storage.db.common.entity.AppIds) r4     // Catch: all -> 0x008f
            long r4 = r4.getAppId()     // Catch: all -> 0x008f
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: all -> 0x008f
            r3.add(r4)     // Catch: all -> 0x008f
            goto L_0x005d
        L_0x0075:
            java.lang.Long[] r10 = new java.lang.Long[r1]     // Catch: all -> 0x008f
            java.lang.Object[] r10 = r3.toArray(r10)     // Catch: all -> 0x008f
            if (r10 == 0) goto L_0x0080
            java.lang.Long[] r10 = (java.lang.Long[]) r10     // Catch: all -> 0x008f
            goto L_0x0089
        L_0x0080:
            kotlin.TypeCastException r10 = new kotlin.TypeCastException     // Catch: all -> 0x008f
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r10.<init>(r0)     // Catch: all -> 0x008f
            throw r10     // Catch: all -> 0x008f
        L_0x0088:
            r10 = 0
        L_0x0089:
            r0.element = r10     // Catch: all -> 0x008f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008f
            monitor-exit(r2)
            return r10
        L_0x008f:
            r10 = move-exception
            monitor-exit(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wlm.b():java.lang.Long[]");
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void c(AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        synchronized (this.f11755a) {
            TapDatabase tapDatabase = this.c;
            if (tapDatabase.f(new xai("app_id=" + appConfig.getAppId(), null, null, null, 251), AppConfig.class) != null) {
                TapDatabase tapDatabase2 = this.c;
                ContentValues contentValues = new ContentValues();
                if (!StringsKt.isBlank(appConfig.getCustomHead())) {
                    contentValues.put(AppConfig.CUSTOM_HEAD, appConfig.getCustomHead());
                }
                contentValues.put("channel", appConfig.getChannel());
                tapDatabase2.h(contentValues, "app_id=" + appConfig.getAppId(), AppConfig.class);
            } else {
                this.c.e(CollectionsKt.listOf(appConfig), ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void d(AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        synchronized (this.f11755a) {
            TapDatabase tapDatabase = this.c;
            if (tapDatabase.f(new xai("app_id=" + appConfig.getAppId(), null, null, null, 251), AppConfig.class) != null) {
                TapDatabase tapDatabase2 = this.c;
                ContentValues contentValues = new ContentValues();
                contentValues.put(AppConfig.CUSTOM_HEAD, appConfig.getCustomHead());
                tapDatabase2.h(contentValues, "app_id=" + appConfig.getAppId(), AppConfig.class);
            } else {
                this.c.e(CollectionsKt.listOf(appConfig), ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final AppConfig e(long j) {
        AppConfig appConfig;
        synchronized (this.f11755a) {
            TapDatabase tapDatabase = this.c;
            ArrayList f = tapDatabase.f(new xai("app_id=" + j, null, null, null, 251), AppConfig.class);
            if (f == null || !(!f.isEmpty())) {
                appConfig = null;
            } else {
                appConfig = (AppConfig) f.get(0);
            }
            Unit unit = Unit.INSTANCE;
        }
        return appConfig;
    }
}
