package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class x1e extends Lambda implements Function0<String> {
    final /* synthetic */ cdj $thumbnailScale;
    final /* synthetic */ a $uiConfig;
    final /* synthetic */ int $viewWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x1e(a aVar, cdj cdj, int i) {
        super(0);
        this.$uiConfig = aVar;
        this.$thumbnailScale = cdj;
        this.$viewWidth = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onOliveUIConfigChange] uiConfig: " + this.$uiConfig + ", thumbnailScale: " + this.$thumbnailScale + ", viewWidth: " + this.$viewWidth;
    }
}
