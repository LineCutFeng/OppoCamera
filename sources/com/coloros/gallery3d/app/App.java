package com.coloros.gallery3d.app;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.StrictMode;
import android.provider.Settings;
import androidx.multidex.MultiDex;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n01;
import com.oplus.aiunit.vision.o01;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.vdh;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import com.oplus.gallery.router_lib.generated.RouterNodesInit;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: App.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/coloros/gallery3d/app/App;", "Lcom/oplus/gallery/framework/app/GalleryApplication;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class App extends GalleryApplication {
    public static final Uri b = Settings.System.getUriFor("log_switch_type");
    public static final a c = new a();

    /* compiled from: App.kt */
    /* loaded from: classes5.dex */
    public static final class a extends dn9 {

        /* compiled from: App.kt */
        @DebugMetadata(c = "com.coloros.gallery3d.app.App$LogObserver$debugObserverChange$1", f = "App.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.coloros.gallery3d.app.App$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0064a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $type;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0064a(int i, Continuation<? super C0064a> continuation) {
                super(2, continuation);
                this.$type = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0064a(this.$type, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i = this.$type;
                    Context context = null;
                    if (i == 1) {
                        Context context2 = zt4.f13129a;
                        if (context2 != null) {
                            context = context2;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        Uri uri = App.b;
                        Intrinsics.checkNotNullExpressionValue(uri, "access$getLogSwitchUri$cp(...)");
                        et4.a(context, uri, false, App.c);
                        bi8.k0();
                    } else if (i == 2) {
                        Context context3 = zt4.f13129a;
                        if (context3 != null) {
                            context = context3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        et4.b(context, App.c);
                        boolean z = bi8.f2380a;
                        kg8.b.release();
                    } else if (i == 3) {
                        bi8.k0();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0064a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a() {
            super(null);
        }

        public static void a(int i) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new C0064a(i, null), 2, null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            a(3);
        }
    }

    @Override // com.oplus.gallery.framework.app.GalleryApplication, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        RouterNodesInit.initApp();
        RouterNodesInit.initRouter();
        RouterNodesInit.initComponent();
        Intrinsics.checkNotNullParameter(this, "app");
        Intrinsics.checkNotNullParameter(context, TtmlNode.RUBY_BASE);
        qi8.d("forAttachBaseContext");
        for (BaseAppInit baseAppInit : u6j.c.b(this)) {
            qi8.d("forAttachBaseContext.".concat(baseAppInit.getClass().getSimpleName()));
            baseAppInit.e(context);
            qi8.g();
        }
        qi8.g();
    }

    @Override // com.oplus.gallery.framework.app.GalleryApplication
    public final void b() {
        MultiDex.install(this);
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        zt4.f13129a = this;
        c.getClass();
        a.a(1);
        Intrinsics.checkNotNullParameter(this, "appContext");
        qi8.b(" PluginCompatProxy.install", new vdh(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new o01(null), 2, null);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        zt4.f13129a = this;
        Intrinsics.checkNotNullParameter(this, "app");
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        qi8.d("forConfigurationChanged");
        for (BaseAppInit baseAppInit : u6j.c.b(this)) {
            baseAppInit.f(configuration);
        }
        qi8.g();
    }

    @Override // android.app.Application
    public final void onCreate() {
        boolean z;
        super.onCreate();
        qi8.b("App.registerActivityLifecycleCallbacks", new n01(this));
        if (bi8.f2380a) {
            z = ((Boolean) ci8.f3.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectLeakedClosableObjects().penaltyLog().build());
        }
        Intrinsics.checkNotNullParameter(this, "app");
        qi8.d("forCreate");
        for (BaseAppInit baseAppInit : u6j.c.b(this)) {
            qi8.d("forCreate.".concat(baseAppInit.getClass().getSimpleName()));
            baseAppInit.g();
            qi8.g();
        }
        qi8.g();
    }

    @Override // com.oplus.gallery.framework.app.GalleryApplication, android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        Intrinsics.checkNotNullParameter(this, "app");
        qi8.d("forLowMemory");
        for (BaseAppInit baseAppInit : u6j.c.b(this)) {
            baseAppInit.h();
        }
        qi8.g();
    }

    @Override // android.app.Application
    public final void onTerminate() {
        super.onTerminate();
        c.getClass();
        a.a(2);
    }

    @Override // com.oplus.gallery.framework.app.GalleryApplication, android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Intrinsics.checkNotNullParameter(this, "app");
        qi8.d("forTrimMemory");
        for (BaseAppInit baseAppInit : u6j.c.b(this)) {
            baseAppInit.getClass();
        }
        qi8.g();
    }
}
