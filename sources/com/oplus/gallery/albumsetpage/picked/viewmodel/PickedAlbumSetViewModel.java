package com.oplus.gallery.albumsetpage.picked.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.b4h;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cl4;
import com.oplus.aiunit.vision.d4h;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.foa;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.j4h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6h;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.s3h;
import com.oplus.aiunit.vision.t3h;
import com.oplus.aiunit.vision.tm7;
import com.oplus.aiunit.vision.uze;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x3h;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y3h;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PickedAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/albumsetpage/picked/viewmodel/PickedAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/ina;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPickedAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/picked/viewmodel/PickedAlbumSetViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,595:1\n29#2:596\n29#2:603\n29#2:605\n29#2:607\n29#2:609\n81#3:597\n81#3:604\n81#3:606\n81#3:608\n81#3:610\n1#4:598\n1855#5,2:599\n1855#5,2:601\n1855#5,2:611\n215#6,2:613\n*S KotlinDebug\n*F\n+ 1 PickedAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/picked/viewmodel/PickedAlbumSetViewModel\n*L\n308#1:596\n498#1:603\n515#1:605\n538#1:607\n559#1:609\n308#1:597\n498#1:604\n515#1:606\n538#1:608\n559#1:610\n375#1:599,2\n477#1:601,2\n572#1:611,2\n585#1:613,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PickedAlbumSetViewModel extends BaseViewModel implements ina, yca {
    public final CopyOnWriteArrayList<j4h> k;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ igl f13382a = new igl();
    public final String b = "Picked";
    public final Lazy c = LazyKt.lazy(c.INSTANCE);
    public final String d = "AlbumSetTab";
    public final Lazy e = LazyKt.lazy(k.INSTANCE);
    public final ConcurrentHashMap<PickedAlbumSetType, Drawable> f = new ConcurrentHashMap<>();
    public final rm7<ax1> g = new rm7<>();
    public final Lazy h = LazyKt.lazy(new l(this));
    public final ConcurrentHashMap<com.oplus.gallery.framework.abilities.data.model.a<wmc>, o9e> i = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, com.oplus.gallery.framework.abilities.data.model.a<wmc>> j = new ConcurrentHashMap<>();
    public final MutableLiveData<List<j4h>> l = new MutableLiveData<>();
    public volatile boolean m = true;
    public volatile boolean n = true;
    public volatile boolean o = true;
    public boolean p = true;

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13383a;

        static {
            int[] iArr = new int[PickedAlbumSetType.values().length];
            try {
                iArr[PickedAlbumSetType.TRAVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickedAlbumSetType.PERSON_PET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickedAlbumSetType.MEMORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickedAlbumSetType.LABEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13383a = iArr;
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<PickedAlbumSetType, Drawable> {
        final /* synthetic */ PickedAlbumSetType $albumSetType;
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PickedAlbumSetViewModel pickedAlbumSetViewModel, PickedAlbumSetType pickedAlbumSetType) {
            super(1);
            this.this$0 = pickedAlbumSetViewModel;
            this.$albumSetType = pickedAlbumSetType;
        }

        public final Drawable invoke(PickedAlbumSetType pickedAlbumSetType) {
            Intrinsics.checkNotNullParameter(pickedAlbumSetType, "it");
            return ggl.e(new ggl(this.this$0.H(this.$albumSetType)), null, new Drawable[0], 5);
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Set<? extends String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"MemoriesAlbumSet", "LabelAlbumSet", "TravelAlbumSet", "person_pet_group_album_set", "person_pet_album_set", "PersonAlbumSet"});
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends AbsLoadTask<Unit> {
        public final String j;
        public final PickedAlbumSetViewModel k;
        public final String l;
        public final /* synthetic */ PickedAlbumSetViewModel m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;
        public final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> p;
        public final /* synthetic */ PickedAlbumSetType q;

        public d(com.oplus.gallery.framework.abilities.data.model.a aVar, PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, PickedAlbumSetType pickedAlbumSetType, String str2) {
            this.m = pickedAlbumSetViewModel;
            this.n = str;
            this.o = str2;
            this.p = aVar;
            this.q = pickedAlbumSetType;
            this.j = pickedAlbumSetViewModel.getTaskConfigStrategy().e(str);
            this.k = pickedAlbumSetViewModel;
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
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            PickedAlbumSetViewModel.D(this.m, this.p.getModelType(), false);
            qi8.b("Picked#" + this.n, new a(this.p, this.m, this.n, this.q, this.o));
            return null;
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCleared]";
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate] call register taskOwner";
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PickedAlbumSetViewModel pickedAlbumSetViewModel) {
            super(0);
            this.this$0 = pickedAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onResume] PersonPet=" + this.this$0.n + ", Memory=" + this.this$0.m + ", Label=" + this.this$0.o;
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ List<j4h> $pickedBindingLiveDataList;
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PickedAlbumSetViewModel pickedAlbumSetViewModel, List<j4h> list) {
            super(1);
            this.this$0 = pickedAlbumSetViewModel;
            this.$pickedBindingLiveDataList = list;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.l.postValue(this.$pickedBindingLiveDataList);
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStart]";
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStop]";
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<m6h> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final m6h invoke() {
            return new m6h();
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<tm7> {
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PickedAlbumSetViewModel pickedAlbumSetViewModel) {
            super(0);
            this.this$0 = pickedAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tm7 invoke() {
            return new tm7(this.this$0.getContext(), this.this$0.getDecodeSession(), this.this$0.g);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PickedAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        CopyOnWriteArrayList<j4h> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.k = copyOnWriteArrayList;
        copyOnWriteArrayList.clear();
        PickedAlbumSetType pickedAlbumSetType = PickedAlbumSetType.PERSON_PET;
        copyOnWriteArrayList.add(new j4h(E(pickedAlbumSetType), pickedAlbumSetType, 12));
        PickedAlbumSetType pickedAlbumSetType2 = PickedAlbumSetType.MEMORIES;
        copyOnWriteArrayList.add(new j4h(E(pickedAlbumSetType2), pickedAlbumSetType2, 12));
        PickedAlbumSetType pickedAlbumSetType3 = PickedAlbumSetType.LABEL;
        copyOnWriteArrayList.add(new j4h(E(pickedAlbumSetType3), pickedAlbumSetType3, 12));
        kg8.c("PickedAlbumSetViewModel", 3, new d4h(this));
    }

    public static final void C(PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, PickedAlbumSetType pickedAlbumSetType, String str2) {
        pickedAlbumSetViewModel.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_positive_order", pickedAlbumSetViewModel.isPositiveOrderFromSetting());
        com.oplus.gallery.framework.abilities.data.model.a<wmc> computeIfAbsent = pickedAlbumSetViewModel.j.computeIfAbsent(str, new s3h(new x3h(pickedAlbumSetViewModel, str, bundle, pickedAlbumSetType), 0));
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = computeIfAbsent;
        aVar.setPositiveOrder(pickedAlbumSetViewModel.isPositiveOrderFromSetting());
        pickedAlbumSetViewModel.I(aVar, str, pickedAlbumSetType, str2);
    }

    public static final void D(PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, boolean z) {
        pickedAlbumSetViewModel.getClass();
        switch (str.hashCode()) {
            case -194770776:
                if (!str.equals("/PersonPet/PersonPetComplexSet")) {
                    return;
                }
                break;
            case 202359635:
                if (str.equals("/Memories/MemoriesAlbumSet")) {
                    pickedAlbumSetViewModel.m = z;
                    return;
                }
                return;
            case 444194876:
                if (!str.equals("/PersonPet/PersonPetGroupAlbumSet")) {
                    return;
                }
                break;
            case 1446299101:
                if (str.equals("/Label/LabelAlbumSet")) {
                    pickedAlbumSetViewModel.o = z;
                    return;
                }
                return;
            case 1577119753:
                if (!str.equals("/PersonPet/PersonPetAlbumSet")) {
                    return;
                }
                break;
            default:
                return;
        }
        pickedAlbumSetViewModel.n = z;
    }

    public final String E(PickedAlbumSetType pickedAlbumSetType) {
        int i2;
        int i3 = a.f13383a[pickedAlbumSetType.ordinal()];
        if (i3 == 1) {
            String string = getContext().getString(R$string.travel_group_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (i3 == 2) {
            Context context = getContext();
            if (!bq4.e("feature_is_support_pet_classify", false, 6)) {
                i2 = R$string.model_face_album_set;
            } else if (uze.b()) {
                i2 = R$string.model_face_album_set;
            } else if (uze.c()) {
                i2 = com.oplus.gallery.framework.datatmp.R$string.pet;
            } else {
                i2 = R$string.person_pet_group_title;
            }
            String string2 = context.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } else if (i3 == 3) {
            String string3 = getContext().getString(R$string.main_album_group_recommend_memories_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        } else if (i3 == 4) {
            String string4 = getContext().getString(R$string.label_group_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final Drawable F(PickedAlbumSetType pickedAlbumSetType) {
        Intrinsics.checkNotNullParameter(pickedAlbumSetType, "albumSetType");
        return this.f.computeIfAbsent(pickedAlbumSetType, new t3h(new b(this, pickedAlbumSetType), 0));
    }

    public final StyleData H(PickedAlbumSetType pickedAlbumSetType) {
        int i2 = a.f13383a[pickedAlbumSetType.ordinal()];
        if (i2 == 1) {
            return getStyle(StyleType.TYPE_PICKED_TRAVEL_THUMB_STYLE);
        }
        if (i2 == 2) {
            return getStyle(StyleType.TYPE_PICKED_PERSON_PET_THUMB_STYLE);
        }
        if (i2 == 3) {
            return getStyle(StyleType.TYPE_PICKED_MEMORIES_THUMB_STYLE);
        }
        if (i2 == 4) {
            return getStyle(StyleType.TYPE_PICKED_LABEL_THUMB_STYLE);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final void I(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, String str, PickedAlbumSetType pickedAlbumSetType, String str2) {
        GalleryApplication galleryApplication;
        Object obj;
        d dVar = new d(aVar, this, str, pickedAlbumSetType, str2);
        dVar.b = getTaskConfigStrategy().d(this, str);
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
                eoa.D2(dVar);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ina
    public final void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.f13382a.addStyle(styleType, styleData);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return (Set) this.c.getValue();
    }

    @Override // com.oplus.aiunit.vision.ina
    public final StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.f13382a.getStyle(styleType);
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
        kg8.c("PickedAlbumSetViewModel", 3, e.INSTANCE);
        this.f13382a.a();
        Iterator<j4h> it = this.k.iterator();
        while (it.hasNext()) {
            j4h next = it.next();
            if (next != null) {
                ax1 ax1 = next.c;
                if (ax1 != null) {
                    foa.a.a(this.g, 0, ax1, 1);
                }
                ax1 ax12 = next.c;
                if (ax12 != null) {
                    ax12.i();
                }
                next.c = null;
            }
        }
        for (Map.Entry<com.oplus.gallery.framework.abilities.data.model.a<wmc>, o9e> entry : this.i.entrySet()) {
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
        kg8.c("PickedAlbumSetViewModel", 3, f.INSTANCE);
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
    /* JADX WARN: Type inference failed for: r0v14 */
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
        ((tm7) this.h.getValue()).i();
        this.f13382a.a();
        ColorSpace colorSpace = cl4.f2835a;
        String valueOf = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(valueOf, "key");
        cl4.c.remove(valueOf);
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

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onResume();
        kg8.c("PickedAlbumSetViewModel", 3, new g(this));
        Context applicationContext = getContext().getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.L6(this);
                if (this.n) {
                    this.n = false;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new b4h(this, "onResume", th), 2, null);
                }
                if (this.m) {
                    this.m = false;
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new a4h(this, "onResume", th), 2, null);
                }
                if (this.o) {
                    this.o = false;
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new y3h(this, "onResume", th), 2, null);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        List<j4h> value = this.l.getValue();
        if (value != null) {
            ColorSpace colorSpace = cl4.f2835a;
            cl4.a(String.valueOf(hashCode()), value, this, new h(this, value));
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        kg8.c("PickedAlbumSetViewModel", 3, i.INSTANCE);
        this.p = true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        kg8.c("PickedAlbumSetViewModel", 3, j.INSTANCE);
        this.p = false;
    }
}
