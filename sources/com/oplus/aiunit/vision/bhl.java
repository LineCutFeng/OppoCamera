package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.supertext.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class bhl extends Lambda implements Function0<Boolean> {
    final /* synthetic */ cq1 $image;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bhl(cq1 cq1, a aVar) {
        super(0);
        this.$image = cq1;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        String str = this.$image.f;
        Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
        cq1 cq1 = this.$image;
        cwb e = mu2.e(cq1.d, cq1.k, cq1.j, str);
        a aVar = this.this$0;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(e, "cacheKey");
        Boolean bool = (Boolean) aVar.l(new chl(aVar, e));
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
