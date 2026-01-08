package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisRatioUIController.kt */
/* loaded from: classes10.dex */
public final class n49 extends Lambda implements Function0<String> {
    final /* synthetic */ ClipRatio $currentRatio;
    final /* synthetic */ int $position;
    final /* synthetic */ View $view;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n49(int i, View view, ClipRatio clipRatio) {
        super(0);
        this.$position = i;
        this.$view = view;
        this.$currentRatio = clipRatio;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onItemClick], position = ");
        sb.append(this.$position);
        sb.append(", view = ");
        View view = this.$view;
        sb.append(view != null ? Integer.valueOf(view.getId()) : null);
        sb.append(", currentRatio = ");
        sb.append(this.$currentRatio);
        return sb.toString();
    }
}
