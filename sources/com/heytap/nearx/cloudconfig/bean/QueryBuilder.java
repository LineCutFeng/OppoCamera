package com.heytap.nearx.cloudconfig.bean;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.impl.QueryExecutor;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0001J \u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000bJ&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00170\u0013\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000bJ!\u0010\u0018\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000b¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u0017\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000bJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0013\"\u0004\b\u0000\u0010\u001cH\u0002J\u0015\u0010\u001d\u001a\u0004\u0018\u0001H\u001c\"\u0004\b\u0000\u0010\u001cH\u0002¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00002\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!J\u001a\u0010\"\u001a\u00020\u00002\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rX\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/QueryBuilder;", "", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCode", "", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "collectionType", "Ljava/lang/reflect/Type;", IndexProtocol.CONFIG_DFT_VAL, "entityType", "Ljava/lang/Class;", "queryLike", "", "queryMap", "checkDefaultValue", "", "value", "observable", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", ExifInterface.GPS_DIRECTION_TRUE, "entityClass", "observableList", "", AIAskManager.KEY_QUERY, "(Ljava/lang/Class;)Ljava/lang/Object;", "queryList", "realObservable", "R", "realQuery", "()Ljava/lang/Object;", "where", "condition", "", "whereLike", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class QueryBuilder {
    public static final Companion Companion = new Companion(null);
    private final CloudConfigCtrl cloudConfig;
    private Type collectionType;
    private final String configCode;
    private Object defaultValue;
    private Class<?> entityType;
    private final Map<String, String> queryLike;
    private final Map<String, String> queryMap;

    /* compiled from: QueryBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/QueryBuilder$Companion;", "", "()V", TypedValues.TransitionType.S_FROM, "Lcom/heytap/nearx/cloudconfig/bean/QueryBuilder;", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCode", "", "from$com_heytap_nearx_cloudconfig", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final QueryBuilder from$com_heytap_nearx_cloudconfig(CloudConfigCtrl cloudConfigCtrl, String str) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
            Intrinsics.checkParameterIsNotNull(str, "configCode");
            return new QueryBuilder(cloudConfigCtrl, str, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private QueryBuilder(CloudConfigCtrl cloudConfigCtrl, String str) {
        this.cloudConfig = cloudConfigCtrl;
        this.configCode = str;
        this.entityType = Object.class;
        this.queryMap = new ConcurrentHashMap();
        this.queryLike = new ConcurrentHashMap();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void checkDefaultValue() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.defaultValue
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.reflect.Type r1 = r4.collectionType
            java.lang.String r2 = " must be typeOf "
            java.lang.String r3 = "QueryParams -> DefaultValue Error: "
            if (r1 == 0) goto L_0x0086
            boolean r1 = r0 instanceof java.util.List
            if (r1 == 0) goto L_0x0066
            if (r0 == 0) goto L_0x005e
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0033
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            if (r0 != 0) goto L_0x0024
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x0024:
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<?> r1 = r4.entityType
            boolean r0 = r0.isAssignableFrom(r1)
            if (r0 == 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r0 = 0
            goto L_0x0034
        L_0x0033:
            r0 = 1
        L_0x0034:
            if (r0 == 0) goto L_0x0037
            goto L_0x0097
        L_0x0037:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.Object r1 = r4.defaultValue
            r0.append(r1)
            java.lang.String r1 = " must be typeOf List<"
            r0.append(r1)
            java.lang.Class<?> r4 = r4.entityType
            r0.append(r4)
            r4 = 62
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L_0x005e:
            kotlin.TypeCastException r4 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<*>"
            r4.<init>(r0)
            throw r4
        L_0x0066:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.Object r1 = r4.defaultValue
            r0.append(r1)
            r0.append(r2)
            java.lang.reflect.Type r4 = r4.collectionType
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L_0x0086:
            if (r0 != 0) goto L_0x008b
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x008b:
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<?> r1 = r4.entityType
            boolean r0 = r0.isAssignableFrom(r1)
            if (r0 == 0) goto L_0x0098
        L_0x0097:
            return
        L_0x0098:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.Object r1 = r4.defaultValue
            r0.append(r1)
            r0.append(r2)
            java.lang.Class<?> r4 = r4.entityType
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.QueryBuilder.checkDefaultValue():void");
    }

    private final <R> Observable<R> realObservable() {
        QueryExecutor newQuery = QueryExecutor.Companion.newQuery(this.cloudConfig, this.configCode, true);
        String str = this.configCode;
        Map<String, String> map = this.queryMap;
        Map<String, String> map2 = this.queryLike;
        Object obj = this.defaultValue;
        Type[] typeArr = new Type[3];
        typeArr[0] = Observable.Companion.getClass();
        Type type = this.collectionType;
        if (type == null) {
            type = this.entityType;
        }
        typeArr[1] = type;
        typeArr[2] = this.entityType;
        Object queryEntities$default = QueryExecutor.queryEntities$default(newQuery, new EntityQueryParams(str, map, map2, obj, null, CollectionsKt.listOf((Object[]) typeArr), 16, null), null, 2, null);
        if (queryEntities$default == null) {
            Intrinsics.throwNpe();
        }
        return (Observable) queryEntities$default;
    }

    private final <R> R realQuery() {
        QueryExecutor newQuery$default = QueryExecutor.Companion.newQuery$default(QueryExecutor.Companion, this.cloudConfig, this.configCode, false, 4, null);
        Type type = this.collectionType;
        if (type == null) {
            type = this.entityType;
        }
        return (R) QueryExecutor.queryEntities$default(newQuery$default, new EntityQueryParams(this.configCode, this.queryMap, this.queryLike, this.defaultValue, null, CollectionsKt.listOf((Object[]) new Type[]{type, type, this.entityType}), 16, null), null, 2, null);
    }

    public final QueryBuilder defaultValue(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "value");
        this.defaultValue = obj;
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Observable<T> observable(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "entityClass");
        this.entityType = cls;
        checkDefaultValue();
        return realObservable();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Observable<List<T>> observableList(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "entityClass");
        this.collectionType = List.class;
        this.entityType = cls;
        checkDefaultValue();
        return realObservable();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T query(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "entityClass");
        this.entityType = cls;
        checkDefaultValue();
        return (T) realQuery();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> queryList(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "entityClass");
        this.collectionType = List.class;
        this.entityType = cls;
        checkDefaultValue();
        return (List) realQuery();
    }

    public final QueryBuilder where(Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(map, "condition");
        this.queryMap.putAll(map);
        return this;
    }

    public final QueryBuilder whereLike(Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(map, "condition");
        this.queryLike.putAll(map);
        return this;
    }

    public /* synthetic */ QueryBuilder(CloudConfigCtrl cloudConfigCtrl, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudConfigCtrl, str);
    }
}
