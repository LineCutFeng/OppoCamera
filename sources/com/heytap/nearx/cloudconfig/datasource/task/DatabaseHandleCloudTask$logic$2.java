package com.heytap.nearx.cloudconfig.datasource.task;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DatabaseHandleCloudTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask$logic$2$1", "invoke", "()Lcom/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask$logic$2$1;"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class DatabaseHandleCloudTask$logic$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ DatabaseHandleCloudTask this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseHandleCloudTask$logic$2(DatabaseHandleCloudTask databaseHandleCloudTask) {
        super(0);
        this.this$0 = databaseHandleCloudTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public final AnonymousClass1 invoke() {
        return new RealExecutor<SourceDownRet, Pair<? extends Boolean, ? extends String>>(this, this.this$0) { // from class: com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask$logic$2.1
            final /* synthetic */ DatabaseHandleCloudTask$logic$2 this$0;

            {
                this.this$0 = r1;
            }
        };
    }
}
