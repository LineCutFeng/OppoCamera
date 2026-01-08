package com.heytap.nearx.cloudconfig.impl;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.EntityProvider;
import com.heytap.nearx.cloudconfig.api.QueryConverter;
import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.oplus.aiunit.vision.gc7;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryExecutor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000 !*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001!B\u0017\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J&\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0014H\u0002J2\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00010\u001aH\u0002J'\u0010\u001b\u001a\u0004\u0018\u0001H\u001c\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fJ%\u0010 \u001a\u0004\u0018\u0001H\u001c\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0004¢\u0006\u0002\u0010\u001fR\u0014\u0010\b\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0012\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/QueryExecutor;", ExifInterface.GPS_DIRECTION_TRUE, "", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCode", "", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "TAG", "getTAG", "()Ljava/lang/String;", "getConfigCode", "entityProvider", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "isQueryConverted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "convertQueryParams", "", "queryConverter", "queryMap", "", "entityConverter", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter;", AIAskManager.KEY_QUERY_PARAMS, "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "entityClass", "Ljava/lang/Class;", "queryEntities", "R", "adapter", "Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;)Ljava/lang/Object;", "realQuery", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public class QueryExecutor<T> {
    public static final Companion Companion = new Companion(null);
    private final String TAG;
    private final CloudConfigCtrl cloudConfig;
    private final String configCode;
    private final EntityProvider<?> entityProvider;
    private final AtomicBoolean isQueryConverted = new AtomicBoolean(false);

    /* compiled from: QueryExecutor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/QueryExecutor$Companion;", "", "()V", "newQuery", "Lcom/heytap/nearx/cloudconfig/impl/QueryExecutor;", ExifInterface.GPS_DIRECTION_TRUE, "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCode", "", "async", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ QueryExecutor newQuery$default(Companion companion, CloudConfigCtrl cloudConfigCtrl, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.newQuery(cloudConfigCtrl, str, z);
        }

        public final <T> QueryExecutor<T> newQuery(CloudConfigCtrl cloudConfigCtrl, String str, boolean z) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
            Intrinsics.checkParameterIsNotNull(str, "configCode");
            if (z) {
                return new ObservableQueryExecutor(cloudConfigCtrl, str);
            }
            return new QueryExecutor<>(cloudConfigCtrl, str);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public QueryExecutor(CloudConfigCtrl cloudConfigCtrl, String str) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        this.cloudConfig = cloudConfigCtrl;
        this.configCode = str;
        this.TAG = gc7.a("Observable[", str, ']');
        EntityProvider<?> newEntityProvider$com_heytap_nearx_cloudconfig$default = CloudConfigCtrl.newEntityProvider$com_heytap_nearx_cloudconfig$default(cloudConfigCtrl, str, 0, false, 4, null);
        if (newEntityProvider$com_heytap_nearx_cloudconfig$default != null) {
            this.entityProvider = newEntityProvider$com_heytap_nearx_cloudconfig$default;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.api.EntityProvider<kotlin.Any>");
    }

    private final void convertQueryParams(Object obj, Map<String, String> map) {
        boolean z;
        if (map == null || map.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (obj instanceof QueryConverter)) {
            map.clear();
            map.putAll((Map) ((QueryConverter) obj).convertQuery(map));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002b, code lost:
        if (r1 != false) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <T> com.heytap.nearx.cloudconfig.api.EntityConverter<T, java.lang.Object> entityConverter(com.heytap.nearx.cloudconfig.bean.EntityQueryParams r4, java.lang.Class<T> r5) {
        /*
            r3 = this;
            com.heytap.nearx.cloudconfig.CloudConfigCtrl r0 = r3.cloudConfig
            java.lang.reflect.Type r1 = r4.entityType()
            com.heytap.nearx.cloudconfig.api.EntityConverter r5 = r0.entityConverter(r5, r1)
            java.util.Map r0 = r4.getQueryMap()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r0 = r1
            goto L_0x001c
        L_0x001b:
            r0 = r2
        L_0x001c:
            if (r0 == 0) goto L_0x002e
            java.util.Map r0 = r4.getQueryLike()
            if (r0 == 0) goto L_0x002a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            if (r1 == 0) goto L_0x002e
            goto L_0x004a
        L_0x002e:
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.isQueryConverted
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0037
            goto L_0x004a
        L_0x0037:
            java.util.Map r0 = r4.getQueryMap()
            r3.convertQueryParams(r5, r0)
            java.util.Map r4 = r4.getQueryLike()
            r3.convertQueryParams(r5, r4)
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.isQueryConverted
            r3.set(r2)
        L_0x004a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.QueryExecutor.entityConverter(com.heytap.nearx.cloudconfig.bean.EntityQueryParams, java.lang.Class):com.heytap.nearx.cloudconfig.api.EntityConverter");
    }

    public static /* synthetic */ Object queryEntities$default(QueryExecutor queryExecutor, EntityQueryParams entityQueryParams, IDataWrapper iDataWrapper, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                iDataWrapper = IDataWrapper.Companion.getDefault$com_heytap_nearx_cloudconfig();
            }
            return queryExecutor.queryEntities(entityQueryParams, iDataWrapper);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryEntities");
    }

    public final String getConfigCode() {
        return this.configCode;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public <R> R queryEntities(EntityQueryParams entityQueryParams, IDataWrapper iDataWrapper) {
        Intrinsics.checkParameterIsNotNull(entityQueryParams, AIAskManager.KEY_QUERY_PARAMS);
        Intrinsics.checkParameterIsNotNull(iDataWrapper, "adapter");
        return (R) realQuery(entityQueryParams, iDataWrapper);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x006a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <R> R realQuery(com.heytap.nearx.cloudconfig.bean.EntityQueryParams r8, com.heytap.nearx.cloudconfig.impl.IDataWrapper r9) {
        /*
            r7 = this;
            java.lang.String r0 = "Query["
            java.lang.String r1 = "queryParams"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r1)
            java.lang.String r1 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r1)
            r1 = 93
            com.heytap.nearx.cloudconfig.api.EntityProvider<?> r2 = r7.entityProvider     // Catch: Exception -> 0x00c1
            boolean r3 = r2 instanceof com.heytap.nearx.cloudconfig.impl.EntityDBProvider     // Catch: Exception -> 0x00c1
            if (r3 == 0) goto L_0x0050
            java.lang.Class<com.heytap.nearx.cloudconfig.bean.CoreEntity> r2 = com.heytap.nearx.cloudconfig.bean.CoreEntity.class
            com.heytap.nearx.cloudconfig.api.EntityConverter r2 = r7.entityConverter(r8, r2)     // Catch: Exception -> 0x00c1
            com.heytap.nearx.cloudconfig.api.EntityProvider<?> r3 = r7.entityProvider     // Catch: Exception -> 0x00c1
            com.heytap.nearx.cloudconfig.impl.EntityDBProvider r3 = (com.heytap.nearx.cloudconfig.impl.EntityDBProvider) r3     // Catch: Exception -> 0x00c1
            java.util.List r3 = r3.queryEntities(r8)     // Catch: Exception -> 0x00c1
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: Exception -> 0x00c1
            java.util.List r3 = kotlin.collections.CollectionsKt.filterNotNull(r3)     // Catch: Exception -> 0x00c1
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: Exception -> 0x00c1
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: Exception -> 0x00c1
            int r5 = kotlin.collections.CollectionsKt.h(r3)     // Catch: Exception -> 0x00c1
            r4.<init>(r5)     // Catch: Exception -> 0x00c1
            java.util.Iterator r3 = r3.iterator()     // Catch: Exception -> 0x00c1
        L_0x0037:
            boolean r5 = r3.hasNext()     // Catch: Exception -> 0x00c1
            if (r5 == 0) goto L_0x006a
            java.lang.Object r5 = r3.next()     // Catch: Exception -> 0x00c1
            com.heytap.nearx.cloudconfig.bean.CoreEntity r5 = (com.heytap.nearx.cloudconfig.bean.CoreEntity) r5     // Catch: Exception -> 0x00c1
            if (r2 == 0) goto L_0x004c
            java.lang.Object r6 = r2.convert(r5)     // Catch: Exception -> 0x00c1
            if (r6 == 0) goto L_0x004c
            r5 = r6
        L_0x004c:
            r4.add(r5)     // Catch: Exception -> 0x00c1
            goto L_0x0037
        L_0x0050:
            boolean r3 = r2 instanceof com.heytap.nearx.cloudconfig.impl.EntityPluginFileProvider     // Catch: Exception -> 0x00c1
            if (r3 == 0) goto L_0x005b
            com.heytap.nearx.cloudconfig.impl.EntityPluginFileProvider r2 = (com.heytap.nearx.cloudconfig.impl.EntityPluginFileProvider) r2     // Catch: Exception -> 0x00c1
            java.util.List r4 = r2.queryEntities(r8)     // Catch: Exception -> 0x00c1
            goto L_0x006a
        L_0x005b:
            boolean r3 = r2 instanceof com.heytap.nearx.cloudconfig.impl.EntityFileProvider     // Catch: Exception -> 0x00c1
            if (r3 == 0) goto L_0x0066
            com.heytap.nearx.cloudconfig.impl.EntityFileProvider r2 = (com.heytap.nearx.cloudconfig.impl.EntityFileProvider) r2     // Catch: Exception -> 0x00c1
            java.util.List r4 = r2.queryEntities(r8)     // Catch: Exception -> 0x00c1
            goto L_0x006a
        L_0x0066:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: Exception -> 0x00c1
        L_0x006a:
            com.heytap.nearx.cloudconfig.CloudConfigCtrl r2 = r7.cloudConfig     // Catch: Exception -> 0x00c1
            com.oplus.aiunit.vision.j0c r2 = r2.getLogger()     // Catch: Exception -> 0x00c1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c1
            r3.<init>()     // Catch: Exception -> 0x00c1
            r3.append(r0)     // Catch: Exception -> 0x00c1
            java.lang.String r5 = r7.configCode     // Catch: Exception -> 0x00c1
            r3.append(r5)     // Catch: Exception -> 0x00c1
            r3.append(r1)     // Catch: Exception -> 0x00c1
            java.lang.String r3 = r3.toString()     // Catch: Exception -> 0x00c1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c1
            r5.<init>()     // Catch: Exception -> 0x00c1
            r6 = 10
            r5.append(r6)     // Catch: Exception -> 0x00c1
            r5.append(r8)     // Catch: Exception -> 0x00c1
            java.lang.String r6 = ", \nEntityProvider："
            r5.append(r6)     // Catch: Exception -> 0x00c1
            com.heytap.nearx.cloudconfig.api.EntityProvider<?> r6 = r7.entityProvider     // Catch: Exception -> 0x00c1
            java.lang.Class r6 = r6.getClass()     // Catch: Exception -> 0x00c1
            java.lang.String r6 = r6.getSimpleName()     // Catch: Exception -> 0x00c1
            r5.append(r6)     // Catch: Exception -> 0x00c1
            java.lang.String r6 = ", \nQueryResult："
            r5.append(r6)     // Catch: Exception -> 0x00c1
            r5.append(r4)     // Catch: Exception -> 0x00c1
            java.lang.String r5 = r5.toString()     // Catch: Exception -> 0x00c1
            com.oplus.aiunit.vision.j0c.g(r2, r3, r5)     // Catch: Exception -> 0x00c1
            if (r4 == 0) goto L_0x00b9
            java.lang.Object r7 = r9.wrap(r8, r4)     // Catch: Exception -> 0x00c1
            goto L_0x00e7
        L_0x00b9:
            kotlin.TypeCastException r2 = new kotlin.TypeCastException     // Catch: Exception -> 0x00c1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<T>"
            r2.<init>(r3)     // Catch: Exception -> 0x00c1
            throw r2     // Catch: Exception -> 0x00c1
        L_0x00c1:
            r2 = move-exception
            com.heytap.nearx.cloudconfig.CloudConfigCtrl r3 = r7.cloudConfig
            com.oplus.aiunit.vision.j0c r3 = r3.getLogger()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            java.lang.String r7 = r7.configCode
            java.lang.String r7 = com.oplus.aiunit.vision.q15.a(r4, r7, r1)
            java.lang.String r0 = "query entities failed , reason is "
            java.lang.String r0 = com.oplus.aiunit.vision.sn4.a(r0, r2)
            r1 = 0
            r2 = 12
            com.oplus.aiunit.vision.j0c.d(r3, r7, r0, r1, r2)
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
            java.lang.Object r7 = r9.wrap(r8, r7)
        L_0x00e7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.QueryExecutor.realQuery(com.heytap.nearx.cloudconfig.bean.EntityQueryParams, com.heytap.nearx.cloudconfig.impl.IDataWrapper):java.lang.Object");
    }
}
