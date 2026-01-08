package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class hsg extends Lambda implements Function0<Unit> {
    public static final hsg INSTANCE = new hsg();

    public hsg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kim.g(R$string.photopage_playback_failed);
    }
}
