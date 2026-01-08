package com.oplus.gallery.explorepage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.foa;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.kf7;
import com.oplus.aiunit.vision.kg7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mg7;
import com.oplus.aiunit.vision.nf7;
import com.oplus.aiunit.vision.ng7;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.og7;
import com.oplus.aiunit.vision.pg7;
import com.oplus.aiunit.vision.qg7;
import com.oplus.aiunit.vision.rg7;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.tf7;
import com.oplus.aiunit.vision.tm7;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/explorepage/ExplorerViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/ina;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExplorerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,555:1\n29#2:556\n29#2:558\n29#2:560\n29#2:562\n29#2:564\n81#3:557\n81#3:559\n81#3:561\n81#3:563\n81#3:565\n1864#4,3:566\n215#5,2:569\n13309#6,2:571\n1#7:573\n*S KotlinDebug\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel\n*L\n113#1:556\n121#1:558\n129#1:560\n136#1:562\n375#1:564\n113#1:557\n121#1:559\n129#1:561\n136#1:563\n375#1:565\n392#1:566,3\n499#1:569,2\n517#1:571,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ExplorerViewModel extends BaseViewModel implements ina, yca {
    public int n;
    public int o;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ igl f13921a = new igl();
    public final String b = "ExploreTab";
    public final String c = "Tab";
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final rm7<ax1> f = new rm7<>();
    public final Lazy g = LazyKt.lazy(new d(this));
    public final AlbumViewData[] h = new AlbumViewData[4];
    public final AlbumViewData[] i = new AlbumViewData[4];
    public final AlbumViewData[] j = new AlbumViewData[3];
    public final AlbumViewData[] k = new AlbumViewData[5];
    public final ConcurrentHashMap<com.oplus.gallery.framework.abilities.data.model.a<wmc>, o9e> l = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, com.oplus.gallery.framework.abilities.data.model.a<wmc>> m = new ConcurrentHashMap<>();
    public final MutableLiveData<Integer> p = new MutableLiveData<>();
    public final tf7 q = new tf7(null);
    public final tf7 r = new tf7(null);
    public final nf7 s = new nf7(null);
    public final nf7 t = new nf7(null);

    /* compiled from: ExplorerViewModel.kt */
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

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends AbsLoadTask<Unit> {
        public final String j;
        public final ExplorerViewModel k;
        public final String l;
        public final /* synthetic */ ExplorerViewModel m;
        public final /* synthetic */ String n;
        public final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> o;
        public final /* synthetic */ Function1<Integer, Unit> p;
        public final /* synthetic */ int q;
        public final /* synthetic */ Function1<Integer, Unit> r;
        public final /* synthetic */ AlbumViewData[] s;
        public final /* synthetic */ Function2<Integer, AlbumViewData, Unit> t;

        public b(int i, ExplorerViewModel explorerViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, String str, String str2, Function1 function1, Function1 function12, Function2 function2, AlbumViewData[] albumViewDataArr) {
            this.m = explorerViewModel;
            this.n = str;
            this.o = aVar;
            this.p = function1;
            this.q = i;
            this.r = function12;
            this.s = albumViewDataArr;
            this.t = function2;
            this.j = explorerViewModel.getTaskConfigStrategy().e(str);
            this.k = explorerViewModel;
            this.l = str2;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            return this.n;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.k;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Removed duplicated region for block: B:101:0x0228  */
        /* JADX WARNING: Removed duplicated region for block: B:129:0x0301  */
        /* JADX WARNING: Removed duplicated region for block: B:136:0x0319  */
        /* JADX WARNING: Removed duplicated region for block: B:61:0x0151  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x0197  */
        /* JADX WARNING: Removed duplicated region for block: B:77:0x01b9  */
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit h() {
            /*
            // Method dump skipped, instructions count: 840
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.ExplorerViewModel.b.h():java.lang.Object");
        }
    }

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<kf7> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final kf7 invoke() {
            return new kf7();
        }
    }

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<tm7> {
        final /* synthetic */ ExplorerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ExplorerViewModel explorerViewModel) {
            super(0);
            this.this$0 = explorerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tm7 invoke() {
            return new tm7(this.this$0.getContext(), this.this$0.getDecodeSession(), this.this$0.f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ExplorerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        getSession().f7848a = "ExplorerViewModel";
    }

    public static void E(ExplorerViewModel explorerViewModel, String str, String str2, int i, AlbumViewData[] albumViewDataArr, Function1 function1, Function2 function2, Function1 function12) {
        Bundle bundle = new Bundle();
        boolean isPositiveOrderFromSetting = explorerViewModel.isPositiveOrderFromSetting();
        bundle.putBoolean("is_positive_order", isPositiveOrderFromSetting);
        com.oplus.gallery.framework.abilities.data.model.a<wmc> computeIfAbsent = explorerViewModel.m.computeIfAbsent(str, new kg7(new mg7(str, bundle, explorerViewModel, i, albumViewDataArr, function1, function2, function12), 0));
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = computeIfAbsent;
        aVar.setPositiveOrder(isPositiveOrderFromSetting);
        explorerViewModel.F(aVar, str, str2, i, albumViewDataArr, function1, function2, function12);
    }

    @VisibleForTesting
    public final void C(AlbumViewData albumViewData) {
        if (albumViewData != null) {
            ax1 thumbnail = albumViewData.getThumbnail();
            if (thumbnail != null) {
                foa.a.a(this.f, 0, thumbnail, 1);
            }
            ax1 thumbnail2 = albumViewData.getThumbnail();
            if (thumbnail2 != null) {
                thumbnail2.i();
            }
            albumViewData.setThumbnail(null);
        }
    }

    @VisibleForTesting
    public final void D(AlbumViewData[] albumViewDataArr) {
        Intrinsics.checkNotNullParameter(albumViewDataArr, "viewDataArrays");
        for (AlbumViewData albumViewData : albumViewDataArr) {
            C(albumViewData);
        }
        ArraysKt___ArraysJvmKt.fill$default(albumViewDataArr, (Object) null, 0, 0, 6, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v10 */
    public final void F(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, String str, String str2, int i, AlbumViewData[] albumViewDataArr, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super AlbumViewData, Unit> function2, Function1<? super Integer, Unit> function12) {
        GalleryApplication galleryApplication;
        Object obj;
        b bVar = new b(i, this, aVar, str, str2, function1, function12, function2, albumViewDataArr);
        bVar.b = getTaskConfigStrategy().d(this, str);
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.D2(bVar);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }

    public final void H(int i, int i2, String str, String str2) {
        this.n = i;
        this.o = i2;
        if (Intrinsics.areEqual(str2, "memories_album_refresh")) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new qg7(this, str, null), 3, null);
            return;
        }
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new rg7(this, str, null), 3, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new og7(this, str, null), 3, null);
        Job unused4 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new ng7(this, str, null), 3, null);
        Job unused5 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new qg7(this, str, null), 3, null);
        Job unused6 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new pg7(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.ina
    public final void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.f13921a.addStyle(styleType, styleData);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return (Set) this.d.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ina
    public final StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.f13921a.getStyle(styleType);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.e.getValue();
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

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        kg8.e("ExplorerViewModel", "onCleared", null);
        this.f13921a.a();
        D(this.h);
        D(this.i);
        D(this.j);
        D(this.k);
        for (Map.Entry<com.oplus.gallery.framework.abilities.data.model.a<wmc>, o9e> entry : this.l.entrySet()) {
            entry.getKey().unregisterContentChangedListener(entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        GalleryApplication galleryApplication;
        Object obj;
        Throwable th = null;
        kg8.e("ExplorerViewModel", "onCreate call register taskOwner", th);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.S4(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        super.onCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        GalleryApplication galleryApplication;
        Object obj;
        super.onDestroy();
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.W3(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        ((tm7) this.g.getValue()).i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        GalleryApplication galleryApplication;
        Object obj;
        super.onPause();
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.O6(this);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        GalleryApplication galleryApplication;
        Object obj;
        super.onResume();
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.L6(this);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }
}
