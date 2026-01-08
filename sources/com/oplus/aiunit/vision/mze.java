package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelProvider;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding$viewModel$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
/* loaded from: classes8.dex */
public final class mze extends Lambda implements Function0<PersonPetGroupAlbumSetViewModel> {
    final /* synthetic */ vye this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mze(vye vye) {
        super(0);
        this.this$0 = vye;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PersonPetGroupAlbumSetViewModel invoke() {
        PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel = (PersonPetGroupAlbumSetViewModel) new ViewModelProvider(this.this$0.g).get(PersonPetGroupAlbumSetViewModel.class);
        personPetGroupAlbumSetViewModel.getClass();
        Intrinsics.checkNotNullParameter("Header", "<set-?>");
        personPetGroupAlbumSetViewModel.f13377a = "Header";
        return personPetGroupAlbumSetViewModel;
    }
}
