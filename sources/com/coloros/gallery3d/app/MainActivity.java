package com.coloros.gallery3d.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.C1086R$layout;
import com.coloros.gallery3d.app.sidepane.SidePaneAccessor;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.oplus.aiunit.vision.aaj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c3c;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e3c;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.f3c;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.g3c;
import com.oplus.aiunit.vision.gma;
import com.oplus.aiunit.vision.h3c;
import com.oplus.aiunit.vision.hgb;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.iyb;
import com.oplus.aiunit.vision.j3c;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.klk;
import com.oplus.aiunit.vision.kz6;
import com.oplus.aiunit.vision.lhb;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pa7;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.plk;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rcm;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.skb;
import com.oplus.aiunit.vision.sz6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tg9;
import com.oplus.aiunit.vision.v92;
import com.oplus.aiunit.vision.vg9;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xc3;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y9n;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.z9n;
import com.oplus.aiunit.vision.zrd;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.addon.osense.GalleryOsenseResEventClient;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.basebiz.widget.PresentTypeGuideView;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.api.IPushDM;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.api.ISharedAlbumPageDM;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.foundation.guide.GuideDispatchRule;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplusos.sauaar.client.SauSelfUpdateAgent;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MainActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\t"}, d2 = {"Lcom/coloros/gallery3d/app/MainActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "Lcom/oplus/aiunit/vision/gma;", "Lcom/oplus/aiunit/vision/pa7;", NotificationCompat.CATEGORY_EVENT, "", "onEnterGallery", "<init>", "()V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,699:1\n50#2:700\n29#2:701\n81#3:702\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity\n*L\n332#1:700\n332#1:701\n332#1:702\n*E\n"})
/* loaded from: classes5.dex */
public final class MainActivity extends BasePermissionsActivity implements gma {
    public static boolean W = true;
    public SidePaneAccessor G;
    public klk H;
    public PhotoPresentGuideDialogBuilder O;
    public vg9 P;
    public final Lazy C = LazyKt.lazy(new h(this));
    public final boolean D = true;
    public final Lazy E = LazyKt.lazy(g.INSTANCE);
    public final Lazy F = LazyKt.lazy(f.INSTANCE);
    public final BaseActivity.PageType Q = BaseActivity.PageType.MAIN;
    public final GalleryOsenseResEventClient R = new GalleryOsenseResEventClient();
    public final Lazy S = LazyKt.lazy(e.INSTANCE);
    public final Lazy T = LazyKt.lazy(d.INSTANCE);
    public final Lazy U = LazyKt.lazy(u.INSTANCE);
    public final s V = new s(this);

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$dealIntentAction$4", f = "MainActivity.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MainActivity mainActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity mainActivity = this.this$0;
                this.label = 1;
                boolean z = MainActivity.W;
                if (!z7j.d(mainActivity.getApplicationContext()) || !vid.d()) {
                    obj2 = Unit.INSTANCE;
                } else {
                    obj2 = BuildersKt.withContext(tfj.i(Dispatchers.INSTANCE), new h3c(new SauSelfUpdateAgent.SauSelfUpdateBuilder(mainActivity).build(), null), this);
                    if (obj2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        obj2 = Unit.INSTANCE;
                    }
                }
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            IScanDM i2 = e01.i();
            Context applicationContext = this.this$0.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            i2.c(applicationContext);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initializeByIntent, delay start mainTab!";
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$initializeByIntent$2", f = "MainActivity.kt", i = {}, l = {430, 431}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $newIntent;
        int label;
        final /* synthetic */ MainActivity this$0;

        /* compiled from: MainActivity.kt */
        @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$initializeByIntent$2$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes5.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $newIntent;
            int label;
            final /* synthetic */ MainActivity this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = mainActivity;
                this.$newIntent = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$newIntent, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    MainActivity mainActivity = this.this$0;
                    boolean z = this.$newIntent;
                    boolean z2 = MainActivity.W;
                    mainActivity.s0(z);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MainActivity mainActivity, boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
            this.$newIntent = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$newIntent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(700, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$newIntent, null);
            this.label = 2;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("is_product_light", false, 6) || bq4.e("is_light_os_anim_level", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_open_image_brightness_enhance", false, 6));
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_side_pane", false, 6));
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class h extends Lambda implements Function0<zrd> {
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MainActivity mainActivity) {
            super(0);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zrd invoke() {
            return new zrd(this.this$0);
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onAttachBaseContext$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* compiled from: MainActivity.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Context $context;

            /* compiled from: MainActivity.kt */
            /* renamed from: com.coloros.gallery3d.app.MainActivity$i$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C0065a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0065a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    rcm.f(this.$context);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context) {
                super(0);
                this.$context = context;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                qi8.b("MainActivityOnCreate.preload", new C0065a(this.$context));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                z9n.e(y9n.a.d, new a(this.$context));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onCreate$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MainActivity mainActivity, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity.r0(true, this.this$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onCreate$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainActivity this$0;

        /* compiled from: MainActivity.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function1<String, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                rkb rkb = rkb.f9520a;
                skb skb = new skb(str, null);
                rkb.f9520a.getClass();
                rkb.a("2006000024", skb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MainActivity mainActivity, Continuation<? super k> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) this.this$0.S.getValue()).booleanValue()) {
                    this.this$0.R.registerEventCallback(a.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onDestroy$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(MainActivity mainActivity, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) this.this$0.S.getValue()).booleanValue()) {
                    this.this$0.R.unregisterEventCallback();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ pa7 $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(pa7 pa7) {
            super(0);
            this.$event = pa7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onEnterGallery. " + this.$event.f8405a;
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class n extends Lambda implements Function2<tg9, Function1<? super Boolean, ? extends Unit>, Unit> {
        final /* synthetic */ MainActivity $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(MainActivity mainActivity) {
            super(2);
            this.$this_run = mainActivity;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(tg9 tg9, Function1<? super Boolean, ? extends Unit> function1) {
            invoke(tg9, (Function1<? super Boolean, Unit>) function1);
            return Unit.INSTANCE;
        }

        public final void invoke(tg9 tg9, Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(tg9, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
            MainActivity mainActivity = this.$this_run;
            boolean z = MainActivity.W;
            mainActivity.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mainActivity), Dispatchers.getIO(), null, new f3c(mainActivity, function1, null), 2, null);
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onNecessaryPermissionOK$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $firstGranted;
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(MainActivity mainActivity, boolean z, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
            this.$firstGranted = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, this.$firstGranted, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity.r0(false, this.this$0);
                if (this.$firstGranted) {
                    e01.f().v();
                    e01.f().l();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(MainActivity mainActivity) {
            super(0);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            MainActivity mainActivity = this.this$0;
            boolean z = MainActivity.W;
            zrd zrd = (zrd) mainActivity.C.getValue();
            zrd.getClass();
            if ((zrd.v.length() > 0) && zrd.h != 2) {
                k3c.a(new StringBuilder("[onResume] isWaitCloudStatus : "), zrd.b, "OPOldHiddenCollectionHelper", null);
                if (zrd.b) {
                    ((Handler) zrd.j.getValue()).postDelayed((Runnable) zrd.p.getValue(), 750);
                }
                StringBuilder sb = new StringBuilder("[onResume] firstTimeEntry=");
                sb.append(zrd.d);
                sb.append(" , hasThumbnails=");
                sb.append(zrd.g);
                sb.append(" , isPrivateSafeProcess=");
                sb.append(zrd.f);
                sb.append(" , isInterceptByNoBackUpAnchor=");
                k3c.a(sb, zrd.k, "OPOldHiddenCollectionHelper", null);
                if (!zrd.d) {
                    kg8.e("OPOldHiddenCollectionHelper", "[onResume] isAlbumSyncEnable=" + e01.c().m() + " , inProcessOpeningCloudService=" + zrd.e + ' ', null);
                    if (!aaj.b().isConfigurationComplete()) {
                        OldHiddenOfflineDialog i = zrd.i();
                        if (!i.isShowing()) {
                            i.show();
                        }
                    } else if (aaj.b().isConfigurationComplete() && zrd.f) {
                        zrd.f = false;
                        zrd.e();
                    } else if (zrd.e && !((SafeBoxEntryTipsDialog) zrd.s.getValue()).isShowing() && (!e01.c().m() || !NetworkMonitor.d)) {
                        OldHiddenOfflineDialog i2 = zrd.i();
                        if (!i2.isShowing()) {
                            i2.show();
                        }
                        zrd.e = false;
                    } else if (zrd.k) {
                        zrd.e();
                    }
                }
            }
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$onStop$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity$onStop$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,699:1\n50#2:700\n29#2:701\n81#3:702\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity$onStop$1\n*L\n554#1:700\n554#1:701\n554#1:702\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ MainActivity this$0;

        /* compiled from: MainActivity.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ MainActivity this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity) {
                super(0);
                this.this$0 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onStop] isSupportAloneBrightnessEnhance: " + ((Boolean) this.this$0.F.getValue()).booleanValue();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context, MainActivity mainActivity, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.$context, this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v11, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v15 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            com.oplus.gallery.framework.abilities.hardware.f v5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!nt.c()) {
                    IScanDM i = e01.i();
                    Context context = this.$context;
                    Intrinsics.checkNotNullExpressionValue(context, "$context");
                    i.D(context);
                    kg8.i("MainActivity", new a(this.this$0), 2);
                    if (((Boolean) this.this$0.F.getValue()).booleanValue()) {
                        MainActivity mainActivity = this.this$0;
                        Context applicationContext = mainActivity.getApplicationContext();
                        Throwable th = null;
                        if (applicationContext instanceof GalleryApplication) {
                            galleryApplication = (GalleryApplication) applicationContext;
                        } else {
                            galleryApplication = th;
                        }
                        if (galleryApplication != 0) {
                            autoCloseable = galleryApplication.a(pba.class);
                        } else {
                            autoCloseable = th;
                        }
                        try {
                            pba pba = (pba) autoCloseable;
                            if (!(pba == null || (v5 = pba.v5()) == null)) {
                                Window window = mainActivity.getWindow();
                                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                                v5.e(window, IScreen.BrightnessMode.ENHANCE);
                            }
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasFocus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z) {
            super(0);
            this.$hasFocus = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onWindowFocusChanged, hasFocus: " + this.$hasFocus;
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class s implements CTAHelper.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ MainActivity f1281a;

        public s(MainActivity mainActivity) {
            this.f1281a = mainActivity;
        }

        @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
        public final void onDismiss() {
            MainActivity mainActivity = this.f1281a;
            mainActivity.w = true;
            mainActivity.e0(false);
        }

        @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
        public final void onShow() {
            this.f1281a.w = false;
        }
    }

    /* compiled from: MainActivity.kt */
    @SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity$startMainFragment$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,699:1\n1#2:700\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class t extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(MainActivity mainActivity) {
            super(1);
            this.this$0 = mainActivity;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            int i;
            klk klk;
            SidePaneFragment sidePaneFragment;
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            pkh pkh = new pkh("router://main/tab_fragment");
            Intrinsics.checkNotNull(supportFragmentManager);
            SidePaneFragment sidePaneFragment2 = null;
            Fragment e = i58.e(supportFragmentManager, null, 2131427770, pkh, null, null, null, this.this$0, true, null, 0, 825);
            TabFragment tabFragment = e instanceof TabFragment ? (TabFragment) e : null;
            if (num != null) {
                int intValue = num.intValue();
                if (tabFragment != null) {
                    tabFragment.w0 = intValue;
                }
            }
            MainActivity mainActivity = this.this$0;
            boolean z = MainActivity.W;
            if (mainActivity.u0()) {
                FragmentManager supportFragmentManager2 = this.this$0.getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager2);
                Fragment d = i58.d("default_tag", SidePaneFragment.class, supportFragmentManager2, this.this$0, null, C1085R$id.side_pane_container, false, null, false, i58.f5354a, null, 0);
                if (d instanceof SidePaneFragment) {
                    sidePaneFragment2 = (SidePaneFragment) d;
                }
                if (num != null) {
                    MainActivity mainActivity2 = this.this$0;
                    int intValue2 = num.intValue();
                    if (intValue2 != 0) {
                        if (intValue2 != 1) {
                            kg8.e("MainActivity", "setSelectedPosition, pos unknown", null);
                        } else {
                            i = -2;
                            klk = mainActivity2.H;
                            if (!(klk == null || (sidePaneFragment = klk.f) == null)) {
                                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                                sidePaneFragment.t4(i, true);
                            }
                        }
                    }
                    i = -1;
                    klk = mainActivity2.H;
                    if (klk == null) {
                        KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                        sidePaneFragment.t4(i, true);
                    }
                }
                klk klk2 = this.this$0.H;
                if (klk2 != null) {
                    if (sidePaneFragment2 != null) {
                        sidePaneFragment2.C0 = klk2;
                    }
                    if (sidePaneFragment2 != null) {
                        sidePaneFragment2.L0 = klk2.f6373a;
                    }
                    if (sidePaneFragment2 != null) {
                        ImageView imageView = klk2.b;
                        sidePaneFragment2.H0 = imageView;
                        if (imageView != null) {
                            imageView.setOnClickListener(new plk(sidePaneFragment2, 0));
                        }
                    }
                    klk2.f = sidePaneFragment2;
                }
                klk klk3 = this.this$0.H;
                if (klk3 != null) {
                    klk3.e = tabFragment;
                    if (tabFragment != null) {
                        tabFragment.z0 = klk3;
                    }
                    klk3.g = tabFragment;
                }
            }
            kg8.e("MainActivity", "startMainFragment, isSupportSidePane=" + this.this$0.u0(), null);
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class u extends Lambda implements Function0<Boolean> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_immersive_presentation_supported", false, 6));
        }
    }

    public static final void r0(boolean z, MainActivity mainActivity) {
        mainActivity.getClass();
        if (!vid.d()) {
            kg8.e("MainActivity", "asyncCheckUpdate, isUseOpenNetwork=false", null);
            return;
        }
        Context applicationContext = mainActivity.getApplicationContext();
        y41 y41 = y41.f12395a;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        ew4.c(y41, io2, coroutineStart, new UserProfileSettings.a(), null);
        if (z && ps7.h()) {
            BuildersKt.launch(y41, Dispatchers.getIO(), coroutineStart, new lhb(applicationContext, 0));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean P() {
        return this.D;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean Q() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final BaseActivity.PageType R() {
        return this.Q;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!rcm.n) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new i(context, null), 2, null);
        }
        return super.Z(context);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        AlertDialog alertDialog;
        vg9 vg9;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        klk klk = this.H;
        if (klk != null) {
            Intrinsics.checkNotNullParameter(bVar, "uiConfig");
            klk.f6373a.l(bVar);
        }
        if ((bVar.b.b() || bVar.f14055a.b()) && (vg9 = this.P) != null) {
            vg9.a();
        }
        if (bVar.h.f14056a.booleanValue() || bVar.i.f14056a.booleanValue()) {
            PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder = this.O;
            if (photoPresentGuideDialogBuilder != null && (alertDialog = photoPresentGuideDialogBuilder.d) != null) {
                alertDialog.dismiss();
                return;
            }
            return;
        }
        PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder2 = this.O;
        if (photoPresentGuideDialogBuilder2 != null) {
            PresentTypeGuideView presentTypeGuideView = photoPresentGuideDialogBuilder2.h;
            if (presentTypeGuideView != null) {
                presentTypeGuideView.c();
            }
            PresentTypeGuideView presentTypeGuideView2 = photoPresentGuideDialogBuilder2.i;
            if (presentTypeGuideView2 != null) {
                presentTypeGuideView2.c();
            }
            View view = photoPresentGuideDialogBuilder2.e;
            if (view != null) {
                view.post(new v92(photoPresentGuideDialogBuilder2, 3));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.animation.ValueAnimator] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0(boolean r5, android.view.animation.Animation r6) {
        /*
            r4 = this;
            java.lang.String r0 = "anim"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.coloros.gallery3d.app.sidepane.SidePaneAccessor r0 = r4.G
            boolean r0 = com.oplus.aiunit.vision.hma.k(r0)
            if (r0 == 0) goto L_0x0011
            r0 = 2131429036(0x7f0b06ac, float:1.8479733E38)
            goto L_0x0014
        L_0x0011:
            r0 = 2131427770(0x7f0b01ba, float:1.8477166E38)
        L_0x0014:
            android.view.View r4 = r4.findViewById(r0)
            if (r4 == 0) goto L_0x0065
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.<init>(r1)
            r4.setForeground(r0)
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
            r0.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            r2 = 0
            r3 = 102(0x66, float:1.43E-43)
            if (r5 == 0) goto L_0x003e
            r0.element = r3
            int[] r5 = new int[]{r2, r3}
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r5)
            goto L_0x0046
        L_0x003e:
            int[] r5 = new int[]{r3, r2}
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r5)
        L_0x0046:
            r1.element = r5
            long r2 = r6.getDuration()
            r5.setDuration(r2)
            android.view.animation.Interpolator r6 = r6.getInterpolator()
            r5.setInterpolator(r6)
            com.oplus.aiunit.vision.b3c r6 = new com.oplus.aiunit.vision.b3c
            r6.<init>(r5, r0, r1, r4)
            r5.addUpdateListener(r6)
            T r4 = r1.element
            android.animation.ValueAnimator r4 = (android.animation.ValueAnimator) r4
            r4.start()
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.MainActivity.d0(boolean, android.view.animation.Animation):void");
    }

    @Override // com.oplus.aiunit.vision.gma
    public final fma e() {
        return this.G;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    public final void o0(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new o(this, z, null), 3, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00e4, code lost:
        if (r0 != true) goto L_0x00e7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0028 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0099  */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onBackPressed() {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.MainActivity.onBackPressed():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"ScreencaptureDetector"})
    public final void onCreate(Bundle bundle) {
        int i2;
        Unit unit;
        ViewTreeObserver viewTreeObserver;
        y41 y41 = y41.f12395a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new g3c(this, null), 2, null);
        CpuFrequencyManager.a(CpuFrequencyManager.Action.ACTIVITY_START, 1000);
        fh2.b.b(0, this);
        super.onCreate(bundle);
        qi8.d("MainActivity onCreate()");
        Handler handler = CTAHelper.f13463a;
        CTAHelper.l(this.V);
        if (u0()) {
            i2 = C1086R$layout.app_activity_support_side_pane;
        } else {
            i2 = C1086R$layout.app_activity_not_support_side_pane;
        }
        setContentView(i2);
        if (((Boolean) this.T.getValue()).booleanValue() && !CTAHelper.j()) {
            long currentTimeMillis = System.currentTimeMillis();
            View findViewById = findViewById(16908290);
            if (findViewById == null || (viewTreeObserver = findViewById.getViewTreeObserver()) == null) {
                unit = null;
            } else {
                viewTreeObserver.addOnPreDrawListener(new j3c(this, currentTimeMillis));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.l("MainActivity", 3, "interceptViewDraw, content view is null", null);
            }
            ((Handler) this.k.getValue()).postDelayed(new c3c(), 3000);
        }
        if (u0()) {
            SidePaneLayout sidePaneLayout = (SidePaneLayout) findViewById(C1085R$id.side_pane);
            ImageView imageView = (ImageView) findViewById(C1085R$id.iv_expand);
            Intrinsics.checkNotNull(sidePaneLayout);
            Intrinsics.checkNotNull(imageView);
            SidePaneAccessor sidePaneAccessor = new SidePaneAccessor(sidePaneLayout, imageView, this);
            this.G = sidePaneAccessor;
            Intrinsics.checkNotNull(sidePaneAccessor);
            this.H = new klk(sidePaneLayout, imageView, this, sidePaneAccessor);
        }
        t0(false);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, null, null, new j(this, null), 3, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.h(Dispatchers.INSTANCE), null, new k(this, null), 2, null);
        if (!isFinishing() && !isDestroyed() && ((Boolean) this.U.getValue()).booleanValue()) {
            Job unused4 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new e3c(this, null), 2, null);
        }
        qi8.g();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        xc3.f12048a = false;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new l(this, null), 2, null);
        fh2.b.c(this);
        iyb b2 = iyb.b();
        iyb.a aVar = b2.d;
        if (aVar != null) {
            aVar.f5680a = false;
            aVar.interrupt();
            b2.d = null;
        }
        kg8.e("LocationGeocoder", Action.LIFE_CIRCLE_VALUE_DESTROY, null);
        sz6.f10151a.clear();
        kz6.b.f6555a.evictAll();
        File b3 = hgb.b(this).b();
        if (b3.exists()) {
            File[] listFiles = b3.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file : b3.listFiles()) {
                    file.delete();
                }
            }
            b3.delete();
        }
        Handler handler = CTAHelper.f13463a;
        CTAHelper.p(this.V);
    }

    @ogl(supportSticky = false, threadType = 1)
    public final void onEnterGallery(pa7 pa7) {
        boolean z;
        Intrinsics.checkNotNullParameter(pa7, NotificationCompat.CATEGORY_EVENT);
        if (!isFinishing() && !isDestroyed()) {
            kg8.c("MainActivity", 3, new m(pa7));
            zrd zrd = (zrd) this.C.getValue();
            zrd.getClass();
            boolean z2 = true;
            if (zrd.v.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                zrd.h = r8j.d(context, null, "key_hidden_album_data_status", 1);
                d3c.a(new StringBuilder("[handleOldHidden] dataStatus : "), zrd.h, "OPOldHiddenCollectionHelper", null);
                if (zrd.h != 2) {
                    if (!(!zrd.g().isEmpty())) {
                        kg8.e("OPOldHiddenCollectionHelper", "[handleOldHidden] hasOldHiddenData : false}", null);
                        zrd.h = 2;
                        zrd.n(2);
                    } else if (zrd.h == 3) {
                        kg8.e("OPOldHiddenCollectionHelper", "[handleOldHidden] already selected the processing method", null);
                        zrd.e();
                    } else {
                        OldHiddenOfflineDialog i2 = zrd.i();
                        zrd.g = false;
                        Activity activity = zrd.f13110a;
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            if (!i2.isShowing()) {
                                i2.show();
                            }
                            if (!z2 && this.P == null) {
                                vg9 vg9 = new vg9();
                                tg9 tg9 = new tg9(pa7.f8405a);
                                n nVar = new n(this);
                                Intrinsics.checkNotNullParameter(tg9, NotificationCompat.CATEGORY_EVENT);
                                Intrinsics.checkNotNullParameter(nVar, "block");
                                vg9.f11251a.add(new Pair<>(tg9, nVar));
                                GuideDispatchRule guideDispatchRule = GuideDispatchRule.HandleSingleEvent;
                                Intrinsics.checkNotNullParameter(guideDispatchRule, "rule");
                                vg9.b = guideDispatchRule;
                                vg9.a();
                                this.P = vg9;
                                Unit unit = Unit.INSTANCE;
                                return;
                            }
                        }
                    }
                }
            }
            z2 = false;
            if (!z2) {
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        kg8.e("MainActivity", "onNewIntent", null);
        super.onNewIntent(intent);
        setIntent(intent);
        t0(true);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        boolean z;
        super.onPause();
        zrd zrd = (zrd) this.C.getValue();
        zrd.getClass();
        if (zrd.v.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && zrd.h != 2) {
            k3c.a(new StringBuilder("[onPause] isWaitCloudStatus : "), zrd.b, "OPOldHiddenCollectionHelper", null);
            if (zrd.b) {
                ((Handler) zrd.j.getValue()).removeCallbacks((Runnable) zrd.p.getValue());
            }
            if (zrd.k) {
                e01.c().w0((SharedPreferences.OnSharedPreferenceChangeListener) zrd.m.getValue());
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        qi8.b("MainActivity.onResume", new p(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new q(getApplicationContext(), this, null), 3, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        kg8.c("MainActivity", 3, new r(z));
        ShareUtils.c(z);
    }

    public final void s0(boolean z) {
        String str;
        SidePaneFragment sidePaneFragment;
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null && str.hashCode() == 1333215924 && str.equals("oplus.intent.action.SHARE_ATLAS_MOMENTS")) {
            if (!z) {
                v0(true);
            }
            ICloudSyncProxyDM c2 = e01.c();
            if (!c2.L()) {
                c2 = null;
            }
            if (c2 != null) {
                klk klk = this.H;
                if (!(klk == null || (sidePaneFragment = klk.f) == null)) {
                    KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                    sidePaneFragment.t4(-2, true);
                }
                ISharedAlbumPageDM k2 = e01.k();
                getIntent().getExtras();
                k2.a(this);
                getIntent().setAction(null);
                e01.g().b(this, IPushDM.PushEvent.PUSH_CLICK, p7b.g(getIntent(), "message_id"));
                return;
            }
            kg8.e("MainActivity", "initializeByIntent: cloudSyncEnable is false.", null);
            kim.g(R$string.base_share_album_no_work);
        } else if (!z) {
            v0(false);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
        }
    }

    public final void t0(boolean z) {
        if (!CTAHelper.j() || !((Boolean) this.T.getValue()).booleanValue()) {
            s0(z);
            return;
        }
        kg8.H("MainActivity", 3, b.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new c(this, z, null), 2, null);
    }

    public final boolean u0() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    public final void v0(boolean z) {
        t tVar = new t(this);
        if (z) {
            tVar.invoke((t) null);
        } else if (bq4.e("feature_is_sell_mode", false, 6)) {
            tVar.invoke((t) 1);
        } else {
            tVar.invoke((t) 0);
        }
    }
}
