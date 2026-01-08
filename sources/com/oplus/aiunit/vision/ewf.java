package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class ewf extends Lambda implements Function0<String> {
    public static final ewf INSTANCE = new ewf();

    public ewf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyChangeFocusHint] At least one of focusHint、itemPath、itemUri is valid, check code";
    }
}
