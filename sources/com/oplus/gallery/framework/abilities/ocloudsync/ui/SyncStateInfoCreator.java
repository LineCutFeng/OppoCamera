package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.a31;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cc3;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.dob;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.es;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.hc3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ll5;
import com.oplus.aiunit.vision.lu7;
import com.oplus.aiunit.vision.n2n;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nfm;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.oob;
import com.oplus.aiunit.vision.pml;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qf3;
import com.oplus.aiunit.vision.qfm;
import com.oplus.aiunit.vision.qkl;
import com.oplus.aiunit.vision.smb;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.ubb;
import com.oplus.aiunit.vision.uo4;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.cloudsync.SyncType;
import com.oplus.gallery.framework.abilities.ocloudsync.R$plurals;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.account.acverify.AcVerifyEnvironment;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.framework.datatmp.R$drawable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SyncStateInfoCreator.kt */
@SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1436:1\n29#2:1437\n29#2:1448\n29#2:1450\n81#3:1438\n81#3:1449\n81#3:1451\n17#4,6:1439\n1#5:1445\n37#6,2:1446\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator\n*L\n221#1:1437\n402#1:1448\n475#1:1450\n221#1:1438\n402#1:1449\n475#1:1451\n340#1:1439,6\n357#1:1446,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SyncStateInfoCreator {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14218a = fo7.e("debug.gallery.cloud.count");
    public static final boolean b = fo7.h("debug.gallery.cloud.download_origin", false);
    public static final Lazy c = LazyKt.lazy(c0.INSTANCE);
    public static final Lazy d = LazyKt.lazy(b0.INSTANCE);

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static abstract class SyncStateInfoBroadcastPendingAction extends SyncStateInfo.b {
        public final Context c;
        public final String d = toString();
        public final Lazy e = LazyKt.lazy(new b(this));
        public final SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1 f = new SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1(this);
        public final Lazy<Boolean> g = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new a(this));

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ SyncStateInfoBroadcastPendingAction this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SyncStateInfoBroadcastPendingAction syncStateInfoBroadcastPendingAction) {
                super(0);
                this.this$0 = syncStateInfoBroadcastPendingAction;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                nf2 nf2 = nf2.f7573a;
                Context applicationContext = this.this$0.c.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1 syncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1 = this.this$0.f;
                IntentFilter intentFilter = new IntentFilter("com.oplus.gallery.cloudsync.sync_state_info_pending_action");
                nf2.getClass();
                nf2.f(applicationContext, syncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1, intentFilter, "com.oppo.gallery3d.self.component.safe.permission");
                this.this$0.getClass();
                return Boolean.TRUE;
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Handler> {
            final /* synthetic */ SyncStateInfoBroadcastPendingAction this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(SyncStateInfoBroadcastPendingAction syncStateInfoBroadcastPendingAction) {
                super(0);
                this.this$0 = syncStateInfoBroadcastPendingAction;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                HandlerThread handlerThread = new HandlerThread("workThread_" + this.this$0.d);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public SyncStateInfoBroadcastPendingAction(Context context, String str) {
            super(str);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "text");
            this.c = context;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1436:1\n1855#2,2:1437\n1855#2,2:1439\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo\n*L\n1062#1:1437,2\n1088#1:1439,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends SyncStateInfo {
        public final CloudConfigResponseData.ConfigData g;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.HIGH;
        public final int i = R$drawable.icon_cloud;
        public final boolean j = true;
        public final Lazy k = LazyKt.lazy(new b(this));
        public final Lazy l = LazyKt.lazy(new d(this));

        /* compiled from: SyncStateInfoCreator.kt */
        @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$1$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1436:1\n29#2:1437\n81#3:1438\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$1$1$1\n*L\n1067#1:1437\n1067#1:1438\n*E\n"})
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0807a extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudConfigResponseData.ConfigData.a $buttonInfo;
            final /* synthetic */ a $this_run;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0807a(CloudConfigResponseData.ConfigData.a aVar, a aVar2) {
                super(0);
                this.$buttonInfo = aVar;
                this.$this_run = aVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                yla yla = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : th);
                if (yla != null) {
                    try {
                        ((pml) this.$this_run.l.getValue()).b();
                        yla.E3();
                        yla.p3(true);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                SyncStateInfoCreator.f(this.$buttonInfo.b(), this.$this_run.g.b(), this.$this_run.g.g(), true);
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0808a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f14220a;

                static {
                    int[] iArr = new int[CloudConfigResponseData.ConfigData.RemindCategory.values().length];
                    try {
                        iArr[CloudConfigResponseData.ConfigData.RemindCategory.SWITCH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CloudConfigResponseData.ConfigData.RemindCategory.PAY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f14220a = iArr;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                int i = C0808a.f14220a[this.this$0.g.d().ordinal()];
                if (i == 1) {
                    return "key_ignore_time_for_sw_new";
                }
                if (i == 2) {
                    return "key_ignore_time_for_pay_new";
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$onCreateActions$1$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1436:1\n29#2:1437\n81#3:1438\n1#4:1439\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$onCreateActions$1$1$1\n*L\n1105#1:1437\n1105#1:1438\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class c extends y {
            public final /* synthetic */ CloudConfigResponseData.ConfigData.a g;
            public final /* synthetic */ a h;

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0809a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f14221a;

                static {
                    int[] iArr = new int[CloudConfigResponseData.ConfigData.LinkType.values().length];
                    try {
                        iArr[CloudConfigResponseData.ConfigData.LinkType.NATIVE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f14221a = iArr;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudConfigInfo.performAction, " + this.$context + " is not AppCompatActivity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$a$c$c  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0810c extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0810c(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudConfigInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$onCreateActions$1$1$1$performAction$2$3\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1436:1\n29#2:1437\n81#3:1438\n1#4:1439\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$CloudConfigInfo$onCreateActions$1$1$1$performAction$2$3\n*L\n1112#1:1437\n1112#1:1438\n*E\n"})
            /* loaded from: classes9.dex */
            public static final class d extends Lambda implements Function0<Unit> {
                public static final d INSTANCE = new d();

                public d() {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    Context context = zt4.f13129a;
                    th = 0;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = th;
                    }
                    Context applicationContext = context.getApplicationContext();
                    GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                    yla yla = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : th);
                    if (yla != null) {
                        try {
                            yla.p3(true);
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
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class e extends Lambda implements Function0<String> {
                final /* synthetic */ CloudConfigResponseData.ConfigData.a $buttonInfo;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public e(CloudConfigResponseData.ConfigData.a aVar) {
                    super(0);
                    this.$buttonInfo = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudConfigInfo.performAction, the linkType: " + this.$buttonInfo.d().b() + " not support";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(Context context, CloudConfigResponseData.ConfigData.a aVar, a aVar2, String str) {
                super(context, str);
                this.g = aVar;
                this.h = aVar2;
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof AppCompatActivity)) {
                    kg8.H("SyncStateInfoCreator", 3, new b(context));
                } else {
                    SyncStateInfoCreator.b().post(new oob(1, context, this.g, this.h, this));
                }
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<pml> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final pml invoke() {
                return new pml((String) this.this$0.k.getValue());
            }
        }

        public a(CloudConfigResponseData.ConfigData configData) {
            Intrinsics.checkNotNullParameter(configData, "cloudConfig");
            this.g = configData;
            for (CloudConfigResponseData.ConfigData.a aVar : configData.a()) {
                if (aVar.d().b() == CloudConfigResponseData.ConfigData.LinkType.NATIVE && aVar.a() == CloudConfigResponseData.ButtonAction.IGNORE) {
                    this.d = new C0807a(aVar, this);
                    this.e = aVar.b();
                    return;
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean d() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            CloudConfigResponseData.ConfigData configData = this.g;
            SyncStateInfoCreator.h(context, this.f13551a, configData.g(), true, configData.e());
            ArrayList arrayList = new ArrayList();
            for (CloudConfigResponseData.ConfigData.a aVar : configData.a()) {
                if (aVar.a() != CloudConfigResponseData.ButtonAction.IGNORE) {
                    arrayList.add(new c(context, aVar, this, aVar.b()));
                }
            }
            return arrayList;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.g.b();
        }

        public final boolean h() {
            return ((pml) this.l.getValue()).c();
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends d {
        public final int h;
        public final int i;
        public final int j = R$drawable.icon_upload;
        public final boolean k = true;

        public a0(int i, int i2) {
            this.h = i;
            this.i = i2;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean e() {
            return this.k;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = SyncStateInfoCreator.f14218a;
            return SyncStateInfoCreator.a(context, this.h, this.i, R$string.cloudsync_upload_image_and_video, R$string.cloudsync_upload_image_or_video);
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends SyncStateInfo {
        public final int g = R$drawable.icon_cloud;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.HIGH;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends y {
            public final /* synthetic */ b g;

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0811a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0811a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudServiceDisabledInfo.performAction, " + this.$context + " is not activity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0812b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0812b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudServiceDisabledInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, b bVar, String str) {
                super(context, str);
                this.g = bVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof Activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new C0811a(context));
                    return;
                }
                SyncStateInfoCreator.b().post(new ct(context, 7));
                SyncStateInfoCreator.f(this.f13552a, this.g.f13551a, null, false);
            }
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, this.f13551a, null, false, -10);
            return CollectionsKt.listOf(new a(context, this, context.getString(R$string.cloudsync_sync_state_enable_cloud_service)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_state_cloud_service_disabled);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<Boolean> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends SyncStateInfo {
        public final /* synthetic */ pml g = new pml("cloud_sync_closed_info_ignore_time");
        public final int h = R$drawable.icon_cloud;
        public final boolean i = true;
        public final SyncStateInfo.Importance j = SyncStateInfo.Importance.LOW;
        public final a k = new a(this);

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.G(3, "SyncStateInfoCreator", "CloudSyncClosedInfo ignore by user");
                this.this$0.g.b();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String string = context.getString(com.oplus.gallery.basebiz.R$string.base_cloud_sync_state_ignore);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SyncStateInfoCreator.f(string, this.this$0.f13551a, null, false);
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends y {
            public final /* synthetic */ c g;

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudSyncClosedInfo.performAction, " + this.$context + " is not activity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$c$b$b  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0813b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0813b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "CloudSyncClosedInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$c$b$c  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0814c extends Lambda implements Function0<Unit> {
                public static final C0814c INSTANCE = new C0814c();

                public C0814c() {
                    super(0);
                }

                /* access modifiers changed from: private */
                public static final void invoke$lambda$0() {
                    kim.g(R$string.cloudsync_switch_open_toast);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    SyncStateInfoCreator.b().post(new a31(1));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, c cVar, String str) {
                super(context, str);
                this.g = cVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof Activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new a(context));
                } else {
                    SyncStateInfoCreator.b().post(new qf3(1, context, this, this.g));
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final Function0<Unit> b() {
            return this.k;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean d() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, this.f13551a, null, false, -20);
            return CollectionsKt.listOf(new b(context, this, context.getString(R$string.cloudsync_sync_state_init_hyperlink)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_state_init);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final boolean h() {
            return this.g.c();
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<Handler> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static abstract class d extends SyncStateInfo {
        public final SyncStateInfo.Importance g = SyncStateInfo.Importance.LOW;

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.g;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends com.oplus.gallery.business_lib.cloudsync.a {
        public final SyncStateInfo.Importance i = SyncStateInfo.Importance.LOW;

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_state_data_cold_standby);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends d {
        public final int h;
        public final int i;
        public final int j = R$drawable.icon_download;
        public final boolean k = true;

        public f(int i, int i2) {
            this.h = i;
            this.i = i2;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean e() {
            return this.k;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = SyncStateInfoCreator.f14218a;
            return SyncStateInfoCreator.a(context, this.h, this.i, R$string.cloudsync_donwload_compressed_image_and_video, R$string.cloudsync_donwload_compressed_image_or_video);
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends d {
        public final int h;
        public final int i;
        public final int j = R$drawable.icon_download;
        public final boolean k = true;

        public g(int i, int i2) {
            this.h = i;
            this.i = i2;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean e() {
            return this.k;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = SyncStateInfoCreator.f14218a;
            return SyncStateInfoCreator.a(context, this.h, this.i, R$string.cloudsync_donwload_original_image_and_video, R$string.cloudsync_donwload_original_image_or_video);
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends SyncStateInfo {
        public final int g = R$drawable.icon_download;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.HIGH;

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getResources().getString(R$string.cloudsync_heat_and_power_consumption_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends SyncStateInfo {
        public final int g = R$drawable.icon_sync_finish;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.LOW;

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            long j = com.oplus.gallery.framework.abilities.ocloudsync.a.a().getLastSyncTime().lastSyncTime;
            if (j <= 0) {
                String string = context.getString(R$string.cloud_sync_setting_finish_just_now);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (currentTimeMillis < 0) {
                kg8.u("SyncStateInfoCreator", null, j.INSTANCE, 2);
                String string2 = context.getString(R$string.cloud_sync_setting_finish_just_now);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            long j2 = currentTimeMillis / 1000;
            if (j2 > 86400) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = context.getString(R$string.cloud_sync_setting_finish_day, dob.a(new Object[]{Integer.valueOf((int) (j2 / 86400))}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)"));
            } else if (j2 > 3600) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                str = context.getString(R$string.cloud_sync_setting_finish_hour, dob.a(new Object[]{Integer.valueOf((int) (j2 / 3600))}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)"));
            } else if (j2 > 60) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                str = context.getString(R$string.cloud_sync_setting_finish_min, dob.a(new Object[]{Integer.valueOf((int) (j2 / 60))}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)"));
            } else {
                str = context.getString(R$string.cloud_sync_setting_finish_just_now);
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends com.oplus.gallery.business_lib.cloudsync.a {
        public final int i = R$drawable.icon_high_battery_consume;
        public final SyncStateInfo.Importance j = SyncStateInfo.Importance.LOW;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends SyncStateInfoBroadcastPendingAction {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                h.c.a().k();
            }
        }

        public j(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloud_sync_setting_go_on)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            if (ps7.p()) {
                str = context.getString(R$string.cloudsync_pause_sync_tablet_high_temperature);
            } else {
                str = context.getString(R$string.cloudsync_pause_sync_phone_high_temperature);
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class l extends com.oplus.gallery.business_lib.cloudsync.a {
        public final int i = R$drawable.icon_save_power;
        public final SyncStateInfo.Importance j = SyncStateInfo.Importance.LOW;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends SyncStateInfoBroadcastPendingAction {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                h.c.a().k();
            }
        }

        public l(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloud_sync_setting_go_on)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_pause_sync_save_power);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class m extends com.oplus.gallery.business_lib.cloudsync.a {
        public final SyncType i;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14222a;

            static {
                int[] iArr = new int[SyncType.values().length];
                try {
                    iArr[SyncType.METADATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SyncType.DOWNLOAD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SyncType.DOWNLOAD_ORIGIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SyncType.UPLOAD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14222a = iArr;
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends y {

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "MobileDataLimitInfo.performAction, " + this.$context + " is not activity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$m$b$b  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0817b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0817b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "MobileDataLimitInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function0<Unit> {
                public static final c INSTANCE = new c();

                public c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    qkl.f9039a.getClass();
                    qkl.f(null, true);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof Activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new a(context));
                } else {
                    SyncStateInfoCreator.b().post(new cc3(context, 1));
                }
            }
        }

        public m(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.i = syncType;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new b(context, context.getString(R$string.cloud_sync_setting_go_on)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            int i = a.f14222a[this.i.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                str = context.getString(R$string.cloudsync_pause_sync_not_wifi);
            } else if (i == 4) {
                str = context.getString(R$string.cloudsync_pause_sync_not_wifi);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class n extends com.oplus.gallery.business_lib.cloudsync.a {
        public final int i;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends y {
            public final /* synthetic */ n g;

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$n$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0818a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0818a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "NoCloudSpaceInfo.performAction, " + this.$context + " is not AppCompatActivity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "NoCloudSpaceInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, n nVar, String str) {
                super(context, str);
                this.g = nVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof AppCompatActivity)) {
                    kg8.H("SyncStateInfoCreator", 3, new C0818a(context));
                } else {
                    SyncStateInfoCreator.b().post(new hc3(1, context, this, this.g));
                }
            }
        }

        public n(SyncType syncType, int i) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.i = i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, this.f13551a, null, false, -40);
            return CollectionsKt.listOf(new a(context, this, context.getString(R$string.cloudsync_sync_state_upload_hint_full_hyperlink)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources = context.getResources();
            int i = R$plurals.cloudsync_sync_state_upload_hint_full_mix_v2;
            int i2 = this.i;
            String quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            return quantityString;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class o extends com.oplus.gallery.business_lib.cloudsync.a {
        public final SyncType i;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14223a;

            static {
                int[] iArr = new int[SyncType.values().length];
                try {
                    iArr[SyncType.METADATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SyncType.DOWNLOAD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SyncType.DOWNLOAD_ORIGIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14223a = iArr;
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends SyncStateInfo.b {
            public final /* synthetic */ o c;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(o oVar, String str) {
                super(str);
                this.c = oVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                SyncStateInfoCreator.b().post(new lu7(context, 3));
                SyncStateInfoCreator.f(this.f13552a, this.c.f13551a, null, false);
            }
        }

        public o(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.i = syncType;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, this.f13551a, null, false, -50);
            return CollectionsKt.listOf(new b(this, context.getString(R$string.cloud_sync_setting_clear)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            int i = a.f14223a[this.i.ordinal()];
            if (i == 1) {
                str = context.getString(R$string.cloudsync_pause_sync_no_space);
            } else if (i == 2) {
                str = context.getString(R$string.cloudsync_pause_sync_no_space);
            } else if (i != 3) {
                str = "";
            } else {
                str = context.getString(R$string.cloudsync_pause_sync_no_space);
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class p extends com.oplus.gallery.business_lib.cloudsync.a {
        public static final /* synthetic */ int n = 0;
        public final SyncType i;
        public final /* synthetic */ pml j = new pml("no_local_space_info_with_guide_ignore_time");
        public final Lazy k = LazyKt.lazy(new d(this));
        public final boolean l = true;
        public final b m = new b(this);

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14224a;

            static {
                int[] iArr = new int[SyncType.values().length];
                try {
                    iArr[SyncType.METADATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SyncType.DOWNLOAD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SyncType.DOWNLOAD_ORIGIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14224a = iArr;
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ p this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(p pVar) {
                super(0);
                this.this$0 = pVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.j.b();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String string = context.getString(com.oplus.gallery.basebiz.R$string.base_cloud_sync_state_ignore);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SyncStateInfoCreator.f(string, (String) this.this$0.k.getValue(), null, false);
                kg8.b("SyncStateInfoCreator", 3, "NoLocalSpaceInfoWithGuide ignore by user");
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class c extends SyncStateInfo.b {
            public final /* synthetic */ p c;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(p pVar, String str) {
                super(str);
                this.c = pVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                SyncStateInfoCreator.b().post(new n2n(2, this, this.c));
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ p this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(p pVar) {
                super(0);
                this.this$0 = pVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder(), this.this$0.f13551a, " Guide");
            }
        }

        public p(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.i = syncType;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final Function0<Unit> b() {
            return this.m;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean d() {
            return this.l;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, (String) this.k.getValue(), null, false, -60);
            return CollectionsKt.listOf(new c(this, context.getString(R$string.cloudsync_sync_open)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = a.f14224a[this.i.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                return "";
            }
            String string = context.getString(R$string.cloudsync_pause_open_optimise_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final boolean h() {
            return this.j.c();
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class q extends com.oplus.gallery.business_lib.cloudsync.a {
        public final SyncType i;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14225a;

            static {
                int[] iArr = new int[SyncType.values().length];
                try {
                    iArr[SyncType.METADATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SyncType.DOWNLOAD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SyncType.DOWNLOAD_ORIGIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SyncType.UPLOAD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14225a = iArr;
            }
        }

        public q(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.i = syncType;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean a2 = au3.d().a();
            SyncType syncType = this.i;
            if (a2) {
                int i = a.f14225a[syncType.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    str = context.getString(R$string.cloudsync_pause_sync_not_network);
                } else if (i == 4) {
                    str = context.getString(R$string.cloudsync_pause_sync_not_network);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                Intrinsics.checkNotNull(str);
            } else {
                int i2 = a.f14225a[syncType.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    str = context.getString(R$string.cloudsync_pause_sync_not_wifi);
                } else if (i2 == 4) {
                    str = context.getString(R$string.cloudsync_pause_sync_not_wifi);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                Intrinsics.checkNotNull(str);
            }
            return str;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class r extends com.oplus.gallery.business_lib.cloudsync.a {

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends y {

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$r$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0819a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0819a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "NoNetworkPermissionInfo.performAction, " + this.$context + " is not activity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "NoNetworkPermissionInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function0<Unit> {
                public static final c INSTANCE = new c();

                public c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                    h.c.a().l(0);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof Activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new C0819a(context));
                } else {
                    SyncStateInfoCreator.b().post(new uo4(context, 3));
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloudsync_sync_state_init_hyperlink)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_state_no_network_permission);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class s extends com.oplus.gallery.business_lib.cloudsync.a {
        public final int i = R$drawable.icon_save_power;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends SyncStateInfoBroadcastPendingAction {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                h.c.a().k();
            }
        }

        public s(SyncType syncType) {
            Intrinsics.checkNotNullParameter(syncType, "syncType");
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloud_sync_setting_go_on)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloud_sync_setting_pause_legacy_power);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class t extends com.oplus.gallery.business_lib.cloudsync.a {
        public final boolean i = true;
        public final SyncStateInfo.Importance j = SyncStateInfo.Importance.LOW;

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends SyncStateInfoBroadcastPendingAction {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.gallery.framework.abilities.ocloudsync.a.a().setForceSyncMark(true);
                com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                h.c.a().l(0);
            }
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean d() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloud_sync_setting_go_on)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_request_too_frequent_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class u extends com.oplus.gallery.business_lib.cloudsync.a {
        public final SyncStateInfo.Importance i = SyncStateInfo.Importance.LOW;

        @Override // com.oplus.gallery.business_lib.cloudsync.a, com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_state_service_exception_v2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class v extends com.oplus.gallery.business_lib.cloudsync.a {
        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_pause_sync_service_offline);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class w extends com.oplus.gallery.business_lib.cloudsync.a {
        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloud_sync_setting_pause_super_power);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$SyncAlbumDirGuideInfo\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1436:1\n29#2:1437\n81#3:1438\n*S KotlinDebug\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$SyncAlbumDirGuideInfo\n*L\n606#1:1437\n606#1:1438\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class x extends SyncStateInfo {
        public final int g = R$drawable.icon_cloud;
        public final boolean h = true;
        public final SyncStateInfo.Importance i = SyncStateInfo.Importance.HIGH;
        public final a j = new a(this);

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ x this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(x xVar) {
                super(0);
                this.this$0 = xVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.b("SyncStateInfoCreator", 3, "SyncAlbumDirGuideInfo, ignore");
                x xVar = this.this$0;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                x.h(context, xVar);
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                String string = context2.getString(com.oplus.gallery.basebiz.R$string.base_cloud_sync_state_ignore);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SyncStateInfoCreator.f(string, this.this$0.f13551a, null, false);
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends y {
            public final /* synthetic */ x g;

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "SyncAlbumDirGuideInfo.performAction, " + this.$context + " is not activity";
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$x$b$b  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0820b extends Lambda implements Function0<String> {
                final /* synthetic */ Context $context;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0820b(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "SyncAlbumDirGuideInfo.performAction, activity is invalid, " + this.$context;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, x xVar, String str) {
                super(context, str);
                this.g = xVar;
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!e8k.g()) {
                    if (!(context instanceof Activity)) {
                        kg8.H("SyncStateInfoCreator", 3, new a(context));
                        return;
                    }
                    Handler b = SyncStateInfoCreator.b();
                    x xVar = this.g;
                    b.post(new ll5(3, context, xVar));
                    SyncStateInfoCreator.f(this.f13552a, xVar.f13551a, null, false);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v7 */
        public static final void h(Context context, x xVar) {
            GalleryApplication galleryApplication;
            Object obj;
            xVar.getClass();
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
                    yla.I2();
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

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final Function0<Unit> b() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean d() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SyncStateInfoCreator.h(context, this.f13551a, null, false, -30);
            return CollectionsKt.listOf(new b(context, this, context.getString(R$string.cloudsync_sync_go_to_setting)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_sync_album_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static abstract class y extends SyncStateInfo.b {
        public final String c = toString();
        public final Lazy d = LazyKt.lazy(new c(this));
        public final a e = new a(this);
        public final Lazy<Boolean> f = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new b(this));

        /* compiled from: SyncStateInfoCreator.kt */
        @SourceDebugExtension({"SMAP\nSyncStateInfoCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStateInfoCreator.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$SyncStateInfoActivityPendingAction$lifecycleListenerAdapter$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1436:1\n1#2:1437\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a extends smb {

            /* renamed from: a  reason: collision with root package name */
            public String f14226a;
            public final /* synthetic */ y b;

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$y$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0821a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $matchIdentifier;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0821a(boolean z) {
                    super(0);
                    this.$matchIdentifier = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "SyncStateInfoActivityPendingAction, MainActivity.onResumed matchIdentifier: " + this.$matchIdentifier;
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "SyncStateInfoActivityPendingAction, MainActivity.onResumed activity is invalid";
                }
            }

            public a(y yVar) {
                this.b = yVar;
            }

            @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
            public final void c(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intent intent = activity.getIntent();
                if (intent != null && Intrinsics.areEqual(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.APP_GALLERY")) {
                    y yVar = this.b;
                    boolean areEqual = Intrinsics.areEqual(yVar.c, intent.getStringExtra("action_identifier_key"));
                    kg8.c("SyncStateInfoCreator", 3, new C0821a(areEqual));
                    if (areEqual) {
                        intent.removeExtra("action_identifier_key");
                        this.f14226a = activity.toString();
                        Lazy lazy = yVar.d;
                        ((Handler) lazy.getValue()).removeCallbacksAndMessages(null);
                        ((Handler) lazy.getValue()).post(new ubb(2, activity, yVar));
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
            public final void d(Activity activity, Bundle bundle) {
                Intent intent;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (bundle != null && (intent = activity.getIntent()) != null && Intrinsics.areEqual(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.APP_GALLERY") && Intrinsics.areEqual(this.b.c, intent.getStringExtra("action_identifier_key"))) {
                    intent.removeExtra("action_identifier_key");
                }
            }

            @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
            public final void e(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(activity, "activity");
                String str = this.f14226a;
                if (str != null) {
                    if (!Intrinsics.areEqual(str, activity.toString())) {
                        str = null;
                    }
                    if (str != null) {
                        ((Handler) this.b.d.getValue()).removeCallbacksAndMessages(null);
                        this.f14226a = null;
                    }
                }
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            final /* synthetic */ y this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(y yVar) {
                super(0);
                this.this$0 = yVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                nt ntVar = nt.f7752a;
                nt.a(this.this$0.e);
                this.this$0.getClass();
                return Boolean.TRUE;
            }
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Handler> {
            final /* synthetic */ y this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(y yVar) {
                super(0);
                this.this$0 = yVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                HandlerThread handlerThread = new HandlerThread("workThread_" + this.this$0.c);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(Context context, String str) {
            super(str);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "text");
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class z extends SyncStateInfo {
        public final int g = R$drawable.icon_cloud_loading;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.LOW;
        public final boolean i = true;

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final boolean e() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (au3.d().e() < SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US || (tr3.c(context) && tr3.b(context))) {
                String string = context.getResources().getString(R$string.cloudsync_syncing);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return context.getResources().getString(R$string.cloudsync_syncing) + context.getResources().getString(R$string.cloudsync_consumption_tips);
        }
    }

    public static final String a(Context context, int i2, int i3, int i4, int i5) {
        String str;
        boolean z2;
        String str2 = "";
        if (i2 > 0) {
            str = context.getResources().getQuantityString(R$plurals.cloudsync_image_count, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(str, "getQuantityString(...)");
        } else {
            str = str2;
        }
        if (i3 > 0) {
            str2 = context.getResources().getQuantityString(R$plurals.cloudsync_video_count, i3, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(str2, "getQuantityString(...)");
        }
        boolean z3 = true;
        if (str.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (str2.length() <= 0) {
                z3 = false;
            }
            if (z3) {
                String string = context.getResources().getString(i4, str, str2);
                Intrinsics.checkNotNull(string);
                return string;
            }
        }
        String string2 = context.getResources().getString(i5, eq.a(str, str2));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static final Handler b() {
        return (Handler) c.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:97:0x018d, code lost:
        continue;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x018d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01ba  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator.a c() {
        /*
        // Method dump skipped, instructions count: 486
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator.c():com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$a");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0072, code lost:
        if (r6 == 1) goto L_0x0076;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.business_lib.cloudsync.SyncStateInfo d(com.oplus.gallery.business_lib.cloudsync.SyncType r5, int r6, int r7, int r8) {
        /*
        // Method dump skipped, instructions count: 293
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator.d(com.oplus.gallery.business_lib.cloudsync.SyncType, int, int, int):com.oplus.gallery.business_lib.cloudsync.SyncStateInfo");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x006d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:260:0x04ab */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x01ec, code lost:
        if (r11 == false) goto L_0x01f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x03c5, code lost:
        if (r14.getCount() > 0) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x03cb, code lost:
        if (r14.moveToNext() == false) goto L_0x03fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x03cd, code lost:
        r0 = com.oplus.aiunit.vision.nll.b(r14.getString(0)).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x03de, code lost:
        if (r0.hasNext() == false) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x03e0, code lost:
        r8 = r0.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x03ea, code lost:
        if (android.text.TextUtils.isEmpty(r8) != false) goto L_0x03da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x03ec, code lost:
        r13.add(r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x046e  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x0479  */
    @kotlin.jvm.JvmStatic
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.business_lib.cloudsync.SyncStateInfo e(android.content.Context r27, int r28, boolean r29) {
        /*
        // Method dump skipped, instructions count: 1238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator.e(android.content.Context, int, boolean):com.oplus.gallery.business_lib.cloudsync.SyncStateInfo");
    }

    @JvmStatic
    public static final void f(String str, String str2, String str3, boolean z2) {
        ynm.c(kom.b, "2006001004", "2006001", null, false, new qfm(str, Boolean.valueOf(AccountManager.f14172a.e()), Boolean.valueOf(z2), str2, str3), 12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v10 */
    @JvmStatic
    public static final void h(Context context, String str, String str2, boolean z2, int i2) {
        GalleryApplication galleryApplication;
        Object obj;
        if (i2 != bq4.f("key_cloud_config_id_exposed", 0)) {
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
                    yla.D0(i2);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
            ynm.c(kom.b, "2006001010", "2006001", null, false, new nfm(Boolean.valueOf(AccountManager.f14172a.e()), Boolean.valueOf(z2), str, str2), 12);
        }
    }

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class k extends SyncStateInfo {
        public final int g = R$drawable.icon_cloud;
        public final SyncStateInfo.Importance h = SyncStateInfo.Importance.HIGH;

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final int a() {
            return this.g;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final SyncStateInfo.Importance c() {
            return this.h;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final List<SyncStateInfo.b> f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf(new a(context, context.getString(R$string.cloudsync_login)));
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo
        public final String g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R$string.cloudsync_fail_tip_login);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* compiled from: SyncStateInfoCreator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends y {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str) {
                super(context, str);
                Intrinsics.checkNotNull(str);
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.SyncStateInfo.b
            public final void a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                AccountManager accountManager = AccountManager.f14172a;
                AccountManager.b d = AccountManager.d();
                d.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Object obj = new Object();
                IAcAccountClient client = AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId());
                if (client != null) {
                    client.refreshToken(new com.oplus.gallery.framework.abilities.ocloudsync.account.f(d, obj, objectRef));
                }
                synchronized (obj) {
                    obj.wait(SDKConfig.CWR_TIME);
                    Unit unit = Unit.INSTANCE;
                }
                if (((String) objectRef.element) == null) {
                    AccountManager.f(C0815a.INSTANCE);
                }
            }

            /* compiled from: SyncStateInfoCreator.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$k$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0815a extends Lambda implements Function1<AccountManager.a, Unit> {
                public static final C0815a INSTANCE = new C0815a();

                /* compiled from: SyncStateInfoCreator.kt */
                /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$k$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes9.dex */
                public static final class C0816a extends Lambda implements Function0<Unit> {
                    public static final C0816a INSTANCE = new C0816a();

                    public C0816a() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        kg8.e("SyncStateInfoCreator", "LoginInfo.performAction login success", null);
                        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
                        h.c.a().l(0);
                    }
                }

                public C0815a() {
                    super(1);
                }

                public final void invoke(AccountManager.a aVar) {
                    Activity activity = null;
                    if (aVar != null && aVar.f14174a) {
                        C0816a aVar2 = C0816a.INSTANCE;
                        Intrinsics.checkNotNullParameter(aVar2, Constants.METHOD_CALLBACK);
                        nt ntVar = nt.f7752a;
                        WeakReference weakReference = (WeakReference) CollectionsKt.lastOrNull((List<? extends Object>) nt.b());
                        if (weakReference != null) {
                            activity = (Activity) weakReference.get();
                        }
                        if (activity == null) {
                            kg8.G(3, "AcVerifyHelper", "acVerify : Activity is null!");
                        } else {
                            es.a(activity, true, aVar2);
                        }
                    } else {
                        kg8.o("SyncStateInfoCreator", "LoginInfo.performAction login fail, accountInfo:" + aVar, null);
                    }
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AccountManager.a aVar) {
                    invoke(aVar);
                    return Unit.INSTANCE;
                }
            }
        }
    }
}
