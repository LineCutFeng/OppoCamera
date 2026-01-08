package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCloudSyncViewModel.kt */
/* loaded from: classes7.dex */
public final class rcf extends Lambda implements Function0<Boolean> {
    public static final rcf INSTANCE = new rcf();

    public rcf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(!bq4.e("is_region_cn", false, 6));
    }
}
