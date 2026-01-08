package com.oplus.gallery.albumsetpage.personpet.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.l3f;
import com.oplus.aiunit.vision.p3f;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uni;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.vwe;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yv8;
import com.oplus.gallery.basebiz.task.b;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PersonPetDetailAlbumViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetDetailAlbumViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetDetailAlbumViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDetailAlbumViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetDetailAlbumViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,221:1\n1#2:222\n13309#3,2:223\n*S KotlinDebug\n*F\n+ 1 PersonPetDetailAlbumViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetDetailAlbumViewModel\n*L\n155#1:223,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetDetailAlbumViewModel extends AlbumViewModel {
    public static final /* synthetic */ int C = 0;
    public final MutableLiveData A = new MutableLiveData();
    public int B;
    public final MutableLiveData<AlbumViewData> u;
    public final MutableLiveData v;
    public final MutableLiveData<Boolean> w;
    public final MutableLiveData x;
    public final MutableLiveData<String> y;
    public final MutableLiveData z;

    /* compiled from: PersonPetDetailAlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ PersonPetDetailAlbumViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel) {
            super(1);
            this.this$0 = personPetDetailAlbumViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
            PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel = this.this$0;
            int i = PersonPetDetailAlbumViewModel.C;
            personPetDetailAlbumViewModel.getThumbTaskManager().a(-1, ax1);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetDetailAlbumViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<AlbumViewData> mutableLiveData = new MutableLiveData<>();
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.w = mutableLiveData2;
        this.x = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this.y = mutableLiveData3;
        this.z = mutableLiveData3;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    public final vbb D(int i, qlc qlc) {
        co7 co7;
        qwb l0;
        fue fue;
        String fue2;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        vbb D = super.D(i, qlc);
        if (qlc instanceof co7) {
            co7 = (co7) qlc;
        } else {
            co7 = null;
        }
        if (!(co7 == null || (l0 = co7.l0()) == null || (fue = l0.b) == null || (fue2 = fue.toString()) == null)) {
            Intrinsics.checkNotNull(fue2);
            D.setId(fue2);
            sue sue = this.m;
            fue b = fue.b(fue2);
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            D.e.putBoolean("isSelected", sue.i(b));
        }
        return D;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: O */
    public final void onLoadingFinished(vbb[] vbbArr, Integer num) {
        boolean z;
        b bVar;
        String str;
        boolean z2;
        co7 co7;
        super.onLoadingFinished(vbbArr, num);
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.n;
        if (aVar != null) {
            String name = aVar.getName();
            MutableLiveData<String> mutableLiveData = this.y;
            if (!(StringsKt__StringsJVMKt.equals$default(mutableLiveData.getValue(), name, false, 2, null))) {
                mutableLiveData.postValue(name);
            }
            boolean z3 = !aVar.getCoverItems().isEmpty();
            MutableLiveData<AlbumViewData> mutableLiveData2 = this.u;
            String str2 = null;
            if (z3) {
                qlc qlc = aVar.getCoverItems().get(0);
                fue fue = qlc.b;
                Bundle specifiedCount = aVar.getSpecifiedCount();
                String fue2 = fue.toString();
                Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                int count = aVar.getCount();
                String name2 = aVar.getName();
                String description = aVar.getDescription();
                Bundle bundle = new Bundle();
                bundle.putInt("thumbRotation", vlc.g(qlc));
                String o = qlc.o();
                if (o != null) {
                    Intrinsics.checkNotNull(o);
                    bundle.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, o);
                }
                Unit unit = Unit.INSTANCE;
                AlbumViewData albumViewData = new AlbumViewData(fue2, 0, "", true, 0, count, name2, null, description, null, null, bundle, 0, 5760, null);
                albumViewData.setSpecifiedCount(specifiedCount);
                AlbumViewData value = mutableLiveData2.getValue();
                if (value != null) {
                    ax1 thumbnail = value.getThumbnail();
                    if (thumbnail instanceof b) {
                        bVar = (b) thumbnail;
                    } else {
                        bVar = null;
                    }
                    if (bVar == null || (co7 = bVar.l) == null) {
                        str = null;
                    } else {
                        str = co7.w();
                    }
                    if (Objects.equals(str, qlc.w())) {
                        Bundle supportedAbilities = value.getSupportedAbilities();
                        if (supportedAbilities == null || supportedAbilities.getInt("thumbRotation") != vlc.g(qlc)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            Bundle supportedAbilities2 = value.getSupportedAbilities();
                            if (supportedAbilities2 != null) {
                                str2 = supportedAbilities2.getString(AlbumViewData.SUPPORT_COVER_CROP_RECT);
                            }
                            if (Objects.equals(str2, qlc.o())) {
                                albumViewData.setThumbnail(value.getThumbnail());
                                z = false;
                                if (z && (qlc instanceof co7)) {
                                    vm0 thumbnailDispatcher = getThumbnailDispatcher();
                                    co7 co72 = (co7) qlc;
                                    StyleData style = getStyle(StyleType.TYPE_THUMB_STYLE);
                                    thumbnailDispatcher.getClass();
                                    Intrinsics.checkNotNullParameter(co72, "mediaItem");
                                    Intrinsics.checkNotNullParameter(style, "thumbStyle");
                                    b bVar2 = new b(thumbnailDispatcher.m, co72, style);
                                    a aVar2 = new a(this);
                                    Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
                                    bVar2.i = aVar2;
                                    albumViewData.setThumbnail(bVar2);
                                }
                                if (albumViewData.equals(mutableLiveData2.getValue()) || z) {
                                    mutableLiveData2.postValue(albumViewData);
                                }
                                return;
                            }
                        }
                    }
                }
                z = true;
                if (z) {
                    vm0 thumbnailDispatcher = getThumbnailDispatcher();
                    co7 co72 = (co7) qlc;
                    StyleData style = getStyle(StyleType.TYPE_THUMB_STYLE);
                    thumbnailDispatcher.getClass();
                    Intrinsics.checkNotNullParameter(co72, "mediaItem");
                    Intrinsics.checkNotNullParameter(style, "thumbStyle");
                    b bVar2 = new b(thumbnailDispatcher.m, co72, style);
                    a aVar2 = new a(this);
                    Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
                    bVar2.i = aVar2;
                    albumViewData.setThumbnail(bVar2);
                }
                if (albumViewData.equals(mutableLiveData2.getValue())) {
                }
                mutableLiveData2.postValue(albumViewData);
            } else if (mutableLiveData2.getValue() != null) {
                mutableLiveData2.postValue(null);
            }
        }
    }

    public final String V() {
        String str;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.n;
        if (aVar == null) {
            return "";
        }
        if (RelationShipType.NONE.ordinal() == W()) {
            str = "";
        } else {
            str = aVar.getDescription();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final int W() {
        String str;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.n;
        yv8 yv8 = null;
        if (aVar != null) {
            str = aVar.getModelType();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "/PersonPet/PersonAlbum")) {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar2 = this.n;
            if (aVar2 instanceof vwe) {
                yv8 = (vwe) aVar2;
            }
            if (yv8 == null) {
                return RelationShipType.NONE.ordinal();
            }
            wmc mediaSet = yv8.getMediaSet();
            Intrinsics.checkNotNull(mediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.PersonAlbum");
            uni uni = ((uwe) mediaSet).E;
            if (uni == null) {
                return RelationShipType.NONE.ordinal();
            }
            return uni.b;
        } else if (!Intrinsics.areEqual(str, "/PersonPet/PetAlbum")) {
            return RelationShipType.NONE.ordinal();
        } else {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar3 = this.n;
            if (aVar3 instanceof p3f) {
                yv8 = (p3f) aVar3;
            }
            if (yv8 == null) {
                return RelationShipType.NONE.ordinal();
            }
            wmc mediaSet2 = yv8.getMediaSet();
            Intrinsics.checkNotNull(mediaSet2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.pet.set.PetAlbum");
            uni uni2 = ((l3f) mediaSet2).D;
            if (uni2 != null) {
                return uni2.b;
            }
            return RelationShipType.NONE.ordinal();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "PersonPetDetailAlbumViewModel";
    }
}
