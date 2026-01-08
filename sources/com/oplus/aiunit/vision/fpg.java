package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class fpg extends Lambda implements Function0<String> {
    final /* synthetic */ a $pageOperationState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fpg(a aVar) {
        super(0);
        this.$pageOperationState = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePhotoPageOperationState] pageOperationState=" + this.$pageOperationState;
    }
}
