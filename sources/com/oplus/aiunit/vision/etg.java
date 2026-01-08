package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPreviewViewModel.kt */
/* loaded from: classes8.dex */
public final class etg extends Lambda implements Function0<String> {
    public static final etg INSTANCE = new etg();

    public etg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trySelectItem] inputArguments.dataSource is null, can not get toast string";
    }
}
