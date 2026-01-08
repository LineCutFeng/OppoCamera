package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetRelationshipWithMeViewModel;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetRelationShipWithMeFragment.kt */
/* loaded from: classes8.dex */
public final class u2f extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ TextView $customTitle;
    final /* synthetic */ PersonPetRelationShipWithMeFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2f(PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment, TextView textView) {
        super(1);
        this.this$0 = personPetRelationShipWithMeFragment;
        this.$customTitle = textView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "customName");
        COUIChipGroup cOUIChipGroup = this.this$0.d0;
        if (cOUIChipGroup != null) {
            cOUIChipGroup.clearCheck();
        }
        this.$customTitle.setText(str);
        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = this.this$0.i0;
        if (personPetRelationshipWithMeViewModel != null) {
            personPetRelationshipWithMeViewModel.c = str;
        }
        if (personPetRelationshipWithMeViewModel != null) {
            personPetRelationshipWithMeViewModel.d = RelationShipType.CUSTOM.ordinal();
        }
    }
}
