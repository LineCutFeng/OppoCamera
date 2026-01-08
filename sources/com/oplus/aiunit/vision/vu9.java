package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class vu9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentHeight;
    final /* synthetic */ int $newHeight;
    final /* synthetic */ View $newSyncView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vu9(int i, int i2, View view) {
        super(0);
        this.$currentHeight = i;
        this.$newHeight = i2;
        this.$newSyncView = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[generateViewHeightAnim]:currentH->");
        sb.append(this.$currentHeight);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$newHeight);
        sb.append(", newSyncView h=");
        View view = this.$newSyncView;
        sb.append(view != null ? Integer.valueOf(view.getHeight()) : null);
        return sb.toString();
    }
}
