package com.oplus.gallery.explorepage.memories;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.stc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.utc;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MemoriesDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/explorepage/memories/MemoriesDetailsViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMemoriesDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesDetailsViewModel.kt\ncom/oplus/gallery/explorepage/memories/MemoriesDetailsViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
/* loaded from: classes8.dex */
public final class MemoriesDetailsViewModel extends AlbumViewModel {
    public static final /* synthetic */ int B = 0;
    public Job A;
    public final MutableLiveData<AlbumViewData> u;
    public final MutableLiveData v;
    public final MutableLiveData<String> w;
    public final MutableLiveData x;
    public final MutableLiveData<Boolean> y;
    public final MutableLiveData z;

    /* compiled from: MemoriesDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLoadingFinished] cover thumbnail is same";
        }
    }

    /* compiled from: MemoriesDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLoadingFinished] cover thumbnail is changed, filePath: " + this.$mediaItem.w();
        }
    }

    /* compiled from: MemoriesDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ MemoriesDetailsViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MemoriesDetailsViewModel memoriesDetailsViewModel) {
            super(1);
            this.this$0 = memoriesDetailsViewModel;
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
            MemoriesDetailsViewModel memoriesDetailsViewModel = this.this$0;
            int i = MemoriesDetailsViewModel.B;
            memoriesDetailsViewModel.getThumbTaskManager().a(-1, ax1);
        }
    }

    /* compiled from: MemoriesDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLoadingFinished] cover bitmap is null, filePath: " + this.$mediaItem.w();
        }
    }

    /* compiled from: MemoriesDetailsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLoadingFinished] header livedata is changed";
        }
    }

    /* compiled from: MemoriesDetailsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.explorepage.memories.MemoriesDetailsViewModel$setViewData$1$1", f = "MemoriesDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MemoriesDetailsViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MemoriesDetailsViewModel memoriesDetailsViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = memoriesDetailsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.this$0, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            dh0 dh0;
            wmc packedMediaSet;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                    return Unit.INSTANCE;
                }
                com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.this$0.n;
                if (aVar instanceof dh0) {
                    dh0 = (dh0) aVar;
                } else {
                    dh0 = null;
                }
                if (!(dh0 == null || (packedMediaSet = dh0.getPackedMediaSet()) == null || !(packedMediaSet instanceof ssc))) {
                    int i = ((ssc) packedMediaSet).A;
                    if (utc.h(i)) {
                        utc.m(i, false);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDetailsViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<AlbumViewData> mutableLiveData = new MutableLiveData<>(new AlbumViewData("", 0, "", true, 0, 0, "", null, "", null, null, null, 0, 7808, null));
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.w = mutableLiveData2;
        this.x = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.y = mutableLiveData3;
        this.z = mutableLiveData3;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: O */
    public final void onLoadingFinished(vbb[] vbbArr, Integer num) {
        Bitmap bitmap;
        Drawable drawable;
        ax1 thumbnail;
        com.oplus.gallery.basebiz.task.a aVar;
        String str;
        Integer num2;
        String str2;
        Long l;
        qlc qlc;
        super.onLoadingFinished(vbbArr, num);
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar2 = this.n;
        if (aVar2 != null) {
            String name = aVar2.getName();
            MutableLiveData<String> mutableLiveData = this.w;
            if (!(StringsKt__StringsJVMKt.equals$default(mutableLiveData.getValue(), name, false, 2, null))) {
                mutableLiveData.postValue(name);
            }
            List<qlc> coverItems = aVar2.getCoverItems();
            boolean z = true;
            boolean z2 = !coverItems.isEmpty();
            MutableLiveData<AlbumViewData> mutableLiveData2 = this.u;
            if (z2) {
                qlc qlc2 = (qlc) CollectionsKt.first((List<? extends Object>) coverItems);
                int count = aVar2.getCount();
                String description = aVar2.getDescription();
                Bundle bundle = new Bundle();
                bundle.putInt("thumbRotation", vlc.g(qlc2));
                String o = qlc2.o();
                if (o != null) {
                    Intrinsics.checkNotNull(o);
                    bundle.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, o);
                }
                bundle.putLong("fileSize", qlc2.x());
                Unit unit = Unit.INSTANCE;
                AlbumViewData albumViewData = new AlbumViewData("", 0, "", true, 0, count, name, null, description, null, null, bundle, 0, 5760, null);
                AlbumViewData value = mutableLiveData2.getValue();
                if (value != null) {
                    ax1 thumbnail2 = value.getThumbnail();
                    if (thumbnail2 instanceof com.oplus.gallery.basebiz.task.a) {
                        aVar = (com.oplus.gallery.basebiz.task.a) thumbnail2;
                    } else {
                        aVar = null;
                    }
                    if (aVar == null || (qlc = aVar.l) == null) {
                        str = null;
                    } else {
                        str = qlc.w();
                    }
                    if (Objects.equals(str, qlc2.w())) {
                        Bundle supportedAbilities = value.getSupportedAbilities();
                        if (supportedAbilities != null) {
                            num2 = Integer.valueOf(supportedAbilities.getInt("thumbRotation"));
                        } else {
                            num2 = null;
                        }
                        if (Objects.equals(num2, Integer.valueOf(vlc.g(qlc2)))) {
                            Bundle supportedAbilities2 = value.getSupportedAbilities();
                            if (supportedAbilities2 != null) {
                                str2 = supportedAbilities2.getString(AlbumViewData.SUPPORT_COVER_CROP_RECT);
                            } else {
                                str2 = null;
                            }
                            if (Objects.equals(str2, qlc2.o())) {
                                Bundle supportedAbilities3 = value.getSupportedAbilities();
                                if (supportedAbilities3 != null) {
                                    l = Long.valueOf(supportedAbilities3.getLong("fileSize"));
                                } else {
                                    l = null;
                                }
                                if (Objects.equals(l, Long.valueOf(qlc2.x()))) {
                                    kg8.c("MemoriesDetailsViewModel", 3, a.INSTANCE);
                                    albumViewData.setThumbnail(value.getThumbnail());
                                    z = false;
                                }
                            }
                        }
                    }
                }
                if (z) {
                    kg8.c("MemoriesDetailsViewModel", 3, new b(qlc2));
                    com.oplus.gallery.basebiz.task.a l2 = getThumbnailDispatcher().l(qlc2, getStyle(StyleType.TYPE_MEMORY_DETAIL_THUMB_STYLE));
                    AlbumViewData value2 = mutableLiveData2.getValue();
                    if (value2 == null || (thumbnail = value2.getThumbnail()) == null) {
                        drawable = null;
                    } else {
                        drawable = thumbnail.d();
                    }
                    l2.g = drawable;
                    c cVar = new c(this);
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    l2.i = cVar;
                    getThumbnailDispatcher().g(l2);
                    albumViewData.setThumbnail(l2);
                } else {
                    ax1 thumbnail3 = albumViewData.getThumbnail();
                    if (thumbnail3 != null) {
                        bitmap = thumbnail3.f;
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        kg8.c("MemoriesDetailsViewModel", 3, new d(qlc2));
                        ax1 thumbnail4 = albumViewData.getThumbnail();
                        if (thumbnail4 != null) {
                            getThumbTaskManager().a(-1, thumbnail4);
                        }
                    }
                }
                if (!albumViewData.equals(mutableLiveData2.getValue()) || z) {
                    kg8.c("MemoriesDetailsViewModel", 3, e.INSTANCE);
                    mutableLiveData2.postValue(albumViewData);
                }
            } else if (mutableLiveData2.getValue() != null) {
                mutableLiveData2.postValue(null);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "MemoriesDetailsViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        AlbumViewData albumViewData;
        boolean z;
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        if (uln instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) uln;
        } else {
            albumViewData = null;
        }
        if (albumViewData != null) {
            if (uln.getId().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                super.setViewData(uln, bundle);
                Job job = this.A;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.A = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new f(this, null), 2, null);
                return;
            }
            kg8.e("MemoriesDetailsViewModel", "setViewDataWithoutPathAsync viewData.id=" + albumViewData.getId(), null);
            Job job2 = this.A;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.A = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new stc(bundle, this, albumViewData, null), 2, null);
        }
    }
}
