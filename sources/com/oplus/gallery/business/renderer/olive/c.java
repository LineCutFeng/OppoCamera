package com.oplus.gallery.business.renderer.olive;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[oliveCoverChanged] contentSource is not oliveDrawable";
    }
}
