package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class vd9 extends Lambda implements Function0<String> {
    public static final vd9 INSTANCE = new vd9();

    public vd9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveFile] saveToNewFile failed. Delete temp file and return failed!";
    }
}
