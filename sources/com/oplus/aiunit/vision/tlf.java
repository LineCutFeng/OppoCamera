package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class tlf extends Lambda implements Function0<String> {
    public static final tlf INSTANCE = new tlf();

    public tlf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getCoverItems]failed to get cover items , cause cover not suported";
    }
}
