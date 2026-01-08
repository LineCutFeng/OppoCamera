package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bu1;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.hlc;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.jpi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.pg0;
import com.oplus.aiunit.vision.po1;
import com.oplus.aiunit.vision.qkk;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.t4c;
import com.oplus.aiunit.vision.tf0;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.uf0;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.v4c;
import com.oplus.aiunit.vision.v5h;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vfd;
import com.oplus.aiunit.vision.x4c;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y4c;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.z3d;
import com.oplus.aiunit.vision.z4c;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MainTabAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003:\u0001\u000bB\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/MainTabAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/yca;", "Lcom/oplus/aiunit/vision/jpi;", "Lcom/oplus/aiunit/vision/tf0;", "Lcom/oplus/aiunit/vision/pg0;", "Lcom/oplus/aiunit/vision/z4c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainTabAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MainTabAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n1#2:437\n*E\n"})
/* loaded from: classes8.dex */
public class MainTabAlbumSetViewModel extends BaseViewModel implements yca, jpi<tf0<?>, pg0, z4c> {
    public com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> d;
    public v4c h;
    public boolean i;
    public boolean m;

    /* renamed from: a  reason: collision with root package name */
    public final String f13340a = "AlbumSetTab";
    public final Lazy b = LazyKt.lazy(i.INSTANCE);
    public final String c = "Tab";
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<a> f = new MutableLiveData<>();
    public AbsLoadTask.PendingTaskState g = AbsLoadTask.PendingTaskState.NONE;
    public int j = -1;
    @JvmField
    public boolean k = true;
    public final Lazy l = LazyKt.lazy(new j(this));
    public boolean n = true;
    public final bu1<tf0<?>, pg0> o = new bu1<>(-1, new ArrayList(5), new ArrayList(5), -1, new vei(-1, -1), new vei(-1, -1));
    public final t4c p = new t4c(this);

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f13341a;
        public final List<uln> b;
        public final po1<BaseDiffUpdateEventCallback> c;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.uln> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, List<? extends uln> list, po1<BaseDiffUpdateEventCallback> po1) {
            Intrinsics.checkNotNullParameter(list, "activeViewDataArray");
            this.f13341a = i;
            this.b = list;
            this.c = po1;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13341a == (aVar = (a) obj).f13341a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = ra3.a(this.b, Integer.hashCode(this.f13341a) * 31, 31);
            po1<BaseDiffUpdateEventCallback> po1 = this.c;
            if (po1 == null) {
                i = 0;
            } else {
                i = po1.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            return "ActiveDataInfo(totalCount=" + this.f13341a + ", activeViewDataArray=" + this.b + ", differ=" + this.c + ')';
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
            super(0);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getTag() + ".onContentChanged";
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
            super(0);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.this$0;
            mainTabAlbumSetViewModel.n = true;
            boolean isPositiveOrderFromSetting = mainTabAlbumSetViewModel.isPositiveOrderFromSetting();
            if (mainTabAlbumSetViewModel.m != isPositiveOrderFromSetting) {
                mainTabAlbumSetViewModel.m = isPositiveOrderFromSetting;
                com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar = mainTabAlbumSetViewModel.d;
                if (aVar != null) {
                    aVar.setPositiveOrder(isPositiveOrderFromSetting);
                }
            }
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel2 = this.this$0;
            mainTabAlbumSetViewModel2.refresh(mainTabAlbumSetViewModel2.i, "onContentChanged");
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
            super(0);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCleared, model unregister listener: " + this.this$0.d + " view model=" + this.this$0;
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
            super(0);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy, model unregister listener: " + this.this$0.d + " view model=" + this.this$0;
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel$onResume$1", f = "MainTabAlbumSetViewModel.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MainTabAlbumSetViewModel mainTabAlbumSetViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.i = true;
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canRefresh;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        final /* synthetic */ boolean $needForceRefresh;
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, boolean z2, MainTabAlbumSetViewModel mainTabAlbumSetViewModel, boolean z3, String str) {
            super(0);
            this.$needDiff = z;
            this.$canRefresh = z2;
            this.this$0 = mainTabAlbumSetViewModel;
            this.$needForceRefresh = z3;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("refresh, needDiff=");
            sb.append(this.$needDiff);
            sb.append(",canRefresh=");
            sb.append(this.$canRefresh);
            sb.append(",isActive=");
            sb.append(this.this$0.k);
            sb.append(",force=");
            sb.append(this.$needForceRefresh);
            sb.append(",entrance=");
            sb.append(this.$entrance);
            sb.append(",isTerminated=");
            sb.append(this.this$0.getSession().i);
            sb.append(",state=");
            v4c v4c = this.this$0.h;
            sb.append(v4c != null ? v4c.d : null);
            sb.append(",model=");
            sb.append(this.this$0.d);
            sb.append(' ');
            return sb.toString();
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel$refresh$2", f = "MainTabAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $currentTaskNeedDiff;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        int label;
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* compiled from: MainTabAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[refresh] no task submit";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MainTabAlbumSetViewModel mainTabAlbumSetViewModel, boolean z, boolean z2, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = mainTabAlbumSetViewModel;
            this.$needDiff = z;
            this.$currentTaskNeedDiff = z2;
            this.$entrance = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$needDiff, this.$currentTaskNeedDiff, this.$entrance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbsLoadTask.RunningState runningState;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.this$0;
                v4c v4c = mainTabAlbumSetViewModel.h;
                Boolean bool = null;
                if (v4c != null) {
                    runningState = v4c.d;
                } else {
                    runningState = null;
                }
                if (runningState != AbsLoadTask.RunningState.CREATED) {
                    boolean z2 = false;
                    if (this.$needDiff || this.$currentTaskNeedDiff) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = this.$entrance;
                    String tag = mainTabAlbumSetViewModel.getTag();
                    StringBuilder sb = new StringBuilder("reloadIfNeed, model:");
                    sb.append(mainTabAlbumSetViewModel.d);
                    sb.append(", needDiff:");
                    sb.append(z);
                    sb.append(", size:");
                    bu1<tf0<?>, pg0> bu1 = mainTabAlbumSetViewModel.o;
                    ij8.b(sb, bu1.d, tag, 3);
                    com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar = mainTabAlbumSetViewModel.d;
                    if (aVar != null) {
                        v4c v4c2 = new v4c(mainTabAlbumSetViewModel, aVar, str, bu1, z, mainTabAlbumSetViewModel.getTaskConfigStrategy().d(mainTabAlbumSetViewModel, null));
                        eoa C = mainTabAlbumSetViewModel.C();
                        if (C != null) {
                            bool = C.D2(v4c2);
                        }
                        if (bi8.F()) {
                            String tag2 = mainTabAlbumSetViewModel.getTag();
                            StringBuilder sb2 = new StringBuilder("submitTask, model:");
                            sb2.append(mainTabAlbumSetViewModel.d);
                            sb2.append(", size:");
                            ij8.b(sb2, bu1.d, tag2, 3);
                        }
                        if (bool != null) {
                            z2 = bool.booleanValue();
                        }
                        if (z2) {
                            mainTabAlbumSetViewModel.h = v4c2;
                        }
                    }
                } else {
                    kg8.c(mainTabAlbumSetViewModel.getTag(), 3, a.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<a> {
        public static final i INSTANCE = new i();

        /* compiled from: MainTabAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {
            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return "MainTabAlbumSetLoad";
            }
        }

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: MainTabAlbumSetViewModel.kt */
    @SourceDebugExtension({"SMAP\nMainTabAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MainTabAlbumSetViewModel$taskManager$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,436:1\n29#2:437\n81#3:438\n*S KotlinDebug\n*F\n+ 1 MainTabAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MainTabAlbumSetViewModel$taskManager$2\n*L\n137#1:437\n137#1:438\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<eoa> {
        final /* synthetic */ MainTabAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
            super(0);
            this.this$0 = mainTabAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final eoa invoke() {
            Context applicationContext = this.this$0.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(eoa.class);
            }
            return (eoa) autoCloseable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final eoa C() {
        return (eoa) this.l.getValue();
    }

    public final void D(boolean z) {
        u4c.a("[setIsPictureEmptyLiveData] ", z, "MainTabAlbumSetViewModel", 3);
        this.e.postValue(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13340a;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "MainTabAlbumSetViewModel";
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.b.getValue();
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
        kg8.c(getTag(), 3, new d(this));
        super.onCleared();
        com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar = this.d;
        if (aVar != null) {
            aVar.unregisterContentChangedListener(this.p);
        }
        this.d = null;
        bu1<tf0<?>, pg0> bu1 = this.o;
        bu1.b.clear();
        bu1.c.clear();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        kg8.b("MainTabAlbumSetViewModel", 3, "onCreate call register taskOwner");
        super.onCreate();
        eoa C = C();
        if (C != null) {
            C.S4(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        kg8.c(getTag(), 3, new e(this));
        super.onDestroy();
        eoa C = C();
        if (C != null) {
            C.W3(this);
        }
        yfa.b(C());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        super.onPause();
        eoa C = C();
        if (C != null) {
            C.O6(this);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.cu1, com.oplus.aiunit.vision.bu1, com.oplus.aiunit.vision.po1] */
    @Override // com.oplus.aiunit.vision.jpi
    public final void onReloadFinish(z4c z4c, bu1<tf0<?>, pg0> bu1, po1 po1) {
        boolean z;
        Object obj;
        z4c z4c2 = z4c;
        Intrinsics.checkNotNullParameter(z4c2, "task");
        kg8.c(getTag(), 3, new y4c(this, bu1, po1));
        if (bu1 != null) {
            int i2 = bu1.d;
            if (i2 != this.j) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.j = i2;
            }
            if (z || (z4c2.l && !h19.i(po1))) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new d(this, new a(this.j, CollectionsKt.filterNotNull(this.o.c), po1), null), 2, null);
                Iterator<T> it = bu1.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((pg0) obj) instanceof qkk) {
                        break;
                    }
                }
                if (((pg0) obj) == null) {
                    D(true);
                }
            }
        }
        this.h = null;
        this.n = false;
        if (this.g.getNeedRefresh()) {
            kg8.b(getTag(), 3, "[onReloadFinish] hasMoreData, need to continue loading");
            refresh(z4c2.l, "onReloadFinish");
            return;
        }
        kg8.b(getTag(), 3, "[onReloadFinish] loading finish! have no more data");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.cu1] */
    @Override // com.oplus.aiunit.vision.jpi
    public final void onReloadStart(z4c z4c) {
        Intrinsics.checkNotNullParameter(z4c, "task");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jpi
    public final pg0 onReloadViewData(pg0 pg0, int i2, tf0<?> tf0) {
        uf0 uf0;
        pg0 pg02 = pg0;
        tf0<?> tf02 = tf0;
        uln uln = null;
        if (tf02 == null) {
            return null;
        }
        int i3 = tf02.f10319a;
        DATA data = tf02.b;
        if (i3 == 0) {
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Int");
            uln = new qkk(i3, i2, ((Integer) data).intValue());
        } else if (i3 == 1) {
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Int");
            uln = new vfd(i3, i2, ((Integer) data).intValue());
        } else if (i3 == 2) {
            if (tf02 instanceof uf0) {
                uf0 = (uf0) tf02;
            } else {
                uf0 = null;
            }
            if (uf0 != null) {
                uln = new v5h(uf0.f10319a, i2, uf0.c, (Map) uf0.b);
            }
        } else if (i3 == 3) {
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Int");
            uln = new hlc(i3, i2, ((Integer) data).intValue());
        } else if (i3 != 4) {
            kg8.s("MainTabAlbumSetViewModel", 3, null, new x4c(i2, tf02), 4);
        } else {
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Int");
            uln = new z3d(i3, i2, ((Integer) data).intValue());
        }
        if (pg02 == null || pg02.needUpdateUI(uln)) {
            pg02 = uln;
        }
        return pg02;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        super.onResume();
        eoa C = C();
        if (C != null) {
            C.L6(this);
        }
        if (this.n) {
            refresh(this.i, "onResume");
        }
        if (!this.i) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new f(this, null), 3, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        this.k = true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        this.k = false;
        this.h = null;
        kg8.b("MainTabAlbumSetViewModel", 3, "onStop ");
    }

    public final void refresh(boolean z, String str) {
        boolean z2;
        boolean z3;
        AbsLoadTask.RunningState runningState;
        boolean z4;
        boolean z5;
        boolean z6;
        AbsLoadTask.PendingTaskState pendingTaskState;
        com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar = this.d;
        boolean z7 = false;
        if (aVar != null) {
            z2 = aVar.getNeedForceRefresh();
        } else {
            z2 = false;
        }
        if (this.d == null || getSession().i || (!this.k && !z2)) {
            z3 = false;
        } else {
            z3 = true;
        }
        kg8.x(getTag(), 3, new g(z, z3, this, z2, str));
        if (z3) {
            v4c v4c = this.h;
            if (v4c != null) {
                runningState = v4c.d;
            } else {
                runningState = null;
            }
            if (runningState == AbsLoadTask.RunningState.RUNNING) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                AbsLoadTask.PendingTaskState.a aVar2 = AbsLoadTask.PendingTaskState.Companion;
                if (z || this.g.getNeedDiff()) {
                    z7 = true;
                }
                aVar2.getClass();
                if (z7) {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITH_DIFF;
                } else {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITHOUT_DIFF;
                }
                this.g = pendingTaskState;
                return;
            }
            if (v4c != null) {
                z5 = v4c.l;
            } else {
                z5 = false;
            }
            if (z5 || this.g.getNeedDiff()) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.g = AbsLoadTask.PendingTaskState.NONE;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new h(this, z, z6, str, null), 2, null);
        }
    }
}
