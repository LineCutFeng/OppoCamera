package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuShareActionRule.kt */
/* loaded from: classes8.dex */
public final class leg extends Lambda implements Function0<String> {
    public static final leg INSTANCE = new leg();

    public leg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shareMultiplePhoto] modelType is TYPE_URI_ALBUM, but no key_uri_array value, check code!!!";
    }
}
