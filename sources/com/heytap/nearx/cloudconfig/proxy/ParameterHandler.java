package com.heytap.nearx.cloudconfig.proxy;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.if3;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParameterHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\n\u000b\f\rB\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "P", "", "()V", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "DefaultValue", "QueryLike", "QueryMap", "QueryName", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public abstract class ParameterHandler<P> {

    /* compiled from: ParameterHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler$DefaultValue;", "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "", "method", "Ljava/lang/reflect/Method;", "p", "", "(Ljava/lang/reflect/Method;I)V", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class DefaultValue extends ParameterHandler<Object> {
        private final Method method;
        private final int p;

        public DefaultValue(Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.heytap.nearx.cloudconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams entityQueryParams, Object obj) {
            Intrinsics.checkParameterIsNotNull(entityQueryParams, "params");
            if (obj != null) {
                if (!Observable.class.isAssignableFrom(obj.getClass())) {
                    Type resultType = entityQueryParams.resultType();
                    if (resultType == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                    } else if (((Class) resultType).isAssignableFrom(obj.getClass())) {
                        entityQueryParams.setDefaultValue(obj);
                        return;
                    }
                }
                Method method = this.method;
                int i = this.p;
                throw UtilsKt.parameterError(method, i, "@Default parameter must be " + this.method.getReturnType() + " or Observable.", new Object[0]);
            }
            throw UtilsKt.parameterError(this.method, this.p, "@Default parameter is null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler$QueryLike;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "", "", "method", "Ljava/lang/reflect/Method;", "p", "", "(Ljava/lang/reflect/Method;I)V", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class QueryLike<T> extends ParameterHandler<Map<String, ? extends T>> {
        private final Method method;
        private final int p;

        public QueryLike(Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.heytap.nearx.cloudconfig.proxy.ParameterHandler
        public /* bridge */ /* synthetic */ void apply(EntityQueryParams entityQueryParams, Object obj) {
            apply(entityQueryParams, (Map) ((Map) obj));
        }

        public void apply(EntityQueryParams entityQueryParams, Map<String, ? extends T> map) {
            Intrinsics.checkParameterIsNotNull(entityQueryParams, "params");
            if (map != null) {
                for (Map.Entry<String, ? extends T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key == null) {
                        throw UtilsKt.parameterError(this.method, this.p, "Query map contained null key.", new Object[0]);
                    } else if (value != null) {
                        Map<String, String> queryMap = entityQueryParams.getQueryMap();
                        if (queryMap == null || queryMap.isEmpty()) {
                            entityQueryParams.appendLikeParam(key, value.toString());
                        } else {
                            throw UtilsKt.parameterError(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                        }
                    } else {
                        throw UtilsKt.parameterError(this.method, this.p, if3.a("QueryLike map contained null value for key '", key, "'."), new Object[0]);
                    }
                }
                return;
            }
            throw UtilsKt.parameterError(this.method, this.p, "QueryLike map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler$QueryMap;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "", "", "method", "Ljava/lang/reflect/Method;", "p", "", "(Ljava/lang/reflect/Method;I)V", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class QueryMap<T> extends ParameterHandler<Map<String, ? extends T>> {
        private final Method method;
        private final int p;

        public QueryMap(Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.heytap.nearx.cloudconfig.proxy.ParameterHandler
        public /* bridge */ /* synthetic */ void apply(EntityQueryParams entityQueryParams, Object obj) {
            apply(entityQueryParams, (Map) ((Map) obj));
        }

        public void apply(EntityQueryParams entityQueryParams, Map<String, ? extends T> map) {
            Intrinsics.checkParameterIsNotNull(entityQueryParams, "params");
            if (map != null) {
                for (Map.Entry<String, ? extends T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key == null) {
                        throw UtilsKt.parameterError(this.method, this.p, "Query map contained null key.", new Object[0]);
                    } else if (value != null) {
                        Map<String, String> queryLike = entityQueryParams.getQueryLike();
                        if (queryLike == null || queryLike.isEmpty()) {
                            entityQueryParams.appendParam(key, value.toString());
                        } else {
                            throw UtilsKt.parameterError(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                        }
                    } else {
                        throw UtilsKt.parameterError(this.method, this.p, if3.a("Query map contained null value for key '", key, "'."), new Object[0]);
                    }
                }
                return;
            }
            throw UtilsKt.parameterError(this.method, this.p, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler$QueryName;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "method", "Ljava/lang/reflect/Method;", "p", "", "methodName", "", "(Ljava/lang/reflect/Method;ILjava/lang/String;)V", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class QueryName<T> extends ParameterHandler<T> {
        private final Method method;
        private final String methodName;
        private final int p;

        public QueryName(Method method, int i, String str) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(str, "methodName");
            this.method = method;
            this.p = i;
            this.methodName = str;
        }

        @Override // com.heytap.nearx.cloudconfig.proxy.ParameterHandler
        public void apply(EntityQueryParams entityQueryParams, T t) {
            Intrinsics.checkParameterIsNotNull(entityQueryParams, "params");
            if (t != null) {
                entityQueryParams.appendParam(this.methodName, t.toString());
                return;
            }
            throw UtilsKt.parameterError(this.method, this.p, "Query was null", new Object[0]);
        }
    }

    public abstract void apply(EntityQueryParams entityQueryParams, P p);
}
