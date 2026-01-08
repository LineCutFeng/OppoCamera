package com.oplus.aiunit.vision;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DomainUnitLogic.kt */
/* loaded from: classes6.dex */
public final class qq5 extends Lambda implements Function0<sy9<DomainUnitEntity>> {
    final /* synthetic */ rq5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qq5(rq5 rq5) {
        super(0);
        this.this$0 = rq5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final sy9<DomainUnitEntity> invoke() {
        ExecutorService executorService = this.this$0.d.g;
        Intrinsics.checkNotNullParameter(executorService, "executor");
        if (rq5.f == null) {
            synchronized (rq5.class) {
                if (rq5.f == null) {
                    Intrinsics.checkNotNullParameter(executorService, "executor");
                    Intrinsics.checkNotNullParameter(executorService, "executor");
                    rq5.f = new i5n(executorService);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        sy9<DomainUnitEntity> sy9 = rq5.f;
        Intrinsics.checkNotNull(sy9);
        return sy9;
    }
}
