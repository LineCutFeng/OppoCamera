package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOneTouchShareViewModel.kt */
/* loaded from: classes8.dex */
public final class yhg extends Lambda implements Function0<String> {
    public static final yhg INSTANCE = new yhg();

    public yhg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkIfOneTouchShareSupported] OneTouchShare is not supported : Media modelType is Null/RecycleAlbum or photoType is Preview! ";
    }
}
