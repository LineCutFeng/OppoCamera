package com.oplus.aiunit.vision;

import android.content.Context;
import com.cvimage.cvinpainting.CvInpaintingJNILib;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: MagicEliminateSourceDownloader.kt */
@SourceDebugExtension({"SMAP\nMagicEliminateSourceDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicEliminateSourceDownloader.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/download/MagicEliminateSourceDownloader\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,265:1\n29#2:266\n29#2:270\n29#2:272\n29#2:274\n81#3:267\n81#3:271\n81#3:273\n81#3:275\n37#4,2:268\n*S KotlinDebug\n*F\n+ 1 MagicEliminateSourceDownloader.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/download/MagicEliminateSourceDownloader\n*L\n98#1:266\n193#1:270\n245#1:272\n253#1:274\n98#1:267\n193#1:271\n245#1:273\n253#1:275\n125#1:268,2\n*E\n"})
/* loaded from: classes10.dex */
public final class s2c implements o9a {
    public static final w17 b = new w17();

    /* renamed from: a  reason: collision with root package name */
    public boolean f9734a;

    /* compiled from: MagicEliminateSourceDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class a implements tpi.b {
        @Override // com.oplus.aiunit.vision.tpi.b
        public final void a(HashMap<String, qpi> hashMap) {
            Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
            w17 w17 = s2c.b;
            w17.e = hashMap.get(w17.f12360a);
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void onFailure(int i) {
            z2c.a("init, fetch remote model failed, error code = ", i, "MagicEliminateSourceDownloader", null);
        }
    }

    /* compiled from: MagicEliminateSourceDownloader.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.download.MagicEliminateSourceDownloader$clearOldVersion$1", f = "MagicEliminateSourceDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentPath;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$currentPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$currentPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                w17 w17 = s2c.b;
                String f = w17.f().f();
                String f2 = w17.j().f();
                if (Intrinsics.areEqual(this.$currentPath, f)) {
                    pv7.p(f2);
                } else {
                    pv7.p(f);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MagicEliminateSourceDownloader.kt */
    @SourceDebugExtension({"SMAP\nMagicEliminateSourceDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicEliminateSourceDownloader.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/download/MagicEliminateSourceDownloader$downloadModel$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,265:1\n29#2:266\n81#3:267\n*S KotlinDebug\n*F\n+ 1 MagicEliminateSourceDownloader.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/download/MagicEliminateSourceDownloader$downloadModel$1\n*L\n146#1:266\n146#1:267\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c implements tpi.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f9735a;
        public final /* synthetic */ lt5 b;

        public c(Context context, lt5 lt5) {
            this.f9735a = context;
            this.b = lt5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r5v9 */
        @Override // com.oplus.aiunit.vision.tpi.b
        public final void a(HashMap<String, qpi> hashMap) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
            w17 w17 = s2c.b;
            Context context = this.f9735a;
            y17 y17 = new y17(context, w17);
            w17.e = hashMap.get(y17.v);
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(IDownloadAbility.class);
            } else {
                obj = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
            if (iDownloadAbility != null) {
                lt5 lt5 = this.b;
                try {
                    lt5.c = iDownloadAbility.j4(IDownloadAbility.Priority.FOREGROUND_MAX, lt5, y17, true);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void onFailure(int i) {
            t3c.a().postDelayed(new s3o(this.b, 10), 500);
            kg8.K("MagicEliminateSourceDownloader", "downloadModel, fetch remote model failed, error code = " + i, null);
        }
    }

    public s2c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        tpi.b(context, new a(), true, "MagicEliminateSourceDownloader");
    }

    public static void i(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("MagicEliminateSourceDownloader", "clearOldVersion: currentPath is null or empty, return", null);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new b(str, null), 3, null);
        }
    }

    public static int j() {
        qpi qpi = b.e;
        if (qpi != null) {
            return qpi.b;
        }
        return -1;
    }

    public static int[] k() {
        boolean z;
        String i = bq4.i("eliminate_pen_component_refuse_count_v2", null);
        if (i == null) {
            i = "";
        }
        int[] iArr = new int[2];
        if (i.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String[] strArr = (String[]) yj3.b("_", i, 0).toArray(new String[0]);
            if (strArr.length > 1) {
                iArr[0] = Integer.parseInt(strArr[0]);
                iArr[1] = Integer.parseInt(strArr[1]);
            }
        }
        return iArr;
    }

    public static boolean l(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        if (new tt7(vdo.a(wdo.a(str), tt7.c, "libcv_inpainting.so")).e()) {
            return true;
        }
        kg8.K("MagicEliminateSourceDownloader", "isSourceExist: file is not exists", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.o9a
    public final Pair<Boolean, Boolean> a(boolean z) {
        Object obj;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        try {
            Result.Companion companion = Result.Companion;
            synchronized (b25.f2193a) {
                Intrinsics.checkNotNullExpressionValue(CvInpaintingJNILib.getSDKVersion(), "getSDKVersion(...)");
            }
            kg8.K("MagicEliminateSourceDownloader", "loadDynamically: getModelVersion success return", null);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.K("MagicEliminateSourceDownloader", "loadDynamically: has not loaded yet. error= " + c2.getMessage(), null);
            }
            String f = b.f().f();
            String i = bq4.i("eliminate_pen_component_current_component_dir_v2", null);
            if (i != null) {
                f = i;
            }
            boolean l = l(f);
            nl.f("loadDynamically: isSourceExist = ", l, "MagicEliminateSourceDownloader", null);
            if (!l) {
                Boolean bool = Boolean.FALSE;
                return new Pair<>(bool, bool);
            }
            try {
                String str = f + tt7.c + "libcv_inpainting.so";
                kg8.e("MagicEliminateSourceDownloader", "loadDynamically:soFileWithAbsPath= " + str + ", isSoFileSrcExist=" + new tt7(str).e(), null);
                System.load(str);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.K("MagicEliminateSourceDownloader", "loadDynamically: error=" + r0.getMessage() + "  isLoadByPrepared = " + z, null);
                if (z) {
                    i(f);
                    i(b.i().f());
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.D7(0);
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(yla, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AutoCloseableKt.closeFinally(yla, th3);
                                throw th4;
                            }
                        }
                    }
                    this.f9734a = false;
                    kg8.K("MagicEliminateSourceDownloader", "loadDynamically: need retry load so", null);
                    return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                }
                Boolean bool2 = Boolean.FALSE;
                return new Pair<>(bool2, bool2);
            }
            i(f);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.o9a
    public final boolean b() {
        StringBuilder sb = new StringBuilder("isUpgradable: localVersion = ");
        w17 w17 = b;
        sb.append(w17.e());
        sb.append(" , cloudVersion = ");
        sb.append(j());
        kg8.e("MagicEliminateSourceDownloader", sb.toString(), null);
        if (w17.e() < j()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.o9a
    public final boolean c() {
        boolean z = this.f9734a;
        w17 w17 = b;
        if (z) {
            String f = w17.f().f();
            String i = bq4.i("eliminate_pen_component_current_component_dir_v2", null);
            if (i != null) {
                f = i;
            }
            return l(f);
        }
        this.f9734a = w17.o();
        k3c.a(new StringBuilder("[isSourceReady]: isSourceReady = "), this.f9734a, "MagicEliminateSourceDownloader", null);
        return this.f9734a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r0v1 int), ('_' char), (wrap: int : 0x0033: ARITH  (r3v6 int A[REMOVE]) = (r3v2 int) + (1 int))] */
    @Override // com.oplus.aiunit.vision.o9a
    public final void d() {
        String str;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int[] k = k();
        int i = k[0];
        int i2 = k[1];
        if (j() != i) {
            str = j() + "_1";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append('_');
            sb.append(i2 + 1);
            str = sb.toString();
        }
        Context context = zt4.f13129a;
        th = 0;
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
        if (yla != null) {
            try {
                yla.f4(str);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.o9a
    public final void e(Integer num) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            th = 0;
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
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.Q5(intValue);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o9a
    public final synchronized void f(Context context, lt5 lt5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lt5, "listener");
        tpi.b(context, new c(context, lt5), true, "MagicEliminateSourceDownloader");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.o9a
    public final void g(lt5 lt5) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(lt5, "listener");
        Integer num = lt5.c;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            th = 0;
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
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.l7(intValue, lt5);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o9a
    public final int h() {
        int[] k = k();
        int i = k[0];
        int i2 = k[1];
        kg8.e("MagicEliminateSourceDownloader", "getRefuseUpgradeCount: cloudVersion = " + j() + " , version = " + i + " , count = " + i2, null);
        if (j() != i) {
            return 0;
        }
        return i2;
    }
}
