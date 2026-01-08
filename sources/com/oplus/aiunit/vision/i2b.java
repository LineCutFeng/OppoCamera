package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class i2b extends Lambda implements Function0<String> {
    final /* synthetic */ ITransitionBoundsProvider $photoPositionForEditor;
    final /* synthetic */ Rect $visibleRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i2b(Rect rect, ITransitionBoundsProvider iTransitionBoundsProvider) {
        super(0);
        this.$visibleRect = rect;
        this.$photoPositionForEditor = iTransitionBoundsProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectForEnterTransition] not notify visibleRect " + this.$visibleRect + " photoPositionForEditor " + this.$photoPositionForEditor;
    }
}
