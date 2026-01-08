package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.CloudOperationManager;
import com.oplus.aiunit.vision.uam;
import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudConfigUtils.kt */
@SourceDebugExtension({"SMAP\nCloudConfigUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudConfigUtils.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/config/CloudConfigUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,637:1\n1#2:638\n29#3:639\n81#4:640\n1045#5:641\n1855#5,2:642\n*S KotlinDebug\n*F\n+ 1 CloudConfigUtils.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/config/CloudConfigUtils\n*L\n213#1:639\n213#1:640\n381#1:641\n410#1:642,2\n*E\n"})
/* loaded from: classes9.dex */
public final class oe3 {

    /* renamed from: a  reason: collision with root package name */
    public static CloudConfigResponseData.ConfigData f8006a;
    public static long b = System.currentTimeMillis();

    /* compiled from: CloudConfigUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.config.CloudConfigUtils$1", f = "CloudConfigUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CloudConfigUtils.kt */
        /* renamed from: com.oplus.aiunit.vision.oe3$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0368a extends Lambda implements Function0<Unit> {
            public static final C0368a INSTANCE = new C0368a();

            /* compiled from: CloudConfigUtils.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.config.CloudConfigUtils$1$1$1", f = "CloudConfigUtils.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.oe3$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0369a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                public C0369a(Continuation<? super C0369a> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0369a(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z;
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
                    oe3.d();
                    boolean z2 = false;
                    if (oe3.c()) {
                        long g = bq4.g("key_query_recycle_config_time", 0);
                        uam.k kVar = uam.f10726a;
                        if (System.currentTimeMillis() <= g || DateUtils.isToday(g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            kg8.e("CloudConfigUtils", "[isAllowToQueryRecycleConfig]  ignore today", null);
                        } else {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        kg8.e("CloudConfigUtils", "[queryRecycleConfigInfo] is not ready to get CloudConfig", null);
                    } else {
                        kg8.e("CloudConfigUtils", "[queryRecycleConfigInfo]  start query.", null);
                        com.oplus.gallery.framework.abilities.ocloudsync.a.a().setEnableCtaRequest(true);
                        CloudOperationManager.getInstance().getOperationData("albumMetadata", "album_bottom", "{\"albumRestoreStatus\":true}", new ze3());
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0369a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C0368a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new C0369a(null), 1, null);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wid.f11707a.b(C0368a.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CloudConfigUtils.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8007a;

        static {
            int[] iArr = new int[CloudConfigResponseData.ButtonAction.values().length];
            try {
                iArr[CloudConfigResponseData.ButtonAction.PAGE_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.PAGE_CLOUD_SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.UPGRADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.PAGE_ALBUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.OPEN_CLOUD_SYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.OPEN_OPTIMIZE_STORAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.OPEN_MOBILE_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CloudConfigResponseData.ButtonAction.OPEN_ALL_ALBUM_SWITCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f8007a = iArr;
        }
    }

    /* compiled from: CloudConfigUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c implements CloudOperationManager.ICloudOperationsCallback {
        @Override // com.heytap.cloudkit.libsync.ext.CloudOperationManager.ICloudOperationsCallback
        public final void onError(String str, CloudKitError cloudKitError) {
            Intrinsics.checkNotNullParameter(str, "requestPath");
            Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
            kg8.o("CloudConfigUtils", "[queryCloudConfigInfo]  get operationData error. requestPath:" + str + "; error:" + cloudKitError, null);
        }

        @Override // com.heytap.cloudkit.libsync.ext.CloudOperationManager.ICloudOperationsCallback
        public final void onSuccess(String str) {
            Intrinsics.checkNotNullParameter(str, "operationData");
            oe3.f8006a = oe3.a(str);
        }
    }

    static {
        kg8.e("CloudConfigUtils", "init  queryCloudConfig", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.cloudkitlib.metadata.CloudConfigResponseData$ConfigData] */
    @JvmStatic
    public static final CloudConfigResponseData.ConfigData a(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        th = 0;
        if3.b("[cacheConfigData]   configData : ", str, "CloudConfigUtils", th);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla == null) {
            return th;
        }
        try {
            CloudConfigResponseData.ConfigData b2 = b(str);
            if (b2 == null) {
                yla.s2("");
                kg8.K("CloudConfigUtils", "[cacheConfigData]   Decode operationData failed.", th);
                return th;
            }
            yla.s2(str);
            yla.p3(false);
            kg8.e("CloudConfigUtils", "[cacheConfigData]   New config data cached.", th);
            return b2;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @JvmStatic
    public static final CloudConfigResponseData.ConfigData b(String str) {
        boolean z;
        List<CloudConfigResponseData.ConfigData> a2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("CloudConfigUtils", "[fromJson]  json is empty.", null);
            return null;
        }
        kg8.e("CloudConfigUtils", "[fromJson]  json : ".concat(str), null);
        try {
            Result.Companion companion = Result.Companion;
            CloudConfigResponseData cloudConfigResponseData = (CloudConfigResponseData) ydb.c(str, CloudConfigResponseData.class);
            if (cloudConfigResponseData == null || (a2 = cloudConfigResponseData.a()) == null) {
                return null;
            }
            if (!(!a2.isEmpty())) {
                a2 = null;
            }
            if (a2 != null) {
                return a2.get(0);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.o("CloudConfigUtils", "[fromJson]  Decode json error.", c2);
            }
            return null;
        }
    }

    @JvmStatic
    public static final boolean c() {
        if (!au3.d().q()) {
            kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] not support cloud sync", null);
            return false;
        } else if (!au3.d().j()) {
            kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] cloud sync function not enable", null);
            return false;
        } else if (!AccountManager.f14172a.e()) {
            kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] not login", null);
            return false;
        } else {
            au3.d().getClass();
            if (!au3.i()) {
                kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] auth not allow", null);
                return false;
            } else if (!vid.d()) {
                kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] network not allow", null);
                return false;
            } else {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (xxb.d(context)) {
                    return true;
                }
                kg8.e("CloudConfigUtils", "[isAllowToQueryBaseCondition] is no zh_cn", null);
                return false;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003a  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d() {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oe3.d():void");
    }
}
