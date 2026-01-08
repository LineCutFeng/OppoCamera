package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.CShotContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContainerSection.kt */
/* loaded from: classes8.dex */
public final class in2 extends Lambda implements Function0<String> {
    final /* synthetic */ CShotContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public in2(CShotContainerSection cShotContainerSection) {
        super(0);
        this.this$0 = cShotContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateTargetPresentationRect] cannot find CShotPagerSection in set: " + this.this$0.f13946a.getSections();
    }
}
