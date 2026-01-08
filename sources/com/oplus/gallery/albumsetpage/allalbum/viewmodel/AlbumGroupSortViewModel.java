package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.cg0;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.ig0;
import com.oplus.aiunit.vision.kg0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumGroupSortViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AlbumGroupSortViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/yca;", "Lcom/oplus/aiunit/vision/cg0$a;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumGroupSortViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AlbumGroupSortViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n29#2:198\n81#3:199\n1#4:200\n1855#5,2:201\n*S KotlinDebug\n*F\n+ 1 AlbumGroupSortViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AlbumGroupSortViewModel\n*L\n63#1:198\n63#1:199\n148#1:201,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumGroupSortViewModel extends BaseViewModel implements yca, cg0.a {
    public kg0 b;
    public ig0 f;
    public final eoa g;
    public final Lazy h;

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<ArrayList<kg0>> f13336a = new MutableLiveData<>();
    public final String c = "AlbumGroupSortPanel";
    public final String d = "Tab";
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AlbumGroupSortViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"TimelineTab", "AlbumSetTab"});
        }
    }

    /* compiled from: AlbumGroupSortViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumGroupSortViewModel$saveSortedData$3", f = "AlbumGroupSortViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<kg0> $albumGroups;
        final /* synthetic */ List<kg0> $groupInfo;
        int label;
        final /* synthetic */ AlbumGroupSortViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<kg0> list, ArrayList<kg0> arrayList, AlbumGroupSortViewModel albumGroupSortViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$groupInfo = list;
            this.$albumGroups = arrayList;
            this.this$0 = albumGroupSortViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$groupInfo, this.$albumGroups, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<kg0> list = this.$groupInfo;
                ArrayList<kg0> arrayList = this.$albumGroups;
                AlbumGroupSortViewModel albumGroupSortViewModel = this.this$0;
                if (list != null) {
                    arrayList.addAll(list);
                    ig0 ig0 = albumGroupSortViewModel.f;
                    if (ig0 != null) {
                        Boxing.boxBoolean(ig0.b(arrayList));
                    }
                } else {
                    kg8.b("AlbumGroupSortViewModel", 3, "saveData groupInfo is null ");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumGroupSortViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<a> {
        public static final c INSTANCE = new c();

        /* compiled from: AlbumGroupSortViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {
            @Override // com.oplus.aiunit.vision.xsl
            public final <T> int c(T t) {
                return 0;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return "AlbumGroupSortLoadDataTask";
            }
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumGroupSortViewModel(Application application) {
        super(application);
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(application, "application");
        Context applicationContext = getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        this.g = (eoa) (galleryApplication != null ? galleryApplication.a(eoa.class) : autoCloseable);
        this.h = LazyKt.lazy(c.INSTANCE);
    }

    public final void C(List<kg0> list) {
        ArrayList arrayList = new ArrayList();
        kg0 kg0 = this.b;
        if (kg0 != null) {
            arrayList.add(kg0);
        } else {
            kg8.b("AlbumGroupSortViewModel", 3, "saveData shortcutAlbumGroup is null ");
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new b(list, arrayList, this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return (Set) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.h.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isChild() {
        if (getContainer() != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInForeground() {
        return yca.a.d(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnStart() {
        return yca.a.h(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        eoa eoa = this.g;
        if (eoa != null) {
            eoa.S4(this);
        }
        super.onCreate();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        eoa eoa = this.g;
        if (eoa != null) {
            eoa.W3(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        super.onPause();
        eoa eoa = this.g;
        if (eoa != null) {
            eoa.O6(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        super.onResume();
        eoa eoa = this.g;
        if (eoa != null) {
            eoa.L6(this);
        }
    }

    @Override // com.oplus.aiunit.vision.cg0.a
    public final void t(ArrayList<kg0> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "data");
        ArrayList arrayList2 = new ArrayList();
        for (kg0 kg0 : arrayList) {
            if (kg0.f6292a.f2347a == 0) {
                this.b = kg0;
            } else {
                arrayList2.add(kg0);
            }
        }
        bd2.f(this.f13336a, arrayList2);
    }
}
