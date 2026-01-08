package com.coloros.gallery3d.app.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.util.LruCache;
import com.coui.appcompat.statusbar.COUIStatusBarResponseUtil;
import com.oplus.aiunit.vision.a31;
import com.oplus.aiunit.vision.a41;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.b41;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.c41;
import com.oplus.aiunit.vision.d31;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.e41;
import com.oplus.aiunit.vision.ei8;
import com.oplus.aiunit.vision.f31;
import com.oplus.aiunit.vision.f41;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.h41;
import com.oplus.aiunit.vision.i31;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.im7;
import com.oplus.aiunit.vision.j31;
import com.oplus.aiunit.vision.j41;
import com.oplus.aiunit.vision.j8l;
import com.oplus.aiunit.vision.jfj;
import com.oplus.aiunit.vision.k31;
import com.oplus.aiunit.vision.k41;
import com.oplus.aiunit.vision.k8l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.l31;
import com.oplus.aiunit.vision.l41;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.m31;
import com.oplus.aiunit.vision.m51;
import com.oplus.aiunit.vision.m8l;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.n31;
import com.oplus.aiunit.vision.n41;
import com.oplus.aiunit.vision.nkb;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.o31;
import com.oplus.aiunit.vision.o41;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.oi8;
import com.oplus.aiunit.vision.p31;
import com.oplus.aiunit.vision.p41;
import com.oplus.aiunit.vision.pi8;
import com.oplus.aiunit.vision.q31;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r31;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.s31;
import com.oplus.aiunit.vision.smb;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.t31;
import com.oplus.aiunit.vision.u31;
import com.oplus.aiunit.vision.v31;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.w31;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.x4i;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z31;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AppModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/coloros/gallery3d/app/manager/AppModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,604:1\n29#2:605\n29#2:609\n29#2:611\n29#2:613\n29#2:615\n50#2:617\n29#2:618\n29#2:620\n81#3:606\n81#3:610\n81#3:612\n81#3:614\n81#3:616\n81#3:619\n81#3:621\n1855#4,2:607\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule\n*L\n353#1:605\n594#1:609\n237#1:611\n242#1:613\n337#1:615\n394#1:617\n394#1:618\n445#1:620\n353#1:606\n594#1:610\n237#1:612\n242#1:614\n337#1:616\n394#1:619\n445#1:621\n570#1:607,2\n*E\n"})
/* loaded from: classes5.dex */
public final class AppModule extends BaseAppInit implements mi8 {
    public final a b;

    /* compiled from: AppModule.kt */
    /* loaded from: classes5.dex */
    public static final class a extends smb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Application f1286a;

        /* compiled from: AppModule.kt */
        @DebugMetadata(c = "com.coloros.gallery3d.app.manager.AppModule$activityLifeCycleListener$1$onBackground$1", f = "AppModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$activityLifeCycleListener$1$onBackground$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,604:1\n29#2:605\n81#3:606\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$activityLifeCycleListener$1$onBackground$1\n*L\n169#1:605\n169#1:606\n*E\n"})
        /* renamed from: com.coloros.gallery3d.app.manager.AppModule$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0066a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Application $app;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0066a(Application application, Continuation<? super C0066a> continuation) {
                super(2, continuation);
                this.$app = application;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0066a(this.$app, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r1v13 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                GalleryApplication galleryApplication;
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context applicationContext = this.$app.getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj2 = galleryApplication.a(g5a.class);
                    } else {
                        obj2 = th;
                    }
                    g5a g5a = (g5a) obj2;
                    if (g5a != null) {
                        try {
                            g5a.g W0 = g5a.W0();
                            if (W0 != null) {
                                W0.stop();
                                Unit unit = Unit.INSTANCE;
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    LruCache<String, voe.a> lruCache = voe.b;
                    if (lruCache.size() > 0) {
                        lruCache.evictAll();
                    }
                    LruCache<String, Boolean> lruCache2 = voe.d;
                    if (lruCache2.size() > 0) {
                        lruCache2.evictAll();
                    }
                    LruCache<String, voe.a> lruCache3 = voe.c;
                    if (lruCache3.size() > 0) {
                        lruCache3.evictAll();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0066a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AppModule.kt */
        @DebugMetadata(c = "com.coloros.gallery3d.app.manager.AppModule$activityLifeCycleListener$1$onForeground$1", f = "AppModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$activityLifeCycleListener$1$onForeground$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,604:1\n29#2:605\n29#2:607\n81#3:606\n81#3:608\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$activityLifeCycleListener$1$onForeground$1\n*L\n155#1:605\n159#1:607\n155#1:606\n159#1:608\n*E\n"})
        /* loaded from: classes5.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Application $app;
            int label;

            /* compiled from: AppModule.kt */
            /* renamed from: com.coloros.gallery3d.app.manager.AppModule$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C0067a extends Lambda implements Function0<String> {
                final /* synthetic */ Application $app;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0067a(Application application) {
                    super(0);
                    this.$app = application;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onForeground, ver:" + ((Object) m51.a(this.$app));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Application application, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$app = application;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$app, continuation);
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0058 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.AutoCloseable] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                /*
                    r2 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r2.label
                    if (r0 != 0) goto L_0x006a
                    kotlin.ResultKt.throwOnFailure(r3)
                    com.coloros.gallery3d.app.manager.AppModule$a$b$a r3 = new com.coloros.gallery3d.app.manager.AppModule$a$b$a
                    android.app.Application r0 = r2.$app
                    r3.<init>(r0)
                    java.lang.String r0 = "AppModule"
                    r1 = 3
                    com.oplus.aiunit.vision.kg8.c(r0, r1, r3)
                    android.app.Application r3 = r2.$app
                    android.content.Context r3 = r3.getApplicationContext()
                    boolean r0 = r3 instanceof com.oplus.gallery.framework.app.GalleryApplication
                    r1 = 0
                    if (r0 == 0) goto L_0x0025
                    com.oplus.gallery.framework.app.GalleryApplication r3 = (com.oplus.gallery.framework.app.GalleryApplication) r3
                    goto L_0x0026
                L_0x0025:
                    r3 = r1
                L_0x0026:
                    if (r3 == 0) goto L_0x002f
                    java.lang.Class<com.oplus.aiunit.vision.g5a> r0 = com.oplus.aiunit.vision.g5a.class
                    java.lang.AutoCloseable r3 = r3.a(r0)
                    goto L_0x0030
                L_0x002f:
                    r3 = r1
                L_0x0030:
                    com.oplus.aiunit.vision.g5a r3 = (com.oplus.aiunit.vision.g5a) r3
                    if (r3 == 0) goto L_0x004a
                    com.oplus.aiunit.vision.g5a$g r0 = r3.W0()     // Catch: all -> 0x0043
                    if (r0 == 0) goto L_0x003f
                    r0.resume()     // Catch: all -> 0x0043
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0043
                L_0x003f:
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r1)
                    goto L_0x004a
                L_0x0043:
                    r2 = move-exception
                    throw r2     // Catch: all -> 0x0045
                L_0x0045:
                    r0 = move-exception
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r2)
                    throw r0
                L_0x004a:
                    android.app.Application r2 = r2.$app
                    android.content.Context r2 = r2.getApplicationContext()
                    boolean r3 = r2 instanceof com.oplus.gallery.framework.app.GalleryApplication
                    if (r3 == 0) goto L_0x0057
                    com.oplus.gallery.framework.app.GalleryApplication r2 = (com.oplus.gallery.framework.app.GalleryApplication) r2
                    goto L_0x0058
                L_0x0057:
                    r2 = r1
                L_0x0058:
                    if (r2 == 0) goto L_0x0060
                    java.lang.Class<com.oplus.aiunit.vision.iea> r3 = com.oplus.aiunit.vision.iea.class
                    java.lang.AutoCloseable r1 = r2.a(r3)
                L_0x0060:
                    com.oplus.aiunit.vision.iea r1 = (com.oplus.aiunit.vision.iea) r1
                    if (r1 == 0) goto L_0x0067
                    r1.c7()
                L_0x0067:
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L_0x006a:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r3)
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.manager.AppModule.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(Application application) {
            this.f1286a = application;
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void g() {
            Context context = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new b(this.f1286a, null), 3, null);
            jfj.a(16);
            ArrayList arrayList = m8l.f7084a;
            if (m8l.f == null) {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                COUIStatusBarResponseUtil cOUIStatusBarResponseUtil = new COUIStatusBarResponseUtil(context);
                cOUIStatusBarResponseUtil.setStatusBarClickListener(m8l.b);
                m8l.f = cOUIStatusBarResponseUtil;
                ((oa1) m8l.e.getValue()).b(k8l.INSTANCE);
            }
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void h() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new C0066a(this.f1286a, null), 3, null);
            jfj.a(32);
            ArrayList arrayList = m8l.f7084a;
            ((oa1) m8l.e.getValue()).b(j8l.INSTANCE);
        }
    }

    /* compiled from: AppModule.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function1<String, Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Integer invoke(String str) {
            int i;
            Intrinsics.checkNotNullParameter(str, "activityName");
            if (Intrinsics.areEqual(str, "MainActivity")) {
                i = 1;
            } else if (Intrinsics.areEqual(str, "SearchActivity")) {
                i = 3;
            } else if (Intrinsics.areEqual(str, "GalleryShareActivity")) {
                i = 2;
            } else {
                i = Intrinsics.areEqual(str, "ViewGallery") ? 4 : 0;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: AppModule.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function1<Long, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            rkb rkb = rkb.f9520a;
            boolean z = true;
            if (!(0 <= j && j < 3001)) {
                kg8.e("LaunchExitPopupTrackHelper", lp6.a("trackGalleryStartup. startupTime(", j, ") out of range [0,3000]. Skip."), null);
                return;
            }
            if (RangesKt.h(RangesKt.until(0, 100), Random.Default) != 0) {
                z = false;
            }
            if (z) {
                nkb nkb = new nkb(j);
                rkb.f9520a.getClass();
                rkb.a("2006000004", nkb);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AppModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
        this.b = new a(application);
    }

    public static ArrayList i(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseAppInit baseAppInit = (BaseAppInit) it.next();
            if (baseAppInit instanceof mi8) {
                arrayList.add(baseAppInit);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        wsl a2 = wsl.a.a(wsl.a.a(wsl.b("FolderNoteConfig", ThreadPriority.DEFAULT, ExecutePriority.HIGH, new String[]{i5i.b()}, new a31(0)), "HardwareAbilityLoadData", null, null, new String[]{i5i.b()}, new c41(this, 0), 6), "COUIDarkModeHelper", null, null, new String[]{i5i.b()}, new d41(this, 0), 6);
        ThreadPriority threadPriority = ThreadPriority.LOW;
        ExecutePriority executePriority = ExecutePriority.LOW;
        mtl.b bVar = (mtl.b) wsl.a.a(a2, "Network", threadPriority, executePriority, null, new x4i(this, 1), 8);
        bVar.b("DeleteSound", threadPriority, executePriority, new String[]{i5i.b()}, new e41());
        mtl.b bVar2 = (mtl.b) wsl.a.a(bVar, "HttpClient", threadPriority, executePriority, null, new f41(), 8);
        bVar2.b("HeifHelper", threadPriority, executePriority, new String[]{i5i.b()}, new b31(this, 0));
        mtl.b bVar3 = (mtl.b) wsl.a.a(wsl.a.a(wsl.a.a(bVar2, "configTrack", threadPriority, executePriority, null, new c31(this, 0), 8), "stdIdManager", threadPriority, executePriority, null, new d31(0), 8), "CryptoManager", threadPriority, executePriority, null, new e31(this, 0), 8);
        bVar3.b("deleteHdrTransformTempFile", threadPriority, executePriority, new String[]{i5i.b()}, new im7(this, 1));
        wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(bVar3, "AndesSearchRusConfig", null, null, new String[]{i5i.b()}, new l31(), 6), "initBlockingConfig", null, null, new String[]{i5i.b()}, new kkl(this, 1), 6), "registerCameraReceiver", null, null, new String[]{i5i.b()}, new w31(), 6), "registerAppPackageDataReceiver", null, null, new String[]{i5i.b()}, new z31(0), 6), "setMediaIdObserver", null, null, new String[]{i5i.b()}, new a41(), 6), null, null, null, new String[]{i5i.b()}, new b41(this, 0), 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        if (i == 1) {
            wsl.a.a(wsl.a.a(wsl.a.a(wsl.a(new ssl("preInflateMainPage", ThreadPriority.HIGH, ExecutePriority.HIGH, new String[]{i5i.b()}, new h41(activity))), "StartupTrack", null, null, null, new f31(0), 14), "initQuickBlockingConfig", null, null, null, new g31(this, 0), 14), "cleanupPickerTempFiles", ThreadPriority.LOW, ExecutePriority.LOW, null, new h31(this, 0), 8);
            rkb.d("1");
        } else if (i == 3) {
            rkb.d("4");
        }
        Application application = this.f15340a;
        Context applicationContext = application.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.U6(application, "camera_config_expiry");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        ssl ssl = new ssl("ScreenUtils", null, null, null, new l41(this), 14);
        ssl ssl2 = new ssl("GlobalCacheConfig", null, null, null, new k41(this), 14);
        bVar.d(ssl);
        mtl.b bVar2 = (mtl.b) wsl.a.a(wsl.a.a(bVar, "checkAllowAccessMedia", null, null, new String[]{i5i.b()}, new i31(0), 6), "PrivacyAuthorizing", null, null, new String[]{i5i.b()}, new j31(this, 0), 6);
        bVar2.d(ssl2);
        bVar2.f(ssl);
        wsl.a.a(bVar2, "Other", null, null, null, new k31(), 14);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        nt ntVar = nt.f7752a;
        nt.a(this.b);
        ThreadPriority threadPriority = ThreadPriority.DEFAULT;
        ExecutePriority executePriority = ExecutePriority.HIGH;
        ssl ssl = new ssl("OplusEnvironment", threadPriority, executePriority, new String[]{i5i.b()}, o41.INSTANCE);
        ssl ssl2 = new ssl("EnableAutoSync", threadPriority, ExecutePriority.LOW, new String[]{i5i.b()}, n41.INSTANCE);
        ssl ssl3 = new ssl("SDCardReceiver", threadPriority, executePriority, new String[]{i5i.b()}, new p41(this));
        mtl.b bVar2 = (mtl.b) wsl.a.a(bVar, "FeatureUtilsInit", null, null, null, new m31(0), 14);
        bVar2.d(ssl3);
        bVar2.d(ssl);
        bVar2.f(ssl3);
        bVar2.d(ssl2);
        bVar2.f(ssl);
        bVar2.b("DataManager", threadPriority, executePriority, new String[]{i5i.b()}, new n31());
        wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(wsl.a.a(bVar2, "CTAHelper", null, null, new String[]{i5i.b()}, new o31(), 6), "CpuFrequencyManager", null, null, null, new p31(0), 14), "preloadSidePaneConfig", null, null, new String[]{i5i.b()}, new q31(this, 0), 6), "initSafeBox", null, null, new String[]{i5i.b()}, new r31(), 6), "dolby", null, null, new String[]{i5i.b()}, new s31(), 6), "initSceneDispatcher", null, null, new String[]{i5i.b()}, new t31(), 6), "initColorManagementSp", null, null, null, new u31(), 14), "setIsFavoriteObserver", null, null, new String[]{i5i.b()}, new v31(), 6);
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void e(Context context) {
        Intrinsics.checkNotNullParameter(context, TtmlNode.RUBY_BASE);
        if (pi8.f8515a == 0) {
            pi8.f8515a = System.currentTimeMillis();
            kg8.i("GStartup.Recorder", oi8.INSTANCE, 2);
        } else {
            kg8.o("GStartup.Recorder", "recordStartupStart. This method can't repeat invoke!", null);
        }
        com.oplus.gallery.foundation.gstartup.a aVar = com.oplus.gallery.foundation.gstartup.a.f13978a;
        com.oplus.gallery.foundation.gstartup.a.o = b.INSTANCE;
        ArrayList i = i((List) qi8.b("getAllInits", new j41(this)));
        Intrinsics.checkNotNullParameter(i, "lifecycles");
        qi8.b("forAttachBaseContext", new ei8(i));
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void f(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        kg8.w("AppModule", 3, "onConfigurationChanged: ");
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void g() {
        if (pi8.b == 0) {
            pi8.b = System.currentTimeMillis();
        } else {
            kg8.o("GStartup.Recorder", "recordAppCreate. This method can't repeat invoke!", null);
        }
        com.oplus.gallery.foundation.gstartup.a aVar = com.oplus.gallery.foundation.gstartup.a.f13978a;
        ArrayList i = i((List) qi8.b("getAllInits", new j41(this)));
        Application application = this.f15340a;
        Intrinsics.checkNotNullParameter(application, "app");
        Intrinsics.checkNotNullParameter(i, "lifecycles");
        qi8.b("GStartup.dispatchOnCreate", new com.oplus.gallery.foundation.gstartup.b(i, application));
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void h() {
        kg8.w("AppModule", 3, "onLowMemory: ");
    }
}
