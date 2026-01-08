package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuLaunchGalleryActionRule.kt */
/* loaded from: classes8.dex */
public final class jbg extends Lambda implements Function0<String> {
    final /* synthetic */ ibg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jbg(ibg ibg) {
        super(0);
        this.this$0 = ibg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[scheduleExitingPhoto] shouldDelayExitingPhoto=");
        PhotoInputArgumentsViewModel.c value = this.this$0.c.J().n.getValue();
        sb.append(value != null ? value.l : false);
        return sb.toString();
    }
}
