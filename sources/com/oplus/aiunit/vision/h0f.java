package com.oplus.aiunit.vision;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetDetailAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment$startPersonPetRelationshipWithMeFragment$3$1$2", f = "PersonPetDetailAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class h0f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $finalRelationShipName;
    final /* synthetic */ int $finalRelationShipType;
    int label;
    final /* synthetic */ PersonPetDetailAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0f(PersonPetDetailAlbumFragment personPetDetailAlbumFragment, String str, int i, Continuation<? super h0f> continuation) {
        super(2, continuation);
        this.this$0 = personPetDetailAlbumFragment;
        this.$finalRelationShipName = str;
        this.$finalRelationShipType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h0f(this.this$0, this.$finalRelationShipName, this.$finalRelationShipType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        wmc wmc;
        uni uni;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidViewModel androidViewModel = this.this$0.k0;
            Intrinsics.checkNotNull(androidViewModel, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel");
            MediaObject f = fue.b(((PersonPetDetailAlbumViewModel) androidViewModel).J()).f();
            yv8 yv8 = null;
            if (f instanceof wmc) {
                wmc = (wmc) f;
            } else {
                wmc = null;
            }
            int i = 0;
            if (!(wmc instanceof uwe) && (wmc instanceof l3f)) {
                i = 1;
            }
            IScanDM i2 = e01.i();
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
            int i3 = PersonPetDetailAlbumFragment.d2;
            if (i2.k(this.$finalRelationShipType, i, personPetDetailAlbumFragment.l5(), this.$finalRelationShipName)) {
                if (this.$finalRelationShipType == RelationShipType.CUSTOM.ordinal()) {
                    uni = new uni(this.$finalRelationShipName, this.$finalRelationShipType);
                } else {
                    uni = new uni("", this.$finalRelationShipType);
                }
                AndroidViewModel androidViewModel2 = this.this$0.k0;
                Intrinsics.checkNotNull(androidViewModel2, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel");
                PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel = (PersonPetDetailAlbumViewModel) androidViewModel2;
                personPetDetailAlbumViewModel.getClass();
                Intrinsics.checkNotNullParameter(uni, "relationShip");
                a<qlc> aVar = personPetDetailAlbumViewModel.n;
                if (aVar != null) {
                    str = aVar.getModelType();
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "/PersonPet/PersonAlbum")) {
                    a<qlc> aVar2 = personPetDetailAlbumViewModel.n;
                    if (aVar2 instanceof vwe) {
                        yv8 = (vwe) aVar2;
                    }
                    if (yv8 != null) {
                        Intrinsics.checkNotNullParameter(uni, "relationShip");
                        wmc mediaSet = yv8.getMediaSet();
                        Intrinsics.checkNotNull(mediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.PersonAlbum");
                        ((uwe) mediaSet).E = uni;
                    }
                } else if (Intrinsics.areEqual(str, "/PersonPet/PetAlbum")) {
                    a<qlc> aVar3 = personPetDetailAlbumViewModel.n;
                    if (aVar3 instanceof p3f) {
                        yv8 = (p3f) aVar3;
                    }
                    if (yv8 != null) {
                        Intrinsics.checkNotNullParameter(uni, "relationShip");
                        wmc mediaSet2 = yv8.getMediaSet();
                        Intrinsics.checkNotNull(mediaSet2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.pet.set.PetAlbum");
                        l3f l3f = (l3f) mediaSet2;
                        l3f.getClass();
                        Intrinsics.checkNotNullParameter(uni, "relationShip");
                        l3f.D = uni;
                    }
                } else {
                    RelationShipType.NONE.ordinal();
                }
                MutableLiveData<AlbumViewData> mutableLiveData = personPetDetailAlbumViewModel.u;
                mutableLiveData.postValue(mutableLiveData.getValue());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h0f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
