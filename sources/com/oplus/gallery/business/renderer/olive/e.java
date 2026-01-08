package com.oplus.gallery.business.renderer.olive;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<String> {
    public static final e INSTANCE = new e();

    public e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoPlayRange] contentSource is not oliveDrawable";
    }
}
