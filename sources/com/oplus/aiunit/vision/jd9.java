package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class jd9 extends Lambda implements Function0<String> {
    public static final jd9 INSTANCE = new jd9();

    public jd9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getSaveFilePathStr> pathParentFile is null, use default folder!";
    }
}
