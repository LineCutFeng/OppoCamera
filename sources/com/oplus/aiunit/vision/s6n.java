package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UploadProxy.kt */
/* loaded from: classes7.dex */
public final class s6n extends Lambda implements Function0<String> {
    public static final s6n INSTANCE = new s6n();

    public s6n() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMediaItemByIndex] cannot get media item cause mediaItemGetter is null";
    }
}
