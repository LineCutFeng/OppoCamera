package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class cnf extends Lambda implements Function0<String> {
    public static final cnf INSTANCE = new cnf();

    public cnf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getItemEv> firstApiLevel is less than android16";
    }
}
