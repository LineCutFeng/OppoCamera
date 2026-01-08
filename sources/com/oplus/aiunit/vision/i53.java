package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class i53 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CardCaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i53(CardCaseAlbumFragment cardCaseAlbumFragment) {
        super(0);
        this.this$0 = cardCaseAlbumFragment;
    }

    public static final void invoke$lambda$0(CardCaseAlbumFragment cardCaseAlbumFragment) {
        Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
        int i = CardCaseAlbumFragment.h2;
        cardCaseAlbumFragment.k5();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        View view = this.this$0.getView();
        if (view != null) {
            view.post(new ws4(this.this$0, 1));
        }
    }
}
