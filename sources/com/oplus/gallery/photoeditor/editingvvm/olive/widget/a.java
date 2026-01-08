package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveRecommendLayout.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isShow;
    final /* synthetic */ int $marginStart;
    final /* synthetic */ OLiveRecommendLayout.a $recommendViewType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z, OLiveRecommendLayout.a aVar, int i) {
        super(0);
        this.$isShow = z;
        this.$recommendViewType = aVar;
        this.$marginStart = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateRecommendView]: show=" + this.$isShow + ",  recommendViewType = " + this.$recommendViewType + ", location=" + this.$marginStart;
    }
}
