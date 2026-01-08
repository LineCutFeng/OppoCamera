package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class fze extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ vye this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fze(vye vye) {
        super(1);
        this.this$0 = vye;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        vye vye = this.this$0;
        Intrinsics.checkNotNull(bool);
        boolean booleanValue = bool.booleanValue();
        vye.m = booleanValue;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye.u;
        if (personPetAlbumSetHeaderView != null) {
            personPetAlbumSetHeaderView.d(booleanValue, vye.n);
        }
        vye.z(new dze(vye, booleanValue));
        if (!booleanValue) {
            vye.y().registerOnSelectionListener(null);
        }
    }
}
