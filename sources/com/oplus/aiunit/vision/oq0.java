package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class oq0<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlterPlaybackThumbProgressController f8159a;

    public oq0(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        this.f8159a = alterPlaybackThumbProgressController;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        AlterPlaybackThumbProgressController.a(this.f8159a);
        return Unit.INSTANCE;
    }
}
