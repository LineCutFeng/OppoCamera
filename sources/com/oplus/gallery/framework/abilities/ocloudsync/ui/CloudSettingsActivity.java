package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import androidx.annotation.WorkerThread;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bt3;
import com.oplus.aiunit.vision.co1;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.do3;
import com.oplus.aiunit.vision.dob;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.eu3;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.gw4;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.qkl;
import com.oplus.aiunit.vision.qq3;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rvk;
import com.oplus.aiunit.vision.t0c;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.wve;
import com.oplus.aiunit.vision.xu3;
import com.oplus.aiunit.vision.y41;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SlimmingTextState;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSettingsActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "CloudSettingFragment", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,775:1\n27#2,11:776\n*S KotlinDebug\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity\n*L\n127#1:776,11\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSettingsActivity extends BasePermissionsActivity {
    public static final /* synthetic */ int F = 0;
    public Boolean C;
    public CloudSettingFragment D;
    public final Lazy E = LazyKt.lazy(new d(this));

    /* compiled from: CloudSettingsActivity.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $switchParam;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$switchParam = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[autoSwitchCloudSyncStateByIntent] jump with auto switch intent. switchParam=" + this.$switchParam;
        }
    }

    /* compiled from: CloudSettingsActivity.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CloudSettingsActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CloudSettingsActivity cloudSettingsActivity) {
            super(0);
            this.this$0 = cloudSettingsActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[autoSwitchCloudSyncStateByIntent] isShowing=");
            do3.f3355a.getClass();
            sb.append(do3.b);
            sb.append(", needSwitch=");
            sb.append(this.this$0.C);
            sb.append(". skip...");
            return sb.toString();
        }
    }

    /* compiled from: CloudSettingsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$fromUserOp$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CloudSettingsActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CloudSettingsActivity cloudSettingsActivity, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = cloudSettingsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CloudSettingFragment cloudSettingFragment = this.this$0.D;
                if (cloudSettingFragment != null) {
                    cloudSettingFragment.U1();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CloudSettingsActivity.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ CloudSettingsActivity this$0;

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class a extends dn9 {
            public final /* synthetic */ CloudSettingsActivity b;

            /* compiled from: CloudSettingsActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$networkPermissionObserver$2$1$onChange$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0806a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CloudSettingsActivity this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0806a(CloudSettingsActivity cloudSettingsActivity, Continuation<? super C0806a> continuation) {
                    super(2, continuation);
                    this.this$0 = cloudSettingsActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0806a(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        CloudSettingFragment cloudSettingFragment = this.this$0.D;
                        if (cloudSettingFragment != null) {
                            cloudSettingFragment.U1();
                        }
                        CloudSettingFragment cloudSettingFragment2 = this.this$0.D;
                        if (cloudSettingFragment2 != null) {
                            cloudSettingFragment2.S1();
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0806a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CloudSettingsActivity cloudSettingsActivity, Handler handler) {
                super(handler);
                this.b = cloudSettingsActivity;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                if (vid.d()) {
                    CloudSettingsActivity cloudSettingsActivity = this.b;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(cloudSettingsActivity), Dispatchers.getIO(), null, new C0806a(cloudSettingsActivity, null), 2, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CloudSettingsActivity cloudSettingsActivity) {
            super(0);
            this.this$0 = cloudSettingsActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, new Handler(Looper.getMainLooper()));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public final void f(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion, int i) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        super.f(cTAUserOp, cTARegion, i);
        if (cTAUserOp == CTAHelper.CTAUserOp.OP_PERMITTED) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new c(this, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        r0();
        CloudSettingFragment cloudSettingFragment = new CloudSettingFragment();
        cloudSettingFragment.setArguments(getIntent().getExtras());
        this.D = cloudSettingFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        beginTransaction.replace(R$id.settingContent, cloudSettingFragment);
        beginTransaction.commit();
        WeakReference weakReference = new WeakReference(this);
        rkb.f9520a.getClass();
        rkb.c("setting_page", weakReference);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        r0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        getWindow().getDecorView().post(new aql(this, 4));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.f(this, (d.a) this.E.getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.i(this, (d.a) this.E.getValue());
    }

    public final void r0() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && extras.containsKey("needSwitch")) {
            boolean z = extras.getBoolean("needSwitch");
            kg8.i("CloudSettingFragment", new a(z), 2);
            do3.f3355a.getClass();
            if (do3.b || this.C != null) {
                kg8.P("CloudSettingFragment", null, new b(this), 2);
            } else {
                this.C = Boolean.valueOf(z);
            }
        }
    }

    /* compiled from: CloudSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class CloudSettingFragment extends BasePreferenceWithAppbarFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
        public static final /* synthetic */ int w = 0;
        public boolean g;
        public PreferenceScreen i;
        public COUISwitchLoadingPreference j;
        public COUIPreference k;
        public COUIPreference l;
        public COUIJumpPreference m;
        public COUIJumpPreference n;
        public COUISwitchPreference o;
        public PreferenceCategory p;
        public COUIMarkPreference q;
        public COUIMarkPreference r;
        public COUIRecommendedPreference s;
        public f t;
        public SyncStateInfo u;
        public final Lazy h = LazyKt.lazy(new c(this));
        public final p v = new p(this);

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14212a;

            static {
                int[] iArr = new int[SlimmingTextState.TextDisplayState.values().length];
                try {
                    iArr[SlimmingTextState.TextDisplayState.ExpectedRelease.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SlimmingTextState.TextDisplayState.ActualRelease.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14212a = iArr;
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<AccountManager.a, Unit> {
            final /* synthetic */ Function0<Unit> $hasLogin;
            final /* synthetic */ CloudSettingFragment this$0;

            /* compiled from: CloudSettingsActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$checkLogin$callback$1$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes9.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ AccountManager.a $accountInfo;
                final /* synthetic */ Function0<Unit> $hasLogin;
                int label;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(AccountManager.a aVar, Function0<Unit> function0, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.$accountInfo = aVar;
                    this.$hasLogin = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.$accountInfo, this.$hasLogin, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        AccountManager.a aVar = this.$accountInfo;
                        boolean z = false;
                        if (aVar != null && aVar.f14174a) {
                            z = true;
                        }
                        if (z) {
                            this.$hasLogin.invoke();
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
            public b(CloudSettingFragment cloudSettingFragment, Function0<Unit> function0) {
                super(1);
                this.this$0 = cloudSettingFragment;
                this.$hasLogin = function0;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountManager.a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(AccountManager.a aVar) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), Dispatchers.getMain(), null, new a(aVar, this.$hasLogin, null), 2, null);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$cloudSyncStateHelper$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<com.oplus.gallery.business_lib.timeline.view.a> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final com.oplus.gallery.business_lib.timeline.view.a invoke() {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    return new com.oplus.gallery.business_lib.timeline.view.a(activity, 2);
                }
                return null;
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ boolean $slimEnable;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(boolean z) {
                super(0);
                this.$slimEnable = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).L0(this.$slimEnable);
                if (!this.$slimEnable) {
                    kim.g(R$string.cloudsync_downlaod_origin_wlan_toast);
                }
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$onCreate$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(CloudSettingFragment cloudSettingFragment, Continuation<? super e> continuation) {
                super(2, continuation);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.U1();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class f implements OnCloudSwitchListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CloudSettingFragment f14213a;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f14214a;

                static {
                    int[] iArr = new int[OnCloudSwitchListener.SwitchType.values().length];
                    try {
                        iArr[OnCloudSwitchListener.SwitchType.ALBUM_SYNC.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[OnCloudSwitchListener.SwitchType.GPRS_SYNC.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[OnCloudSwitchListener.SwitchType.SLIMMING.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f14214a = iArr;
                }
            }

            public f(CloudSettingFragment cloudSettingFragment) {
                this.f14213a = cloudSettingFragment;
            }

            @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
            public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
                Intrinsics.checkNotNullParameter(switchType, "switchType");
                CloudSettingFragment cloudSettingFragment = this.f14213a;
                FragmentActivity activity = cloudSettingFragment.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new qq3(cloudSettingFragment, switchType, z));
                }
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<Unit> {
            final /* synthetic */ FragmentActivity $it;
            final /* synthetic */ CloudSettingFragment this$0;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ FragmentActivity $it;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity) {
                    super(0);
                    this.$it = fragmentActivity;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ICloudSyncDM q0 = e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL);
                    FragmentActivity fragmentActivity = this.$it;
                    Intrinsics.checkNotNullExpressionValue(fragmentActivity, "$it");
                    q0.U(fragmentActivity);
                    SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                    Intrinsics.checkNotNullParameter("cloud_data", MapController.ITEM_LAYER_TAG);
                    do1.b("2006014027", new co1("cloud_data"));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(CloudSettingFragment cloudSettingFragment, FragmentActivity fragmentActivity) {
                super(0);
                this.this$0 = cloudSettingFragment;
                this.$it = fragmentActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                CloudSettingFragment cloudSettingFragment = this.this$0;
                a aVar = new a(this.$it);
                int i = CloudSettingFragment.w;
                cloudSettingFragment.O1(aVar);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$onPreferenceTreeClick$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter("sync_album_setting", MapController.ITEM_LAYER_TAG);
                do1.b("2006014027", new co1("sync_album_setting"));
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    do3.f3355a.getClass();
                    do3.f(activity);
                }
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$onResume$2", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(CloudSettingFragment cloudSettingFragment, Continuation<? super i> continuation) {
                super(2, continuation);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new i(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (au3.d().h()) {
                        CloudSettingFragment cloudSettingFragment = this.this$0;
                        int i = CloudSettingFragment.w;
                        com.oplus.gallery.business_lib.timeline.view.a Q1 = cloudSettingFragment.Q1();
                        if (Q1 != null) {
                            Q1.a(this.this$0.v);
                        }
                    } else {
                        CloudSettingFragment cloudSettingFragment2 = this.this$0;
                        int i2 = CloudSettingFragment.w;
                        com.oplus.gallery.business_lib.timeline.view.a Q12 = cloudSettingFragment2.Q1();
                        if (Q12 != null) {
                            Q12.c(this.this$0.v);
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

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$onStart$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public j(Continuation<? super j> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new j(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountManager accountManager = AccountManager.f14172a;
                    AccountManager.i();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$refreshOpenDeviceNum$1", f = "CloudSettingsActivity.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public k(CloudSettingFragment cloudSettingFragment, Continuation<? super k> continuation) {
                super(2, continuation);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new k(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getDefault(), new com.oplus.gallery.framework.abilities.ocloudsync.opendevices.a(null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CloudSyncOpenDevicesUiBean cloudSyncOpenDevicesUiBean = (CloudSyncOpenDevicesUiBean) obj;
                if (cloudSyncOpenDevicesUiBean instanceof CloudSyncOpenDevicesUiBean.b) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String a2 = dob.a(new Object[]{Boxing.boxInt(((CloudSyncOpenDevicesUiBean.b) cloudSyncOpenDevicesUiBean).f14197a.size())}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)");
                    CloudSettingFragment cloudSettingFragment = this.this$0;
                    COUIJumpPreference cOUIJumpPreference = cloudSettingFragment.n;
                    if (cOUIJumpPreference != null) {
                        cOUIJumpPreference.setAssignment(cloudSettingFragment.getString(R$string.cloud_sync_setting_open_devices_count, a2));
                    }
                } else if (!(cloudSyncOpenDevicesUiBean instanceof CloudSyncOpenDevicesUiBean.a) || ((CloudSyncOpenDevicesUiBean.a) cloudSyncOpenDevicesUiBean).f14196a != CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean.EMPTY) {
                    COUIJumpPreference cOUIJumpPreference2 = this.this$0.n;
                    if (cOUIJumpPreference2 != null) {
                        cOUIJumpPreference2.setAssignment("");
                    }
                } else {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String a3 = dob.a(new Object[]{Boxing.boxInt(0)}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)");
                    CloudSettingFragment cloudSettingFragment2 = this.this$0;
                    COUIJumpPreference cOUIJumpPreference3 = cloudSettingFragment2.n;
                    if (cOUIJumpPreference3 != null) {
                        cOUIJumpPreference3.setAssignment(cloudSettingFragment2.getString(R$string.cloud_sync_setting_open_devices_count, a3));
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class l extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public l(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.W1(false);
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class m extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ FragmentActivity $it;
                final /* synthetic */ CloudSettingFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity, CloudSettingFragment cloudSettingFragment) {
                    super(0);
                    this.$it = fragmentActivity;
                    this.this$0 = cloudSettingFragment;
                }

                /* access modifiers changed from: private */
                public static final void invoke$lambda$0(FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i) {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "$it");
                    fragmentActivity.finish();
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    FragmentActivity fragmentActivity = this.$it;
                    Intrinsics.checkNotNullExpressionValue(fragmentActivity, "$it");
                    er4.a aVar = new er4.a(fragmentActivity);
                    aVar.f8573a.setNegativeButton((CharSequence) this.this$0.getString(R$string.cloudsync_dialog_button_exit), (DialogInterface.OnClickListener) new wve(this.$it, 2));
                    aVar.e(false);
                    aVar.j(this.this$0.getString(R$string.cloudsync_dialog_not_support_tips));
                    aVar.a().k();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public m(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    fw4.b(y41.f12395a, new a(activity, this.this$0));
                }
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        @SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$requestEnableStatusIfNeed$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class n extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    kim.g(com.oplus.gallery.basebiz.R$string.common_network_disconnected);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public n(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                fw4.b(y41.f12395a, a.INSTANCE);
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class o extends Lambda implements Function0<Unit> {
            final /* synthetic */ CloudSettingFragment this$0;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ CloudSettingFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(CloudSettingFragment cloudSettingFragment) {
                    super(0);
                    this.this$0 = cloudSettingFragment;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.W1(true);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public o(CloudSettingFragment cloudSettingFragment) {
                super(0);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                au3.d().B(true);
                fw4.b(y41.f12395a, new a(this.this$0));
            }
        }

        /* compiled from: CloudSettingsActivity.kt */
        /* loaded from: classes9.dex */
        public static final class p extends a.e {
            public final /* synthetic */ CloudSettingFragment b;

            /* compiled from: CloudSettingsActivity.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ SyncStateInfo $stateInfo;
                final /* synthetic */ CloudSettingFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(CloudSettingFragment cloudSettingFragment, SyncStateInfo syncStateInfo) {
                    super(0);
                    this.this$0 = cloudSettingFragment;
                    this.$stateInfo = syncStateInfo;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.u = this.$stateInfo;
                    kg8.b("CloudSettingFragment", 3, "onSyncStateChange stateInfo text:" + this.$stateInfo.f13551a + ", stateInfo.actions:" + this.$stateInfo.b);
                    COUIPreference cOUIPreference = this.this$0.k;
                    if (cOUIPreference != null) {
                        cOUIPreference.setAssignment(this.$stateInfo.f13551a);
                    }
                    SyncStateInfo.b bVar = (SyncStateInfo.b) CollectionsKt.firstOrNull((List<? extends Object>) this.$stateInfo.b);
                    if (bVar == null) {
                        COUIPreference cOUIPreference2 = this.this$0.l;
                        if (cOUIPreference2 != null) {
                            cOUIPreference2.setVisible(false);
                            return;
                        }
                        return;
                    }
                    COUIPreference cOUIPreference3 = this.this$0.l;
                    if (cOUIPreference3 != null) {
                        cOUIPreference3.setTitle(bVar.f13552a);
                    }
                    COUIPreference cOUIPreference4 = this.this$0.l;
                    if (cOUIPreference4 != null) {
                        cOUIPreference4.setVisible(true);
                    }
                }
            }

            public p(CloudSettingFragment cloudSettingFragment) {
                this.b = cloudSettingFragment;
            }

            @Override // com.oplus.gallery.business_lib.timeline.view.a.e
            public final void a(SyncStateInfo syncStateInfo) {
                Intrinsics.checkNotNullParameter(syncStateInfo, "stateInfo");
                fw4.b(y41.f12395a, new a(this.b, syncStateInfo));
            }
        }

        public final void O1(Function0<Unit> function0) {
            if (AccountManager.f14172a.e()) {
                function0.invoke();
                return;
            }
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            AccountManager.LifecycleCallbackWrapper lifecycleCallbackWrapper = new AccountManager.LifecycleCallbackWrapper(lifecycle, new b(this, function0));
            Intrinsics.checkNotNullParameter(lifecycleCallbackWrapper, Constants.METHOD_CALLBACK);
            AccountManager.g = true;
            AccountManager.d().e(new com.oplus.gallery.framework.abilities.ocloudsync.account.g(lifecycleCallbackWrapper));
        }

        public final void P1(boolean z) {
            COUIMarkPreference cOUIMarkPreference = this.q;
            if (cOUIMarkPreference != null) {
                cOUIMarkPreference.setChecked(!z);
            }
            COUIMarkPreference cOUIMarkPreference2 = this.r;
            if (cOUIMarkPreference2 != null) {
                cOUIMarkPreference2.setChecked(z);
            }
            SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
            Intrinsics.checkNotNullParameter("storage_optimization", MapController.ITEM_LAYER_TAG);
            do1.b("2006014027", new xu3("storage_optimization", z));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                bt3.b(activity, new d(z), 4);
            }
        }

        public final com.oplus.gallery.business_lib.timeline.view.a Q1() {
            return (com.oplus.gallery.business_lib.timeline.view.a) this.h.getValue();
        }

        public final void R1(boolean z) {
            COUIPreference cOUIPreference;
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.j;
            if (cOUISwitchLoadingPreference != null) {
                cOUISwitchLoadingPreference.setChecked(z);
            }
            COUIPreference cOUIPreference2 = this.k;
            if (cOUIPreference2 != null) {
                cOUIPreference2.setVisible(z);
            }
            if (!z && (cOUIPreference = this.l) != null) {
                cOUIPreference.setVisible(false);
            }
            COUIJumpPreference cOUIJumpPreference = this.m;
            if (cOUIJumpPreference != null) {
                cOUIJumpPreference.setEnabled(z);
            }
            T1(au3.d().p(), z);
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getDefault(), null, new f(this, z, null), 2, null);
        }

        public final void S1() {
            if (!vid.d() || !AccountManager.f14172a.e()) {
                COUIJumpPreference cOUIJumpPreference = this.n;
                if (cOUIJumpPreference != null) {
                    cOUIJumpPreference.setAssignment("");
                    return;
                }
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new k(this, null), 3, null);
        }

        public final void T1(boolean z, boolean z2) {
            long j2;
            int i2;
            SlimmingTextState slimmingTextState;
            String str;
            PreferenceCategory preferenceCategory = this.p;
            if (preferenceCategory != null) {
                preferenceCategory.setEnabled(z2);
            }
            if (z2) {
                COUIMarkPreference cOUIMarkPreference = this.q;
                if (cOUIMarkPreference != null) {
                    cOUIMarkPreference.setChecked(!z);
                }
                COUIMarkPreference cOUIMarkPreference2 = this.r;
                if (cOUIMarkPreference2 != null) {
                    cOUIMarkPreference2.setChecked(z);
                }
                String string = getString(R$string.cloud_sync_setting_hb_thumbnails);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                COUIMarkPreference cOUIMarkPreference3 = this.r;
                if (cOUIMarkPreference3 != null) {
                    cOUIMarkPreference3.setTitle("‏" + string);
                }
                long j3 = -1;
                boolean z3 = false;
                try {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 2;
                    aVar.f = new String[]{"sum(cloud_size)-(count(_id) * 512000) AS result_column"};
                    aVar.g = rvk.a(rvk.d());
                    aVar.h = null;
                    aVar.k = null;
                    aVar.l = null;
                    aVar.m = new t0c("result_column");
                    j2 = ((Long) aVar.b().a()).longValue();
                } catch (Exception e2) {
                    kg8.l("SlimmingUtils", 3, "getExpectedReleaseSize error", e2);
                    j2 = -1;
                }
                try {
                    ebi.a aVar2 = new ebi.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 2;
                    aVar2.f = new String[]{"sum(cloud_size)-sum(_size) AS result_column"};
                    aVar2.g = "local_file_status = 4 AND _size > 0 ";
                    aVar2.h = null;
                    aVar2.k = null;
                    aVar2.l = null;
                    aVar2.m = new t0c("result_column");
                    j3 = ((Long) aVar2.b().a()).longValue();
                } catch (Exception e3) {
                    kg8.l("SlimmingUtils", 3, "getActualReleaseSize error", e3);
                }
                try {
                    ebi.a aVar3 = new ebi.a();
                    aVar3.f6623a = 0;
                    aVar3.b = 2;
                    aVar3.f = new String[]{"count(_id)"};
                    aVar3.g = rvk.a(rvk.d());
                    aVar3.h = null;
                    aVar3.k = null;
                    aVar3.l = null;
                    aVar3.m = new gw4();
                    i2 = ((Integer) aVar3.b().a()).intValue();
                } catch (Exception e4) {
                    kg8.l("SlimmingUtils", 3, "getCompressiblePhotoCount error", e4);
                    i2 = -1;
                }
                if (i2 > 0 || j3 > 0) {
                    z3 = true;
                }
                qkl.f9039a.getClass();
                if (qkl.i == 0) {
                    if (i2 > 0) {
                        slimmingTextState = new SlimmingTextState(SlimmingTextState.TextDisplayState.ExpectedRelease, j2);
                    } else {
                        slimmingTextState = new SlimmingTextState(SlimmingTextState.TextDisplayState.Default, 0);
                    }
                } else if (!z3) {
                    slimmingTextState = new SlimmingTextState(SlimmingTextState.TextDisplayState.Default, 0);
                } else if (j3 == 0) {
                    slimmingTextState = new SlimmingTextState(SlimmingTextState.TextDisplayState.ExpectedRelease, j2);
                } else {
                    slimmingTextState = new SlimmingTextState(SlimmingTextState.TextDisplayState.ActualRelease, j3);
                }
                int i3 = a.f14212a[slimmingTextState.f14217a.ordinal()];
                if (i3 == 1) {
                    str = getString(R$string.cloud_sync_setting_optimize_hb_thumbnails_3, "⁦" + com.oplus.gallery.standard_lib.file.utils.a.A(slimmingTextState.b, getContext()) + (char) 8297);
                    Intrinsics.checkNotNull(str);
                } else if (i3 != 2) {
                    str = getString(R$string.cloud_sync_setting_optimize_hb_thumbnails);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                } else {
                    str = getString(R$string.cloud_sync_setting_optimize_hb_thumbnails_2, "⁦" + com.oplus.gallery.standard_lib.file.utils.a.A(slimmingTextState.b, getContext()) + (char) 8297);
                    Intrinsics.checkNotNull(str);
                }
                COUIMarkPreference cOUIMarkPreference4 = this.r;
                if (cOUIMarkPreference4 != null) {
                    cOUIMarkPreference4.setSummary(String.valueOf(str));
                }
            }
        }

        @WorkerThread
        public final void U1() {
            if (!bq4.e("is_region_cn", false, 6) && !bq4.e("global_enabled", false, 4)) {
                fw4.b(y41.f12395a, new l(this));
                au3 d2 = au3.d();
                m mVar = new m(this);
                n nVar = new n(this);
                o oVar = new o(this);
                d2.getClass();
                com.oplus.gallery.framework.abilities.ocloudsync.a.a().judgeOCloudState(new eu3(d2, null, oVar, mVar, nVar));
            }
        }

        public final void V1(boolean z) {
            View view;
            View view2;
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.j;
            View view3 = null;
            if (cOUISwitchLoadingPreference != null) {
                view = cOUISwitchLoadingPreference.getSwitch();
            } else {
                view = null;
            }
            if (view != null) {
                COUISwitchLoadingPreference cOUISwitchLoadingPreference2 = this.j;
                if (cOUISwitchLoadingPreference2 != null) {
                    view2 = cOUISwitchLoadingPreference2.getSwitch();
                } else {
                    view2 = null;
                }
                if (view2 instanceof COUISwitch) {
                    COUISwitchLoadingPreference cOUISwitchLoadingPreference3 = this.j;
                    if (cOUISwitchLoadingPreference3 != null) {
                        view3 = cOUISwitchLoadingPreference3.getSwitch();
                    }
                    Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.coui.appcompat.couiswitch.COUISwitch");
                    ((COUISwitch) view3).setChecked(z, false);
                }
            }
        }

        public final void W1(boolean z) {
            View view;
            View view2;
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.j;
            View view3 = null;
            if (cOUISwitchLoadingPreference != null) {
                view = cOUISwitchLoadingPreference.getSwitch();
            } else {
                view = null;
            }
            if (view != null) {
                COUISwitchLoadingPreference cOUISwitchLoadingPreference2 = this.j;
                if (cOUISwitchLoadingPreference2 != null) {
                    view2 = cOUISwitchLoadingPreference2.getSwitch();
                } else {
                    view2 = null;
                }
                if (view2 instanceof COUISwitch) {
                    COUISwitchLoadingPreference cOUISwitchLoadingPreference3 = this.j;
                    if (cOUISwitchLoadingPreference3 != null) {
                        view3 = cOUISwitchLoadingPreference3.getSwitch();
                    }
                    Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.coui.appcompat.couiswitch.COUISwitch");
                    ((COUISwitch) view3).setEnabled(z);
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            return "";
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            if (vid.d()) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new e(this, null), 2, null);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
            if (com.oplus.aiunit.vision.voe.b(com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME, "cloud_data_album") != false) goto L_0x0043;
         */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onCreatePreferences(android.os.Bundle r8, java.lang.String r9) {
            /*
            // Method dump skipped, instructions count: 277
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity.CloudSettingFragment.onCreatePreferences(android.os.Bundle, java.lang.String):void");
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            SharedPreferences sharedPreferences;
            super.onDestroy();
            PreferenceScreen preferenceScreen = this.i;
            if (!(preferenceScreen == null || (sharedPreferences = preferenceScreen.getSharedPreferences()) == null)) {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(this);
            }
            au3 d2 = au3.d();
            f fVar = this.t;
            if (fVar == null) {
                d2.getClass();
            } else {
                synchronized (d2.b) {
                    d2.b.remove(fVar);
                }
            }
            com.oplus.gallery.business_lib.timeline.view.a Q1 = Q1();
            if (Q1 != null) {
                Q1.c.clear();
                Q1.b().removeMessages(1);
            }
            this.g = false;
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            ArrayList arrayList;
            SyncStateInfo.b bVar;
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            w8k.a("onPreferenceTreeClick, clickedKey = ", key, "CloudSettingFragment", 3);
            if (key != null) {
                switch (key.hashCode()) {
                    case -1144357387:
                        if (key.equals("pref_key_cloud_setting_hd_thumbnails")) {
                            P1(true);
                            break;
                        }
                        break;
                    case -192299511:
                        if (key.equals("perf_key_cloud_setting_album_check")) {
                            O1(new h(this));
                            break;
                        }
                        break;
                    case 530274572:
                        if (key.equals("pref_key_cloud_setting_auto_sync_status_handle")) {
                            SyncStateInfo syncStateInfo = this.u;
                            if (!(syncStateInfo == null || (arrayList = syncStateInfo.b) == null || (bVar = (SyncStateInfo.b) CollectionsKt.firstOrNull((List<? extends Object>) arrayList)) == null || (activity = getActivity()) == null)) {
                                Lazy<HandlerThread> lazy = com.oplus.gallery.business_lib.timeline.view.a.f;
                                a.d.a(bVar, activity);
                                break;
                            }
                        }
                        break;
                    case 551298833:
                        if (key.equals("pref_key_cloud_setting_data_detail")) {
                            FragmentActivity activity2 = getActivity();
                            if (activity2 != null) {
                                bt3.b(activity2, new g(this, activity2), 6);
                                break;
                            }
                        }
                        break;
                    case 601229776:
                        if (key.equals("pref_key_cloud_setting_sync_enable_devices")) {
                            FragmentActivity activity3 = getActivity();
                            if (activity3 != null) {
                                bt3.b(activity3, new a(this, activity3), 6);
                                break;
                            }
                        }
                        break;
                    case 1111840746:
                        if (key.equals("pref_key_cloud_setting_origin_phone")) {
                            P1(false);
                            break;
                        }
                        break;
                }
                return false;
            }
            if3.b("onPreferenceTreeClick other:", key, "CloudSettingFragment", null);
            return false;
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            FragmentActivity activity;
            super.onResume();
            if (this.g && !e01.c().R0() && (activity = getActivity()) != null) {
                do3.k(activity, true, CloudSyncOpenEntrance.SETTING, false, null, 56);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new i(this, null), 2, null);
            T1(au3.d().p(), au3.d().h());
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onStart() {
            super.onStart();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new j(null), 2, null);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onStop() {
            super.onStop();
            com.oplus.gallery.business_lib.timeline.view.a Q1 = Q1();
            if (Q1 != null) {
                Q1.c(this.v);
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        }
    }
}
