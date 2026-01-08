package com.oplus.gallery.albumsetpage.travel.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelAlbumDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/viewmodel/TravelAlbumDetailsViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTravelAlbumDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumDetailsViewModel.kt\ncom/oplus/gallery/albumsetpage/travel/viewmodel/TravelAlbumDetailsViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
/* loaded from: classes8.dex */
public final class TravelAlbumDetailsViewModel extends AlbumViewModel {
    public static final /* synthetic */ int w = 0;
    public final MutableLiveData<AlbumViewData> u;
    public final MutableLiveData v;

    /* compiled from: TravelAlbumDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ TravelAlbumDetailsViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TravelAlbumDetailsViewModel travelAlbumDetailsViewModel) {
            super(1);
            this.this$0 = travelAlbumDetailsViewModel;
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
            TravelAlbumDetailsViewModel travelAlbumDetailsViewModel = this.this$0;
            int i = TravelAlbumDetailsViewModel.w;
            travelAlbumDetailsViewModel.getThumbTaskManager().a(-1, ax1);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumDetailsViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<AlbumViewData> mutableLiveData = new MutableLiveData<>(new AlbumViewData("", 0, "", true, 0, 0, "", null, "", null, null, null, 0, 7808, null));
        this.u = mutableLiveData;
        this.v = mutableLiveData;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0145  */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: O */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLoadingFinished(com.oplus.aiunit.vision.vbb[] r30, java.lang.Integer r31) {
        /*
        // Method dump skipped, instructions count: 382
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.travel.viewmodel.TravelAlbumDetailsViewModel.onLoadingFinished(com.oplus.aiunit.vision.vbb[], java.lang.Integer):void");
    }
}
