package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class kd9 extends Lambda implements Function0<String> {
    public static final kd9 INSTANCE = new kd9();

    public kd9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getSaveFilePathStr> folderFileParent is null, use default folder!";
    }
}
