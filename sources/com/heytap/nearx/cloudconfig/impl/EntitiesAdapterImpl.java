package com.heytap.nearx.cloudconfig.impl;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.EntityAdapter;
import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.heytap.nearx.cloudconfig.bean.MethodParams;
import com.heytap.nearx.cloudconfig.impl.QueryExecutor;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.proxy.ParameterHandler;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntitiesAdapterImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0016\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004:\u0001\u001eB'\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ/\u0010\r\u001a\u0004\u0018\u00018\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\t\u001a\u00020\bH\u0016J3\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0002\u0010\u0018\"\u0004\b\u0003\u0010\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u0002H\u0018\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntitiesAdapterImpl;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter;", "Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;", "ccfit", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "returnType", "Ljava/lang/reflect/Type;", "entityType", "isAsync", "", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "adapt", "configId", "", "methodParams", "Lcom/heytap/nearx/cloudconfig/bean/MethodParams;", Constants.MessagerConstants.ARGS_KEY, "", "", "(Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/bean/MethodParams;[Ljava/lang/Object;)Ljava/lang/Object;", "wrap", "ReturnT", "ResultT", AIAskManager.KEY_QUERY_PARAMS, "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "queryList", "", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public class EntitiesAdapterImpl<T, R> implements EntityAdapter<T, R>, IDataWrapper {
    public static final Companion Companion = new Companion(null);
    private static final EntityAdapter.Factory FACTORY = new EntityAdapter.Factory() { // from class: com.heytap.nearx.cloudconfig.impl.EntitiesAdapterImpl$Companion$FACTORY$1
        @Override // com.heytap.nearx.cloudconfig.api.EntityAdapter.Factory
        public EntityAdapter<?, ?> get(Type type, Annotation[] annotationArr, CloudConfigCtrl cloudConfigCtrl) {
            Intrinsics.checkParameterIsNotNull(type, "returnType");
            Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
            Class<?> rawType = UtilsKt.getRawType(type);
            if (!Intrinsics.areEqual(rawType, Observable.class)) {
                return new EntitiesAdapterImpl(cloudConfigCtrl, type, rawType, false);
            }
            if (type instanceof ParameterizedType) {
                return new EntitiesAdapterImpl(cloudConfigCtrl, type, UtilsKt.getRawType(UtilsKt.getParameterUpperBound(0, (ParameterizedType) type)), true);
            }
            throw new IllegalStateException("Observable return type must be parameterized as Observable<Foo> or Observable<? extends Foo>");
        }
    };
    private final CloudConfigCtrl ccfit;
    private final Type entityType;
    private final boolean isAsync;
    private final Type returnType;

    /* compiled from: EntitiesAdapterImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntitiesAdapterImpl$Companion;", "", "()V", "FACTORY", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "getFACTORY", "()Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final EntityAdapter.Factory getFACTORY() {
            return EntitiesAdapterImpl.FACTORY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EntitiesAdapterImpl(CloudConfigCtrl cloudConfigCtrl, Type type, Type type2, boolean z) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "ccfit");
        Intrinsics.checkParameterIsNotNull(type, "returnType");
        Intrinsics.checkParameterIsNotNull(type2, "entityType");
        this.ccfit = cloudConfigCtrl;
        this.returnType = type;
        this.entityType = type2;
        this.isAsync = z;
    }

    @Override // com.heytap.nearx.cloudconfig.api.EntityAdapter
    public R adapt(String str, MethodParams methodParams, Object[] objArr) {
        String str2;
        int i;
        Object obj;
        Intrinsics.checkParameterIsNotNull(methodParams, "methodParams");
        Intrinsics.checkParameterIsNotNull(objArr, Constants.MessagerConstants.ARGS_KEY);
        if (str != null) {
            str2 = str;
        } else {
            str2 = methodParams.getModuleId$com_heytap_nearx_cloudconfig();
        }
        EntityQueryParams entityQueryParams = new EntityQueryParams(str2, null, null, null, null, CollectionsKt.listOf((Object[]) new Type[]{this.returnType, this.entityType, entityType()}), 30, null);
        ParameterHandler<Object>[] parameterHandlers$com_heytap_nearx_cloudconfig = methodParams.getParameterHandlers$com_heytap_nearx_cloudconfig();
        if (parameterHandlers$com_heytap_nearx_cloudconfig != null) {
            int i2 = 0;
            for (ParameterHandler<Object> parameterHandler : parameterHandlers$com_heytap_nearx_cloudconfig) {
                if (parameterHandler != null) {
                    if (objArr != null) {
                        i = i2 + 1;
                        obj = objArr[i2];
                    } else {
                        i = i2;
                        obj = null;
                    }
                    parameterHandler.apply(entityQueryParams, obj);
                    i2 = i;
                }
            }
        }
        entityQueryParams.extParam(Const.CONFIG_CODE, entityQueryParams.getConfigCode());
        QueryExecutor.Companion companion = QueryExecutor.Companion;
        CloudConfigCtrl cloudConfigCtrl = this.ccfit;
        if (str == null) {
            str = methodParams.getModuleId$com_heytap_nearx_cloudconfig();
        }
        return (R) companion.newQuery(cloudConfigCtrl, str, this.isAsync).queryEntities(entityQueryParams, this);
    }

    @Override // com.heytap.nearx.cloudconfig.api.EntityAdapter
    public Type entityType() {
        if (!Intrinsics.areEqual(this.entityType, List.class)) {
            return this.entityType;
        }
        Type type = this.returnType;
        if (type != null) {
            Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) type);
            if (this.isAsync) {
                if (parameterUpperBound != null) {
                    parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                }
            }
            return UtilsKt.getRawType(parameterUpperBound);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
    }

    @Override // com.heytap.nearx.cloudconfig.impl.IDataWrapper
    public <ResultT, ReturnT> ReturnT wrap(EntityQueryParams entityQueryParams, List<? extends ResultT> list) {
        Intrinsics.checkParameterIsNotNull(entityQueryParams, AIAskManager.KEY_QUERY_PARAMS);
        return (ReturnT) IDataWrapper.Companion.getDefault$com_heytap_nearx_cloudconfig().wrap(entityQueryParams, list);
    }
}
