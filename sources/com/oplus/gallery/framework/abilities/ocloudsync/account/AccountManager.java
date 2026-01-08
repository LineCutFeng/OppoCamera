package com.oplus.gallery.framework.abilities.ocloudsync.account;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lxh;
import com.oplus.aiunit.vision.nxh;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.abilities.ocloudsync.account.acverify.AcVerifyEnvironment;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.common.constants.AccountLoginStatus;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AccountManager.kt */
@SourceDebugExtension({"SMAP\nAccountManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,844:1\n1855#2,2:845\n1855#2,2:847\n*S KotlinDebug\n*F\n+ 1 AccountManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager\n*L\n394#1:845,2\n423#1:847,2\n*E\n"})
/* loaded from: classes9.dex */
public final class AccountManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AccountManager f14172a = new AccountManager();
    public static final Context b;
    public static final LinkedHashSet c;
    public static final Lazy d;
    public static final c e;
    public static d f;
    public static boolean g;
    public static final a h;
    public static final boolean i;

    /* compiled from: AccountManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager$LifecycleCallbackWrapper;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class LifecycleCallbackWrapper implements DefaultLifecycleObserver {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super a, Unit> f14173a;

        public LifecycleCallbackWrapper(Lifecycle lifecycle, CloudSettingsActivity.CloudSettingFragment.b bVar) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
            this.f14173a = bVar;
            lifecycle.addObserver(this);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            this.f14173a = null;
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    /* compiled from: AccountManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager$LoginReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class LoginReceiver extends BroadcastReceiver {

        /* compiled from: AccountManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$LoginReceiver$onReceive$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $deleteFileUploaded;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$deleteFileUploaded = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$deleteFileUploaded, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountManager accountManager = AccountManager.f14172a;
                    AccountManager.g(this.$deleteFileUploaded);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String str;
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            kg8.b("AccountManager", 3, "LoginReceiver.onReceive action " + str);
            if (Intrinsics.areEqual(str, "com.heytap.usercenter.account_logout")) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(intent.getBooleanExtra("com.heytap.usercenter.clean_data", false), null), 2, null);
                return;
            }
            kg8.o("AccountManager", "LoginReceiver, error action", null);
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static class a {
        @Expose(deserialize = false, serialize = false)

        /* renamed from: a  reason: collision with root package name */
        public boolean f14174a;
        @SerializedName("token")
        private final String b;
        @SerializedName("userId")
        private final String c;
        @SerializedName("userName")
        private final String d;
        @SerializedName(AIAskManager.TRACE_EVENT_KEY_RESULT_CODE)
        private final String e;
        @SerializedName("resultMsg")
        private final String f;
        @SerializedName("avatarUrl")
        private final String g;
        @SerializedName("status")
        private final String h;

        public a(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(str, "token");
            Intrinsics.checkNotNullParameter(str2, "userId");
            Intrinsics.checkNotNullParameter(str3, "userName");
            Intrinsics.checkNotNullParameter(str4, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            Intrinsics.checkNotNullParameter(str5, "resultMsg");
            Intrinsics.checkNotNullParameter(str6, "avatarUrl");
            Intrinsics.checkNotNullParameter(str7, "status");
            this.f14174a = z;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = str6;
            this.h = str7;
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AccountInfo(isLogin=");
            sb.append(this.f14174a);
            sb.append(", tokenHash=");
            sb.append(this.b.hashCode());
            sb.append(", userId=");
            return q15.a(sb, this.c, ')');
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final boolean f14175a = fo7.h("debug.gallery.account.test", false);

        /* compiled from: AccountManager.kt */
        /* loaded from: classes9.dex */
        public static final class a implements AcCallback<AcApiResponse<AcAccountInfo>> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f14176a;
            public final /* synthetic */ Ref.ObjectRef<a> b;
            public final /* synthetic */ Object c;

            public a(b bVar, Object obj, Ref.ObjectRef objectRef) {
                this.f14176a = bVar;
                this.b = objectRef;
                this.c = obj;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v6, types: [T, com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a] */
            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public final void call(AcApiResponse<AcAccountInfo> acApiResponse) {
                String str;
                String str2;
                AcApiResponse<AcAccountInfo> acApiResponse2 = acApiResponse;
                Intrinsics.checkNotNullParameter(acApiResponse2, "response");
                String str3 = null;
                if (acApiResponse2.isSuccess()) {
                    kg8.b("AccountManager.AccountSDKAccess", 3, "getAccountInfo success return " + acApiResponse2);
                    str2 = "-200";
                    str = "success";
                } else {
                    kg8.b("AccountManager.AccountSDKAccess", 3, "getAccountInfo error  " + acApiResponse2.getCode() + " , " + acApiResponse2.getMsg());
                    str2 = String.valueOf(acApiResponse2.getCode());
                    String valueOf = String.valueOf(acApiResponse2.getMsg());
                    if (acApiResponse2.getCode() == -202) {
                        this.f14176a.getClass();
                        if (b.d() && !AccountManager.g) {
                            AccountManager accountManager = AccountManager.f14172a;
                            str3 = AccountManager.d().a(null);
                            if (str3 != null) {
                                kg8.b("AccountManager.AccountSDKAccess", 3, "[getAccountInfo] authorize success");
                            }
                        }
                    }
                    str = valueOf;
                }
                if (TextUtils.isEmpty(str3)) {
                    this.f14176a.getClass();
                    str3 = b.c();
                }
                if (str3 != null) {
                    Ref.ObjectRef<a> objectRef = this.b;
                    AccountManager accountManager2 = AccountManager.f14172a;
                    objectRef.element = AccountManager.a(acApiResponse2.getData(), str3, str2, str);
                }
                Object obj = this.c;
                synchronized (obj) {
                    obj.notify();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public b() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                AcAccountConfig.Builder builder = new AcAccountConfig.Builder();
                AcVerifyEnvironment.EnvironmentParams environmentParams = AcVerifyEnvironment.f14179a;
                AcAccountManager.init(AccountManager.b, builder.setAppId(environmentParams.getAppId()).setAppKey(environmentParams.getAppKey()).setTimeout(3000).create());
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                jq.a("AccountSDKAccess init with exception: ", r3, "AccountManager.AccountSDKAccess", null);
            }
        }

        @WorkerThread
        public static String c() {
            String oldToken = AcAccountManager.getOldToken(AccountManager.b);
            if (oldToken == null) {
                return null;
            }
            Map<String, String> map = lxh.f6957a;
            Intrinsics.checkNotNullParameter(oldToken, "token");
            nxh.c("token", oldToken);
            return oldToken;
        }

        @WorkerThread
        public static boolean d() {
            kg8.b("AccountManager.AccountSDKAccess", 3, "isLogin");
            if (AcAccountManager.getAccountLoginStatus() == AccountLoginStatus.LOGIN) {
                return true;
            }
            return false;
        }

        public final String a(g gVar) {
            kg8.b("AccountManager.AccountSDKAccess", 3, "accessSDKAccess.authorize");
            Object obj = new Object();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (!tcd.a("use_open_network", false)) {
                kg8.c("AccountManager.AccountSDKAccess", 3, a.INSTANCE);
                return null;
            }
            AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId()).login(AccountManager.b, false, new b(objectRef, this, gVar, obj));
            synchronized (obj) {
                obj.wait(4500);
                Unit unit = Unit.INSTANCE;
            }
            return (String) objectRef.element;
        }

        @WorkerThread
        public final a b() {
            kg8.b("AccountManager.AccountSDKAccess", 3, "getAccountInfo");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object obj = new Object();
            AcVerifyEnvironment.EnvironmentParams environmentParams = AcVerifyEnvironment.f14179a;
            AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId()).getAccountInfo(new a(this, obj, objectRef));
            synchronized (obj) {
                obj.wait(4500);
                Unit unit = Unit.INSTANCE;
            }
            return (a) objectRef.element;
        }

        public final void e(Function1<? super a, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "callbackResult");
            kg8.b("AccountManager.AccountSDKAccess", 3, "accessSDKAccess.login");
            AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId()).login(AccountManager.b, true, new d(this, function1));
        }
    }

    /* compiled from: AccountManager.kt */
    @SourceDebugExtension({"SMAP\nAccountManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager$AccountSpHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,844:1\n1#2:845\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f14177a;
        public a b;
        public volatile Boolean c = Boolean.FALSE;
        public volatile boolean d;

        @WorkerThread
        public final void a() {
            synchronized (this) {
                if (!this.f14177a) {
                    qi8.d("AccountManager.AccountSpHelper.initIfNeeded");
                    kg8.b("AccountManager.AccountSpHelper", 3, "initIfNeeded: init start");
                    long currentTimeMillis = System.currentTimeMillis();
                    b();
                    this.f14177a = true;
                    kg8.b("AccountManager.AccountSpHelper", 3, "initIfNeeded: init end cost: " + (System.currentTimeMillis() - currentTimeMillis));
                    qi8.g();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void b() {
            Boolean bool;
            String b = tcd.b("KEY_LOGIN", "boolean");
            String str = null;
            if (b != null) {
                bool = Boolean.valueOf(Boolean.parseBoolean(b));
            } else {
                bool = null;
            }
            this.c = bool;
            boolean z = false;
            this.d = tcd.a("KEY_HAD_LOGGED_IN", false);
            Boolean bool2 = this.c;
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool2, bool3) && !this.d) {
                this.d = true;
                tcd.d(Boolean.valueOf(this.d), "KEY_HAD_LOGGED_IN");
            }
            if (Intrinsics.areEqual(this.c, bool3)) {
                String b2 = tcd.b("KEY_ACCOUNT_INFO", "string");
                if (b2 != null) {
                    if (b2.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        str = b2;
                    }
                    if (str != null) {
                        a aVar = (a) ydb.c(str, a.class);
                        aVar.f14174a = true;
                        this.b = aVar;
                        return;
                    }
                }
                AccountManager.f14172a.h();
            }
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14178a;
        public final boolean b;

        public d(boolean z, boolean z2) {
            this.f14178a = z;
            this.b = z2;
        }

        public final boolean equals(Object obj) {
            d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f14178a == (dVar = (d) obj).f14178a && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f14178a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoginChangeRecorder(isLogin=");
            sb.append(this.f14178a);
            sb.append(", deleteFileUploaded=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public interface e {
        void m();

        void r(boolean z);
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<b> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return new b();
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static final class g implements Function0<Unit> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            kg8.b("AccountManager", 3, "[checkLoginStatus] authorize success ");
            AccountManager.f14172a.h();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AccountManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Function1<a, Unit> $callback;

        /* compiled from: AccountManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$login$2$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<a, Unit> $callback;
            final /* synthetic */ a $it;
            int label;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a aVar, Function1<? super a, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$it = aVar;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$it, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountManager accountManager = AccountManager.f14172a;
                    a aVar = this.$it;
                    if (aVar == null || !aVar.f14174a) {
                        z = false;
                    } else {
                        z = true;
                    }
                    accountManager.b(z, i5i.c());
                    this.$callback.invoke(this.$it);
                    AccountManager.g = false;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1<? super a, Unit> function1) {
            super(1);
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(aVar, this.$callback, null), 2, null);
        }
    }

    /* compiled from: AccountManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$registerLoginListener$2$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ e $listener;
        final /* synthetic */ d $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(d dVar, e eVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$this_apply = dVar;
            this.$listener = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.$this_apply, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = this.$this_apply;
                if (dVar.f14178a) {
                    this.$listener.m();
                } else {
                    this.$listener.r(dVar.b);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        b = context;
        c = new LinkedHashSet();
        d = LazyKt.lazy(f.INSTANCE);
        e = new c();
        h = new a("", "", "", "", false, "", "", "");
        i = b.f14175a;
        qi8.d("AccountManager.registerRefreshLoginStatusReceiver");
        AccountManager$registerRefreshLoginStatusReceiver$receiver$1 accountManager$registerRefreshLoginStatusReceiver$receiver$1 = new BroadcastReceiver() { // from class: com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$registerRefreshLoginStatusReceiver$receiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String str;
                if (intent != null) {
                    str = intent.getAction();
                } else {
                    str = null;
                }
                w8k.a("onReceive action: ", str, "AccountManager", 3);
                AccountManager accountManager = AccountManager.f14172a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new h(null, null), 2, null);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.gallery.account.ACTION_REFRESH_LOGIN_STATUS");
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        context.registerReceiver(accountManager$registerRefreshLoginStatusReceiver$receiver$1, intentFilter, "com.oppo.gallery3d.self.component.safe.permission", null, 4);
        qi8.g();
    }

    public static final a a(AcAccountInfo acAccountInfo, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (acAccountInfo == null) {
            return null;
        }
        d().getClass();
        boolean d2 = b.d();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        String ssoid = acAccountInfo.getSsoid();
        if (ssoid == null) {
            str5 = "";
        } else {
            str5 = ssoid;
        }
        String userName = acAccountInfo.getUserName();
        if (userName == null) {
            str6 = "";
        } else {
            str6 = userName;
        }
        if (str2 == null) {
            str7 = "";
        } else {
            str7 = str2;
        }
        String avatarUrl = acAccountInfo.getAvatarUrl();
        if (avatarUrl == null) {
            str8 = "";
        } else {
            str8 = avatarUrl;
        }
        String status = acAccountInfo.getStatus();
        if (status == null) {
            str9 = "";
        } else {
            str9 = status;
        }
        return new a(str4, str5, str6, str7, d2, str3, str8, str9);
    }

    public static b d() {
        return (b) d.getValue();
    }

    @WorkerThread
    public static void f(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        g = true;
        d().e(new h(function1));
    }

    @VisibleForTesting
    @WorkerThread
    public static void g(boolean z) {
        Set<e> set;
        u4c.a("onLogout deleteFileUploaded:", z, "AccountManager", 3);
        c cVar = e;
        Boolean bool = Boolean.FALSE;
        cVar.c = bool;
        tcd.d(bool, "KEY_LOGIN");
        tcd.e("");
        cVar.b = h;
        LinkedHashSet linkedHashSet = c;
        synchronized (linkedHashSet) {
            set = CollectionsKt.toSet(linkedHashSet);
            Unit unit = Unit.INSTANCE;
        }
        f = new d(false, z);
        if (set != null) {
            for (e eVar : set) {
                eVar.r(z);
            }
        }
        if (i5i.c()) {
            i();
        }
    }

    public static void i() {
        kg8.b("AccountManager", 3, "refreshLoginStatus");
        Intent intent = new Intent("com.oplus.gallery.account.ACTION_REFRESH_LOGIN_STATUS");
        Context context = b;
        context.sendBroadcast(intent.setPackage(context.getPackageName()));
    }

    public static void k(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "listener");
        LinkedHashSet linkedHashSet = c;
        synchronized (linkedHashSet) {
            linkedHashSet.remove(eVar);
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void b(boolean z, boolean z2) {
        boolean z3;
        Set<e> set;
        boolean z4;
        StringBuilder sb = new StringBuilder("checkLoginStatus: ");
        c cVar = e;
        cVar.a();
        Boolean bool = cVar.c;
        Boolean bool2 = Boolean.TRUE;
        sb.append(Intrinsics.areEqual(bool, bool2));
        sb.append(" to ");
        sb.append(z);
        sb.append(", isLoginInited = ");
        cVar.a();
        if (cVar.c != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        al2.b(sb, z3, "AccountManager", 3);
        if (AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId()).isTokenExist()) {
            h();
        } else if (z && !g) {
            d().a(new g());
        }
        cVar.a();
        if (z == Intrinsics.areEqual(cVar.c, bool2)) {
            cVar.a();
            if (cVar.c != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                if (z2) {
                    i();
                    return;
                }
                return;
            }
        }
        if (z) {
            kg8.b("AccountManager", 3, "onLogin");
            cVar.c = bool2;
            cVar.d = true;
            tcd.d(bool2, "KEY_LOGIN");
            tcd.d(bool2, "KEY_HAD_LOGGED_IN");
            LinkedHashSet linkedHashSet = c;
            synchronized (linkedHashSet) {
                set = CollectionsKt.toSet(linkedHashSet);
                Unit unit = Unit.INSTANCE;
            }
            f = new d(true, false);
            if (set != null) {
                for (e eVar : set) {
                    eVar.m();
                }
            }
            if (i5i.c()) {
                i();
                return;
            }
            return;
        }
        g(false);
    }

    @WorkerThread
    public final a c() {
        c cVar = e;
        cVar.a();
        if (cVar.b == null) {
            h();
            Unit unit = Unit.INSTANCE;
        }
        cVar.a();
        a aVar = cVar.b;
        if (aVar == null) {
            return h;
        }
        return aVar;
    }

    @WorkerThread
    public final boolean e() {
        boolean z;
        c cVar = e;
        cVar.a();
        if (cVar.c != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            d().getClass();
            b(b.d(), false);
        }
        cVar.a();
        return Intrinsics.areEqual(cVar.c, Boolean.TRUE);
    }

    @WorkerThread
    public final void h() {
        synchronized (this) {
            long currentTimeMillis = System.currentTimeMillis();
            a b2 = d().b();
            if (b2 != null) {
                e.b = b2;
                String h2 = ydb.h(b2);
                if (h2 != null) {
                    tcd.e(h2);
                }
            }
            kg8.b("AccountManager", 3, "refreshAccountInfo cost:" + (System.currentTimeMillis() - currentTimeMillis) + ", account:" + b2);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void j(e eVar, boolean z) {
        Intrinsics.checkNotNullParameter(eVar, "listener");
        LinkedHashSet linkedHashSet = c;
        synchronized (linkedHashSet) {
            linkedHashSet.add(eVar);
        }
        if (z) {
            kg8.b("AccountManager", 3, "registerLoginListener, loginChangeRecorder = " + f);
            d dVar = f;
            if (dVar != null && dVar.f14178a == e()) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i(dVar, eVar, null), 2, null);
            }
        }
    }
}
