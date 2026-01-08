package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetAlbum.kt */
/* loaded from: classes8.dex */
public final class n3f extends Lambda implements Function0<String> {
    public static final n3f INSTANCE = new n3f();

    public n3f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getMediaItem,  Cursor is null or empty.";
    }
}
