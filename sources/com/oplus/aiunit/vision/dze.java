package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class dze extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $selectionMode;
    final /* synthetic */ vye this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dze(vye vye, boolean z) {
        super(0);
        this.this$0 = vye;
        this.$selectionMode = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        vye vye = this.this$0;
        PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 personPetAlbumSetHeaderViewDataBinding$getAdapter$1 = vye.s;
        boolean z = this.$selectionMode;
        boolean z2 = vye.n;
        personPetAlbumSetHeaderViewDataBinding$getAdapter$1.m(rmn.d(z, z2, z2, 8));
    }
}
