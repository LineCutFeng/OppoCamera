package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ihf extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isCancelFromEdit;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ihf(PhotoContainerSection photoContainerSection, Boolean bool) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$isCancelFromEdit = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onResponsePageResult] hasThumbnail=");
        sb.append(this.this$0.p != null);
        sb.append(",targetId:");
        sb.append(this.this$0.d);
        sb.append(", isCancelFromEdit:");
        sb.append(this.$isCancelFromEdit);
        return sb.toString();
    }
}
