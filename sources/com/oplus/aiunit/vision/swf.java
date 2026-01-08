package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIntelliFuncComponent.kt */
/* loaded from: classes9.dex */
public final class swf extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<c> $funcList;
    final /* synthetic */ PhotoIntelliFuncComponent this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.ui.section.intelliRecommend.c> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public swf(PhotoIntelliFuncComponent photoIntelliFuncComponent, List<? extends c> list) {
        super(0);
        this.this$0 = photoIntelliFuncComponent;
        this.$funcList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FuncAdapter funcAdapter = this.this$0.c;
        if (funcAdapter != null) {
            funcAdapter.z(this.$funcList, false);
        }
    }
}
