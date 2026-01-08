package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class ckg extends Lambda implements Function0<String> {
    public static final ckg INSTANCE = new ckg();

    public ckg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestPageOperation] :_pageOperationState == actualPageOperationState,return";
    }
}
