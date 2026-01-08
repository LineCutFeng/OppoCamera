package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMediaTypeAllLocalSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class eai implements vka {
    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return epc.c(bundle, "local_image + local_video");
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return epc.f(bundle, "local_image + local_video", strArr);
    }
}
