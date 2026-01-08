package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class jm8 extends Lambda implements Function0<String> {
    public static final jm8 INSTANCE = new jm8();

    public jm8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[buildNextPageToken] token null. no more data or no need paging";
    }
}
