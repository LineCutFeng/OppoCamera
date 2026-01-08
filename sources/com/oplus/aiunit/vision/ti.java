package com.oplus.aiunit.vision;

import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIWidgetsHelper.kt */
/* loaded from: classes10.dex */
public final class ti extends Lambda implements Function0<String> {
    final /* synthetic */ AIWidgetInfo $aiWidgetInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ti(AIWidgetInfo aIWidgetInfo) {
        super(0);
        this.$aiWidgetInfo = aIWidgetInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "findAiWidget: " + this.$aiWidgetInfo;
    }
}
