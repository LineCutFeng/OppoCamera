package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuVM.kt */
/* loaded from: classes10.dex */
public final class wxc extends Lambda implements Function0<String> {
    public static final wxc INSTANCE = new wxc();

    public wxc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onImagePackChanged] imagePack.watermarkInfo is null ";
    }
}
