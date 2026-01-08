package com.oplus.gallery.albumsetpage.personpet.viewmodel;

import android.app.Application;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.business_lib.personpet.PersonPetRelationshipWithMeInfoData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetRelationshipWithMeViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetRelationshipWithMeViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PersonPetRelationshipWithMeViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public PersonPetRelationshipWithMeInfoData f13378a;
    public String c;
    public String b = "";
    public int d = RelationShipType.NONE.ordinal();
    public final LinkedHashMap e = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetRelationshipWithMeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }
}
