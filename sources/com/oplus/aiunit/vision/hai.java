package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMediaTypeOnlyImageSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class hai implements vka {
    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return epc.c(bundle, "image");
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return epc.f(bundle, "image", strArr);
    }
}
