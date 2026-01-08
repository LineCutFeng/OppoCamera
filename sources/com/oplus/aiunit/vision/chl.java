package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.supertext.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class chl extends Lambda implements Function0<Boolean> {
    final /* synthetic */ lu2 $cacheKey;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public chl(a aVar, lu2 lu2) {
        super(0);
        this.this$0 = aVar;
        this.$cacheKey = lu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        qhl qhl = this.this$0.d;
        if (qhl == null) {
            return null;
        }
        lu2 lu2 = this.$cacheKey;
        Intrinsics.checkNotNullParameter(lu2, "key");
        return Boolean.valueOf(qhl.b(lu2) != null);
    }
}
