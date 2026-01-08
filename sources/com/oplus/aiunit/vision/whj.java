package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class whj extends Lambda implements Function1<fcb, Boolean> {
    final /* synthetic */ SearchAbilityImpl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public whj(SearchAbilityImpl searchAbilityImpl) {
        super(1);
        this.this$0 = searchAbilityImpl;
    }

    public final Boolean invoke(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        if (!fcb.isCancelled()) {
            qi8.d("suggestionProvider.loadLabelDictionary");
            long currentTimeMillis = System.currentTimeMillis();
            vjb vjb = this.this$0.d;
            vjb.getClass();
            vjb.f11293a = vjb.b();
            zhb.b(this.this$0.d.a());
            tjb.f().j(this.this$0.b, true);
            StringBuilder sb = new StringBuilder("[loadLabelData] costTime:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.e("Search.SearchAbilityImpl", sb.toString(), null);
            qi8.g();
        }
        return Boolean.TRUE;
    }
}
