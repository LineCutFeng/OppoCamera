package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.vnb;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.support.appcompat.R$attr;
import com.support.dialog.R$style;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONObject;

/* compiled from: CloudPageHelper.kt */
@SourceDebugExtension({"SMAP\nCloudPageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudPageHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudPageHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1258:1\n1#2:1259\n29#3:1260\n81#4:1261\n*S KotlinDebug\n*F\n+ 1 CloudPageHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudPageHelper\n*L\n1114#1:1260\n1114#1:1261\n*E\n"})
/* loaded from: classes9.dex */
public final class do3 {

    /* renamed from: a  reason: collision with root package name */
    public static final do3 f3355a = new do3();
    public static boolean b;
    public static volatile String c;
    public static mtb d;

    /* compiled from: CloudPageHelper.kt */
    @SourceDebugExtension({"SMAP\nCloudPageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudPageHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudPageHelper$CloudUrlRefreshTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1258:1\n1#2:1259\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements r0m.b<Void> {
        public static final AtomicInteger b = new AtomicInteger(0);

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<Context> f3356a;

        public a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f3356a = new WeakReference<>(context);
        }

        @Override // com.oplus.aiunit.vision.r0m.b
        public final Void a(r0m.c cVar) {
            String c;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            AtomicInteger atomicInteger = b;
            synchronized (atomicInteger) {
                try {
                    if (atomicInteger.getAndIncrement() > 0) {
                        atomicInteger.getAndDecrement();
                        kg8.e("CloudPageHelper", "refreshCloudUrl, already has CloudUrlRefreshTask running, task rejected", null);
                    } else {
                        Unit unit = Unit.INSTANCE;
                        try {
                            Context context = this.f3356a.get();
                            if (context == null) {
                                synchronized (atomicInteger) {
                                    try {
                                        atomicInteger.getAndDecrement();
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } else if (cVar.isCancelled()) {
                                synchronized (atomicInteger) {
                                    try {
                                        atomicInteger.getAndDecrement();
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } else {
                                kg8.e("CloudPageHelper", "refreshCloudUrl, update url.", null);
                                try {
                                    c = do3.c(context);
                                } catch (Exception e) {
                                    kg8.o("CloudPageHelper", "refreshCloudUrl, Exception: ", e);
                                }
                                if (TextUtils.isEmpty(c)) {
                                    kg8.o("CloudPageHelper", "refreshCloudUrl, responseContent is empty.", null);
                                    synchronized (atomicInteger) {
                                        try {
                                            atomicInteger.getAndDecrement();
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                } else {
                                    Intrinsics.checkNotNull(c);
                                    do3.a(c);
                                    r8j.k(context, "pref_component", "cloud_url_last_update_time", System.currentTimeMillis());
                                    kg8.e("CloudPageHelper", "refreshCloudUrl, end.", null);
                                    AtomicInteger atomicInteger2 = b;
                                    synchronized (atomicInteger2) {
                                        try {
                                            atomicInteger2.getAndDecrement();
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            AtomicInteger atomicInteger3 = b;
                            synchronized (atomicInteger3) {
                                try {
                                    atomicInteger3.getAndDecrement();
                                    throw th5;
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                    }
                } catch (Throwable th7) {
                    throw th7;
                }
            }
            return null;
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3357a;

        static {
            int[] iArr = new int[CloudSyncOpenEntrance.values().length];
            try {
                iArr[CloudSyncOpenEntrance.MAIN_TIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudSyncOpenEntrance.SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3357a = iArr;
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $responseCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$responseCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getCloudAlbumDns, responseCode=" + this.$responseCode;
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$gotoCloudSyncSettings$1$3", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Activity activity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.e("CloudPageHelper", "gotoCloudSyncSettings, jumpCloudSettings show AppDisabledDialog", null);
                    Activity activity = this.$activity;
                    String c = au3.d().c();
                    Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                    r21.a(activity, c);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Activity activity) {
            super(0);
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            au3 d = au3.d();
            if (voe.g(d.f2086a, d.c())) {
                do3 do3 = do3.f3355a;
                Activity activity = this.$activity;
                try {
                    Result.Companion companion = Result.Companion;
                    kg8.e("CloudPageHelper", "gotoCloudSyncSettings, jumpCloudSettingsOld", null);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (qd3.a(activity)) {
                        bw4.f(2, "CloudJumpHelper", "jumpModuleSetting --> module: album");
                        Intent c = ek3.c(activity, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, "com.heytap.cloud.action.GALLERY_SETTING");
                        if (c != null) {
                            c.putExtra("enter_path", "setting");
                        }
                        ek3.a(activity, c, true);
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r8 = Result.m102exceptionOrNullimpl(obj);
                if (r8 != null) {
                    kg8.o("CloudPageHelper", "gotoCloudSyncSettings, failed!", r8);
                    return;
                }
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this.$activity, null), 2, null);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Activity activity) {
            super(0);
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Intent intent = new Intent("oplus.intent.action.view.sync_dir");
            intent.setPackage(this.$activity.getApplicationContext().getPackageName());
            this.$activity.startActivity(intent);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$openCloudSyncRequestCallBack$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Activity activity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Activity activity = this.$activity;
                    er4.a aVar = new er4.a(activity);
                    aVar.f8573a.setNegativeButton((CharSequence) activity.getString(R$string.cloudsync_dialog_button_exit), (DialogInterface.OnClickListener) null);
                    aVar.e(false);
                    aVar.j(activity.getString(R$string.cloudsync_dialog_not_support_tips));
                    aVar.a().k();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, Activity activity) {
            super(0);
            this.$stopLoadingCallback = function0;
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function0<Unit> function0 = this.$stopLoadingCallback;
            if (function0 != null) {
                function0.invoke();
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.$activity, null), 2, null);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$openCloudSyncRequestCallBack$2$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $stopLoadingCallback;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$stopLoadingCallback = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$stopLoadingCallback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function0<Unit> function0 = this.$stopLoadingCallback;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    kim.g(com.oplus.gallery.basebiz.R$string.common_network_disconnected);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0) {
            super(0);
            this.$stopLoadingCallback = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.$stopLoadingCallback, null), 2, null);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function0<Unit> $isSuccessCallback;
        final /* synthetic */ boolean $open;
        final /* synthetic */ boolean $showCloseConfirmDialog;
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0<Unit> function0, Activity activity, boolean z, boolean z2, Function0<Unit> function02) {
            super(0);
            this.$stopLoadingCallback = function0;
            this.$activity = activity;
            this.$open = z;
            this.$showCloseConfirmDialog = z2;
            this.$isSuccessCallback = function02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function0<Unit> function0 = this.$stopLoadingCallback;
            if (function0 != null) {
                function0.invoke();
            }
            do3.l(this.$activity, this.$open, this.$showCloseConfirmDialog, this.$isSuccessCallback);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        public static final i INSTANCE = new i();

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$resetSwitchAndShowTurnOffToast$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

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
                    kim.g(R$string.heytap_cloud_sync_turn_off_toast);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            do3.f3355a.getClass();
            do3.o(false);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(null), 2, null);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ CloudSyncOpenEntrance $entrance;
        final /* synthetic */ boolean $open;
        final /* synthetic */ boolean $showCloseConfirmDialog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2) {
            super(0);
            this.$open = z;
            this.$entrance = cloudSyncOpenEntrance;
            this.$showCloseConfirmDialog = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAlbumSyncSwitch, isOpen=" + this.$open + ", entrance=" + this.$entrance + ", showCloseConfirmDialog=" + this.$showCloseConfirmDialog;
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAlbumSyncSwitch$2$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $stopLoadingCallback;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$stopLoadingCallback = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$stopLoadingCallback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function0<Unit> function0 = this.$stopLoadingCallback;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0<Unit> function0) {
            super(0);
            this.$stopLoadingCallback = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.$stopLoadingCallback, null), 2, null);
        }
    }

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ CloudSyncOpenEntrance $entrance;
        final /* synthetic */ Function0<Unit> $isSuccessCallback;
        final /* synthetic */ boolean $open;
        final /* synthetic */ boolean $showCloseConfirmDialog;
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* compiled from: CloudPageHelper.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CloudSyncOpenEntrance $entrance;
            final /* synthetic */ Function0<Unit> $isSuccessCallback;
            final /* synthetic */ boolean $open;
            final /* synthetic */ boolean $showCloseConfirmDialog;
            final /* synthetic */ Function0<Unit> $stopLoadingCallback;

            /* compiled from: CloudPageHelper.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAlbumSyncSwitch$3$1$1", f = "CloudPageHelper.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.do3$l$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0155a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ WeakReference<Activity> $activityRef;
                final /* synthetic */ CloudSyncOpenEntrance $entrance;
                final /* synthetic */ Function0<Unit> $isSuccessCallback;
                final /* synthetic */ boolean $open;
                final /* synthetic */ boolean $showCloseConfirmDialog;
                final /* synthetic */ Function0<Unit> $stopLoadingCallback;
                int label;

                /* compiled from: CloudPageHelper.kt */
                @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAlbumSyncSwitch$3$1$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.aiunit.vision.do3$l$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes9.dex */
                public static final class C0156a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ WeakReference<Activity> $activityRef;
                    final /* synthetic */ CloudSyncOpenEntrance $entrance;
                    final /* synthetic */ boolean $isLogin;
                    final /* synthetic */ Function0<Unit> $isSuccessCallback;
                    final /* synthetic */ boolean $open;
                    final /* synthetic */ boolean $showCloseConfirmDialog;
                    final /* synthetic */ Function0<Unit> $stopLoadingCallback;
                    int label;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0156a(WeakReference<Activity> weakReference, boolean z, boolean z2, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z3, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super C0156a> continuation) {
                        super(2, continuation);
                        this.$activityRef = weakReference;
                        this.$isLogin = z;
                        this.$open = z2;
                        this.$entrance = cloudSyncOpenEntrance;
                        this.$showCloseConfirmDialog = z3;
                        this.$isSuccessCallback = function0;
                        this.$stopLoadingCallback = function02;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0156a(this.$activityRef, this.$isLogin, this.$open, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            do3 do3 = do3.f3355a;
                            WeakReference<Activity> weakReference = this.$activityRef;
                            boolean z = this.$isLogin;
                            boolean z2 = this.$open;
                            CloudSyncOpenEntrance cloudSyncOpenEntrance = this.$entrance;
                            boolean z3 = this.$showCloseConfirmDialog;
                            Function0<Unit> function0 = this.$isSuccessCallback;
                            Function0<Unit> function02 = this.$stopLoadingCallback;
                            do3.getClass();
                            Activity activity = weakReference.get();
                            if (activity == null) {
                                kg8.G(3, "CloudPageHelper", "setAlbumSyncSwitch, activity is null");
                            } else if (yt4.a(activity)) {
                                kg8.G(3, "CloudPageHelper", "setAlbumSyncSwitch, activity is invalid");
                            } else if (z) {
                                es.a(activity, z2, new io3(weakReference, z2, cloudSyncOpenEntrance, z3, function0, function02));
                            } else {
                                AccountManager accountManager = AccountManager.f14172a;
                                AccountManager.f(new jo3(weakReference, z2, cloudSyncOpenEntrance, z3, function0, function02));
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C0156a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0155a(WeakReference<Activity> weakReference, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super C0155a> continuation) {
                    super(2, continuation);
                    this.$activityRef = weakReference;
                    this.$open = z;
                    this.$entrance = cloudSyncOpenEntrance;
                    this.$showCloseConfirmDialog = z2;
                    this.$isSuccessCallback = function0;
                    this.$stopLoadingCallback = function02;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0155a(this.$activityRef, this.$open, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean e = AccountManager.f14172a.e();
                        MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                        C0156a aVar = new C0156a(this.$activityRef, e, this.$open, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, null);
                        this.label = 1;
                        if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0155a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
                super(0);
                this.$activity = activity;
                this.$open = z;
                this.$entrance = cloudSyncOpenEntrance;
                this.$showCloseConfirmDialog = z2;
                this.$isSuccessCallback = function0;
                this.$stopLoadingCallback = function02;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (!(this.$activity instanceof ComponentActivity)) {
                    kg8.o("CloudPageHelper", "setAlbumSyncSwitch, activity is not ComponentActivity", null);
                    return;
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.$activity), Dispatchers.getIO(), null, new C0155a(new WeakReference(this.$activity), this.$open, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, null), 2, null);
            }
        }

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAlbumSyncSwitch$3$2", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Activity activity, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Activity activity = this.$activity;
                    String c = au3.d().c();
                    Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                    r21.a(activity, c);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CloudPageHelper.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f3358a;

            static {
                int[] iArr = new int[CloudSyncOpenEntrance.values().length];
                try {
                    iArr[CloudSyncOpenEntrance.MAIN_TIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CloudSyncOpenEntrance.EMPTY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CloudSyncOpenEntrance.SETTING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CloudSyncOpenEntrance.OP_OLD_HIDDEN_COLLECTION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f3358a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
            super(0);
            this.$activity = activity;
            this.$open = z;
            this.$entrance = cloudSyncOpenEntrance;
            this.$showCloseConfirmDialog = z2;
            this.$isSuccessCallback = function0;
            this.$stopLoadingCallback = function02;
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x009e  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x011a  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x012b  */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x0141  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 359
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.do3.l.invoke():void");
        }
    }

    /* compiled from: CloudPageHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAppSettingAlbumSyncSwitch$3", f = "CloudPageHelper.kt", i = {}, l = {455}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ boolean $showCloseConfirmDialog;
        int label;

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAppSettingAlbumSyncSwitch$3$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ boolean $showCloseConfirmDialog;
            final /* synthetic */ long $size;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, Activity activity, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$size = j;
                this.$activity = activity;
                this.$showCloseConfirmDialog = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$size, this.$activity, this.$showCloseConfirmDialog, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$size > 0) {
                        qkl.f9039a.getClass();
                        if (qkl.i == 0) {
                            Activity activity = this.$activity;
                            do3 do3 = do3.f3355a;
                            er4.a aVar = new er4.a(activity);
                            int i = com.oplus.gallery.basebiz.R$string.cloud_setting_still_close;
                            aki aki = new aki(1);
                            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                            cOUIAlertDialogBuilder.setNeutralButton(i, (DialogInterface.OnClickListener) aki);
                            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) new ht3(1));
                            cOUIAlertDialogBuilder.setMessage(R$string.cloud_setting_downloading_original_files_tips);
                            aVar.i(R$string.cloud_setting_auto_sync_close_dialog_title);
                            aVar.c = new wn3();
                            aVar.e(false);
                            aVar.a().k();
                            do3.b = true;
                        } else {
                            Activity activity2 = this.$activity;
                            long j = this.$size;
                            do3 do32 = do3.f3355a;
                            vnb.a aVar2 = new vnb.a(activity2);
                            aVar2.i(R$string.cloud_sync_setting_close_sync_title);
                            aVar2.f8573a.setMessage(R$string.cloud_sync_setting_close_sync_tip_2);
                            aVar2.f8573a.setNeutralButton((CharSequence) activity2.getString(com.oplus.gallery.basebiz.R$string.cloud_setting_download_original_files, com.oplus.gallery.standard_lib.file.utils.a.A(j, activity2)), (DialogInterface.OnClickListener) new bo3(activity2, j));
                            aVar2.f8573a.setPositiveButton(com.oplus.gallery.framework.datatmp.R$string.cloud_setting_remove_and_close_button, (DialogInterface.OnClickListener) new co3());
                            aVar2.l(com.oplus.gallery.basebiz.R$string.base_cancel, new q21(1));
                            aVar2.e = Integer.valueOf(R$style.Animation_COUI_Dialog_Alpha);
                            aVar2.e(false);
                            aVar2.c = new rn3();
                            aVar2.f8573a.setBlurBackgroundDrawable(false);
                            vnb vnb = new vnb(aVar2);
                            vnb.k();
                            do3.b = true;
                            vnb.i(-3, Integer.valueOf(COUIContextUtil.getAttrColor(activity2, R$attr.couiColorPrimaryText)));
                            vnb.i(-1, Integer.valueOf(COUIContextUtil.getAttrColor(activity2, R$attr.couiColorError)));
                        }
                    } else if (this.$showCloseConfirmDialog) {
                        Activity activity3 = this.$activity;
                        do3 do33 = do3.f3355a;
                        er4.a aVar3 = new er4.a(activity3);
                        int i2 = com.oplus.gallery.basebiz.R$string.common_close;
                        xn3 xn3 = new xn3();
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = aVar3.f8573a;
                        cOUIAlertDialogBuilder2.setPositiveButton(i2, (DialogInterface.OnClickListener) xn3);
                        cOUIAlertDialogBuilder2.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null);
                        cOUIAlertDialogBuilder2.setMessage(R$string.cloud_setting_auto_sync_close_dialog_msg);
                        aVar3.e(false);
                        aVar3.i(R$string.cloud_setting_auto_sync_close_dialog_title);
                        aVar3.a().k();
                    } else {
                        do3 do34 = do3.f3355a;
                        qkl.f9039a.getClass();
                        qkl.d(null, false);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Activity activity, boolean z, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$showCloseConfirmDialog = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.$activity, this.$showCloseConfirmDialog, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long longValue = ixb.p().getSecond().longValue();
                db1.a("setAppSettingAlbumSyncSwitch, size is ", longValue, "CloudPageHelper", null);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(longValue, this.$activity, this.$showCloseConfirmDialog, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void a(String str) {
        Object obj = new JSONObject(str).get("data");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jSONObject = (JSONObject) obj;
        String str2 = "";
        Context context = null;
        if (jSONObject.getBoolean("ocloudExplainShow")) {
            String string = jSONObject.getString("ocloudExplainDns");
            if (TextUtils.isEmpty(string) || (StringsKt__StringsJVMKt.equals(string, "null", true))) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                m(context2, "com.heytap.cloud.action.CLOUD_INSTRUCTION_PAGE");
            } else {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                m(context3, string);
            }
        } else {
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            m(context4, str2);
        }
        if (jSONObject.getBoolean("albumPcShow")) {
            String string2 = jSONObject.getString("albumPcDNS");
            if (TextUtils.isEmpty(string2) || (StringsKt__StringsJVMKt.equals(string2, "null", true))) {
                Context context5 = zt4.f13129a;
                if (context5 != null) {
                    context = context5;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                if (e01.b().a() != null) {
                    str2 = "https://cloud.heytap.com";
                }
                n(context, str2);
                return;
            }
            Context context6 = zt4.f13129a;
            if (context6 != null) {
                context = context6;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            n(context, string2);
            return;
        }
        Context context7 = zt4.f13129a;
        if (context7 != null) {
            context = context7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        n(context, str2);
    }

    public static final void b(boolean z, Activity activity, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0 function0, Function0 function02, Function0 function03) {
        mtb mtb;
        Context context;
        boolean z3 = false;
        if (!bq4.e("is_region_cn", false, 6)) {
            int i2 = b.f3357a[cloudSyncOpenEntrance.ordinal()];
            do3 do3 = f3355a;
            if (i2 == 1) {
                int i3 = R$string.cloudsync_open_loading_tips;
                mtb mtb2 = d;
                if (mtb2 == null) {
                    mtb.a aVar = new mtb.a((Context) activity, false);
                    aVar.k(i3);
                    aVar.e(false);
                    mtb mtb3 = new mtb(aVar, aVar.e);
                    mtb3.k();
                    d = mtb3;
                    COUIThemeOverlay instance = COUIThemeOverlay.getInstance();
                    mtb mtb4 = d;
                    Window window = null;
                    if (mtb4 != null) {
                        context = mtb4.d();
                    } else {
                        context = null;
                    }
                    instance.applyThemeOverlays(context);
                    mtb mtb5 = d;
                    if (mtb5 != null) {
                        window = mtb5.e();
                    }
                    ogj.g(window);
                } else {
                    if (mtb2.f()) {
                        z3 = true;
                    }
                    if (z3 && (mtb = d) != null) {
                        mtb.k();
                    }
                }
                do3.getClass();
                g(function02, activity, z, z2, function0, function03);
            } else if (i2 != 2) {
                l(activity, z, z2, function0);
            } else {
                do3.getClass();
                g(function02, activity, z, z2, function0, function03);
            }
        } else {
            l(activity, z, z2, function0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0162, code lost:
        if (r5 != null) goto L_0x0164;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0063, code lost:
        if (kotlin.text.StringsKt__StringsJVMKt.equals(com.heytap.nearx.cloudconfig.AreaHostServiceKt.OC, r9, true) != false) goto L_0x0065;
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x017b  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String c(android.content.Context r9) {
        /*
        // Method dump skipped, instructions count: 383
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.do3.c(android.content.Context):java.lang.String");
    }

    @JvmStatic
    public static final String d() {
        if (e01.b().a() != null) {
            return "https://ocloud-httpdns-cn.heytapmobi.com/httpdns/v1/get_ocloud_album_dns";
        }
        return "";
    }

    @JvmStatic
    public static final void e(Context context, Bundle bundle, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        qkl.f9039a.getClass();
        Context context2 = null;
        if (qkl.c()) {
            kg8.e("CloudPageHelper", "gotoCloudSyncSettings, jumpCloudSettings", null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("oplus.intent.action.GALLERY_CLOUD_SETTINGS");
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            intent.setPackage(context3.getPackageName());
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtras(bundle);
            if (z) {
                intent.setFlags(268435456);
            }
            if (csd.b(29)) {
                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                Intrinsics.checkNotNullExpressionValue(makeBasic, "makeBasic(...)");
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean((String) v28.f11074a.getValue(), true);
                bundle2.putBoolean((String) v28.f.getValue(), true);
                String str = (String) v28.c.getValue();
                Context context4 = zt4.f13129a;
                if (context4 != null) {
                    context2 = context4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                if (ResourceUtils.e(context2)) {
                    i2 = ((Number) v28.d.getValue()).intValue();
                } else {
                    i2 = ((Number) v28.e.getValue()).intValue();
                }
                bundle2.putInt(str, i2);
                Unit unit = Unit.INSTANCE;
                context.startActivity(intent, v28.c(makeBasic, bundle2));
                return;
            }
            context.startActivity(intent);
        } else if (z || !(context instanceof Activity)) {
            kg8.K("CloudPageHelper", "gotoCloudSyncSettings newTask=" + z + ", not support jumpCloudSettingsOld.", null);
        } else {
            Activity activity = (Activity) context;
            bt3.b(activity, new d(activity), 4);
        }
    }

    public static void f(Activity activity) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Result.Companion companion = Result.Companion;
            bt3.b(activity, new e(activity), 6);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("CloudPageHelper", "gotoSyncAlbumDirPage, failed! error=", r2);
        }
    }

    public static void g(Function0 function0, Activity activity, boolean z, boolean z2, Function0 function02, Function0 function03) {
        au3 d2 = au3.d();
        f fVar = new f(function03, activity);
        g gVar = new g(function03);
        h hVar = new h(function03, activity, z, z2, function02);
        d2.getClass();
        com.oplus.gallery.framework.abilities.ocloudsync.a.a().judgeOCloudState(new eu3(d2, function0, hVar, fVar, gVar));
    }

    @JvmStatic
    public static final boolean h(Activity activity, String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(335544320);
            try {
                Result.Companion companion = Result.Companion;
                activity.startActivity(intent);
                return true;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c2 = vp1.c(th);
                if (c2 != null) {
                    kg8.o("CloudPageHelper", "openWeb", c2);
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final void i(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!e8k.g()) {
            ICloudSyncProxyDM c2 = e01.c();
            CloudSyncChannelType cloudSyncChannelType = CloudSyncChannelType.OPLUS_CHANNEL;
            if (c2.q0(cloudSyncChannelType).Y0() || !e01.c().q0(cloudSyncChannelType).b1()) {
                qkl qkl = qkl.f9039a;
                i iVar = i.INSTANCE;
                qkl.getClass();
                qkl.d(iVar, false);
                return;
            }
            e01.c().q0(cloudSyncChannelType).o(activity, null, false);
        }
    }

    @JvmStatic
    public static final void j(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cloudSyncOpenEntrance, "entrance");
        kg8.i("CloudPageHelper", new j(z, cloudSyncOpenEntrance, z2), 2);
        bt3.a(activity, z, new k(function0), new l(activity, z, cloudSyncOpenEntrance, z2, function02, function0));
    }

    public static /* synthetic */ void k(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0 function0, int i2) {
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        if ((i2 & 32) != 0) {
            function0 = null;
        }
        j(activity, z, cloudSyncOpenEntrance, z2, null, function0);
    }

    @JvmStatic
    public static final void l(Activity activity, boolean z, boolean z2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!e8k.g()) {
            if (!z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new m(activity, z2, null), 2, null);
            } else if (!au3.d().g(true, true)) {
                qkl qkl = qkl.f9039a;
                ho3 ho3 = new ho3(function0);
                qkl.getClass();
                qkl.d(ho3, true);
            }
        }
    }

    @JvmStatic
    public static final void m(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            kg8.K("CloudPageHelper", "setCloudHelpUrl, url = null", null);
        }
        r8j.l(context, "pref_component", "cloud_help_url", str);
    }

    @JvmStatic
    public static final void n(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            c = str;
        } else {
            kg8.K("CloudPageHelper", "setCloudWebUrl, cloud url = null", null);
        }
        r8j.l(context, "pref_component", "cloud_web_url", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public static void o(boolean z) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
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
                yla.X6(z);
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

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        if (r0 == null) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void p(androidx.fragment.app.FragmentActivity r12, com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType r13, java.lang.String r14, java.lang.Integer r15, kotlin.jvm.functions.Function0 r16, int r17) {
        /*
            r2 = r12
            r0 = r17 & 4
            r1 = 0
            if (r0 == 0) goto L_0x0008
            r0 = r1
            goto L_0x0009
        L_0x0008:
            r0 = r14
        L_0x0009:
            r3 = r17 & 8
            if (r3 == 0) goto L_0x000f
            r4 = r1
            goto L_0x0010
        L_0x000f:
            r4 = r15
        L_0x0010:
            r3 = r17 & 16
            if (r3 == 0) goto L_0x0016
            r5 = r1
            goto L_0x0018
        L_0x0016:
            r5 = r16
        L_0x0018:
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.lang.String r1 = "fromType"
            r3 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            r1 = 500(0x1f4, float:7.0E-43)
            boolean r1 = com.oplus.aiunit.vision.e8k.h(r1)
            if (r1 == 0) goto L_0x002d
            goto L_0x0091
        L_0x002d:
            r1 = 0
            r6 = 6
            java.lang.String r7 = "is_region_cn"
            boolean r1 = com.oplus.aiunit.vision.bq4.e(r7, r1, r6)
            if (r1 != 0) goto L_0x003d
            java.lang.String r0 = "https://cloud.oppo.com/upgradespace.html"
            h(r12, r0)
            goto L_0x0091
        L_0x003d:
            if (r0 == 0) goto L_0x0059
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r6 = r13.getFrom()
            r1.append(r6)
            r6 = 95
            r1.append(r6)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            if (r0 != 0) goto L_0x005d
        L_0x0059:
            java.lang.String r0 = r13.getFrom()
        L_0x005d:
            r6 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "showStorageUpgradeDialog fromTrack："
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CloudPageHelper"
            r7 = 3
            com.oplus.aiunit.vision.kg8.b(r1, r7, r0)
            androidx.lifecycle.LifecycleCoroutineScope r7 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r12)
            r8 = 0
            r9 = 0
            com.oplus.aiunit.vision.oo3 r10 = new com.oplus.aiunit.vision.oo3
            r11 = 0
            r0 = r10
            r1 = r13
            r2 = r12
            r3 = r6
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 3
            r1 = 0
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            r16 = r0
            r17 = r1
            kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.do3.p(androidx.fragment.app.FragmentActivity, com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType, java.lang.String, java.lang.Integer, kotlin.jvm.functions.Function0, int):void");
    }
}
