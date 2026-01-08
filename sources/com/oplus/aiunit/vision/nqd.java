package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveThumbnailBitmapLoader.kt */
/* loaded from: classes10.dex */
public final class nqd extends Lambda implements Function0<String> {
    public static final nqd INSTANCE = new nqd();

    public nqd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrameBitmapByTimeFromOliveVideo] OPTION_CLOSEST bitmap is null so use OPTION_CLOSEST_SYNC";
    }
}
