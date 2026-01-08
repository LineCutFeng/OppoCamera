package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseAlbumViewModel.kt */
/* loaded from: classes8.dex */
public final class p53 extends Lambda implements Function0<String> {
    final /* synthetic */ g8d $movableCardCaseInfo;
    final /* synthetic */ CardCaseAlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p53(g8d g8d, CardCaseAlbumViewModel cardCaseAlbumViewModel) {
        super(0);
        this.$movableCardCaseInfo = g8d;
        this.this$0 = cardCaseAlbumViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateMovableCardCaseInfo entry changed cur=" + this.$movableCardCaseInfo + " before=" + this.this$0.u;
    }
}
