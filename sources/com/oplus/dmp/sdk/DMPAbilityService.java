package com.oplus.dmp.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.JobKt;

/* compiled from: DMPAbilityService.kt */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0014\u0018\u0000 .2\u00020\u0001:\u0002-.B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0005H@¢\u0006\u0002\u0010\u001aJ.\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eH@¢\u0006\u0002\u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0005H@¢\u0006\u0002\u0010\u001aJ\u0012\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020\u001cR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u0002\n\u0000R.\u0010\u0006\u001a\"\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007j\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b`\nX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0001X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/oplus/dmp/sdk/DMPAbilityService;", "", "()V", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "bindServiceContinuations", "Ljava/util/ArrayList;", "Lkotlin/coroutines/Continuation;", "Lcom/oplus/dmp/sdk/IDMPService;", "Lkotlin/collections/ArrayList;", "callAbilityMap", "", "", "Lcom/oplus/dmp/sdk/IApiCallback;", "isBound", "", "lock", "remoteService", "serviceConnection", "com/oplus/dmp/sdk/DMPAbilityService$serviceConnection$1", "Lcom/oplus/dmp/sdk/DMPAbilityService$serviceConnection$1;", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "bindService", "context", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAbilityMethod", "", "abilityName", "params", "Landroid/os/Bundle;", Constants.METHOD_CALLBACK, "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lcom/oplus/dmp/sdk/IApiCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAbilityServiceIntent", "Landroid/content/Intent;", "getRemoteService", "notifyServiceConnectResult", NotificationCompat.CATEGORY_SERVICE, "onServiceUnbound", "remoteAbilityCall", "remote", SearchProtocol.ARG_REQUEST, "Lcom/oplus/dmp/sdk/DMPAbilityService$AbilityRequest;", "unbind", "AbilityRequest", "Companion", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDMPAbilityService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMPAbilityService.kt\ncom/oplus/dmp/sdk/DMPAbilityService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,186:1\n215#2,2:187\n*S KotlinDebug\n*F\n+ 1 DMPAbilityService.kt\ncom/oplus/dmp/sdk/DMPAbilityService\n*L\n164#1:187,2\n*E\n"})
/* loaded from: classes5.dex */
public final class DMPAbilityService {
    public static final Companion Companion = new Companion(null);
    private static final String DMP_PACKAGE_NAME = "com.oplus.dmp";
    private static final String SERVICE_START_INTENT = "com.oplus.dmp.ability.service.startservice";
    private static final String TAG = "DMPAbilityService";
    private boolean isBound;
    private IDMPService remoteService;
    private final CoroutineScope serviceScope = CoroutineScopeKt.MainScope();
    private WeakReference<Context> appContext = new WeakReference<>(null);
    private ArrayList<Continuation<IDMPService>> bindServiceContinuations = new ArrayList<>();
    private Map<String, IApiCallback> callAbilityMap = new LinkedHashMap();
    private final Object lock = new Object();
    private final DMPAbilityService$serviceConnection$1 serviceConnection = new DMPAbilityService$serviceConnection$1(this);

    /* compiled from: DMPAbilityService.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/dmp/sdk/DMPAbilityService$AbilityRequest;", "", "abilityName", "", "params", "Landroid/os/Bundle;", Constants.METHOD_CALLBACK, "Lcom/oplus/dmp/sdk/IApiCallback;", "(Ljava/lang/String;Landroid/os/Bundle;Lcom/oplus/dmp/sdk/IApiCallback;)V", "getAbilityName", "()Ljava/lang/String;", "getCallback", "()Lcom/oplus/dmp/sdk/IApiCallback;", "getParams", "()Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class AbilityRequest {
        private final String abilityName;
        private final IApiCallback callback;
        private final Bundle params;

        public AbilityRequest(String str, Bundle bundle, IApiCallback iApiCallback) {
            Intrinsics.checkNotNullParameter(str, "abilityName");
            Intrinsics.checkNotNullParameter(bundle, "params");
            Intrinsics.checkNotNullParameter(iApiCallback, Constants.METHOD_CALLBACK);
            this.abilityName = str;
            this.params = bundle;
            this.callback = iApiCallback;
        }

        public static /* synthetic */ AbilityRequest copy$default(AbilityRequest abilityRequest, String str, Bundle bundle, IApiCallback iApiCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                str = abilityRequest.abilityName;
            }
            if ((i & 2) != 0) {
                bundle = abilityRequest.params;
            }
            if ((i & 4) != 0) {
                iApiCallback = abilityRequest.callback;
            }
            return abilityRequest.copy(str, bundle, iApiCallback);
        }

        public final String component1() {
            return this.abilityName;
        }

        public final Bundle component2() {
            return this.params;
        }

        public final IApiCallback component3() {
            return this.callback;
        }

        public final AbilityRequest copy(String str, Bundle bundle, IApiCallback iApiCallback) {
            Intrinsics.checkNotNullParameter(str, "abilityName");
            Intrinsics.checkNotNullParameter(bundle, "params");
            Intrinsics.checkNotNullParameter(iApiCallback, Constants.METHOD_CALLBACK);
            return new AbilityRequest(str, bundle, iApiCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AbilityRequest)) {
                return false;
            }
            AbilityRequest abilityRequest = (AbilityRequest) obj;
            if (Intrinsics.areEqual(this.abilityName, abilityRequest.abilityName) && Intrinsics.areEqual(this.params, abilityRequest.params) && Intrinsics.areEqual(this.callback, abilityRequest.callback)) {
                return true;
            }
            return false;
        }

        public final String getAbilityName() {
            return this.abilityName;
        }

        public final IApiCallback getCallback() {
            return this.callback;
        }

        public final Bundle getParams() {
            return this.params;
        }

        public int hashCode() {
            int hashCode = this.params.hashCode();
            return this.callback.hashCode() + ((hashCode + (this.abilityName.hashCode() * 31)) * 31);
        }

        public String toString() {
            String str = this.abilityName;
            Bundle bundle = this.params;
            IApiCallback iApiCallback = this.callback;
            return "AbilityRequest(abilityName=" + str + ", params=" + bundle + ", callback=" + iApiCallback + ")";
        }
    }

    /* compiled from: DMPAbilityService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/dmp/sdk/DMPAbilityService$Companion;", "", "()V", "DMP_PACKAGE_NAME", "", "SERVICE_START_INTENT", "TAG", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* access modifiers changed from: private */
    public final Object bindService(Context context, Continuation<? super IDMPService> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        Logger.d(TAG, "bind ability service", new Object[0]);
        synchronized (this.lock) {
            Intent abilityServiceIntent = getAbilityServiceIntent(context);
            if (abilityServiceIntent == null) {
                Logger.w(TAG, "cannot find dmp ability service", new Object[0]);
                safeContinuation.resumeWith(Result.m99constructorimpl(null));
            } else {
                this.appContext = new WeakReference<>(context);
                this.isBound = false;
                try {
                    this.isBound = context.bindService(abilityServiceIntent, this.serviceConnection, 577);
                } catch (SecurityException e) {
                    String message = e.getMessage();
                    Logger.e(TAG, "bind ability service got SecurityException: " + message, new Object[0]);
                }
                if (!this.isBound) {
                    ComponentName component = abilityServiceIntent.getComponent();
                    Logger.w(TAG, "failed to bind ability service " + component, new Object[0]);
                    safeContinuation.resumeWith(Result.m99constructorimpl(null));
                } else {
                    this.bindServiceContinuations.add(safeContinuation);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    private final Intent getAbilityServiceIntent(Context context) {
        Intent intent = new Intent(SERVICE_START_INTENT);
        intent.setPackage("com.oplus.dmp");
        return intent;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getRemoteService(android.content.Context r5, kotlin.coroutines.Continuation<? super com.oplus.dmp.sdk.IDMPService> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.oplus.dmp.sdk.DMPAbilityService$getRemoteService$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.dmp.sdk.DMPAbilityService$getRemoteService$1 r0 = (com.oplus.dmp.sdk.DMPAbilityService$getRemoteService$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.dmp.sdk.DMPAbilityService$getRemoteService$1 r0 = new com.oplus.dmp.sdk.DMPAbilityService$getRemoteService$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r4 = r0.L$1
            com.oplus.dmp.sdk.DMPAbilityService r4 = (com.oplus.dmp.sdk.DMPAbilityService) r4
            java.lang.Object r5 = r0.L$0
            com.oplus.dmp.sdk.DMPAbilityService r5 = (com.oplus.dmp.sdk.DMPAbilityService) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x004e
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.dmp.sdk.IDMPService r6 = r4.remoteService
            if (r6 != 0) goto L_0x0053
            r0.L$0 = r4
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r6 = r4.bindService(r5, r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r5 = r4
        L_0x004e:
            com.oplus.dmp.sdk.IDMPService r6 = (com.oplus.dmp.sdk.IDMPService) r6
            r4.remoteService = r6
            r4 = r5
        L_0x0053:
            com.oplus.dmp.sdk.IDMPService r4 = r4.remoteService
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.DMPAbilityService.getRemoteService(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void notifyServiceConnectResult(IDMPService iDMPService) {
        Iterator<Continuation<IDMPService>> it = this.bindServiceContinuations.iterator();
        while (it.hasNext()) {
            Continuation<IDMPService> next = it.next();
            if (JobKt.isActive(next.getContext())) {
                Intrinsics.checkNotNull(next);
                next.resumeWith(Result.m99constructorimpl(iDMPService));
            }
        }
        this.bindServiceContinuations.clear();
    }

    /* access modifiers changed from: private */
    public final void onServiceUnbound() {
        Logger.d(TAG, "onServiceUnbound", new Object[0]);
        synchronized (this.lock) {
            if (this.isBound) {
                notifyServiceConnectResult(null);
            }
            this.remoteService = null;
            this.isBound = false;
            for (Map.Entry<String, IApiCallback> entry : this.callAbilityMap.entrySet()) {
                entry.getValue().onResult(-4, "", null);
            }
            this.callAbilityMap.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void remoteAbilityCall(IDMPService iDMPService, AbilityRequest abilityRequest) {
        Logger.d(TAG, "execute remote ability call", new Object[0]);
        BuildersKt.launch$default(GlobalScope.INSTANCE, null, null, new DMPAbilityService$remoteAbilityCall$1(this, abilityRequest, iDMPService, null), 3, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object callAbilityMethod(android.content.Context r6, java.lang.String r7, android.os.Bundle r8, com.oplus.dmp.sdk.IApiCallback r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.oplus.dmp.sdk.DMPAbilityService$callAbilityMethod$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.oplus.dmp.sdk.DMPAbilityService$callAbilityMethod$1 r0 = (com.oplus.dmp.sdk.DMPAbilityService$callAbilityMethod$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.dmp.sdk.DMPAbilityService$callAbilityMethod$1 r0 = new com.oplus.dmp.sdk.DMPAbilityService$callAbilityMethod$1
            r0.<init>(r5, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r5 = r0.L$3
            r9 = r5
            com.oplus.dmp.sdk.IApiCallback r9 = (com.oplus.dmp.sdk.IApiCallback) r9
            java.lang.Object r5 = r0.L$2
            r8 = r5
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.lang.Object r5 = r0.L$1
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.L$0
            com.oplus.dmp.sdk.DMPAbilityService r5 = (com.oplus.dmp.sdk.DMPAbilityService) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x006e
        L_0x003c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0044:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "callAbilityMethod: "
            r10.<init>(r2)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r4 = "DMPAbilityService"
            com.oplus.dmp.sdk.common.log.Logger.d(r4, r10, r2)
            r0.L$0 = r5
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r9
            r0.label = r3
            java.lang.Object r10 = r5.getRemoteService(r6, r0)
            if (r10 != r1) goto L_0x006e
            return r1
        L_0x006e:
            com.oplus.dmp.sdk.IDMPService r10 = (com.oplus.dmp.sdk.IDMPService) r10
            if (r10 == 0) goto L_0x007b
            com.oplus.dmp.sdk.DMPAbilityService$AbilityRequest r6 = new com.oplus.dmp.sdk.DMPAbilityService$AbilityRequest
            r6.<init>(r7, r8, r9)
            r5.remoteAbilityCall(r10, r6)
            goto L_0x0082
        L_0x007b:
            java.lang.String r5 = ""
            r6 = 0
            r7 = -4
            r9.onResult(r7, r5, r6)
        L_0x0082:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.DMPAbilityService.callAbilityMethod(android.content.Context, java.lang.String, android.os.Bundle, com.oplus.dmp.sdk.IApiCallback, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void unbind() {
        Logger.d(TAG, "unbind", new Object[0]);
        BuildersKt.launch$default(this.serviceScope, null, null, new DMPAbilityService$unbind$1(this, null), 3, null);
    }
}
