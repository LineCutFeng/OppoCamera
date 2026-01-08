package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.gm;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class em extends Lambda implements Function0<String> {
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ int $targetSize;
    final /* synthetic */ sl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public em(sl slVar, int i, gm.h hVar) {
        super(0);
        this.this$0 = slVar;
        this.$targetSize = i;
        this.$decodeOption = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeOriginal#" + this.this$0.b.f10117a.R() + '*' + this.this$0.b.f10117a.y() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$targetSize + ",region:" + ((Boolean) this.this$0.v.getValue()).booleanValue() + FileHighlighter.PARAMS_DIVIDER + this.$decodeOption.d + ",mediaId:" + this.$decodeOption.c;
    }
}
