package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ygf extends Lambda implements Function0<String> {
    public static final ygf INSTANCE = new ygf();

    public ygf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[launchEnterTransitionIfReady] thumbnail is a ColorDrawable! EnterAnimation might not appear!";
    }
}
