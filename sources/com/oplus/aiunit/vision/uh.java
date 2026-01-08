package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIUnitModelDownloadInterceptor.kt */
@SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n29#2:485\n29#2:487\n81#3:486\n81#3:488\n1#4:489\n*S KotlinDebug\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor\n*L\n162#1:485\n212#1:487\n162#1:486\n212#1:488\n*E\n"})
/* loaded from: classes8.dex */
public final class uh extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10805a;
    public final x1a b;
    public final kh c;
    public final Function1<NotificationAction, Unit> d;
    public final Function0<Boolean> e;
    public final Function0<Unit> f;
    public w1a g;
    public hca.a<Bundle, Unit> h;
    public a i;

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,484:1\n29#2:485\n81#3:486\n*S KotlinDebug\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1\n*L\n113#1:485\n113#1:486\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements jh {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uh f10806a;

        /* compiled from: AIUnitModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$onCancel$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.uh$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0488a extends Lambda implements Function0<Unit> {
            final /* synthetic */ uh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0488a(uh uhVar) {
                super(0);
                this.this$0 = uhVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bundle param;
                hca.a<Bundle, Unit> aVar;
                Bundle param2;
                hca.a<Bundle, Unit> aVar2 = this.this$0.h;
                if (!(aVar2 == null || (param2 = aVar2.getParam()) == null)) {
                    param2.putBoolean("model_download_cancel", true);
                }
                hca.a<Bundle, Unit> aVar3 = this.this$0.h;
                if (aVar3 != null && (param = aVar3.getParam()) != null && (aVar = this.this$0.h) != null) {
                    aVar.b(param);
                }
            }
        }

        /* compiled from: AIUnitModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$onFail$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ int $err;
            final /* synthetic */ uh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(uh uhVar, int i) {
                super(0);
                this.this$0 = uhVar;
                this.$err = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bundle param;
                hca.a<Bundle, Unit> aVar;
                Bundle param2;
                hca.a<Bundle, Unit> aVar2 = this.this$0.h;
                if (!(aVar2 == null || (param2 = aVar2.getParam()) == null)) {
                    param2.putInt("model_download_error_code", this.$err);
                }
                hca.a<Bundle, Unit> aVar3 = this.this$0.h;
                if (aVar3 != null && (param = aVar3.getParam()) != null && (aVar = this.this$0.h) != null) {
                    aVar.b(param);
                }
            }
        }

        /* compiled from: AIUnitModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$onProgress$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ uh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(uh uhVar) {
                super(0);
                this.this$0 = uhVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bundle param;
                hca.a<Bundle, Unit> aVar;
                hca.a<Bundle, Unit> aVar2 = this.this$0.h;
                if (aVar2 != null && (param = aVar2.getParam()) != null && (aVar = this.this$0.h) != null) {
                    aVar.c(param);
                }
            }
        }

        /* compiled from: AIUnitModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$onStart$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ uh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(uh uhVar) {
                super(0);
                this.this$0 = uhVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bundle param;
                hca.a<Bundle, Unit> aVar;
                hca.a<Bundle, Unit> aVar2 = this.this$0.h;
                if (aVar2 != null && (param = aVar2.getParam()) != null && (aVar = this.this$0.h) != null) {
                    aVar.c(param);
                }
            }
        }

        /* compiled from: AIUnitModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$onUnnecessaryDownload$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function0<Unit> {
            final /* synthetic */ uh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(uh uhVar) {
                super(0);
                this.this$0 = uhVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bundle param;
                hca.a<Bundle, Unit> aVar;
                hca.a<Bundle, Unit> aVar2 = this.this$0.h;
                if (aVar2 != null && (param = aVar2.getParam()) != null && (aVar = this.this$0.h) != null) {
                    aVar.proceed(param);
                }
            }
        }

        public a(uh uhVar) {
            this.f10806a = uhVar;
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void a() {
            kg8.b("AIUnitModelDownloadInterceptor", 3, "[onUnnecessaryDownload]");
            fw4.b(y41.f12395a, new e(this.f10806a));
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onCancel() {
            kg8.e("AIUnitModelDownloadInterceptor", "[onCancel] onCancel", null);
            fw4.b(y41.f12395a, new C0488a(this.f10806a));
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onFail(int i) {
            kh khVar;
            StringBuilder sb = new StringBuilder("[onFail] ---");
            sb.append(this);
            sb.append(" ------plugin: ");
            uh uhVar = this.f10806a;
            sb.append(uhVar.b.g());
            sb.append(", errorCode:");
            sb.append(i);
            kg8.o("AIUnitModelDownloadInterceptor", sb.toString(), null);
            fw4.b(y41.f12395a, new b(uhVar, i));
            if (!uhVar.e.invoke().booleanValue() && (khVar = uhVar.c) != null) {
                kim.c(khVar.d);
            }
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onInstall() {
            kg8.e("AIUnitModelDownloadInterceptor", "[onInstall]", null);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onPrepare(long j, long j2) {
            x63.b(gq.a("[onPrepare] fulSize:", j, ", offsetSize:"), j2, "AIUnitModelDownloadInterceptor", null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
            if (r0.getBoolean("model_download_start") == true) goto L_0x001a;
         */
        @Override // com.oplus.aiunit.vision.jh
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onProgress(long r5, long r7, long r9) {
            /*
                r4 = this;
                com.oplus.aiunit.vision.uh r4 = r4.f10806a
                com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r0 = r4.h
                java.lang.String r1 = "model_download_start"
                r2 = 0
                if (r0 == 0) goto L_0x0019
                java.lang.Object r0 = r0.getParam()
                android.os.Bundle r0 = (android.os.Bundle) r0
                if (r0 == 0) goto L_0x0019
                boolean r0 = r0.getBoolean(r1)
                r3 = 1
                if (r0 != r3) goto L_0x0019
                goto L_0x001a
            L_0x0019:
                r3 = r2
            L_0x001a:
                if (r3 == 0) goto L_0x002b
                com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r0 = r4.h
                if (r0 == 0) goto L_0x002b
                java.lang.Object r0 = r0.getParam()
                android.os.Bundle r0 = (android.os.Bundle) r0
                if (r0 == 0) goto L_0x002b
                r0.putBoolean(r1, r2)
            L_0x002b:
                com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r0 = r4.h
                if (r0 == 0) goto L_0x0043
                java.lang.Object r0 = r0.getParam()
                android.os.Bundle r0 = (android.os.Bundle) r0
                if (r0 == 0) goto L_0x0043
                float r1 = (float) r7
                r2 = 100
                float r2 = (float) r2
                float r1 = r1 * r2
                float r2 = (float) r5
                float r1 = r1 / r2
                java.lang.String r2 = "model_download_progress"
                r0.putFloat(r2, r1)
            L_0x0043:
                com.oplus.aiunit.vision.uh$a$c r0 = new com.oplus.aiunit.vision.uh$a$c
                r0.<init>(r4)
                com.oplus.aiunit.vision.fw4.c(r0)
                boolean r0 = com.oplus.aiunit.vision.bi8.V()
                if (r0 == 0) goto L_0x0076
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[onProgress] plugin: "
                r0.<init>(r1)
                com.oplus.aiunit.vision.x1a r4 = r4.b
                com.oplus.aiunit.vision.ai r4 = r4.g()
                r0.append(r4)
                java.lang.String r4 = ", fulSize:"
                r0.append(r4)
                r0.append(r5)
                java.lang.String r4 = ", offsetSize:"
                java.lang.String r5 = ", speed: "
                com.oplus.aiunit.vision.ogc.b(r0, r4, r7, r5)
                r4 = 0
                java.lang.String r5 = "AIUnitModelDownloadInterceptor"
                com.oplus.aiunit.vision.x63.b(r0, r9, r5, r4)
            L_0x0076:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uh.a.onProgress(long, long, long):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // com.oplus.aiunit.vision.jh
        public final void onStart(long j, long j2) {
            Bundle param;
            Bundle param2;
            String string;
            GalleryApplication galleryApplication;
            Object obj;
            uh uhVar = this.f10806a;
            hca.a<Bundle, Unit> aVar = uhVar.h;
            Throwable th = null;
            if (!(aVar == null || (param2 = aVar.getParam()) == null || (string = param2.getString("key_cache_plugin_config_id")) == null)) {
                Context applicationContext = uhVar.f10805a.getApplicationContext();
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
                        yla.h2(j, string);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            hca.a<Bundle, Unit> aVar2 = uhVar.h;
            if (!(aVar2 == null || (param = aVar2.getParam()) == null)) {
                param.putBoolean("model_download_start", true);
            }
            fw4.b(y41.f12395a, new d(uhVar));
            kg8.e("AIUnitModelDownloadInterceptor", "[onStart]", th);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onSuccess(long j, long j2, boolean z) {
            StringBuilder a2 = gq.a("[onSuccess] fulSize:", j, ", downloadSize:");
            a2.append(j2);
            a2.append(", fromBreakPoint:");
            a2.append(z);
            kg8.e("AIUnitModelDownloadInterceptor", a2.toString(), null);
            fw4.g(null, new th(this.f10806a), 3);
        }
    }

    public /* synthetic */ uh(Context context, x1a x1a, kh khVar, Function1 function1, lej lej, mej mej, int i) {
        this(context, x1a, (i & 4) != 0 ? null : khVar, (i & 8) != 0 ? qh.INSTANCE : function1, (i & 16) != 0 ? rh.INSTANCE : lej, (i & 32) != 0 ? null : mej);
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        x1a x1a = this.b;
        if (x1a.d().invoke().booleanValue() || x1a.c().invoke().booleanValue() || !x1a.e().invoke().booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        kg8.e("AIUnitModelDownloadInterceptor", "onCheckCondition, condition:" + z + ", pluginState：" + x1a, null);
        return z;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        if (NetworkMonitor.d) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new sh(this, aVar, null), 2, null);
        } else {
            this.d.invoke(new dkd());
        }
    }

    @Override // com.oplus.aiunit.vision.tp4, com.oplus.aiunit.vision.hca
    public final void destroy() {
        w1a w1a;
        if (!(this.i == null || (w1a = this.g) == null)) {
            w1a.d2(this.b.g().a());
        }
        this.i = null;
        w1a w1a2 = this.g;
        if (w1a2 != null) {
            w1a2.close();
        }
        this.g = null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public uh(Context context, x1a x1a, kh khVar, Function1<? super NotificationAction, Unit> function1, Function0<Boolean> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(x1a, "pluginState");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        Intrinsics.checkNotNullParameter(function0, "enableUI");
        this.f10805a = context;
        this.b = x1a;
        this.c = khVar;
        this.d = function1;
        this.e = function0;
        this.f = function02;
        this.i = new a(this);
        Context applicationContext = context.getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        this.g = (w1a) (galleryApplication != null ? galleryApplication.a(w1a.class) : autoCloseable);
    }
}
