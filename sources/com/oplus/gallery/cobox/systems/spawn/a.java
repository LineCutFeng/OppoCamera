package com.oplus.gallery.cobox.systems.spawn;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    public static final a INSTANCE = new a();

    public a() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "No LayoutContainer found in parent entity, cannot create asset entities for Join Collage";
    }
}
