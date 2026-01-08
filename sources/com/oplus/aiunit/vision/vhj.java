package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class vhj extends Lambda implements Function1<fcb, Unit> {
    final /* synthetic */ SearchAbilityImpl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vhj(SearchAbilityImpl searchAbilityImpl) {
        super(1);
        this.this$0 = searchAbilityImpl;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fcb fcb) {
        invoke(fcb);
        return Unit.INSTANCE;
    }

    public final void invoke(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        if (!fcb.isCancelled()) {
            qi8.d("suggestionProvider.loadFestivalData");
            long currentTimeMillis = System.currentTimeMillis();
            this.this$0.e.a();
            StringBuilder sb = new StringBuilder("[loadFestivalData] costTime:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.e("Search.SearchAbilityImpl", sb.toString(), null);
            qi8.g();
        }
    }
}
