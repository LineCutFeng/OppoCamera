package com.heytap.nearx.cloudconfig.api;

import android.content.Context;
import com.heytap.nearx.cloudconfig.api.EntityProvider;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.impl.EntityDBProvider;
import com.heytap.nearx.cloudconfig.impl.EntityFileProvider;
import com.heytap.nearx.cloudconfig.impl.EntityPluginFileProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/heytap/nearx/cloudconfig/api/EntityProvider$Companion$DEFALUT$1", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;", "", "newEntityProvider", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "context", "Landroid/content/Context;", "configTrace", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class EntityProvider$Companion$DEFALUT$1 implements EntityProvider.Factory<Object> {
    @Override // com.heytap.nearx.cloudconfig.api.EntityProvider.Factory
    public EntityProvider<Object> newEntityProvider(Context context, ConfigTrace configTrace) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(configTrace, "configTrace");
        int configType = configTrace.getConfigType();
        if (configType == 1) {
            return new EntityDBProvider(context, configTrace);
        }
        if (configType == 2) {
            return new EntityFileProvider(configTrace);
        }
        if (configType != 3) {
            return new EntityDBProvider(context, configTrace);
        }
        return new EntityPluginFileProvider(configTrace);
    }
}
