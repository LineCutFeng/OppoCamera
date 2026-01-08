package com.oplus.gallery.albumsetpage.personpet.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1#2:173\n1726#3,3:174\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetAlbumSetViewModel\n*L\n135#1:174,3\n*E\n"})
/* loaded from: classes8.dex */
public class PersonPetAlbumSetViewModel extends AlbumSetViewModel {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final String f13376a = "person_pet_album_set";
    public final sue b = new sue();
    public final MutableLiveData<Integer> c;
    public final MutableLiveData<Integer> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13376a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "PersonPetAlbumSetViewModel";
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a9  */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.basebiz.uikit.AlbumViewData onCreateViewData(com.oplus.aiunit.vision.wmc r23, int r24) {
        /*
            r22 = this;
            r0 = r23
            java.lang.String r1 = "mediaSet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.uwe
            if (r1 != 0) goto L_0x0016
            boolean r2 = r0 instanceof com.oplus.aiunit.vision.l3f
            if (r2 == 0) goto L_0x0010
            goto L_0x0016
        L_0x0010:
            com.oplus.gallery.basebiz.uikit.AlbumViewData r0 = super.onCreateViewData(r23, r24)
            goto L_0x00c5
        L_0x0016:
            r2 = 0
            if (r1 == 0) goto L_0x001f
            r1 = r0
            com.oplus.aiunit.vision.uwe r1 = (com.oplus.aiunit.vision.uwe) r1
            java.lang.String r1 = r1.D
            goto L_0x0028
        L_0x001f:
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.l3f
            if (r1 == 0) goto L_0x002a
            r1 = r0
            com.oplus.aiunit.vision.l3f r1 = (com.oplus.aiunit.vision.l3f) r1
            java.lang.String r1 = r1.B
        L_0x0028:
            r12 = r1
            goto L_0x002b
        L_0x002a:
            r12 = r2
        L_0x002b:
            com.oplus.aiunit.vision.fue r1 = r0.b
            java.lang.String r4 = r1.toString()
            com.oplus.aiunit.vision.y45 r1 = com.oplus.aiunit.vision.y45.f12397a
            r1.getClass()
            java.lang.String r6 = com.oplus.aiunit.vision.y45.e(r23)
            boolean r7 = r23.T()
            long r8 = r0.f13572a
            java.lang.String r11 = r23.E()
            java.lang.String r13 = r23.G()
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.l3f
            r14 = 0
            if (r1 == 0) goto L_0x0054
            r1 = r0
            com.oplus.aiunit.vision.l3f r1 = (com.oplus.aiunit.vision.l3f) r1
            long r1 = r1.E
            goto L_0x005d
        L_0x0054:
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.uwe
            if (r1 == 0) goto L_0x0060
            r1 = r0
            com.oplus.aiunit.vision.uwe r1 = (com.oplus.aiunit.vision.uwe) r1
            long r1 = r1.B
        L_0x005d:
            r18 = r1
            goto L_0x0069
        L_0x0060:
            java.lang.String r1 = "PersonPetAlbumSetViewModel"
            java.lang.String r3 = "The media set not support!!"
            com.oplus.aiunit.vision.kg8.K(r1, r3, r2)
            r18 = r14
        L_0x0069:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.oplus.aiunit.vision.sla r2 = r22.getSelectionModel()
            com.oplus.aiunit.vision.fue r3 = r0.b
            java.lang.String r5 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            boolean r2 = r2.i(r3)
            java.lang.String r3 = "isSelected"
            r1.putBoolean(r3, r2)
            r2 = 68719476736(0x1000000000, double:3.39519326554E-313)
            long r16 = r23.h()
            long r2 = r16 & r2
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            r3 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0095
            r2 = r3
            goto L_0x0096
        L_0x0095:
            r2 = r5
        L_0x0096:
            java.lang.String r10 = "isSupportRename"
            r1.putBoolean(r10, r2)
            r16 = 268435456(0x10000000, double:1.32624737E-315)
            long r20 = r23.h()
            long r16 = r20 & r16
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 == 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r3 = r5
        L_0x00aa:
            java.lang.String r0 = "isSupportCreateMemory"
            r1.putBoolean(r0, r3)
            com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData r0 = new com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData
            r3 = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r20 = 3616(0xe20, float:5.067E-42)
            r21 = 0
            r5 = r24
            r17 = r1
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r20, r21)
        L_0x00c5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetAlbumSetViewModel.onCreateViewData(com.oplus.aiunit.vision.wmc, int):com.oplus.gallery.basebiz.uikit.AlbumViewData");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i, boolean z) {
        fue fue;
        wmc cacheData = getCacheData(i);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        return super.selectItem(i, z);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    @SuppressLint({"WrongConstant"})
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        bundle.putString("path_str", uln.getId());
        bundle.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        super.setViewData(uln, bundle);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        List<qlc> s = wmc != null ? wmc.s() : null;
        if (s == null || s.isEmpty()) {
            return null;
        }
        return super.createThumbnailTask(wmc, albumViewData, styleData);
    }
}
