package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileOperationByMediaStore.kt */
/* loaded from: classes10.dex */
public final class lv7 extends Lambda implements Function0<String> {
    public static final lv7 INSTANCE = new lv7();

    public lv7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "restoreFileByMediaStore:media <= 0, return false";
    }
}
