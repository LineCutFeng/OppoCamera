package com.oplus.aiunit.core.service;

import com.oplus.aiunit.core.IUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ServiceManager.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/oplus/aiunit/core/IUnit;", "invoke", "(Lcom/oplus/aiunit/core/IUnit;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ServiceManager$UnitStatusProxy$onFailSpec$2 extends Lambda implements Function1<IUnit, Boolean> {
    final /* synthetic */ String $detectName;
    final /* synthetic */ String $unitName;
    final /* synthetic */ ServiceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceManager$UnitStatusProxy$onFailSpec$2(ServiceManager serviceManager, String str, String str2) {
        super(1);
        this.this$0 = serviceManager;
        this.$detectName = str;
        this.$unitName = str2;
    }

    public final Boolean invoke(IUnit iUnit) {
        Intrinsics.checkNotNullParameter(iUnit, "it");
        return Boolean.valueOf(Intrinsics.areEqual(this.this$0.getUnitNameCompat(iUnit, this.$detectName), this.$unitName) || !(this.this$0.getUnitActiveCompat(iUnit)));
    }
}
