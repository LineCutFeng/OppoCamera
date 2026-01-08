package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class id9 extends Lambda implements Function0<String> {
    public static final id9 INSTANCE = new id9();

    public id9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getSaveFilePathStr> srcParentFile is null, use default folder!";
    }
}
