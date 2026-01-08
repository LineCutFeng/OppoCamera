package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class sd9 extends Lambda implements Function0<String> {
    public static final sd9 INSTANCE = new sd9();

    public sd9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveFile] opposite image create failed, skip save.";
    }
}
