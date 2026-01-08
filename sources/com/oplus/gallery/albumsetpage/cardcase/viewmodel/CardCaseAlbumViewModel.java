package com.oplus.gallery.albumsetpage.cardcase.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.b2l;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g8d;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.n53;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yv8;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CardCaseAlbumViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/cardcase/viewmodel/CardCaseAlbumViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CardCaseAlbumViewModel extends AlbumViewModel {
    public static final /* synthetic */ int x = 0;
    public g8d u;
    public final MutableLiveData<g8d> v;
    public final MutableLiveData w;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CardCaseAlbumViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<g8d> mutableLiveData = new MutableLiveData<>();
        this.v = mutableLiveData;
        this.w = mutableLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: O */
    public final void onLoadingFinished(vbb[] vbbArr, Integer num) {
        super.onLoadingFinished(vbbArr, num);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new n53(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "CardCaseAlbumViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        yv8 yv8;
        wmc wmc;
        c cVar;
        String fue;
        MediaObject mediaObject;
        a<qlc> aVar = this.n;
        c cVar2 = null;
        if (aVar instanceof yv8) {
            yv8 = (yv8) aVar;
        } else {
            yv8 = null;
        }
        if (yv8 != null) {
            wmc = yv8.getPackedMediaSet();
        } else {
            wmc = null;
        }
        if (wmc instanceof c) {
            cVar = (c) wmc;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            if (cVar.F != 0) {
                cVar.F = 0;
                cVar.E0(-1, -1, -1);
            }
            fue fue2 = cVar.b;
            if (!(fue2 == null || (fue = fue2.toString()) == null)) {
                Intrinsics.checkNotNull(fue);
                if (StringsKt__StringsKt.contains$default(fue, "PersonalFilter", false, 2, (Object) null)) {
                    fue b = fue.b(StringsKt__StringsJVMKt.replace$default(fue, "PersonalFilter", "", false, 4, (Object) null));
                    Intrinsics.checkNotNull(b);
                    mediaObject = j45.g(b);
                } else {
                    ConcurrentHashMap<String, fue> concurrentHashMap = b2l.f2197a;
                    fue fue3 = cVar.b;
                    Intrinsics.checkNotNullExpressionValue(fue3, "getPath(...)");
                    mediaObject = j45.g(b2l.a(fue3, "PersonalFilter"));
                }
                if (mediaObject instanceof c) {
                    cVar2 = (c) mediaObject;
                }
                if (!(cVar2 == null || cVar2.F == 0)) {
                    cVar2.F = 0;
                    cVar2.E0(-1, -1, -1);
                }
            }
        }
        super.onCleared();
    }
}
