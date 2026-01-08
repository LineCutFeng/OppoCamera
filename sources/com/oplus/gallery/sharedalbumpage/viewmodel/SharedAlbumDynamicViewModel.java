package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.ack;
import com.oplus.aiunit.vision.cim;
import com.oplus.aiunit.vision.d9b;
import com.oplus.aiunit.vision.df7;
import com.oplus.aiunit.vision.dim;
import com.oplus.aiunit.vision.e9b;
import com.oplus.aiunit.vision.f9b;
import com.oplus.aiunit.vision.hdk;
import com.oplus.aiunit.vision.ick;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.l06;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.rv1;
import com.oplus.aiunit.vision.z8b;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumDynamicViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumDynamicViewModel;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel;", "Lcom/oplus/aiunit/vision/n06;", "Lcom/oplus/aiunit/vision/rv1;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumDynamicViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumDynamicViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumDynamicViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1549#2:232\n1620#2,3:233\n*S KotlinDebug\n*F\n+ 1 SharedAlbumDynamicViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumDynamicViewModel\n*L\n74#1:232\n74#1:233,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumDynamicViewModel extends BaseSharedAlbumListViewModel<n06, rv1<n06>> {
    public final Lazy h = LazyKt.lazy(a.INSTANCE);
    public final ick i = new ick();
    public final SharedAlbumSingleLiveData<Boolean> j;
    public final SharedAlbumSingleLiveData<Pair<String, Integer>> k;
    public final SharedAlbumSingleLiveData<Pair<String, Integer>> l;
    public final SharedAlbumSingleLiveData m;
    public final SharedAlbumSingleLiveData n;
    public final SharedAlbumSingleLiveData o;

    /* compiled from: SharedAlbumDynamicViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<hdk> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hdk invoke() {
            return new hdk();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDynamicViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        SharedAlbumSingleLiveData<Boolean> sharedAlbumSingleLiveData = new SharedAlbumSingleLiveData<>();
        this.j = sharedAlbumSingleLiveData;
        SharedAlbumSingleLiveData<Pair<String, Integer>> sharedAlbumSingleLiveData2 = new SharedAlbumSingleLiveData<>();
        this.k = sharedAlbumSingleLiveData2;
        SharedAlbumSingleLiveData<Pair<String, Integer>> sharedAlbumSingleLiveData3 = new SharedAlbumSingleLiveData<>();
        this.l = sharedAlbumSingleLiveData3;
        this.m = sharedAlbumSingleLiveData;
        this.n = sharedAlbumSingleLiveData2;
        this.o = sharedAlbumSingleLiveData3;
    }

    public static rv1 K(n06 n06) {
        Intrinsics.checkNotNullParameter(n06, "data");
        if (n06 instanceof dim) {
            return new cim(n06);
        }
        if (n06 instanceof e9b) {
            return new d9b(n06);
        }
        if (n06 instanceof df7) {
            return new z8b(n06);
        }
        return new f9b(n06);
    }

    public static String L(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        switch (i) {
            case 360103:
            case 360104:
            case 360305:
            case 360401:
                String string = context.getString(R$string.shared_album_the_invitation_expired);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 360105:
                SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
                if (sharedAlbumConfigResponse == null) {
                    sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
                    ack.f1866a = sharedAlbumConfigResponse;
                }
                int maxAlbumCount = sharedAlbumConfigResponse.getMaxAlbumCount();
                String quantityString = context.getResources().getQuantityString(R$plurals.shared_album_full_unable_join_album, maxAlbumCount, Integer.valueOf(maxAlbumCount));
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            case 360303:
                String string2 = context.getString(R$string.shared_album_maximum_number_people_cannot_join);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            default:
                String string3 = context.getString(R$string.shared_album_error_retry);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
        }
    }

    public static String M(int i) {
        switch (i) {
            case 360103:
            case 360104:
            case 360305:
            case 360401:
                return "fail_03";
            case 360105:
                return "fail_04";
            case 360303:
                return "fail_05";
            default:
                return "fail_02";
        }
    }

    public static boolean N(int i) {
        switch (i) {
            case 360103:
            case 360104:
            case 360105:
            case 360303:
            case 360305:
            case 360401:
                return true;
            default:
                return false;
        }
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.kpi' to match base method */
    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final kpi<n06> D() {
        return new l06(this.i);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final /* bridge */ /* synthetic */ rv1<n06> E(n06 n06) {
        return K(n06);
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final boolean F() {
        return false;
    }
}
