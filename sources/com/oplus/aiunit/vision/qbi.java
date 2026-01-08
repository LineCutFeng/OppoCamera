package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryShortcutOnlyLocalImageSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class qbi implements vka {
    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return sjk.d(bundle, "local_image");
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return sjk.g(bundle, "local_image", strArr);
    }
}
