package com.oplus.gallery.cloudsyncpage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.b9n;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zdh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.dfm.ICloudSyncRouterRegister;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.foundation.gstartup.task.RunMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncModule.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/CloudSyncModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Lcom/oplus/aiunit/vision/b9n;", "userOpPermittedEvent", "", "onUserOpPermitted", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CloudSyncModule extends BaseAppInit implements mi8 {
    public final a b = new a();

    /* compiled from: CloudSyncModule.kt */
    @SourceDebugExtension({"SMAP\nCloudSyncModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncModule.kt\ncom/oplus/gallery/cloudsyncpage/CloudSyncModule$cloudSwitchListener$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,158:1\n29#2:159\n29#2:161\n81#3:160\n81#3:162\n*S KotlinDebug\n*F\n+ 1 CloudSyncModule.kt\ncom/oplus/gallery/cloudsyncpage/CloudSyncModule$cloudSwitchListener$1\n*L\n137#1:159\n143#1:161\n137#1:160\n143#1:162\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements OnCloudSwitchListener {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v11, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r2v13, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v24, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r2v26, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARN: Type inference failed for: r2v33 */
        @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
        public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
            GalleryApplication galleryApplication;
            Object obj;
            GalleryApplication galleryApplication2;
            Object obj2;
            Intrinsics.checkNotNullParameter(switchType, "switchType");
            if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC) {
                Throwable th = null;
                if (!e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).b1()) {
                    Context context = zt4.f13129a;
                    Context context2 = context;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    Context applicationContext = context2.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication2 = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication2 = th;
                    }
                    if (galleryApplication2 != 0) {
                        obj2 = galleryApplication2.a(yla.class);
                    } else {
                        obj2 = th;
                    }
                    yla yla = (yla) obj2;
                    if (yla != null) {
                        try {
                            yla.X6(false);
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(yla, th);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                ICloudSyncProxyDM c = e01.c();
                CloudSyncChannelType cloudSyncChannelType = CloudSyncChannelType.GOOGLE_CHANNEL;
                if (!c.q0(cloudSyncChannelType).b1()) {
                    Context context3 = zt4.f13129a;
                    Context context4 = context3;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context4 = th;
                    }
                    Context applicationContext2 = context4.getApplicationContext();
                    if (applicationContext2 instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext2;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj = galleryApplication.a(yla.class);
                    } else {
                        obj = th;
                    }
                    yla yla2 = (yla) obj;
                    if (yla2 != null) {
                        try {
                            yla2.I5();
                            Unit unit2 = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    e01.c().q0(cloudSyncChannelType).g0();
                }
                e01.c().x();
            }
        }
    }

    /* compiled from: CloudSyncModule.kt */
    @DebugMetadata(c = "com.oplus.gallery.cloudsyncpage.CloudSyncModule$onUserOpPermitted$1", f = "CloudSyncModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ICloudSyncProxyDM c = e01.c();
                c.Q();
                c.W0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CloudSyncModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        mi8.a.a(activity, wsl);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        if (!zdh.a(ICloudSyncRouterRegister.class)) {
            zdh.b(ICloudSyncRouterRegister.class);
        }
        fh2.b.b(0, this);
        bVar.c("CloudSyncModule.InitCloudSync", new String[]{i5i.a()}, RunMode.IMMEDIATELY, new ct(this, 6));
    }

    @ogl
    public final void onUserOpPermitted(b9n b9n) {
        Intrinsics.checkNotNullParameter(b9n, "userOpPermittedEvent");
        kg8.b("CloudSyncModule", 3, "onUserOpPermitted");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(null), 2, null);
    }
}
