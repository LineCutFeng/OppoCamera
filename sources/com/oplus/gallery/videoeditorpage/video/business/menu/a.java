package com.oplus.gallery.videoeditorpage.video.business.menu;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorMenuAdapter.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "bindView: onItemClicked isDoubleClick pos = " + this.$position;
    }
}
