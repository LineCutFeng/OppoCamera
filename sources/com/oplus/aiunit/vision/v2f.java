package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetRelationshipWithMeViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetRelationShipWithMeFragment.kt */
/* loaded from: classes8.dex */
public final class v2f extends Lambda implements Function0<String> {
    final /* synthetic */ String $finalRelationName;
    final /* synthetic */ PersonPetRelationShipWithMeFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v2f(String str, PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment) {
        super(0);
        this.$finalRelationName = str;
        this.this$0 = personPetRelationShipWithMeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("setMenuRightBtnListener panelDialog dismiss, finalRelationName=");
        sb.append(this.$finalRelationName);
        sb.append(", inputRelationshipName=");
        sb.append(this.this$0.e0);
        sb.append(", currentRelationType=");
        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = this.this$0.i0;
        sb.append(personPetRelationshipWithMeViewModel != null ? Integer.valueOf(personPetRelationshipWithMeViewModel.d) : null);
        sb.append(", inputRelationshipType=");
        sb.append(this.this$0.f0);
        return sb.toString();
    }
}
