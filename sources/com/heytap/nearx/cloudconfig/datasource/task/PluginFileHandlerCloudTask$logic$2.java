package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.bean.TapManifest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PluginFileHandlerCloudTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1", "invoke", "()Lcom/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1;"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class PluginFileHandlerCloudTask$logic$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ PluginFileHandlerCloudTask this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PluginFileHandlerCloudTask$logic$2(PluginFileHandlerCloudTask pluginFileHandlerCloudTask) {
        super(0);
        this.this$0 = pluginFileHandlerCloudTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public final AnonymousClass1 invoke() {
        return new RealExecutor<SourceDownRet, TapManifest>(this, this.this$0) { // from class: com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$logic$2.1
            final /* synthetic */ PluginFileHandlerCloudTask$logic$2 this$0;

            {
                this.this$0 = r1;
            }
        };
    }
}
