package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MateriaDownloadLoader.kt */
/* loaded from: classes9.dex */
public final class dcc extends Lambda implements Function1<csk, Boolean> {
    final /* synthetic */ String $url;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dcc(String str) {
        super(1);
        this.$url = str;
    }

    public final Boolean invoke(csk csk) {
        return Boolean.valueOf(Intrinsics.areEqual(csk.f2974a, this.$url));
    }
}
