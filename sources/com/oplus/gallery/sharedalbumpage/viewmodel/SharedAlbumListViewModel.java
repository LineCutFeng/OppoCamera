package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.afk;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.mdk;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.tu4;
import com.oplus.aiunit.vision.whk;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumListViewModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel;", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "Lcom/oplus/aiunit/vision/whk;", "Lcom/oplus/aiunit/vision/mdk$a;", "reloadMessage", "", "onCoverThumbnailDownloaded", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n766#2:213\n857#2,2:214\n1864#2,3:216\n*S KotlinDebug\n*F\n+ 1 SharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel\n*L\n52#1:213\n52#1:214,2\n65#1:216,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumListViewModel extends BaseSharedAlbumListViewModel<SharedAlbumResponse, whk> {
    public boolean h;
    public final mdk i = new mdk();

    /* compiled from: SharedAlbumListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumListViewModel$onCleared$1", f = "SharedAlbumListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumListViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumListViewModel sharedAlbumListViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumListViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.i.b();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumListViewModel$onCoverThumbnailDownloaded$1", f = "SharedAlbumListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSharedAlbumListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel$onCoverThumbnailDownloaded$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1549#2:213\n1620#2,3:214\n*S KotlinDebug\n*F\n+ 1 SharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel$onCoverThumbnailDownloaded$1\n*L\n81#1:213\n81#1:214,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumListViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumListViewModel sharedAlbumListViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumListViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ArrayList a2 = tu4.a(obj);
                if (this.this$0.h) {
                    a2.add(new SharedAlbumResponse());
                }
                this.this$0.i.getClass();
                a2.addAll(mdk.e());
                MutableLiveData<List<TViewData>> mutableLiveData = this.this$0.e;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10));
                Iterator it = a2.iterator();
                while (it.hasNext()) {
                    SharedAlbumResponse sharedAlbumResponse = (SharedAlbumResponse) it.next();
                    Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
                    arrayList.add(new whk(sharedAlbumResponse));
                }
                mutableLiveData.postValue(arrayList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final kpi<SharedAlbumResponse> D() {
        return new afk(this.i);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final whk E(SharedAlbumResponse sharedAlbumResponse) {
        SharedAlbumResponse sharedAlbumResponse2 = sharedAlbumResponse;
        Intrinsics.checkNotNullParameter(sharedAlbumResponse2, "data");
        return new whk(sharedAlbumResponse2);
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final boolean F() {
        return true;
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final void H(List list, List list2, boolean z) {
        if (!this.h) {
            super.H(list, list2, z);
            return;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            SharedAlbumResponse sharedAlbumResponse = new SharedAlbumResponse();
            Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
            arrayList.add(new whk(sharedAlbumResponse));
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            list2 = arrayList;
        }
        super.H(list, list2, z);
    }

    public final void K(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        MutableLiveData<List<TViewData>> mutableLiveData = this.d;
        mutableLiveData.postValue(C((List) mutableLiveData.getValue(), sharedAlbumResponse));
    }

    public final void L(String str) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(str, "albumId");
        MutableLiveData<List<TViewData>> mutableLiveData = this.d;
        List list = (List) mutableLiveData.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((whk) obj).f11700a.getAlbumId(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        mutableLiveData.postValue(arrayList);
    }

    public final void M(SharedAlbumResponse sharedAlbumResponse) {
        List mutableList;
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        MutableLiveData<List<TViewData>> mutableLiveData = this.d;
        List list = (List) mutableLiveData.getValue();
        if (list != null && (mutableList = CollectionsKt.toMutableList((Collection) list)) != null) {
            Iterator it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((whk) next).f11700a.getAlbumId(), sharedAlbumResponse.getAlbumId())) {
                    Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
                    mutableList.set(i, new whk(sharedAlbumResponse));
                    break;
                }
                i = i2;
            }
            mutableLiveData.postValue(mutableList);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, null), 2, null);
        fh2.b.c(this);
    }

    @ogl
    public final void onCoverThumbnailDownloaded(mdk.a aVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        fh2.b.b(0, this);
        super.onCreate();
    }
}
