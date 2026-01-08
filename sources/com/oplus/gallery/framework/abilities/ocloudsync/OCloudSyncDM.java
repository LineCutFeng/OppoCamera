package com.oplus.gallery.framework.abilities.ocloudsync;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.session.SessionToken;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.JsonObject;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.config.CloudRepeatFileConfig;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.cloudswitch.compat.CloudKitSwitchCompatUtil;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.heytap.cloudkit.libsync.service.CloudSpaceInfo;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.ao3;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bt3;
import com.oplus.aiunit.vision.cg3;
import com.oplus.aiunit.vision.cu3;
import com.oplus.aiunit.vision.dhm;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.do3;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.dy0;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.es;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.f6k;
import com.oplus.aiunit.vision.f9e;
import com.oplus.aiunit.vision.fo3;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.hae;
import com.oplus.aiunit.vision.hn3;
import com.oplus.aiunit.vision.ht8;
import com.oplus.aiunit.vision.hu2;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.io1;
import com.oplus.aiunit.vision.iw4;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.jo1;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.js3;
import com.oplus.aiunit.vision.ju3;
import com.oplus.aiunit.vision.jwe;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ku3;
import com.oplus.aiunit.vision.kz9;
import com.oplus.aiunit.vision.lz9;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.md8;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.mz9;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nl3;
import com.oplus.aiunit.vision.ns5;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.nu3;
import com.oplus.aiunit.vision.nu7;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.nz9;
import com.oplus.aiunit.vision.oe3;
import com.oplus.aiunit.vision.oll;
import com.oplus.aiunit.vision.ovk;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.oz9;
import com.oplus.aiunit.vision.ppj;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.pvk;
import com.oplus.aiunit.vision.pw1;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qkl;
import com.oplus.aiunit.vision.qu7;
import com.oplus.aiunit.vision.qub;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.qvk;
import com.oplus.aiunit.vision.qxi;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.qzb;
import com.oplus.aiunit.vision.r21;
import com.oplus.aiunit.vision.r6a;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rkl;
import com.oplus.aiunit.vision.rml;
import com.oplus.aiunit.vision.rs5;
import com.oplus.aiunit.vision.rvk;
import com.oplus.aiunit.vision.sn3;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tkl;
import com.oplus.aiunit.vision.tn3;
import com.oplus.aiunit.vision.tq3;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.ujc;
import com.oplus.aiunit.vision.und;
import com.oplus.aiunit.vision.us5;
import com.oplus.aiunit.vision.ut1;
import com.oplus.aiunit.vision.vd3;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vn3;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.vs3;
import com.oplus.aiunit.vision.vzb;
import com.oplus.aiunit.vision.w92;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wt5;
import com.oplus.aiunit.vision.x63;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.xnd;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yn3;
import com.oplus.aiunit.vision.ynd;
import com.oplus.aiunit.vision.yt8;
import com.oplus.aiunit.vision.z51;
import com.oplus.aiunit.vision.z53;
import com.oplus.aiunit.vision.zn3;
import com.oplus.aiunit.vision.zt4;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.api.IPushDM;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.foundation.util.R$array;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.framework.abilities.ocloudsync.CloudKitEnvironment;
import com.oplus.gallery.framework.abilities.ocloudsync.CloudSyncTriggerReceiver;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.log.Logger;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.support.appcompat.R$attr;
import com.support.dialog.R$style;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: OCloudSyncDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncDM;", "Lcom/oplus/gallery/business_lib/api/ICloudSyncDM;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OCloudSyncDM implements ICloudSyncDM {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14169a;
    public final Lazy b;
    public final Lazy c;

    /* compiled from: OCloudSyncDM.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity) {
            super(0);
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Activity activity = this.$activity;
            do3 do3 = do3.f3355a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            au3 d = au3.d();
            if (!voe.g(d.f2086a, d.c())) {
                String c = au3.d().c();
                Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                r21.a(activity, c);
                return;
            }
            do3.f3355a.getClass();
            if (voe.b(CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME, "cloud_data_album")) {
                ppj a2 = e01.b().a();
                String str = null;
                String a3 = a2 != null ? a2.a() : null;
                if (a3 != null) {
                    str = if3.a("htcloud://cloud.heytap.com/route?pageType=1&pageId=1&pageUrl=", a3, "&needLogin=true");
                }
                do3.h(activity, str);
                return;
            }
            if (do3.c == null) {
                do3.c = r8j.g(activity, "pref_component", "cloud_web_url", e01.b().a() != null ? "https://cloud.heytap.com" : "");
            }
            String str2 = do3.c;
            if (!(str2 == null || str2.length() == 0) && !do3.h(activity, str2)) {
                try {
                    Result.Companion companion = Result.Companion;
                    activity.startActivity(new Intent(str2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Throwable c2 = vp1.c(th);
                    if (c2 != null) {
                        kg8.o("CloudPageHelper", "openActivity", c2);
                    }
                }
            }
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadSessionToken] return null";
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<a> {
        public static final d INSTANCE = new d();

        /* compiled from: OCloudSyncDM.kt */
        /* loaded from: classes9.dex */
        public static final class a implements AccountManager.e {
            @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
            public final void m() {
                GallerySyncAgent.INSTANCE.onLogin();
            }

            @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
            public final void r(boolean z) {
                GallerySyncAgent.INSTANCE.onLogout(z);
            }
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM$onCloudSyncDMPrepare$1", f = "OCloudSyncDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OCloudSyncDM this$0;

        /* compiled from: OCloudSyncDM.kt */
        /* loaded from: classes9.dex */
        public static final class a implements OnCloudSwitchListener {
            @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
            public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
                Intrinsics.checkNotNullParameter(switchType, "switchType");
                if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC && z) {
                    ujc.b = true;
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(OCloudSyncDM oCloudSyncDM, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = oCloudSyncDM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getClass();
                AccountManager.f14172a.j(new ynd(), false);
                IPushDM g = e01.g();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                g.init(context);
                String a2 = g.a();
                if (a2 != null) {
                    String str = f6k.f4012a;
                    Intrinsics.checkNotNullParameter(a2, "registerId");
                    if (au3.d().o(false)) {
                        hn3.f5143a.getClass();
                        hn3.a(a2);
                    }
                    a.a().registerPush(a2);
                }
                g.c(new com.oplus.gallery.framework.abilities.ocloudsync.sync.a());
                g.c(new tq3());
                g.c(new vzb());
                e01.k().b();
                g.c(xek.f12082a);
                new vd3();
                vd3.f11196a.getClass();
                String a3 = vd3.a.a();
                if (a3 == null) {
                    kg8.K("CloudCacheHelper", "[cacheDir] , cacheDir is null, return", null);
                } else {
                    tt7 tt7 = new tt7(a3);
                    if (tt7.e()) {
                        tt7[] u = tt7.u();
                        long currentTimeMillis = System.currentTimeMillis();
                        Intrinsics.checkNotNull(u);
                        for (tt7 tt72 : u) {
                            if (30 <= (currentTimeMillis - tt72.r()) / TextUtil.ONE_DAY) {
                                tt72.d();
                            }
                        }
                        try {
                            Result.Companion companion = Result.Companion;
                            StringBuilder sb = new StringBuilder();
                            Context context2 = zt4.f13129a;
                            if (context2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context2 = null;
                            }
                            sb.append(context2.getFilesDir().getPath());
                            sb.append("/cloud/thumb");
                            sb.append(tt7.c);
                            pv7.k(new tt7(sb.toString()));
                            obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r12 = Result.m102exceptionOrNullimpl(obj2);
                        if (r12 != null) {
                            kg8.o("CloudCacheHelper", "clearExpireCacheFiles, deleteDirectory fail ", r12);
                        }
                    }
                }
                au3.d().y(new a());
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                if (!au3.d().q()) {
                    kg8.e("CloudReceiverHelper", "registerCloudSyncReceiver, not support cloud sync!!", null);
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_DATA_CLEARED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addDataScheme("package");
                    nf2 nf2 = nf2.f7573a;
                    dq3.a aVar = new dq3.a();
                    nf2.getClass();
                    nf2.h(context3, aVar, intentFilter);
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter2.addDataScheme("package");
                    nf2.h(context3, new dq3.b(), intentFilter2);
                }
                CloudSyncTriggerReceiver.a aVar2 = CloudSyncTriggerReceiver.f14168a;
                Context context4 = zt4.f13129a;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context4 = null;
                }
                aVar2.getClass();
                CloudSyncTriggerReceiver.a.a(context4);
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                vnm vnm = vnm.f11351a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new ju3(null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new ku3(null), 3, null);
                pvk pvk = pvk.f8712a;
                Context context5 = zt4.f13129a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context5 = null;
                }
                Intrinsics.checkNotNullParameter(context5, "context");
                kg8.b("SlimmingTaskManager", 3, "forceSlimmingIfNeed.");
                if (!au3.d().g(false, false)) {
                    kg8.l("SlimmingTaskManager", 3, "forceSlimmingIfNeed, album sync is close.", null);
                } else {
                    if (au3.d().p()) {
                        try {
                            Cursor c = ixb.f5668a.c(m65.l(), rvk.a(rvk.d()), null, null);
                            boolean z2 = true;
                            if (c == null || !c.moveToNext() || c.getInt(0) <= 0) {
                                yfa.a(c);
                                kg8.b("SlimmingUtils", 3, "shouldSlimming, no need to slimming");
                                z = false;
                            } else {
                                kg8.b("SlimmingUtils", 3, "shouldSlimming, has rarely ued files，return true");
                                yfa.a(c);
                                z = true;
                            }
                            if (z) {
                                if (bi8.p()) {
                                    pvk.a(context5);
                                } else {
                                    long e = r8j.e(context5, tr3.f10479a, "key_gallery_last_slim_time", System.currentTimeMillis());
                                    kg8.b("SlimmingUtils", 3, "needForceSlimming, lastTime: " + e);
                                    if (System.currentTimeMillis() - e <= ((long) ht8.b().h) * TextUtil.ONE_HOUR) {
                                        z2 = false;
                                    }
                                    boolean b = rvk.b(context5);
                                    if (b && z2) {
                                        pvk.a(context5);
                                    }
                                    al2.b(nx9.b("forceSlimmingIfNeed, isCharging=", qz1.c(false), ", needForceSlimming=", z2, ", isAllowStartSlimming="), b, "SlimmingTaskManager", 3);
                                }
                            }
                        } catch (Throwable th2) {
                            yfa.a(null);
                            throw th2;
                        }
                    }
                    kg8.b("SlimmingTaskManager", 3, "forceSlimmingIfNeed, not need slimming.");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM$onCloudSyncDMRelease$1", f = "OCloudSyncDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OCloudSyncDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(OCloudSyncDM oCloudSyncDM, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = oCloudSyncDM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AccountManager accountManager = AccountManager.f14172a;
                AccountManager.k((d.a) this.this$0.c.getValue());
                this.this$0.C(false);
                au3.d().z();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    @SourceDebugExtension({"SMAP\nOCloudSyncDM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCloudSyncDM.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncDM$requestCloudSpaceInfo$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,823:1\n29#2:824\n81#3:825\n*S KotlinDebug\n*F\n+ 1 OCloudSyncDM.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncDM$requestCloudSpaceInfo$1\n*L\n269#1:824\n269#1:825\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g implements r6a<CloudSpaceInfo> {
        @Override // com.oplus.aiunit.vision.r6a
        public final void onError(CloudKitError cloudKitError) {
            Intrinsics.checkNotNullParameter(cloudKitError, "error");
            kg8.K("OCloudSyncDM", "getCloudSpaceInfo " + cloudKitError.getErrorMsg(), null);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v4, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r13v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r13v11 */
        /* JADX WARN: Type inference failed for: r13v14 */
        @Override // com.oplus.aiunit.vision.r6a
        public final void onSuccess(CloudSpaceInfo cloudSpaceInfo) {
            GalleryApplication galleryApplication;
            Object obj;
            CloudSpaceInfo cloudSpaceInfo2 = cloudSpaceInfo;
            Intrinsics.checkNotNullParameter(cloudSpaceInfo2, "result");
            Throwable th = null;
            x63.b(new StringBuilder("requestCloudSpaceInfo: onSuccess "), cloudSpaceInfo2.availableAmount, "OCloudSyncDM", th);
            Context context = zt4.f13129a;
            Context context2 = context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            Context applicationContext = context2.getApplicationContext();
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
                    yla.v6((int) (cloudSpaceInfo2.availableAmount / 1048576));
                    yla.e4(cloudSpaceInfo2.pageType, cloudSpaceInfo2.usedAmount, cloudSpaceInfo2.availableAmount, cloudSpaceInfo2.quota);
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

    /* compiled from: OCloudSyncDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM$updateUsageTime$1", f = "OCloudSyncDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<fue> $paths;
        int label;
        final /* synthetic */ OCloudSyncDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(OCloudSyncDM oCloudSyncDM, List<fue> list, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = oCloudSyncDM;
            this.$paths = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$paths, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.m()) {
                    List<fue> list = this.$paths;
                    ArrayList<String> arrayList = qvk.b;
                    if (list != null && !list.isEmpty()) {
                        kg8.e("SlimmingUsageTimeUtils", "updateUsageTime, count=" + list.size(), null);
                        qvk.a(new qvk.a(list));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM$updateUsageTimeByFilepath$1", f = "OCloudSyncDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $filePathList;
        final /* synthetic */ boolean $isRecycle;
        int label;
        final /* synthetic */ OCloudSyncDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(OCloudSyncDM oCloudSyncDM, List<String> list, boolean z, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = oCloudSyncDM;
            this.$filePathList = list;
            this.$isRecycle = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$filePathList, this.$isRecycle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.m()) {
                    List<String> list = this.$filePathList;
                    boolean z = this.$isRecycle;
                    ArrayList<String> arrayList = qvk.b;
                    if (list != null && !list.isEmpty()) {
                        kg8.F("SlimmingUsageTimeUtils", "updateUsageTimeByFilepath, count=" + list.size());
                        qvk.a(new qvk.a(list, z));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OCloudSyncDM.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function0<Boolean> $onEnable;
        final /* synthetic */ OCloudSyncDM this$0;

        /* compiled from: OCloudSyncDM.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Boolean> $onEnable;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Boolean> function0) {
                super(0);
                this.$onEnable = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (this.$onEnable.invoke().booleanValue()) {
                    e01.l().c(true);
                }
            }
        }

        /* compiled from: OCloudSyncDM.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<AccountManager.a, Unit> {
            final /* synthetic */ WeakReference<Activity> $activityRef;
            final /* synthetic */ Function0<Boolean> $onEnable;
            final /* synthetic */ OCloudSyncDM this$0;

            /* compiled from: OCloudSyncDM.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Function0<Boolean> $onEnable;
                final /* synthetic */ OCloudSyncDM this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function0<Boolean> function0, OCloudSyncDM oCloudSyncDM) {
                    super(0);
                    this.$onEnable = function0;
                    this.this$0 = oCloudSyncDM;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    if (this.$onEnable.invoke().booleanValue()) {
                        e01.l().c(true);
                        this.this$0.f14169a = true;
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(WeakReference<Activity> weakReference, Function0<Boolean> function0, OCloudSyncDM oCloudSyncDM) {
                super(1);
                this.$activityRef = weakReference;
                this.$onEnable = function0;
                this.this$0 = oCloudSyncDM;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountManager.a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(AccountManager.a aVar) {
                Activity activity = this.$activityRef.get();
                StringBuilder sb = new StringBuilder("verifySetShareAlbumEnable reqSignInAccount.isLogin:");
                sb.append(aVar != null ? Boolean.valueOf(aVar.f14174a) : null);
                sb.append(" activity is recycle = ");
                boolean z = false;
                k3c.a(sb, activity == null, "OCloudSyncDM", null);
                if (aVar != null && aVar.f14174a) {
                    z = true;
                }
                if (z && this.$onEnable.invoke().booleanValue() && activity != null) {
                    es.a(activity, true, new a(this.$onEnable, this.this$0));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Activity activity, Function0<Boolean> function0, OCloudSyncDM oCloudSyncDM) {
            super(0);
            this.$activity = activity;
            this.$onEnable = function0;
            this.this$0 = oCloudSyncDM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (AccountManager.f14172a.e()) {
                es.a(this.$activity, true, new a(this.$onEnable));
            } else {
                AccountManager.f(new b(new WeakReference(this.$activity), this.$onEnable, this.this$0));
            }
        }
    }

    public OCloudSyncDM() {
        String str;
        qi8.d("OCloudSyncDM.init");
        long currentTimeMillis = System.currentTimeMillis();
        Lazy lazy = a.f14171a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        CloudKitSwitchCompatUtil.setCloudOldSwitchCompat(new z53());
        kg8.i("OCloudSyncApi", new und(elapsedRealtime), 2);
        Application application = null;
        if (!a.d) {
            Application application2 = a.c;
            List<String> asList = ArraysKt.asList(qxi.i(R$array.cloud_sync_accept_region, application2));
            asList = !(asList.isEmpty() ^ true) ? null : asList;
            if (asList == null) {
                kg8.o("OCloudSyncApi", "getAcceptRegion get region failed,use default regions.", null);
                asList = a.b;
            }
            Intrinsics.checkNotNullParameter(asList, "regionList");
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            CloudKitEnvironment.EnvironmentParams environmentParams = CloudKitEnvironment.f14167a;
            CloudSyncManager.getInstance().init(new CloudConfig.Builder(application2).setAppId("fa2c3dc1d4ae1974").setAppPkgId("42c664d6ba04c405").setAppKey(environmentParams.getAppKey()).setAppSecretKey(environmentParams.getAppSecretKey()).setConsoleLogLevel(environmentParams.getCloudLogLevel()).setEnv(environmentParams.getCloudEnv()).setParallelFileCount(4).setMaxWaitFileCount(100).setMinAvailableLocalSpace(rml.b).setCloudSupportRegionList(asList).setRepeatFileInOneDayConfig(new CloudRepeatFileConfig(30, 30)).build(), new com.oplus.gallery.framework.abilities.ocloudsync.account.j());
            a.d = true;
            if (((Boolean) a.f14171a.getValue()).booleanValue() && dy0.f3471a == null && Intrinsics.areEqual(i5i.b(), i5i.a())) {
                oz9 oz9 = new oz9();
                Context context = zt4.f13129a;
                if (context != null) {
                    application = context;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.app.Application");
                Application application3 = application;
                String a2 = i5i.a();
                String packageName = application3.getPackageName();
                File externalCacheDir = application3.getExternalCacheDir();
                if (externalCacheDir != null) {
                    str = externalCacheDir.getAbsolutePath();
                } else {
                    str = application3.getCacheDir().getAbsolutePath();
                }
                StringBuilder a3 = wdo.a(str);
                String str2 = File.separator;
                String a4 = fu.a(a3, str2, "Gallery", str2, RequestData.TYPE_LOG);
                kg8.x("HlogChannel", 3, new kz9(a2, packageName, a4));
                Logger create = Logger.newBuilder().withHttpDelegate(new qzb()).mmapCacheDir(a4).logFilePath(a4).fileLogLevel(4).consoleLogLevel(-1).fileExpireDays(10).setTracePkg(packageName).setProcessName(a2 == null ? "" : a2).setOpenIdProvider(new lz9()).create(application3.getApplicationContext());
                oz9.b = create;
                if (create != null) {
                    oz9.c = create.getSimpleLog();
                    kg8.x("HlogChannel", 3, mz9.INSTANCE);
                } else {
                    kg8.s("HlogChannel", 3, null, nz9.INSTANCE, 4);
                }
                dy0.f3471a = oz9;
            }
            kg8.e("OCloudSyncApi", "[onInitApiClient] success, cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime2), null);
        }
        kg8.e("OCloudSyncDM", "OCloudSyncApi.init cost: " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
        qi8.g();
        this.b = LazyKt.lazy(b.INSTANCE);
        this.c = LazyKt.lazy(d.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void A(FragmentActivity fragmentActivity, CloudUpgradeDialogFromType cloudUpgradeDialogFromType) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(cloudUpgradeDialogFromType, "fromType");
        do3.p(fragmentActivity, cloudUpgradeDialogFromType, null, null, null, 28);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final boolean A0(int i2) {
        if (i2 < 4) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void B(WeakReference<? extends Activity> weakReference, String str, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(weakReference, "activityRef");
        Intrinsics.checkNotNullParameter(arrayList, "mediaIds");
        String str2 = f6k.f4012a;
        Intrinsics.checkNotNullParameter(weakReference, "activityRef");
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        try {
            Intent intent = new Intent((String) y11.a.l.getValue());
            intent.putExtra("add_in_album_client_groupId", str);
            intent.putStringArrayListExtra("select_result", arrayList);
            intent.setPackage(au3.d().c());
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                activity.startActivity(intent);
            }
        } catch (Exception e2) {
            kg8.o("ShareAlbumHelper", "addToShareAlbum", e2);
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final String B0() {
        String c2 = au3.d().c();
        Intrinsics.checkNotNullExpressionValue(c2, "getCloudPackageName(...)");
        return c2;
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void C(boolean z) {
        qkl.f9039a.getClass();
        qkl.d(null, z);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final boolean C0(int i2) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void D(nu7 nu7) {
        Intrinsics.checkNotNullParameter(nu7, "listener");
        CopyOnWriteArrayList<nu7> copyOnWriteArrayList = qu7.f9171a;
        Intrinsics.checkNotNullParameter(nu7, "listener");
        qu7.f9171a.remove(nu7);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void E(OnCloudSwitchListener onCloudSwitchListener) {
        au3 d2 = au3.d();
        if (onCloudSwitchListener == null) {
            d2.getClass();
            return;
        }
        synchronized (d2.b) {
            d2.b.remove(onCloudSwitchListener);
        }
    }

    @Override // com.oplus.aiunit.vision.o6a
    @WorkerThread
    public final int F0(rs5 rs5) {
        Intrinsics.checkNotNullParameter(rs5, "downloadData");
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
        return h.c.a().f(rs5);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void G(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        f6k.e(activity, onDismissListener);
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void G0(Activity activity, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        do3 do3 = do3.f3355a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        vnb.a aVar = new vnb.a(activity);
        aVar.i(R$string.cloud_sync_setting_close_sync_title);
        int i2 = R$string.cloud_sync_setting_close_sync_tip_2;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage(i2);
        cOUIAlertDialogBuilder.setNeutralButton((CharSequence) activity.getString(R$string.cloud_setting_download_original_files, com.oplus.gallery.standard_lib.file.utils.a.A(j2, activity)), (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, j2) { // from class: com.oplus.aiunit.vision.qn3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f9067a;
            public final /* synthetic */ long b;

            {
                this.f9067a = r1;
                this.b = r2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                Activity activity2 = this.f9067a;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(1, 3);
                no3 no3 = new no3(activity2);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new eo3(this.b, no3, activity2, null), 2, null);
            }
        });
        cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.framework.datatmp.R$string.cloud_setting_remove_and_close_button, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity) { // from class: com.oplus.aiunit.vision.un3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f10892a;

            {
                this.f10892a = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                Activity activity2 = this.f10892a;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(1, 4);
                do3.i(activity2);
            }
        });
        aVar.l(R$string.base_cancel, new w92(1));
        aVar.e = Integer.valueOf(R$style.Animation_COUI_Dialog_Alpha);
        aVar.e(false);
        aVar.c = new vn3();
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(false);
        vnb vnb = new vnb(aVar);
        vnb.k();
        do3.b = true;
        vnb.i(-3, Integer.valueOf(COUIContextUtil.getAttrColor(activity, R$attr.couiColorPrimaryText)));
        vnb.i(-1, Integer.valueOf(COUIContextUtil.getAttrColor(activity, R$attr.couiColorError)));
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void H(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h a2 = h.c.a();
        a2.getClass();
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        com.oplus.gallery.framework.abilities.ocloudsync.sync.b bVar = a2.u;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        kg8.c("BaseConditionManager", 3, new io1(z, str));
        synchronized (bVar.m) {
            if (z) {
                bVar.m.add(str);
            } else {
                bVar.m.remove(str);
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new jo1(bVar, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void H0(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "opPath");
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter(str, "opPath");
        SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
        do1.b("2006014036", new nu3(list, str));
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean I() {
        return a.a().isRegionCloudSupport();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void J() {
        kg8.e("OCloudSyncDM", "[onCloudSyncDMPrepare]", null);
        AccountManager.f14172a.j((d.a) this.c.getValue(), true);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final boolean K(DownloadSpec downloadSpec) {
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        return ns5.a(downloadSpec);
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void K0(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "allowContinue");
        pvk pvk = pvk.f8712a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "allowContinue");
        synchronized (pvk) {
            kg8.b("SlimmingTaskManager", 3, "executeSlimming, start.");
            Job job = pvk.b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            pvk.b = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, (ExecutorCoroutineDispatcher) pvk.c.getValue(), null, new ovk(context, function0, null), 2, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean L() {
        au3 d2 = au3.d();
        if (!d2.q() || !d2.j()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void L0(boolean z) {
        qkl.f9039a.getClass();
        qkl.h(null, z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void M(hae hae) {
        Intrinsics.checkNotNullParameter(hae, "listener");
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void M0(String[] strArr, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(strArr, "filePath");
        if (strArr != null && strArr.length != 0 && au3.d().g(false, false)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_latest_file_usage_time", Long.valueOf(j2));
                int q = ixb.f5668a.q(contentValues, "local_file_status = 8 AND " + ((CharSequence) ut1.c(strArr.length, "_data")), strArr);
                kg8.B("CloudSyncProviderUtils", "setLatestFileUsageTime, all count=" + strArr.length + ", update count=" + q + ", isRecycle=" + z);
            } catch (Exception e2) {
                k85.b("setLatestFileUsageTime, e=", e2, "CloudSyncProviderUtils");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final long N() {
        return au3.d().e();
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00de A[Catch: all -> 0x003a, TryCatch #2 {Exception -> 0x0155, blocks: (B:3:0x000d, B:7:0x0035, B:51:0x0145, B:5:0x002e, B:9:0x003f, B:10:0x0047, B:12:0x004d, B:14:0x0091, B:17:0x0098, B:19:0x009c, B:21:0x00a4, B:24:0x00ab, B:25:0x00ae, B:27:0x00b2, B:29:0x00ba, B:32:0x00c1, B:33:0x00c4, B:35:0x00d0, B:39:0x00d8, B:41:0x00de, B:42:0x0107, B:44:0x011a, B:45:0x011e, B:47:0x0124, B:49:0x0130, B:50:0x0140), top: B:68:0x000d }] */
    @Override // com.oplus.aiunit.vision.y6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String N0() {
        /*
        // Method dump skipped, instructions count: 447
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM.N0():java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void O(nu7 nu7) {
        Intrinsics.checkNotNullParameter(nu7, "listener");
        CopyOnWriteArrayList<nu7> copyOnWriteArrayList = qu7.f9171a;
        Intrinsics.checkNotNullParameter(nu7, "listener");
        qu7.f9171a.addIfAbsent(nu7);
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void O0(Activity activity) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        do3 do3 = do3.f3355a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        er4.a aVar = new er4.a(activity);
        int i3 = R$string.cloud_setting_still_close;
        yn3 yn3 = new yn3(activity, 0);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setNeutralButton(i3, (DialogInterface.OnClickListener) yn3);
        cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new zn3());
        if (!bq4.e("global_enabled", false, 4) || bq4.e("is_region_cn", false, 4)) {
            i2 = R$string.heytap_cloud_sync_turn_off_tips2;
        } else {
            i2 = R$string.heytap_cloud_sync_turn_off_tips4;
        }
        cOUIAlertDialogBuilder.setMessage(i2);
        aVar.i(R$string.heytap_cloud_sync_turn_off);
        aVar.c = new ao3();
        aVar.e(false);
        aVar.a().k();
        do3.b = true;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean P() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void P0() {
        CloudConfigResponseData.ConfigData configData = oe3.f8006a;
        if (System.currentTimeMillis() - oe3.b >= TextUtil.ONE_DAY) {
            oe3.b = System.currentTimeMillis();
            oe3.d();
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void Q() {
        AccountManager accountManager = AccountManager.f14172a;
        AccountManager.i();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void Q0(List<String> list) {
        e01.c().t("sync_incr", "sync_type_change_favorite");
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void R(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "listener");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.f(context, tr3.f10479a).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean R0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void S() {
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
        com.oplus.gallery.framework.abilities.ocloudsync.sync.b bVar = h.c.a().u;
        String[] strArr = BaseConditionManager.u;
        bVar.j(true);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void S0(Activity activity) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        do3.f3355a.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (e01.b().a() != null) {
            str = "htcloud://cloud.heytap.com/route?pageType=2&pageId=11&needLogin=true";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        do3.h(activity, str);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final Boolean T() {
        boolean z;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (r8j.e(context, tr3.f10479a, "key_meta_data_backup_anchor", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void T0(OnCloudSwitchListener onCloudSwitchListener) {
        Intrinsics.checkNotNullParameter(onCloudSwitchListener, "listener");
        au3.d().y(onCloudSwitchListener);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void U(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        bt3.b(activity, new a(activity), 6);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean U0() {
        return r8j.b(au3.d().f2086a, "CloudFunctionEnable", "function_cloud_data_enable", true);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void V(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (m()) {
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ArrayList<qub> a2 = oll.b(context).a(CollectionsKt.listOf(wmc), new xnd());
            if (a2.isEmpty()) {
                kg8.e("OCloudSyncDM", "updateAlbumDisplayName: albumEntry is empty return", null);
                return;
            }
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            oll.a aVar = oll.b(context2).b;
            aVar.removeMessages(100);
            Message obtainMessage = aVar.obtainMessage(100);
            obtainMessage.obj = a2.get(0);
            aVar.sendMessage(obtainMessage);
        }
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void V0(Activity activity, boolean z, Function0<Boolean> function0, Function0<Boolean> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, "onEnable");
        Intrinsics.checkNotNullParameter(function02, "onDisable");
        if (z) {
            bt3.c(activity, new j(activity, function0, this));
        } else if (function02.invoke().booleanValue()) {
            e01.l().c(false);
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void W() {
        au3 d2 = au3.d();
        d2.getClass();
        if (i5i.c()) {
            a.a().judgeOCloudState(new cu3(d2));
        }
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void W0() {
        t("sync_incr", "sync_type_start_album");
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void X(boolean z) {
        qkl.f9039a.getClass();
        qkl.f(null, z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void X0(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "whereClause");
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter(str, "whereClause");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(FontsContractCompat.Columns.RESULT_CODE, Integer.valueOf(i2));
        jsonObject.addProperty("whereClause", str);
        String jsonElement = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
        CloudSyncTrackHelper.u(2, "delete_recycle_update_db_error", "delete_recycle", jsonElement);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final Long Y() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final boolean Y0() {
        qkl.f9039a.getClass();
        return qkl.c();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean Z() {
        if (!((Boolean) this.b.getValue()).booleanValue() || !au3.r()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void Z0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean a(long j2) {
        return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, j2 + rml.b);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final boolean a0(String str) {
        Intrinsics.checkNotNullParameter(str, "syncFrom");
        return GallerySyncAgent.INSTANCE.executeCloudSync(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0176  */
    @Override // com.oplus.aiunit.vision.l6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a1(androidx.appcompat.app.AppCompatActivity r14) {
        /*
        // Method dump skipped, instructions count: 496
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM.a1(androidx.appcompat.app.AppCompatActivity):void");
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void b(List<fue> list) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new h(this, list, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yaa
    @WorkerThread
    public final Pair<Long, Long> b0() {
        return ixb.p();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean b1() {
        return au3.d().h();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final String c0() {
        return AccountManager.f14172a.c().b();
    }

    @Override // com.oplus.aiunit.vision.o6a
    @WorkerThread
    public final void c1(int i2) {
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
        FileTransferTaskManager fileTransferTaskManager = h.c.a().t;
        fileTransferTaskManager.getClass();
        kg8.b("FileTransferTaskManager", 3, "[stop] " + i2);
        synchronized (fileTransferTaskManager.k) {
            CloudIOFile cloudIOFile = (CloudIOFile) fileTransferTaskManager.i.get(Integer.valueOf(i2));
            if (cloudIOFile == null) {
                kg8.b("FileTransferTaskManager", 3, "[stop] task already cancel or not in queue or cloudIOFile is null");
                return;
            }
            String key = cloudIOFile.getKey(cg3.a(cloudIOFile));
            String str = null;
            if (fileTransferTaskManager.e.containsKey(key)) {
                FileTransferTaskManager.d dVar = (FileTransferTaskManager.d) fileTransferTaskManager.e.get(key);
                if (dVar != null) {
                    if (dVar.a(i2, cg3.a(dVar.b), FileTransferTaskManager.e(cloudIOFile, null))) {
                        kg8.b("FileTransferTaskManager", 3, "[stop] runningMap cancelable stop task file path : " + que.b.a(dVar.b.getFilePath()));
                        boolean z = false;
                        fileTransferTaskManager.l(dVar, cg3.a(dVar.b), 1, 0);
                        String cacheUri = dVar.b.getCacheUri();
                        if (cacheUri != null) {
                            Intrinsics.checkNotNull(cacheUri);
                            if (cacheUri.length() == 0) {
                                z = true;
                            }
                            if (!z) {
                                str = cacheUri;
                            }
                            if (str != null) {
                                new tt7(new URI(str)).d();
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } else if (fileTransferTaskManager.h.containsKey(key)) {
                FileTransferTaskManager.d dVar2 = (FileTransferTaskManager.d) fileTransferTaskManager.h.get(key);
                if (dVar2 != null) {
                    if (dVar2.a(i2, cg3.a(dVar2.b), FileTransferTaskManager.e(cloudIOFile, null))) {
                        kg8.b("FileTransferTaskManager", 3, "[stop] waitMap cancelable stop task file path : " + que.b.a(dVar2.b.getFilePath()));
                        FileTransferTaskManager.k(fileTransferTaskManager, dVar2);
                        fileTransferTaskManager.g.remove(dVar2);
                        fileTransferTaskManager.h.remove(key);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                kg8.b("FileTransferTaskManager", 3, "[stop] waitMap and runningMap not contain the taskId");
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean d() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final Long d0() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void d1(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        do3 do3 = do3.f3355a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i2 = vs3.p(activity).e;
        long longValue = ixb.p().getSecond().longValue();
        er4.a aVar = new er4.a(activity);
        int i3 = R$string.heytap_cloud_sync_close_now;
        sn3 sn3 = new DialogInterface.OnClickListener(activity, longValue) { // from class: com.oplus.aiunit.vision.sn3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f9999a;
            public final /* synthetic */ Activity b;

            {
                this.f9999a = r2;
                this.b = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                Activity activity2 = this.b;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                long j2 = this.f9999a;
                if (j2 > 0) {
                    e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).G0(activity2, j2);
                } else {
                    do3.i(activity2);
                }
            }
        };
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setPositiveButton(i3, (DialogInterface.OnClickListener) sn3);
        cOUIAlertDialogBuilder.setNegativeButton(R$string.heytap_cloud_view_sync_progress, (DialogInterface.OnClickListener) new jwe(activity, 2));
        cOUIAlertDialogBuilder.setMessage((CharSequence) activity.getResources().getQuantityString(R$plurals.heytap_cloud_sync_files_count, i2, Integer.valueOf(i2)));
        aVar.i(R$string.heytap_cloud_sync_turn_off);
        aVar.c = new tn3();
        aVar.e(false);
        aVar.a().k();
        do3.b = true;
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean e() {
        return au3.d().a();
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void e0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        do3.f3355a.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!e8k.g()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new fo3(activity, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void e1(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "tipStr");
        if (z) {
            this.f14169a = false;
        } else if (this.f14169a) {
            this.f14169a = false;
            kim.h(str);
        }
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean f() {
        String str = f6k.f4012a;
        k3c.a(new StringBuilder("isEntranceShow:"), f6k.e, "ShareAlbumHelper", null);
        return f6k.e;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void f1(f9e f9e) {
        Intrinsics.checkNotNullParameter(f9e, "listener");
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean g() {
        return au3.d().j();
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean g1(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return f6k.b(activity);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void h() {
        kg8.e("OCloudSyncDM", "[onCloudSyncDMRelease]", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new f(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.o6a
    @WorkerThread
    public final void h0(List<Integer> list) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        js3.c(context).getClass();
        ArrayList<us5> l = vs3.l(list, true);
        if (!l.isEmpty()) {
            com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
            h.c.a().d(l);
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public final String h1(Context context) {
        int i2;
        int i3;
        Exception e2;
        int i4;
        gfi.a aVar;
        int[] iArr;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder(" SELECT local_media.media_type AS media_type,count(*) FROM local_media");
        StringBuilder sb2 = new StringBuilder(" WHERE ");
        String[] a2 = OplusEnvironment.a();
        Resources resources = context.getResources();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        dhm.a(arrayList2, arrayList3, arrayList);
        if (arrayList.isEmpty() && arrayList2.isEmpty() && arrayList3.isEmpty()) {
            String[] stringArray = resources.getStringArray(com.oplus.gallery.framework.datatmp.R$array.model_camera_folders);
            for (String str : stringArray) {
                Pattern pattern = m65.f7057a;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        String o = m65.o(arrayList);
        boolean z = !TextUtils.isEmpty(o);
        if (z) {
            mu4.c(sb3, "(((((local_media.cshot_id = 0 ) AND ( ", o, "local_media.bucket_id IN (");
        } else {
            sb3.append("(((((local_media.cshot_id = 0 ) AND local_media.bucket_id IN (");
        }
        m65.a(arrayList, sb3, a2);
        if (z) {
            sb3.append(")");
        }
        ydo.a(sb3, "))  OR (", "local_media._id in (", " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")");
        sb3.append(")) AND (");
        sb3.append("local_media.media_type");
        sb3.append(" IN (");
        sb3.append(1);
        sb3.append(",");
        sb3.append(3);
        sb3.append(")");
        sb3.append("))");
        if (TextUtils.isEmpty(m65.o(arrayList2))) {
            sb3.append(" OR ( local_media.bucket_id IN (");
        } else {
            mu4.c(sb3, " OR ", o, " ( local_media.bucket_id IN (");
        }
        m65.a(arrayList2, sb3, a2);
        sb3.append(") AND ");
        sb3.append("local_media.media_type");
        sb3.append(" IN (");
        sb3.append(1);
        sb3.append("))");
        if (TextUtils.isEmpty(m65.o(arrayList3))) {
            sb3.append(" OR ( local_media.bucket_id IN (");
        } else {
            mu4.c(sb3, " OR ", o, " ( local_media.bucket_id IN (");
        }
        m65.a(arrayList3, sb3, a2);
        sb3.append(") AND ");
        sb3.append("local_media.media_type");
        sb3.append(" IN (");
        sb3.append(3);
        sb2.append(fu.a(sb3, "))", ")", " AND local_media.media_id = local_media.media_id", " AND local_media._file_upload_status = 2"));
        sb.append(sb2.toString());
        sb.append(" GROUP BY media_type");
        String sb4 = sb.toString();
        try {
            aVar = new gfi.a();
            i4 = 0;
        } catch (Exception e3) {
            e2 = e3;
            i4 = 0;
        }
        try {
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = sb4;
            aVar.h = new iw4();
            iArr = (int[]) new gfi(aVar).a();
            i2 = iArr[1];
        } catch (Exception e4) {
            e2 = e4;
            i2 = i4;
            kg8.K("CloudUserAssertTrackUtils", "getCloudSyncTimelineAlbumCount, query error: " + e2.getMessage(), null);
            i3 = i4;
            return z51.b(i2, "-", i3);
        }
        try {
            i3 = iArr[2];
        } catch (Exception e5) {
            e2 = e5;
            kg8.K("CloudUserAssertTrackUtils", "getCloudSyncTimelineAlbumCount, query error: " + e2.getMessage(), null);
            i3 = i4;
            return z51.b(i2, "-", i3);
        }
        return z51.b(i2, "-", i3);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final HashMap<Integer, wt5> i(List<Integer> list) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "galleryIds");
        int i4 = vs3.c;
        HashMap<Integer, wt5> hashMap = null;
        if (list == null || list.isEmpty()) {
            kg8.I("CloudSyncFileUtils", "getDownloadFilesState with empty filepath, return null");
        } else {
            HashMap<Integer, wt5> hashMap2 = new HashMap<>(list.size());
            if (!au3.d().h()) {
                pw1.g(hashMap2, list);
                kg8.d("CloudSyncFileUtils", "getDownloadFilesState isAlbumSyncSwitchOpen is false return default state");
            } else {
                ixb ixb = ixb.f5668a;
                StringBuilder c2 = ut1.c(list.size(), "_id");
                c2.append(" AND ");
                c2.append("_global_id");
                c2.append(" IS NOT NULL");
                try {
                    Cursor c3 = ixb.c(pw1.f8715a, c2.toString(), m65.C(list), null);
                    if (c3 != null) {
                        int columnIndexOrThrow = c3.getColumnIndexOrThrow("_id");
                        int columnIndexOrThrow2 = c3.getColumnIndexOrThrow("_file_download_status");
                        int columnIndexOrThrow3 = c3.getColumnIndexOrThrow("_sync_percent");
                        int columnIndexOrThrow4 = c3.getColumnIndexOrThrow("local_file_status");
                        int columnIndexOrThrow5 = c3.getColumnIndexOrThrow("cloud_size");
                        int columnIndexOrThrow6 = c3.getColumnIndexOrThrow("_auto_download_origin");
                        int columnIndexOrThrow7 = c3.getColumnIndexOrThrow("mime_type");
                        int i5 = 0;
                        while (i5 < list.size() && c3.moveToNext()) {
                            int i6 = c3.getInt(columnIndexOrThrow);
                            int i7 = c3.getInt(columnIndexOrThrow2);
                            int i8 = (int) (c3.getDouble(columnIndexOrThrow3) * 100.0d);
                            int i9 = c3.getInt(columnIndexOrThrow4);
                            long j2 = c3.getLong(columnIndexOrThrow5);
                            int i10 = c3.getInt(columnIndexOrThrow6);
                            String string = c3.getString(columnIndexOrThrow7);
                            if (i7 == -1) {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                i8 = 0;
                            }
                            if (i7 != 2 || i9 == 8) {
                                i2 = i8;
                            } else {
                                i7 = 0;
                                i2 = 0;
                            }
                            if (i9 == 8) {
                                i3 = 2;
                            } else {
                                i3 = i7;
                            }
                            Integer valueOf = Integer.valueOf(i6);
                            if (i9 == 8) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i10 == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            hashMap2.put(valueOf, new wt5(i6, string, i3, i2, z, j2, z2));
                            i5++;
                            columnIndexOrThrow = columnIndexOrThrow;
                            columnIndexOrThrow2 = columnIndexOrThrow2;
                        }
                    }
                    if (c3 != null) {
                        c3.close();
                    }
                } catch (Exception e2) {
                    kg8.o("BaseSyncFileUtils", "getDownloadFilesStateInner getDownloadState, error", e2);
                }
                pw1.g(hashMap2, list);
                kg8.d("BaseSyncFileUtils", "getDownloadFilesStateInner return downloadState.size = " + hashMap2.size());
            }
            hashMap = hashMap2;
        }
        Intrinsics.checkNotNullExpressionValue(hashMap, "getDownloadFilesState(...)");
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean i1() {
        return b1();
    }

    @Override // com.oplus.aiunit.vision.o6a
    @WorkerThread
    public final void j(List<Integer> list) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        js3.c(context).getClass();
        ArrayList<us5> l = vs3.l(list, false);
        if (!l.isEmpty()) {
            com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
            com.oplus.gallery.framework.abilities.ocloudsync.sync.h a2 = h.c.a();
            TransferPriority transferPriority = TransferPriority.MAX;
            a2.getClass();
            Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
            Intrinsics.checkNotNullParameter(l, "list");
            ArrayList arrayList = new ArrayList();
            Iterator<us5> it = l.iterator();
            while (it.hasNext()) {
                us5 next = it.next();
                DownloadSpec downloadSpec = next.f10956a;
                boolean z = true;
                if (next.g != 1) {
                    z = false;
                }
                if (z && downloadSpec == DownloadSpec.THUMB) {
                    downloadSpec = DownloadSpec.COMPRESSED;
                }
                Intrinsics.checkNotNullParameter(downloadSpec, "<set-?>");
                next.f10956a = downloadSpec;
                MediaIOFile.Companion.getClass();
                MediaIOFile a3 = MediaIOFile.a.a(next);
                if (a3 != null) {
                    arrayList.add(a3);
                }
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new yt8(a2, transferPriority, arrayList, null), 2, null);
            Iterator<us5> it2 = l.iterator();
            while (it2.hasNext()) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_auto_download_origin", (Integer) 0);
                vs3.s(it2.next(), contentValues);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean k() {
        return au3.d().n();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final SyncStateInfo k0(Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SyncStateInfoCreator.e(context, i2, true);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void l(f9e f9e) {
        Intrinsics.checkNotNullParameter(f9e, "listener");
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void l0(List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "filePathList");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i(this, list, z, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean m() {
        return au3.d().g(false, false);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void m0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void n(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cloudSyncOpenEntrance, "entrance");
        do3.k(activity, z, cloudSyncOpenEntrance, z2, null, 48);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void n0() {
        String str = f6k.f4012a;
        if (!au3.d().n() && f6k.d) {
            f6k.d = false;
            f6k.f();
        }
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void o(Context context, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        do3.e(context, bundle, z);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, java.lang.String[]] */
    @Override // com.oplus.aiunit.vision.o6a
    public final boolean o0() {
        Cursor c2;
        ixb ixb = ixb.f5668a;
        Intrinsics.checkNotNullParameter(ixb, "localSyncDataVisitor");
        boolean z = false;
        if (!(ixb.a() == 0 || (c2 = ixb.c(new String[]{"_id"}, "local_file_status = 4 AND media_type = 1 AND _file_download_status = 2 AND is_trashed != 1", (th = 0), "_id ASC LIMIT 1")) == null)) {
            Cursor cursor = c2;
            try {
                if (cursor.getCount() > 0) {
                    z = true;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final SessionToken p(String str) {
        Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
        kg8.i("OCloudSyncDM", c.INSTANCE, 2);
        return null;
    }

    @Override // com.oplus.aiunit.vision.q6a
    @WorkerThread
    public final void p0(String str) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        js3.c(context).d(str);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void q(List<String> list) {
        e01.c().t("sync_incr", "sync_type_change_favorite");
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void r(boolean z) {
        r8j.h(au3.d().f2086a, "CloudFunctionEnable", "function_cloud_data_enable", z);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void r0(boolean z) {
        au3.d().A(z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean s() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void s0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i5i.c()) {
            if (!au3.d().g(false, false)) {
                kg8.e("OCloudSyncDM", "requestCloudSpaceInfo: album sync switch not open, return.", null);
                return;
            }
            kg8.e("OCloudSyncDM", "requestCloudSpaceInfo", null);
            md8.a(new md8(), context, "cloud_service");
            a.a().setEnableCtaRequest(true);
            a.a().getCloudSpaceInfo(new g());
        }
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void t(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "syncMode");
        Intrinsics.checkNotNullParameter(str2, "syncType");
        au3 d2 = au3.d();
        d2.getClass();
        if (!e01.h().k()) {
            kg8.b("CloudSyncStatusManager", 3, "notifySyncGalleryDB, is recycle upgrade not end");
        } else if (d2.g(false, false)) {
            GallerySyncAgent.INSTANCE.triggerMetaDataBackup(str, str2);
        }
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean t0() {
        AccountManager accountManager = AccountManager.f14172a;
        AccountManager.d().getClass();
        return AccountManager.b.d();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean u() {
        return AccountManager.f14172a.e();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final wt5 u0(int i2) {
        boolean z;
        List<Integer> singletonList = Collections.singletonList(Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(singletonList, "singletonList(...)");
        HashMap<Integer, wt5> i3 = i(singletonList);
        if (i3 == null || i3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return i3.get(Integer.valueOf(i2));
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final int v(boolean z) {
        Activity activity;
        qkl.f9039a.getClass();
        kg8.i("SwitchStateManager", new tkl(z), 2);
        au3.d().getClass();
        boolean i2 = au3.i();
        boolean d2 = vid.d();
        if (z) {
            if (!i2) {
                return 201;
            }
            if (!d2) {
                return 202;
            }
        }
        if (!qkl.c()) {
            return EventType.SCENE_MODE_AUDIO_IN;
        }
        if (!au3.d().j()) {
            return EventType.SCENE_MODE_CAMERA;
        }
        if (!AccountManager.f14172a.e()) {
            return EventType.SCENE_MODE_VIDEO;
        }
        if (z) {
            if (!au3.d().g(false, false)) {
                qkl.d(null, true);
            }
        } else if (ixb.p().getSecond().longValue() > 0) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("needSwitch", false);
            nt ntVar = nt.f7752a;
            WeakReference weakReference = (WeakReference) CollectionsKt.lastOrNull((List<? extends Object>) nt.b());
            if (weakReference == null || (activity = (Activity) weakReference.get()) == null || !Intrinsics.areEqual(activity.getComponentName().getClassName(), "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity")) {
                do3.e(qkl.b, bundle, true);
            } else {
                kg8.c("SwitchStateManager", 3, rkl.INSTANCE);
                do3.e(activity, bundle, false);
            }
            return EventType.SCENE_MODE_DOWNLOAD;
        } else {
            qkl.d(null, false);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void v0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        do3 do3 = do3.f3355a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (owe.f()) {
            kg8.e("CloudPageHelper", "refreshCloudUrl, permission unavailable.", null);
        } else if (!au3.d().q()) {
            kg8.e("CloudPageHelper", "refreshCloudUrl, cloudSync unavailable.", null);
        } else {
            if (System.currentTimeMillis() - r8j.e(context, "pref_component", "cloud_url_last_update_time", 0) >= TextUtil.ONE_DAY) {
                ew4.d(y41.f12395a, Dispatchers.getIO(), null, new do3.a(context), null, 10);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void w0(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "listener");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.f(context, tr3.f10479a).unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void x0(String str, boolean z) {
        boolean z2;
        Object obj;
        if (str == null || str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            try {
                Result.Companion companion = Result.Companion;
                ContentValues contentValues = new ContentValues();
                contentValues.put("_file_md5_changed", Integer.valueOf(z ? 1 : 0));
                obj = Result.m99constructorimpl(Integer.valueOf(nl3.d(contentValues, new String[]{str})));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                jq.a("updateFile, onFailure=", r1, "AlbumSyncUtil", null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean y() {
        return au3.d().k(true);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final hu2 y0(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
        new vd3();
        Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
        DownloadSpec[] values = DownloadSpec.values();
        ArrayList arrayList = new ArrayList();
        for (DownloadSpec downloadSpec : values) {
            if (!e01.c().K(downloadSpec) || downloadSpec.isOrigin()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(downloadSpec);
            }
        }
        for (DownloadSpec downloadSpec2 : CollectionsKt.asReversed(arrayList)) {
            vd3.f11196a.getClass();
            String b2 = vd3.a.b(str, downloadSpec2);
            if (b2 != null) {
                tt7 tt7 = new tt7(b2);
                if (tt7.e()) {
                    return new hu2(tt7, downloadSpec2);
                }
            }
        }
        kg8.e("CloudCacheHelper", "getLargestCachedThumbFile: no thumb file filter, return null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final Boolean z() {
        return Boolean.valueOf(au3.d().p());
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void z0() {
        com.oplus.gallery.framework.abilities.ocloudsync.sync.h.z.getClass();
        h.c.a().u.d(3, true);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void D0() {
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void g0() {
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void i0() {
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void j0() {
    }
}
