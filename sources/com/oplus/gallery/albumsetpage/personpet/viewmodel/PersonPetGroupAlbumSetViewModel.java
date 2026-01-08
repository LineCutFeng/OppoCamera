package com.oplus.gallery.albumsetpage.personpet.viewmodel;

import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.k1f;
import com.oplus.aiunit.vision.m1f;
import com.oplus.aiunit.vision.n0f;
import com.oplus.aiunit.vision.n1f;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.personpet.PersonPetGroupViewData;
import com.oplus.gallery.basebiz.task.b;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetGroupAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetGroupAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetGroupAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1#2:205\n1549#3:206\n1620#3,3:207\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetGroupAlbumSetViewModel\n*L\n133#1:206\n133#1:207,3\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetGroupAlbumSetViewModel extends AlbumSetViewModel {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public String f13377a = "";
    public final String b = vdo.a(new StringBuilder(), this.f13377a, "_person_pet_group_album_set");
    public final String c = vdo.a(new StringBuilder(), this.f13377a, "_PersonPetGroupAlbumSetLoad");
    public final sue d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetGroupAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/PersonPet/PersonPetGroupAlbumSet"));
        this.d = sue;
    }

    public final ArrayList C() {
        List<fue> list = CollectionsKt.toList(getSelectedItems());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (fue fue : list) {
            String str = fue.b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            arrayList.add(Long.valueOf(Long.parseLong(str)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.d;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return vdo.a(new StringBuilder(), this.f13377a, "_PersonPetGroupAlbumSetViewModel");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (!(wmc instanceof n0f)) {
            return super.onCreateViewData(wmc, i);
        }
        String fue = ((n0f) wmc).b.toString();
        y45.f12397a.getClass();
        String e2 = y45.e(wmc);
        n0f n0f = (n0f) wmc;
        long j = n0f.f13572a;
        String E = n0f.E();
        String str = n0f.E;
        String str2 = n0f.j;
        long j2 = n0f.C;
        Bundle bundle = new Bundle();
        sue sue = this.d;
        fue fue2 = n0f.b;
        Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
        bundle.putBoolean("isSelected", sue.i(fue2));
        boolean z2 = true;
        if ((n0f.h() & 68719476736L) != 0) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("isSupportRename", z);
        if ((n0f.h() & 268435456) == 0) {
            z2 = false;
        }
        bundle.putBoolean("isSupportCreateMemory", z2);
        Intrinsics.checkNotNull(fue);
        return new PersonPetGroupViewData(fue, i, e2, true, j, 0, E, str, str2, null, null, null, bundle, j2, 3616, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.s();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        if (k1f.f6125a) {
            k1f.f6125a = false;
            setContentDirty(true);
        }
        super.onResume();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        if (k1f.f6125a) {
            dealOnStartActionWithoutRefresh();
        } else {
            super.onStart();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        List<qlc> s;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (!(wmc == null || (s = wmc.s()) == null)) {
            Intrinsics.checkNotNull(s);
            qlc qlc = (qlc) CollectionsKt.getOrNull(s, 0);
            if (qlc != null) {
                if (!(qlc instanceof co7)) {
                    return super.createThumbnailTask(wmc, albumViewData, styleData);
                }
                vm0 thumbnailDispatcher = getThumbnailDispatcher();
                co7 co7 = (co7) qlc;
                thumbnailDispatcher.getClass();
                Intrinsics.checkNotNullParameter(co7, "mediaItem");
                Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
                return new b(thumbnailDispatcher.m, co7, styleData);
            }
        }
        return null;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue == null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new n1f(this, null), 2, null);
            return;
        }
        if (!isResumed()) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new m1f(this, fue, null), 2, null);
        }
        hbe<fue> onSelectionListener = getOnSelectionListener();
        if (onSelectionListener != null) {
            onSelectionListener.onSelectionChange(fue, notifyState);
        }
    }
}
