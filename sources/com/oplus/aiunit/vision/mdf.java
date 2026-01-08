package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.concisephotopage.ui.section.pagecontainer.PhotoConciseContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class mdf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoConciseContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mdf(PhotoConciseContainerSection photoConciseContainerSection) {
        super(0);
        this.this$0 = photoConciseContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[tryInitPullDownBehavior] can't get PullDownParentBehavior from ");
        View view = this.this$0.c0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nsPullDownLayout");
            view = null;
        }
        sb.append(view);
        sb.append(", check xml for adding PullDownParentBehavior!");
        return sb.toString();
    }
}
