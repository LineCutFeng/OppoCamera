package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wrk;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMeFragment;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetRelationshipWithMeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetRelationShipWithMeFragment.kt */
@SourceDebugExtension({"SMAP\nPersonPetRelationShipWithMeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetRelationShipWithMeFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMeFragment$showCustomRelationshipDialog$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
/* loaded from: classes8.dex */
public final class w2f implements wrk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetRelationShipWithMeFragment f11535a;
    public final /* synthetic */ Function1<String, Unit> b;

    public w2f(PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment, u2f u2f) {
        this.f11535a = personPetRelationShipWithMeFragment;
        this.b = u2f;
    }

    @Override // com.oplus.aiunit.vision.wrk.a
    public final void a() {
        PersonPetRelationShipWithMeFragment.B3(this.f11535a);
    }

    @Override // com.oplus.aiunit.vision.wrk.a
    public final void b(String str) {
        PersonPetRelationShipWithMeFragment personPetRelationShipWithMeFragment = this.f11535a;
        PersonPetRelationshipWithMeViewModel personPetRelationshipWithMeViewModel = personPetRelationShipWithMeFragment.i0;
        if (personPetRelationshipWithMeViewModel != null) {
            personPetRelationshipWithMeViewModel.b = str;
        }
        if (str != null) {
            this.b.invoke(str);
        }
        PersonPetRelationShipWithMeFragment.B3(personPetRelationShipWithMeFragment);
    }
}
