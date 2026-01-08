package com.oplus.gallery.cast_page.viewmodel;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $focus;
    final /* synthetic */ String $itemPath;
    final /* synthetic */ PresentationContentViewModel.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, int i, PresentationContentViewModel.b bVar) {
        super(0);
        this.$itemPath = str;
        this.$focus = i;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkFocusHint itemPath=" + this.$itemPath + " focus=" + this.$focus + " shouldCheckFocusHint=" + this.this$0.f;
    }
}
