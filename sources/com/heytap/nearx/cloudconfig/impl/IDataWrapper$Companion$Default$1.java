package com.heytap.nearx.cloudconfig.impl;

import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IDataSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J3\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u00072\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u0002H\b\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/heytap/nearx/cloudconfig/impl/IDataWrapper$Companion$Default$1", "Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;", "value", "", IndexProtocol.CONFIG_DFT_VAL, "", "wrap", "ReturnT", "ResultT", AIAskManager.KEY_QUERY_PARAMS, "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "queryList", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class IDataWrapper$Companion$Default$1 implements IDataWrapper {
    private final List<?> value(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            return (List) obj;
        }
        return CollectionsKt.listOf(obj);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0015 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List<? extends ResultT>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, ReturnT] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    @Override // com.heytap.nearx.cloudconfig.impl.IDataWrapper
    public <ResultT, ReturnT> ReturnT wrap(EntityQueryParams entityQueryParams, List<? extends ResultT> list) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(entityQueryParams, AIAskManager.KEY_QUERY_PARAMS);
        Collection collection = (Collection) list;
        if (collection == null || collection.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            list = (ReturnT) value(entityQueryParams.getDefaultValue());
        }
        if (Intrinsics.areEqual(List.class, entityQueryParams.resultType())) {
            return (ReturnT) list;
        }
        if (list != 0 && !((List) list).isEmpty()) {
            return (ReturnT) ((List) list).get(0);
        }
        return null;
    }
}
