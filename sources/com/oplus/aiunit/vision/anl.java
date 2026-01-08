package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SyncLinkTrackManager.kt */
@SourceDebugExtension({"SMAP\nSyncLinkTrackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncLinkTrackManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,314:1\n29#2:315\n81#3:316\n*S KotlinDebug\n*F\n+ 1 SyncLinkTrackManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackManager\n*L\n310#1:315\n310#1:316\n*E\n"})
/* loaded from: classes9.dex */
public final class anl extends do1 {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f2006a;
    public static tml b;
    public static boolean c;
    public static boolean d;
    public static final Object e;
    public static boolean f;
    public static Function0<Boolean> g;

    /* compiled from: SyncLinkTrackManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends smb {

        /* compiled from: SyncLinkTrackManager.kt */
        /* renamed from: com.oplus.aiunit.vision.anl$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0094a extends Lambda implements Function0<String> {
            public static final C0094a INSTANCE = new C0094a();

            public C0094a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onBackground, reportAsset";
            }
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void h() {
            if (anl.f) {
                kg8.i("SyncLinkTrackManager", C0094a.INSTANCE, 2);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                anl.c(context, new tml(), 2);
                anl.f = false;
            }
        }
    }

    /* compiled from: SyncLinkTrackManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.statistics.details.SyncLinkTrackManager$processAndTrackSyncLink$1", f = "SyncLinkTrackManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSyncLinkTrackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncLinkTrackManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackManager$processAndTrackSyncLink$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $flag;
        final /* synthetic */ dnl $processor;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: SyncLinkTrackManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ zml $trackInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(zml zml) {
                super(0);
                this.$trackInfo = zml;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("processAndTrackSyncLink, record.size=");
                Map<String, String> map = this.$trackInfo.f13061a;
                Integer num = null;
                sb.append(map != null ? Integer.valueOf(map.size()) : null);
                sb.append(", asset.size=");
                Map<String, String> map2 = this.$trackInfo.b;
                sb.append(map2 != null ? Integer.valueOf(map2.size()) : null);
                sb.append(", sdkReportInfo.size=");
                String str = this.$trackInfo.c;
                if (str != null) {
                    num = Integer.valueOf(str.length());
                }
                sb.append(num);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(dnl dnl, int i, Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$processor = dnl;
            this.$flag = i;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$processor, this.$flag, this.$context, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            zml f;
            Unit unit;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                dnl dnl = this.$processor;
                int i = this.$flag;
                try {
                    Result.Companion companion = Result.Companion;
                    long currentTimeMillis = System.currentTimeMillis();
                    f = dnl.f(i);
                    unit = null;
                    kg8.e("SyncLinkTrackManager", "processAndTrackSyncLink, process costTime=" + (System.currentTimeMillis() - currentTimeMillis), null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (f == null) {
                    kg8.o("SyncLinkTrackManager", "processAndTrackSyncLink, trackInfo=null", null);
                    return Unit.INSTANCE;
                }
                String str2 = f.c;
                Map<String, String> map = f.f13061a;
                kg8.i("SyncLinkTrackManager", new a(f), 2);
                if (f.d == 1) {
                    anl.f = true;
                }
                boolean z = anl.f2006a;
                HashMap hashMap = new HashMap();
                if (map != null) {
                    hashMap.putAll(map);
                }
                Map<String, String> map2 = f.b;
                if (map2 != null) {
                    hashMap.putAll(map2);
                }
                do1.b("2006014034", new cnl(hashMap));
                if (str2 != null && !vs3.q()) {
                    Lazy lazy = com.oplus.gallery.framework.abilities.ocloudsync.a.f14171a;
                    CloudDataType cloudDataType = CloudDataType.PRIVATE;
                    Intrinsics.checkNotNullExpressionValue(cloudDataType, "PRIVATE");
                    com.oplus.gallery.framework.abilities.ocloudsync.a.c(cloudDataType, str2);
                }
                if (!(map == null || (str = map.get("rc")) == null)) {
                    if (CollectionsKt.contains(hu3.f5228a, StringsKt.toIntOrNull(str))) {
                        Lazy lazy2 = com.oplus.gallery.framework.abilities.ocloudsync.a.f14171a;
                        kg8.b("OCloudSyncApi", 3, "clearTraceId");
                        com.oplus.gallery.framework.abilities.ocloudsync.a.d("");
                    }
                    unit = Unit.INSTANCE;
                }
                obj2 = Result.m99constructorimpl(unit);
                Throwable r6 = Result.m102exceptionOrNullimpl(obj2);
                if (r6 != null) {
                    kg8.o("SyncLinkTrackManager", "processAndTrackSyncLink, error=", r6);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        tml tml;
        boolean e2 = bq4.e("is_region_cn", false, 6);
        f2006a = e2;
        if (e2) {
            tml = new tml();
        } else {
            tml = null;
        }
        b = tml;
        c = true;
        d = true;
        e = new Object();
        a aVar = new a();
        nt ntVar = nt.f7752a;
        nt.a(aVar);
    }

    public static void c(Context context, tml tml, int i) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(new dnl(tml, context, g), i, context, null), 2, null);
    }

    public static void d(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "info");
        tml tml = b;
        if (tml != null) {
            Intrinsics.checkNotNullParameter(str, "info");
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ((List) tml.c.getValue()).add(str);
            }
        }
    }

    public static void e(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "stage");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                Intrinsics.checkNotNullParameter(str, "stage");
                if (i > 0) {
                    int a2 = tml.a(str);
                    tml.f10423a.put(str, String.valueOf(a2 + i));
                    if (sml.c()) {
                        kg8.i("SyncLinkTrackEntity", new wml(str, i, a2), 2);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void f(String str) {
        Intrinsics.checkNotNullParameter(str, "stage");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                tml.b(str);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void g(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "stage");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                Intrinsics.checkNotNullParameter(str, "stage");
                long j2 = 0;
                if (j > 0) {
                    HashMap<String, String> hashMap = tml.f10423a;
                    String str2 = hashMap.get(str);
                    if (str2 != null) {
                        j2 = e8k.k(str2);
                    }
                    hashMap.put(str, String.valueOf(j2 + j));
                    if (sml.c()) {
                        kg8.i("SyncLinkTrackEntity", new xml(str, j, j2), 2);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void h(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "stageKey");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                tml.c(i, str);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void i(String str) {
        Intrinsics.checkNotNullParameter(str, "stage");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                tml.d(str);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void j(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        synchronized (e) {
            tml tml = b;
            if (tml != null) {
                int i = lnl.c;
                if (i == 0) {
                    Integer num = lnl.d;
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = 0;
                    }
                }
                HashMap<String, String> hashMap = tml.f10423a;
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                hashMap.put("rc", String.valueOf(do1.a(i)));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static void k(Context context, boolean z) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = context.getApplicationContext();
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
                yla.y0(z);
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
}
