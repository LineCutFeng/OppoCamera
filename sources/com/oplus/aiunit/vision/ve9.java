package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ve9 extends Lambda implements Function0<String> {
    public static final ve9 INSTANCE = new ve9();

    public ve9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<launchResolutionOptimize> contentUri is null, try to use editablePhotoPage.imageUri.";
    }
}
