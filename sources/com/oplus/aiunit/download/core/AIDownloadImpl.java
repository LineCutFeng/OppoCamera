package com.oplus.aiunit.download.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.ApiVersionUtils;
import com.oplus.aiunit.download.api.DownloadRequest;
import com.oplus.aiunit.download.core.AIDownloadImpl;
import com.oplus.aiunit.download.core.AIDownloadImpl$clientHandler$2;
import com.oplus.aiunit.download.utls.DownloadConstantsKt;
import com.oplus.aiunit.vision.v9;
import com.oplus.aiunit.vision.w9;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\u0018\u0000 T2\u00020\u0001:\u0002TUB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\"H\u0002J \u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J \u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001eH\u0003J\u0010\u00102\u001a\u00020%2\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u001eH\u0002J \u00107\u001a\u00020%2\u0006\u00106\u001a\u00020\u001e2\u0006\u00103\u001a\u0002042\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010:\u001a\u00020%2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020<H\u0002J(\u0010=\u001a\u00020%2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u000209H\u0002J\u000e\u0010B\u001a\u00020%2\u0006\u00106\u001a\u00020\u001eJ\u0006\u0010C\u001a\u00020%J\u0006\u0010D\u001a\u00020%J\b\u0010E\u001a\u00020%H\u0002J\b\u0010F\u001a\u00020%H\u0002J\u0012\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\"H\u0002J\b\u0010H\u001a\u00020%H\u0002J\u0010\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020\u0011H\u0002J\u0010\u0010K\u001a\u0002092\u0006\u00106\u001a\u00020\u001eH\u0002J\u000e\u0010L\u001a\u0002092\u0006\u00106\u001a\u00020\u001eJ8\u0010M\u001a\u00020%2\u0006\u0010.\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010N\u001a\u0002042\u0006\u0010/\u001a\u0002002\u0006\u0010O\u001a\u000209J\u0016\u0010P\u001a\u00020%2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*J\u000e\u0010Q\u001a\u00020%2\u0006\u00106\u001a\u00020\u001eJ\u0010\u0010R\u001a\u00020%2\u0006\u0010&\u001a\u00020\"H\u0002J\u001e\u0010S\u001a\u00020%2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\"2\u0006\u0010/\u001a\u000200R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\u000e\u001a\u00060\u000fR\u00020\u0000X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R \u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001dX\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u001dX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/oplus/aiunit/download/core/AIDownloadImpl;", "", "()V", "clientHandler", "Landroid/os/Handler;", "getClientHandler", "()Landroid/os/Handler;", "clientHandler$delegate", "Lkotlin/Lazy;", "clientMessenger", "Landroid/os/Messenger;", "getClientMessenger", "()Landroid/os/Messenger;", "clientMessenger$delegate", "connection", "Lcom/oplus/aiunit/download/core/AIDownloadImpl$DownloadConnection;", Downloads.Impl.RequestHeaders.URI_SEGMENT, "Landroid/os/Bundle;", "lock", "Ljava/util/concurrent/locks/ReadWriteLock;", "looper", "Landroid/os/Looper;", "getLooper", "()Landroid/os/Looper;", "looper$delegate", "mContext", "Landroid/content/Context;", "remoteMessenger", "requestListenerMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/oplus/aiunit/download/core/ListenerInfo;", "requestMap", "Lcom/oplus/aiunit/download/api/DownloadRequest;", "workerHandler", "addRequest", "", SearchProtocol.ARG_REQUEST, "addRequestListener", "groupName", "listener", "Lcom/oplus/aiunit/download/core/DownloadListener;", "command", "Lcom/oplus/aiunit/download/core/Command;", "bindRemoteService", "context", "serviceType", "Lcom/oplus/aiunit/core/data/ServiceType;", "requestId", "callAllFail", "errCode", "", "callCancel", "name", "callFail", "removeIfNeed", "", "callQueryInfo", "info", "Lcom/oplus/aiunit/download/core/DownloadInfo;", "callSuccess", "fullSize", "", "actualSize", "breakpoint", TrackHelper.KEY_CANCEL, "cancelAll", Action.LIFE_CIRCLE_VALUE_DESTROY, "destroyWhenCompleteIfNeed", "executeAll", "getRemoteMessengerSafely", "handleConnectTimeout", "handleData", "data", "hasTaskDownloading", "isDownloading", AIAskManager.KEY_QUERY, "sceneOrDetect", "autoBind", "register", "removeRequest", "requestSingle", "start", "Companion", "DownloadConnection", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIDownloadImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIDownloadImpl.kt\ncom/oplus/aiunit/download/core/AIDownloadImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,578:1\n1#2:579\n1855#3,2:580\n1855#3,2:586\n1855#3,2:588\n1855#3,2:592\n1855#3,2:594\n1855#3,2:596\n1855#3,2:598\n1855#3,2:600\n1855#3,2:602\n1855#3,2:604\n1855#3,2:606\n1855#3,2:608\n1855#3,2:610\n1855#3,2:612\n1855#3,2:614\n1855#3,2:616\n1855#3,2:618\n1855#3,2:620\n215#4,2:582\n215#4,2:584\n215#4,2:590\n*S KotlinDebug\n*F\n+ 1 AIDownloadImpl.kt\ncom/oplus/aiunit/download/core/AIDownloadImpl\n*L\n180#1:580,2\n289#1:586,2\n292#1:588,2\n319#1:592,2\n322#1:594,2\n332#1:596,2\n347#1:598,2\n350#1:600,2\n357#1:602,2\n360#1:604,2\n388#1:606,2\n391#1:608,2\n401#1:610,2\n404#1:612,2\n411#1:614,2\n414#1:616,2\n418#1:618,2\n421#1:620,2\n234#1:582,2\n270#1:584,2\n314#1:590,2\n*E\n"})
/* loaded from: classes6.dex */
public final class AIDownloadImpl {
    private static final String ACTION_DOWNLOAD = "com.oplus.aiunit.BIND_DOWNLOAD_SERVICE";
    private static final int CONNECTED = 1;
    private static final int CONNECTING = 2;
    public static final Companion Companion = new Companion(null);
    private static final long DELAY_HANDLE_CONNECT_TIMEOUT = 4000;
    private static final int DISCONNECT = 0;
    private static final String DISPATCH_THREAD_NAME = "AI_Download_Client";
    private static final int MSG_CONNECT_TIMEOUT = 100;
    private static final int MSG_DESTROY = 101;
    private static final String SERVICE_NAME_DOWNLOAD = "com.oplus.aiunit.download.service.AIUnitDownloadService";
    private static final String TAG = "AIDownloadImpl";
    private Bundle headers;
    private Context mContext;
    private Messenger remoteMessenger;
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<DownloadRequest>> requestMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<ListenerInfo>> requestListenerMap = new ConcurrentHashMap<>();
    private final Lazy looper$delegate = LazyKt.lazy(AIDownloadImpl$looper$2.INSTANCE);
    private final Handler workerHandler = new Handler(getLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.u9
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return AIDownloadImpl.workerHandler$lambda$0(AIDownloadImpl.this, message);
        }
    });
    private final Lazy clientHandler$delegate = LazyKt.lazy(new Function0<AIDownloadImpl$clientHandler$2.AnonymousClass1>(this) { // from class: com.oplus.aiunit.download.core.AIDownloadImpl$clientHandler$2
        final /* synthetic */ AIDownloadImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            Looper looper = this.this$0.getLooper();
            final AIDownloadImpl aIDownloadImpl = this.this$0;
            return new Handler(looper) { // from class: com.oplus.aiunit.download.core.AIDownloadImpl$clientHandler$2.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    Object obj;
                    Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                    AIDownloadImpl aIDownloadImpl2 = aIDownloadImpl;
                    try {
                        Result.Companion companion = Result.Companion;
                        Bundle data = message.getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        aIDownloadImpl2.handleData(data);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                    if (r1 != null) {
                        AILog.e("AIDownloadImpl", "handleData: " + r1);
                    }
                }
            };
        }
    });
    private final Lazy clientMessenger$delegate = LazyKt.lazy(new Function0<Messenger>(this) { // from class: com.oplus.aiunit.download.core.AIDownloadImpl$clientMessenger$2
        final /* synthetic */ AIDownloadImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Messenger invoke() {
            return new Messenger(this.this$0.getClientHandler());
        }
    });
    private final DownloadConnection connection = new DownloadConnection();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/download/core/AIDownloadImpl$Companion;", "", "()V", "ACTION_DOWNLOAD", "", "CONNECTED", "", "CONNECTING", "DELAY_HANDLE_CONNECT_TIMEOUT", "", "DISCONNECT", "DISPATCH_THREAD_NAME", "MSG_CONNECT_TIMEOUT", "MSG_DESTROY", "SERVICE_NAME_DOWNLOAD", "TAG", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\fJ\u001c\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/download/core/AIDownloadImpl$DownloadConnection;", "Landroid/content/ServiceConnection;", "Landroid/os/IBinder$DeathRecipient;", "(Lcom/oplus/aiunit/download/core/AIDownloadImpl;)V", "connectState", "", "mService", "Landroid/os/IBinder;", "binderDied", "", Action.LIFE_CIRCLE_VALUE_DESTROY, "isBinderAlive", "", "isConnected", "isConnecting", "isDisconnect", "onServiceConnected", "name", "Landroid/content/ComponentName;", NotificationCompat.CATEGORY_SERVICE, "onServiceDisconnected", "setState", "state", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIDownloadImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIDownloadImpl.kt\ncom/oplus/aiunit/download/core/AIDownloadImpl$DownloadConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,578:1\n1#2:579\n*E\n"})
    /* loaded from: classes6.dex */
    public final class DownloadConnection implements ServiceConnection, IBinder.DeathRecipient {
        private volatile int connectState;
        private volatile IBinder mService;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public DownloadConnection() {
        }

        /* JADX INFO: finally extract failed */
        /* access modifiers changed from: private */
        public static final void onServiceConnected$lambda$1(IBinder iBinder, AIDownloadImpl aIDownloadImpl, DownloadConnection downloadConnection) {
            Unit unit;
            Intrinsics.checkNotNullParameter(aIDownloadImpl, "this$0");
            Intrinsics.checkNotNullParameter(downloadConnection, "this$1");
            AILog.i(AIDownloadImpl.TAG, "onServiceConnected " + iBinder);
            if (iBinder == null) {
                AILog.i(AIDownloadImpl.TAG, "onServiceConnected service = null");
                aIDownloadImpl.callAllFail(118);
                aIDownloadImpl.destroy();
                return;
            }
            aIDownloadImpl.workerHandler.removeMessages(100);
            aIDownloadImpl.lock.writeLock().lock();
            try {
                downloadConnection.mService = iBinder;
                Result.Companion companion = Result.Companion;
                IBinder iBinder2 = downloadConnection.mService;
                if (iBinder2 != null) {
                    iBinder2.linkToDeath(downloadConnection, 0);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m99constructorimpl(unit);
                aIDownloadImpl.remoteMessenger = new Messenger(iBinder);
                downloadConnection.connectState = 1;
                aIDownloadImpl.lock.writeLock().unlock();
                aIDownloadImpl.executeAll();
            } catch (Throwable th) {
                aIDownloadImpl.lock.writeLock().unlock();
                throw th;
            }
        }

        /* access modifiers changed from: private */
        public static final void onServiceDisconnected$lambda$5(AIDownloadImpl aIDownloadImpl, DownloadConnection downloadConnection) {
            Boolean bool;
            Unit unit;
            Intrinsics.checkNotNullParameter(aIDownloadImpl, "this$0");
            Intrinsics.checkNotNullParameter(downloadConnection, "this$1");
            AILog.e(AIDownloadImpl.TAG, "onServiceDisconnected");
            aIDownloadImpl.lock.writeLock().lock();
            try {
                Result.Companion companion = Result.Companion;
                IBinder iBinder = downloadConnection.mService;
                if (iBinder != null) {
                    bool = Boolean.valueOf(iBinder.unlinkToDeath(downloadConnection, 0));
                } else {
                    bool = null;
                }
                Result.m99constructorimpl(bool);
                if (downloadConnection.mService != null) {
                    Context context = aIDownloadImpl.mContext;
                    if (context != null) {
                        context.unbindService(aIDownloadImpl.connection);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m98boximpl(Result.m99constructorimpl(unit));
                }
                downloadConnection.mService = null;
                aIDownloadImpl.remoteMessenger = null;
                downloadConnection.connectState = 0;
                aIDownloadImpl.lock.writeLock().unlock();
                aIDownloadImpl.callAllFail(127);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Boolean bool;
            AILog.i(AIDownloadImpl.TAG, "binderDied");
            AIDownloadImpl.this.lock.writeLock().lock();
            try {
                Result.Companion companion = Result.Companion;
                IBinder iBinder = this.mService;
                if (iBinder != null) {
                    bool = Boolean.valueOf(iBinder.unlinkToDeath(this, 0));
                } else {
                    bool = null;
                }
                Result.m99constructorimpl(bool);
                this.mService = null;
                AIDownloadImpl.this.remoteMessenger = null;
                this.connectState = 0;
                AIDownloadImpl.this.lock.writeLock().unlock();
                AIDownloadImpl.this.callAllFail(127);
            }
        }

        public final void destroy() {
            Boolean bool;
            AILog.i(AIDownloadImpl.TAG, Action.LIFE_CIRCLE_VALUE_DESTROY);
            if (isConnected()) {
                AIDownloadImpl.this.lock.writeLock().lock();
                try {
                    Result.Companion companion = Result.Companion;
                    IBinder iBinder = this.mService;
                    if (iBinder != null) {
                        bool = Boolean.valueOf(iBinder.unlinkToDeath(this, 0));
                    } else {
                        bool = null;
                    }
                    Result.m99constructorimpl(bool);
                    this.mService = null;
                    AIDownloadImpl.this.remoteMessenger = null;
                    this.connectState = 0;
                    AIDownloadImpl.this.lock.writeLock().unlock();
                    AIDownloadImpl.this.callAllFail(127);
                }
            }
        }

        public final boolean isBinderAlive() {
            boolean z;
            AIDownloadImpl.this.lock.readLock().lock();
            try {
                IBinder iBinder = this.mService;
                if (iBinder != null) {
                    z = iBinder.isBinderAlive();
                } else {
                    z = false;
                }
                return z;
            } finally {
                AIDownloadImpl.this.lock.readLock().unlock();
            }
        }

        public final boolean isConnected() {
            AIDownloadImpl.this.lock.readLock().lock();
            try {
                boolean z = true;
                if (this.connectState != 1) {
                    z = false;
                }
                return z;
            } finally {
                AIDownloadImpl.this.lock.readLock().unlock();
            }
        }

        public final boolean isConnecting() {
            boolean z;
            AIDownloadImpl.this.lock.readLock().lock();
            try {
                if (this.connectState == 2) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                AIDownloadImpl.this.lock.readLock().unlock();
            }
        }

        public final boolean isDisconnect() {
            boolean z;
            AIDownloadImpl.this.lock.readLock().lock();
            try {
                if (this.connectState == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                AIDownloadImpl.this.lock.readLock().unlock();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AIDownloadImpl.this.workerHandler.post(new v9(0, iBinder, AIDownloadImpl.this, this));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AIDownloadImpl.this.workerHandler.post(new w9(0, AIDownloadImpl.this, this));
        }

        public final void setState(int i) {
            AIDownloadImpl.this.lock.writeLock().lock();
            try {
                this.connectState = i;
            } finally {
                AIDownloadImpl.this.lock.writeLock().unlock();
            }
        }
    }

    private final void addRequest(DownloadRequest downloadRequest) {
        downloadRequest.getOrBuildRequestId$aiunit_sdk_download_release();
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(downloadRequest.getName());
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            ConcurrentHashMap<String, CopyOnWriteArrayList<DownloadRequest>> concurrentHashMap = this.requestMap;
            String name = downloadRequest.getName();
            copyOnWriteArrayList2.add(downloadRequest);
            concurrentHashMap.put(name, copyOnWriteArrayList2);
        } else if (!copyOnWriteArrayList.contains(downloadRequest)) {
            copyOnWriteArrayList.add(downloadRequest);
        }
        DownloadListener downloadListener = downloadRequest.getDownloadListener();
        if (downloadListener != null) {
            addRequestListener(downloadRequest.getName(), downloadListener, downloadRequest.getCommand());
        }
    }

    private final void addRequestListener(String str, DownloadListener downloadListener, Command command) {
        Object obj;
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            ConcurrentHashMap<String, CopyOnWriteArrayList<ListenerInfo>> concurrentHashMap = this.requestListenerMap;
            copyOnWriteArrayList2.add(new ListenerInfo(str, command, downloadListener));
            concurrentHashMap.put(str, copyOnWriteArrayList2);
            return;
        }
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((ListenerInfo) obj).getListener(), downloadListener)) {
                break;
            }
        }
        if (obj == null) {
            copyOnWriteArrayList.add(new ListenerInfo(str, command, downloadListener));
        }
    }

    @SuppressLint({"InlinedApi,NewApi"})
    private final void bindRemoteService(Context context, ServiceType serviceType, String str) {
        AILog.i(TAG, "bindRemoteService");
        this.connection.setState(2);
        Intent intent = new Intent(ACTION_DOWNLOAD);
        intent.setComponent(new ComponentName(serviceType.getPkgName(), SERVICE_NAME_DOWNLOAD));
        intent.setType(context.getPackageName());
        if (ApiVersionUtils.isQ()) {
            intent.setIdentifier(str);
        }
        intent.putExtras(AIProtocol.getExtras(context));
        context.bindService(intent, this.connection, 513);
        this.workerHandler.removeMessages(100);
        this.workerHandler.sendEmptyMessageDelayed(100, DELAY_HANDLE_CONNECT_TIMEOUT);
    }

    /* access modifiers changed from: private */
    public final void callAllFail(int i) {
        for (Map.Entry<String, CopyOnWriteArrayList<DownloadRequest>> entry : this.requestMap.entrySet()) {
            callFail(entry.getKey(), i, false);
        }
        this.requestMap.clear();
    }

    private final void callCancel(String str) {
        DownloadListener listener;
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(str);
        if (copyOnWriteArrayList != null) {
            for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                downloadRequest.setState(8);
            }
        }
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList2 != null) {
            for (ListenerInfo listenerInfo : copyOnWriteArrayList2) {
                if (!(listenerInfo == null || (listener = listenerInfo.getListener()) == null)) {
                    listener.onCancel();
                }
            }
        }
        this.requestMap.remove(str);
        this.requestListenerMap.remove(str);
        destroyWhenCompleteIfNeed();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005c, code lost:
        if (r5.getSilence() == true) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void callFail(java.lang.String r4, int r5, boolean r6) {
        /*
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.download.api.DownloadRequest>> r0 = r3.requestMap
            java.lang.Object r0 = r0.get(r4)
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            if (r0 == 0) goto L_0x001f
            java.util.Iterator r0 = r0.iterator()
        L_0x000e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x001f
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.download.api.DownloadRequest r1 = (com.oplus.aiunit.download.api.DownloadRequest) r1
            r2 = 7
            r1.setState(r2)
            goto L_0x000e
        L_0x001f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.download.core.ListenerInfo>> r0 = r3.requestListenerMap
            java.lang.Object r0 = r0.get(r4)
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            if (r0 == 0) goto L_0x0045
            java.util.Iterator r0 = r0.iterator()
        L_0x002d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0045
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.download.core.ListenerInfo r1 = (com.oplus.aiunit.download.core.ListenerInfo) r1
            if (r1 == 0) goto L_0x002d
            com.oplus.aiunit.download.core.DownloadListener r1 = r1.getListener()
            if (r1 == 0) goto L_0x002d
            r1.onFail(r5)
            goto L_0x002d
        L_0x0045:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.download.api.DownloadRequest>> r5 = r3.requestMap
            java.lang.Object r5 = r5.get(r4)
            java.util.concurrent.CopyOnWriteArrayList r5 = (java.util.concurrent.CopyOnWriteArrayList) r5
            if (r5 == 0) goto L_0x005f
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            com.oplus.aiunit.download.api.DownloadRequest r5 = (com.oplus.aiunit.download.api.DownloadRequest) r5
            if (r5 == 0) goto L_0x005f
            boolean r5 = r5.getSilence()
            r0 = 1
            if (r5 != r0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r0 = 0
        L_0x0060:
            if (r0 == 0) goto L_0x006e
            if (r6 == 0) goto L_0x006e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.download.api.DownloadRequest>> r5 = r3.requestMap
            r5.remove(r4)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.download.core.ListenerInfo>> r5 = r3.requestListenerMap
            r5.remove(r4)
        L_0x006e:
            r3.destroyWhenCompleteIfNeed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.download.core.AIDownloadImpl.callFail(java.lang.String, int, boolean):void");
    }

    private final void callQueryInfo(String str, DownloadInfo downloadInfo) {
        DownloadListener listener;
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList != null) {
            for (ListenerInfo listenerInfo : copyOnWriteArrayList) {
                if (!(listenerInfo == null || (listener = listenerInfo.getListener()) == null)) {
                    listener.onQuery(downloadInfo);
                }
            }
        }
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList2 != null && (!copyOnWriteArrayList2.isEmpty())) {
            CollectionsKt.removeAll((List) copyOnWriteArrayList2, (Function1) AIDownloadImpl$callQueryInfo$2$1.INSTANCE);
        }
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList3 = this.requestMap.get(str);
        if (copyOnWriteArrayList3 != null && (!copyOnWriteArrayList3.isEmpty())) {
            CollectionsKt.removeAll((List) copyOnWriteArrayList3, (Function1) AIDownloadImpl$callQueryInfo$3$1.INSTANCE);
        }
    }

    private final void callSuccess(String str, long j, long j2, boolean z) {
        DownloadListener listener;
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(str);
        if (copyOnWriteArrayList != null) {
            for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                downloadRequest.setState(6);
            }
        }
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList2 != null) {
            for (ListenerInfo listenerInfo : copyOnWriteArrayList2) {
                if (!(listenerInfo == null || (listener = listenerInfo.getListener()) == null)) {
                    listener.onSuccess(j, j2, z);
                }
            }
        }
        this.requestMap.remove(str);
        this.requestListenerMap.remove(str);
        destroyWhenCompleteIfNeed();
    }

    /* access modifiers changed from: private */
    public final void executeAll() {
        for (Map.Entry<String, CopyOnWriteArrayList<DownloadRequest>> entry : this.requestMap.entrySet()) {
            DownloadRequest downloadRequest = (DownloadRequest) CollectionsKt.firstOrNull((List<? extends Object>) entry.getValue());
            if (downloadRequest != null) {
                requestSingle(downloadRequest);
            }
        }
    }

    /* access modifiers changed from: private */
    public final Handler getClientHandler() {
        return (Handler) this.clientHandler$delegate.getValue();
    }

    private final Messenger getClientMessenger() {
        return (Messenger) this.clientMessenger$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final Looper getLooper() {
        Object value = this.looper$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Looper) value;
    }

    private final Messenger getRemoteMessengerSafely(DownloadRequest downloadRequest) {
        if (this.remoteMessenger != null && this.connection.isBinderAlive()) {
            return this.remoteMessenger;
        }
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        bindRemoteService(context, ServiceType.AIUNIT, downloadRequest.getOrBuildRequestId$aiunit_sdk_download_release());
        return null;
    }

    private final void handleConnectTimeout() {
        if (this.connection.isConnecting()) {
            AILog.e(TAG, "handleConnectTimeout");
            this.connection.setState(0);
            callAllFail(126);
        }
    }

    /* access modifiers changed from: private */
    public final void handleData(Bundle bundle) {
        boolean z;
        DownloadListener listener;
        DownloadListener listener2;
        DownloadListener listener3;
        DownloadListener listener4;
        String string = bundle.getString(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_GROUP_NAME, "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AILog.e(TAG, "sceneName isEmpty");
            return;
        }
        int i = bundle.getInt(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_RESPONSE_COMMAND, -1);
        if (i != 4) {
            AILog.i(TAG, "receive command " + i);
        }
        switch (i) {
            case 2:
                long j = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FULL_SIZE, -1);
                long j2 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_OFFSET_SIZE, -1);
                CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(string);
                if (copyOnWriteArrayList != null) {
                    for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                        downloadRequest.setState(2);
                    }
                }
                CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = this.requestListenerMap.get(string);
                if (copyOnWriteArrayList2 != null) {
                    for (ListenerInfo listenerInfo : copyOnWriteArrayList2) {
                        if (!(listenerInfo == null || (listener = listenerInfo.getListener()) == null)) {
                            listener.onPrepare(j, j2);
                        }
                    }
                    return;
                }
                return;
            case 3:
                long j3 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FULL_SIZE, -1);
                long j4 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_OFFSET_SIZE, -1);
                CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList3 = this.requestMap.get(string);
                if (copyOnWriteArrayList3 != null) {
                    for (DownloadRequest downloadRequest2 : copyOnWriteArrayList3) {
                        downloadRequest2.setState(3);
                    }
                }
                CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList4 = this.requestListenerMap.get(string);
                if (copyOnWriteArrayList4 != null) {
                    for (ListenerInfo listenerInfo2 : copyOnWriteArrayList4) {
                        if (!(listenerInfo2 == null || (listener2 = listenerInfo2.getListener()) == null)) {
                            listener2.onStart(j3, j4);
                        }
                    }
                    return;
                }
                return;
            case 4:
                long j5 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FULL_SIZE, -1);
                long j6 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_OFFSET_SIZE, -1);
                long j7 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_SPEED);
                CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList5 = this.requestMap.get(string);
                if (copyOnWriteArrayList5 != null) {
                    for (DownloadRequest downloadRequest3 : copyOnWriteArrayList5) {
                        downloadRequest3.setState(4);
                    }
                }
                CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList6 = this.requestListenerMap.get(string);
                if (copyOnWriteArrayList6 != null) {
                    for (ListenerInfo listenerInfo3 : copyOnWriteArrayList6) {
                        if (!(listenerInfo3 == null || (listener3 = listenerInfo3.getListener()) == null)) {
                            listener3.onProgress(j5, j6, j7);
                        }
                    }
                    return;
                }
                return;
            case 5:
                CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList7 = this.requestMap.get(string);
                if (copyOnWriteArrayList7 != null) {
                    for (DownloadRequest downloadRequest4 : copyOnWriteArrayList7) {
                        downloadRequest4.setState(5);
                    }
                }
                CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList8 = this.requestListenerMap.get(string);
                if (copyOnWriteArrayList8 != null) {
                    for (ListenerInfo listenerInfo4 : copyOnWriteArrayList8) {
                        if (!(listenerInfo4 == null || (listener4 = listenerInfo4.getListener()) == null)) {
                            listener4.onInstall();
                        }
                    }
                    return;
                }
                return;
            case 6:
                callSuccess(string, bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FULL_SIZE, -1), bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_ACTUAL_SIZE, -1), bundle.getBoolean(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FROM_BREAKPOINT, false));
                return;
            case 7:
                int i2 = bundle.getInt(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_ERROR_CODE, -1);
                AILog.e(TAG, "handleData: download failed, errorCode = " + i2);
                callFail(string, i2, true);
                return;
            case 8:
                callCancel(string);
                return;
            case 9:
                long j8 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_FULL_SIZE, -1);
                long j9 = bundle.getLong(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_OFFSET_SIZE, -1);
                int i3 = bundle.getInt(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_STATE, 0);
                DownloadInfo downloadInfo = new DownloadInfo();
                downloadInfo.setGroupName(string);
                downloadInfo.setFullSize(j8);
                downloadInfo.setOffsetSize(j9);
                downloadInfo.setState(i3);
                Unit unit = Unit.INSTANCE;
                callQueryInfo(string, downloadInfo);
                return;
            default:
                return;
        }
    }

    private final boolean hasTaskDownloading(String str) {
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(str);
        if (copyOnWriteArrayList == null) {
            return false;
        }
        for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
            if (downloadRequest.getCommand() == Command.DOWNLOAD && !downloadRequest.isComplete()) {
                return true;
            }
        }
        return false;
    }

    private final void requestSingle(DownloadRequest downloadRequest) {
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList;
        Bundle bundle = new Bundle();
        bundle.putAll(downloadRequest.buildBody());
        Bundle bundle2 = this.headers;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        try {
            Messenger remoteMessengerSafely = getRemoteMessengerSafely(downloadRequest);
            if (remoteMessengerSafely != null) {
                Message message = new Message();
                message.replyTo = getClientMessenger();
                message.setData(bundle);
                remoteMessengerSafely.send(message);
            }
        } catch (RemoteException e) {
            AILog.e(TAG, "requestSingle exception: " + e);
        }
        if (downloadRequest.getCommand() == Command.QUERY && (copyOnWriteArrayList = this.requestMap.get(downloadRequest.getName())) != null) {
            copyOnWriteArrayList.remove(downloadRequest);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean workerHandler$lambda$0(AIDownloadImpl aIDownloadImpl, Message message) {
        Intrinsics.checkNotNullParameter(aIDownloadImpl, "this$0");
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i = message.what;
        if (i == 100) {
            aIDownloadImpl.handleConnectTimeout();
            return true;
        } else if (i != 101) {
            AILog.w(TAG, "handleMessage no usable msg for " + message.what);
            return true;
        } else {
            aIDownloadImpl.destroy();
            return true;
        }
    }

    public final void cancel(String str) {
        DownloadListener listener;
        Intrinsics.checkNotNullParameter(str, "name");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.headers;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        bundle.putString(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_REQUEST_COMMAND, LanUtils.US.CANCEL);
        bundle.putString(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_GROUP_NAME, str);
        try {
            Messenger messenger = this.remoteMessenger;
            if (messenger != null) {
                Message message = new Message();
                message.replyTo = getClientMessenger();
                message.setData(bundle);
                messenger.send(message);
            }
        } catch (RemoteException e) {
            AILog.i(TAG, "cancel exception: " + e);
        }
        CopyOnWriteArrayList<DownloadRequest> copyOnWriteArrayList = this.requestMap.get(str);
        if (copyOnWriteArrayList != null) {
            for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                downloadRequest.setState(8);
            }
        }
        CopyOnWriteArrayList<ListenerInfo> copyOnWriteArrayList2 = this.requestListenerMap.get(str);
        if (copyOnWriteArrayList2 != null) {
            for (ListenerInfo listenerInfo : copyOnWriteArrayList2) {
                if (!(listenerInfo == null || (listener = listenerInfo.getListener()) == null)) {
                    listener.onCancel();
                }
            }
        }
        this.requestMap.remove(str);
        this.requestListenerMap.remove(str);
    }

    public final void cancelAll() {
        for (Map.Entry<String, CopyOnWriteArrayList<DownloadRequest>> entry : this.requestMap.entrySet()) {
            cancel(entry.getKey());
        }
        this.requestMap.clear();
    }

    public final synchronized void destroy() {
        Unit unit;
        if (this.connection.isConnected()) {
            this.connection.destroy();
            Result.Companion companion = Result.Companion;
            Context context = this.mContext;
            if (context != null) {
                context.unbindService(this.connection);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m99constructorimpl(unit);
            this.mContext = null;
            this.requestMap.clear();
            this.requestListenerMap.clear();
        }
    }

    public final boolean isDownloading(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return hasTaskDownloading(str);
    }

    public final void query(Context context, String str, DownloadListener downloadListener, int i, ServiceType serviceType, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (this.remoteMessenger != null || z) {
            DownloadRequest downloadRequest = new DownloadRequest();
            if (i == 0) {
                downloadRequest.setSceneName(str);
            } else {
                downloadRequest.setDetectName(str);
            }
            downloadRequest.setDownloadListener(downloadListener);
            downloadRequest.setCommand(Command.QUERY);
            start(context, downloadRequest, serviceType);
        } else if (downloadListener != null) {
            downloadListener.onQuery(null);
        }
    }

    public final void register(String str, DownloadListener downloadListener) {
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(downloadListener, "listener");
        addRequestListener(str, downloadListener, Command.DOWNLOAD);
    }

    public final void removeRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.requestMap.remove(str);
        this.requestListenerMap.remove(str);
    }

    public final synchronized void start(Context context, DownloadRequest downloadRequest, ServiceType serviceType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (this.mContext == null) {
            this.mContext = context;
        }
        if (this.headers == null) {
            Intrinsics.checkNotNull(context);
            this.headers = AIProtocol.getExtras(context);
        }
        this.workerHandler.removeMessages(101);
        if (this.connection.isDisconnect()) {
            addRequest(downloadRequest);
            Intrinsics.checkNotNull(context);
            bindRemoteService(context, serviceType, downloadRequest.getOrBuildRequestId$aiunit_sdk_download_release());
        } else if (this.connection.isConnecting()) {
            addRequest(downloadRequest);
            AILog.i(TAG, "start service is connecting or connected");
        } else {
            if (hasTaskDownloading(downloadRequest.getName()) && downloadRequest.getCommand() != Command.QUERY) {
                if (hasTaskDownloading(downloadRequest.getName())) {
                    AILog.i(TAG, "start connected request exist " + downloadRequest);
                    addRequest(downloadRequest);
                } else {
                    AILog.w(TAG, "start service other.");
                }
            }
            AILog.i(TAG, "start connected requestSingle " + downloadRequest);
            addRequest(downloadRequest);
            requestSingle(downloadRequest);
        }
    }

    private final void destroyWhenCompleteIfNeed() {
    }
}
