package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class f3 extends Lambda implements Function0<String> {
    public static final f3 INSTANCE = new f3();

    public f3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getRefFaceInfoList: query face for EXPRESSION_DETAIL_DEFAULT is empty, return an empty list.";
    }
}
