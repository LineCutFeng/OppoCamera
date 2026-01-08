package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class rrc extends Lambda implements Function0<String> {
    public static final rrc INSTANCE = new rrc();

    public rrc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeFrameBitmapAtTime] error, because path is null or empty";
    }
}
