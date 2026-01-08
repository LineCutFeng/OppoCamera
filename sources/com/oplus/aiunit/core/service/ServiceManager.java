package com.oplus.aiunit.core.service;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.auth.AuthClient;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.IService;
import com.oplus.aiunit.core.IUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.callback.IUnitStatusListener;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.data.ConfigKt;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.core.utils.ApiVersionUtils;
import com.oplus.aiunit.core.utils.TimeMonitor;
import com.oplus.aiunit.vision.am2;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.azj;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.bzj;
import com.oplus.aiunit.vision.czj;
import com.oplus.aiunit.vision.dzj;
import com.oplus.aiunit.vision.vl3;
import com.oplus.aiunit.vision.vpl;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zyj;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ServiceManager.kt */
@Metadata(d1 = {"\u0000×\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001 \u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0003xyzB\u0005¢\u0006\u0002\u0010\u0003J0\u0010-\u001a\u00020&\"\b\b\u0000\u0010.*\u00020/\"\b\b\u0001\u00100*\u0002012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u0002H003H\u0017J\u0012\u00104\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001c\u00107\u001a\u0004\u0018\u00010\u00132\u0006\u00108\u001a\u00020\u00102\b\b\u0002\u00109\u001a\u00020\u0017H\u0002J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000bH\u0016J\u0018\u0010=\u001a\u00020;2\u0006\u00108\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0013H\u0002J\u0012\u0010?\u001a\u00020&2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0012\u0010B\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0006\u0010C\u001a\u000206J\b\u0010D\u001a\u00020;H\u0016J\u0010\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020(H\u0003J\u0010\u0010G\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u000bH\u0002J\b\u0010H\u001a\u00020;H\u0016J\u0010\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0010H\u0016J\u001a\u0010I\u001a\u00020&2\b\u0010J\u001a\u0004\u0018\u00010\u00102\u0006\u00108\u001a\u00020\u0010H\u0016J$\u0010K\u001a\u00020&2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u00108\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0016J\u001e\u0010L\u001a\u0004\u0018\u00010\u00132\u0006\u00108\u001a\u00020\u00102\n\b\u0002\u0010M\u001a\u0004\u0018\u000106H\u0002J\u000e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000b0OH\u0002J\u0012\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u00108\u001a\u00020\u0010H\u0016J\n\u0010R\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010S\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u0013H\u0002J\u0018\u0010T\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0010H\u0002J\b\u0010U\u001a\u00020;H\u0002J\u0012\u0010V\u001a\u00020;2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\"\u0010Y\u001a\u00020;2\u0006\u0010\f\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010\u000b2\u0006\u0010F\u001a\u00020(H\u0016J\u0012\u0010Z\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010[\u001a\u00020\u0017H\u0016J\b\u0010\\\u001a\u00020\u0017H\u0002J\b\u0010]\u001a\u00020\u0017H\u0002J\u0010\u0010^\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u0010H\u0016J\u0010\u0010_\u001a\u00020;2\u0006\u0010`\u001a\u00020&H\u0002J\b\u0010a\u001a\u00020;H\u0002J\b\u0010b\u001a\u00020;H\u0002J\u0012\u0010c\u001a\u00020;2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u0010d\u001a\u00020&2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u001a\u0010d\u001a\u00020&2\b\u0010W\u001a\u0004\u0018\u00010X2\u0006\u00108\u001a\u00020\u0010H\u0016J\u0012\u0010e\u001a\u00020;2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010f\u001a\u00020;H\u0002J\u0010\u0010g\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000bH\u0016J\u0010\u0010h\u001a\u00020;2\u0006\u00108\u001a\u00020\u0010H\u0002J\u0018\u0010i\u001a\u00020\u00172\u0006\u0010j\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010k\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u0010H\u0016J+\u0010l\u001a\u0004\u0018\u0001Hm\"\u0004\b\u0000\u0010m2\u0006\u0010n\u001a\u00020\u00102\f\u0010o\u001a\b\u0012\u0004\u0012\u0002Hm0pH\u0002¢\u0006\u0002\u0010qJ\u0010\u0010r\u001a\u00020;2\u0006\u0010s\u001a\u00020\u0007H\u0002J\b\u0010t\u001a\u00020;H\u0002J\u001c\u0010u\u001a\u00020;2\u0006\u00108\u001a\u00020\u00102\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010v\u001a\u00020\u0010*\u00020\u00132\u0006\u0010w\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX.¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\t0\u000fX\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t0\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001a0\u000fX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00060,R\u00020\u0000X\u0004¢\u0006\u0002\n\u0000¨\u0006{"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager;", "Lcom/oplus/aiunit/core/service/IServiceManager;", "Landroid/os/IBinder$DeathRecipient;", "()V", "authClient", "Lcom/oplus/aiunit/auth/AuthClient;", "connectState", "Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;", "connectionCallbackList", "", "Ljava/lang/ref/WeakReference;", "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "context", "Landroid/content/Context;", "detectStateCallback", "", "", "Lcom/oplus/aiunit/core/callback/DetectStateCallback;", "detectorMap", "Lcom/oplus/aiunit/core/IUnit;", "executor", "Ljava/util/concurrent/Executor;", "isUnitActive", "", "Ljava/lang/Boolean;", "lockMap", "", "mService", "Lcom/oplus/aiunit/core/IService;", "mainHandler", "Landroid/os/Handler;", "serviceConnection", "com/oplus/aiunit/core/service/ServiceManager$serviceConnection$1", "Lcom/oplus/aiunit/core/service/ServiceManager$serviceConnection$1;", "serviceLatch", "Ljava/util/concurrent/CountDownLatch;", "serviceLock", "serviceProtocol", "", "serviceType", "Lcom/oplus/aiunit/core/data/ServiceType;", "timeMonitor", "Lcom/oplus/aiunit/core/utils/TimeMonitor;", "unitStatusProxy", "Lcom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy;", "access", "I", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "detector", "Lcom/oplus/aiunit/core/base/AIDetector;", "acquire", "paramPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "acquireExistUnit", "detectName", "removeDestroy", "addConnectionCallback", "", Constants.METHOD_CALLBACK, "addUnit", "unit", "attach", "configPackage", "Lcom/oplus/aiunit/core/ConfigPackage;", "authorize", "authorizeAfterConnect", "binderDied", "connectService", "type", "containConnectionCallback", Action.LIFE_CIRCLE_VALUE_DESTROY, "detach", "configUuid", "driveAndAttach", "driveUnit", "param", "getAllCallbacks", "", "getRunningUnitInfo", "Landroid/os/Bundle;", "getService", "getUnitActiveCompat", "getUnitNameCompat", "handleConnectTimeout", "infer", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "init", "isActive", "isConnected", "isConnecting", "isDisconnect", "isStarted", "notifyConnectFailed", NotificationCompat.CATEGORY_ERROR, "notifyConnectSuccess", "notifyDisconnect", "prepare", "process", "release", "removeAllCallbacks", "removeConnectionCallback", "removeDestroyUnit", "removeStateCallback", "name", "removeUnit", "runLockAction", ExifInterface.GPS_DIRECTION_TRUE, "id", TrackHelper.KEY_ACTION_NAME, "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "setState", "state", "unbind", "updateStateCallback", "getNameSafely", "default", "Companion", "ConnectState", "UnitStatusProxy", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AILog.kt\ncom/oplus/aiunit/core/utils/AILog\n*L\n1#1,829:1\n1#2:830\n1#2:844\n1747#3,3:831\n1603#3,9:834\n1855#3:843\n1856#3:845\n1612#3:846\n1747#3,3:859\n1855#3,2:862\n1855#3,2:868\n1855#3,2:870\n1855#3,2:872\n74#4,4:847\n74#4,4:851\n74#4,4:855\n74#4,4:864\n*S KotlinDebug\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager\n*L\n244#1:844\n238#1:831,3\n244#1:834,9\n244#1:843\n244#1:845\n244#1:846\n613#1:859,3\n632#1:862,2\n253#1:868,2\n258#1:870,2\n263#1:872,2\n290#1:847,4\n399#1:851,4\n406#1:855,4\n756#1:864,4\n*E\n"})
/* loaded from: classes6.dex */
public final class ServiceManager implements IServiceManager, IBinder.DeathRecipient {
    public static final Companion Companion = new Companion(null);
    private static final long DELAY_HANDLE_CONNECT_TIMEOUT;
    private static final int MSG_CONNECT_TIMEOUT;
    private AuthClient authClient;
    private Context context;
    private final Executor executor;
    private volatile Boolean isUnitActive;
    private volatile IService mService;
    private volatile int serviceProtocol;
    private volatile ConnectState connectState = ConnectState.DISCONNECT;
    private volatile ServiceType serviceType = ServiceType.AIUNIT;
    private volatile CountDownLatch serviceLatch = new CountDownLatch(1);
    private final Map<String, Object> lockMap = new HashMap();
    private final Map<String, List<IUnit>> detectorMap = new ConcurrentHashMap();
    private final List<WeakReference<ConnectionCallback>> connectionCallbackList = new CopyOnWriteArrayList();
    private final Map<String, List<WeakReference<DetectStateCallback>>> detectStateCallback = new ConcurrentHashMap();
    private final UnitStatusProxy unitStatusProxy = new UnitStatusProxy();
    private final Object serviceLock = new Object();
    private final TimeMonitor timeMonitor = new TimeMonitor(false);
    private final Handler mainHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.yyj
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return ServiceManager.mainHandler$lambda$0(ServiceManager.this, message);
        }
    });
    private final ServiceManager$serviceConnection$1 serviceConnection = new ServiceManager$serviceConnection$1(this);

    /* compiled from: ServiceManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager$Companion;", "", "()V", "DELAY_HANDLE_CONNECT_TIMEOUT", "", "MSG_CONNECT_TIMEOUT", "", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: ServiceManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;", "", "(Ljava/lang/String;I)V", "DISCONNECT", "CONNECTING", "CONNECTED", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ConnectState extends Enum<ConnectState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConnectState[] $VALUES;
        public static final ConnectState DISCONNECT = new ConnectState("DISCONNECT", 0);
        public static final ConnectState CONNECTING = new ConnectState("CONNECTING", 1);
        public static final ConnectState CONNECTED = new ConnectState("CONNECTED", 2);

        private static final /* synthetic */ ConnectState[] $values() {
            return new ConnectState[]{DISCONNECT, CONNECTING, CONNECTED};
        }

        static {
            ConnectState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ConnectState(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<ConnectState> getEntries() {
            return $ENTRIES;
        }

        public static ConnectState valueOf(String str) {
            return (ConnectState) Enum.valueOf(ConnectState.class, str);
        }

        public static ConnectState[] values() {
            return (ConnectState[]) $VALUES.clone();
        }
    }

    /* compiled from: ServiceManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy;", "Lcom/oplus/aiunit/core/callback/IUnitStatusListener$Stub;", "(Lcom/oplus/aiunit/core/service/ServiceManager;)V", "onDestroy", "", "detectName", "", ConfigKt.COLUMN_UNIT_NAME, "onFail", "errCode", "", "onFailSpec", NotificationCompat.CATEGORY_MESSAGE, "onStart", "unit", "Lcom/oplus/aiunit/core/IUnit;", "onStop", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,829:1\n1855#2,2:830\n1855#2,2:832\n1855#2,2:835\n1855#2,2:837\n1855#2,2:839\n1855#2,2:841\n1#3:834\n*S KotlinDebug\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy\n*L\n670#1:830,2\n679#1:832,2\n692#1:835,2\n703#1:837,2\n717#1:839,2\n728#1:841,2\n*E\n"})
    /* loaded from: classes6.dex */
    public final class UnitStatusProxy extends IUnitStatusListener.Stub {
        public UnitStatusProxy() {
            ServiceManager.this = r1;
        }

        public static final boolean onDestroy$lambda$9(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        public static final boolean onFailSpec$lambda$5(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onDestroy(String str, String str2) {
            List<WeakReference> list;
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(str2, ConfigKt.COLUMN_UNIT_NAME);
            AILog.w("ServiceManager", "onDestroy: detectName = " + str + ", unitName = " + str2);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            if (AIProtocol.isTelAI(ServiceManager.this.serviceProtocol)) {
                List list2 = (List) ServiceManager.this.detectorMap.get(str);
                Object obj = null;
                if (list2 != null) {
                    ServiceManager serviceManager = ServiceManager.this;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(serviceManager.getNameSafely((IUnit) next, str), str2)) {
                            obj = next;
                            break;
                        }
                    }
                    obj = (IUnit) obj;
                }
                if (obj != null) {
                    Bundle runningUnitInfo = ServiceManager.this.getRunningUnitInfo(str);
                    if (runningUnitInfo == null) {
                        runningUnitInfo = new Bundle();
                    }
                    AIConfig aIConfig = AIConfig.Companion.get(runningUnitInfo);
                    List<WeakReference> list3 = (List) ServiceManager.this.detectStateCallback.get(str);
                    if (list3 != null) {
                        for (WeakReference weakReference : list3) {
                            DetectStateCallback detectStateCallback = (DetectStateCallback) weakReference.get();
                            if (detectStateCallback != null) {
                                detectStateCallback.onOneDestroy(aIConfig);
                            }
                        }
                    }
                }
            }
            List list4 = (List) ServiceManager.this.detectorMap.get(str);
            boolean z = false;
            if (list4 != null) {
                list4.removeIf(new dzj(new ServiceManager$UnitStatusProxy$onDestroy$2(ServiceManager.this, str, str2), 0));
            }
            Collection collection = (Collection) ServiceManager.this.detectorMap.get(str);
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (z && (list = (List) ServiceManager.this.detectStateCallback.get(str)) != null) {
                for (WeakReference weakReference2 : list) {
                    DetectStateCallback detectStateCallback2 = (DetectStateCallback) weakReference2.get();
                    if (detectStateCallback2 != null) {
                        detectStateCallback2.onAllDestroy(str);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onFail(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            AILog.e("ServiceManager", "onFail: detectName = " + str + ", errCode = " + i);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            ServiceManager.this.detectorMap.remove(str);
            List<WeakReference> list = (List) ServiceManager.this.detectStateCallback.get(str);
            if (list != null) {
                for (WeakReference weakReference : list) {
                    DetectStateCallback detectStateCallback = (DetectStateCallback) weakReference.get();
                    if (detectStateCallback != null) {
                        detectStateCallback.onAllFail(str, i, "onFail");
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onFailSpec(String str, String str2, int i, String str3) {
            List<WeakReference> list;
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(str2, ConfigKt.COLUMN_UNIT_NAME);
            AILog.e("ServiceManager", "onFailSpec: detectName = " + str + ", unitName = " + str2 + ", errCode = " + i + ", msg = " + str3);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            if (AIProtocol.isTelAI(ServiceManager.this.serviceProtocol)) {
                List list2 = (List) ServiceManager.this.detectorMap.get(str);
                Object obj = null;
                if (list2 != null) {
                    ServiceManager serviceManager = ServiceManager.this;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(serviceManager.getNameSafely((IUnit) next, str), str2)) {
                            obj = next;
                            break;
                        }
                    }
                    obj = (IUnit) obj;
                }
                if (obj != null) {
                    Bundle runningUnitInfo = ServiceManager.this.getRunningUnitInfo(str);
                    if (runningUnitInfo == null) {
                        runningUnitInfo = new Bundle();
                    }
                    AIConfig aIConfig = AIConfig.Companion.get(runningUnitInfo);
                    aIConfig.setDetectName(str);
                    List<WeakReference> list3 = (List) ServiceManager.this.detectStateCallback.get(str);
                    if (list3 != null) {
                        for (WeakReference weakReference : list3) {
                            DetectStateCallback detectStateCallback = (DetectStateCallback) weakReference.get();
                            if (detectStateCallback != null) {
                                detectStateCallback.onOneFail(aIConfig, i, str3);
                            }
                        }
                    }
                }
            }
            List list4 = (List) ServiceManager.this.detectorMap.get(str);
            boolean z = false;
            if (list4 != null) {
                list4.removeIf(new czj(new ServiceManager$UnitStatusProxy$onFailSpec$2(ServiceManager.this, str, str2), 0));
            }
            Collection collection = (Collection) ServiceManager.this.detectorMap.get(str);
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (z && (list = (List) ServiceManager.this.detectStateCallback.get(str)) != null) {
                for (WeakReference weakReference2 : list) {
                    DetectStateCallback detectStateCallback2 = (DetectStateCallback) weakReference2.get();
                    if (detectStateCallback2 != null) {
                        detectStateCallback2.onAllFail(str, i, str3);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onStart(IUnit iUnit, String str) {
            Intrinsics.checkNotNullParameter(iUnit, "unit");
            Intrinsics.checkNotNullParameter(str, "detectName");
            AILog.i("ServiceManager", "onStart: unit = " + iUnit + ", detectName = " + str);
            ServiceManager.this.isUnitActive = Boolean.TRUE;
            ServiceManager.this.addUnit(str, iUnit);
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onStop(String str) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            AILog.w("ServiceManager", "onStop: detectName = " + str);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            ServiceManager.this.detectorMap.remove(str);
            List<WeakReference> list = (List) ServiceManager.this.detectStateCallback.get(str);
            if (list != null) {
                for (WeakReference weakReference : list) {
                    DetectStateCallback detectStateCallback = (DetectStateCallback) weakReference.get();
                    if (detectStateCallback != null) {
                        detectStateCallback.onAllDestroy(str);
                    }
                }
            }
        }
    }

    public ServiceManager() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public final IUnit acquireExistUnit(String str, boolean z) {
        boolean z2;
        if (z) {
            removeDestroyUnit(str);
        }
        List<IUnit> list = this.detectorMap.get(str);
        if (list == null || list.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        return list.get(0);
    }

    public static /* synthetic */ IUnit acquireExistUnit$default(ServiceManager serviceManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return serviceManager.acquireExistUnit(str, z);
    }

    public final void addUnit(String str, IUnit iUnit) {
        runLockAction(str, new Function0<Unit>(this, str, iUnit) { // from class: com.oplus.aiunit.core.service.ServiceManager$addUnit$1
            final /* synthetic */ String $detectName;
            final /* synthetic */ IUnit $unit;
            final /* synthetic */ ServiceManager this$0;

            {
                this.this$0 = r1;
                this.$detectName = r2;
                this.$unit = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                List list = (List) this.this$0.detectorMap.get(this.$detectName);
                if (list == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(this.$unit);
                    this.this$0.detectorMap.put(this.$detectName, copyOnWriteArrayList);
                    AILog.d("ServiceManager", "addUnit first [" + this.$detectName + " - " + this.this$0.getNameSafely(this.$unit, this.$detectName) + "]. " + this.$unit);
                    return;
                }
                String str2 = this.this$0.getUnitNameCompat(this.$unit, this.$detectName);
                if (!list.contains(this.$unit)) {
                    ServiceManager serviceManager = this.this$0;
                    String str3 = this.$detectName;
                    Iterator it = list.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (Intrinsics.areEqual(serviceManager.getUnitNameCompat((IUnit) it.next(), str3), str2)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i < 0) {
                        list.add(this.$unit);
                        AILog.d("ServiceManager", "addUnit new [" + this.$detectName + " - " + this.this$0.getNameSafely(this.$unit, this.$detectName) + "]. " + this.$unit);
                        return;
                    }
                    list.set(i, this.$unit);
                    AILog.d("ServiceManager", "addUnit replace [" + this.$detectName + " - " + this.this$0.getNameSafely(this.$unit, this.$detectName) + "]. " + this.$unit);
                }
            }
        });
    }

    @SuppressLint({"InlinedApi"})
    private final void connectService(ServiceType serviceType) {
        String str;
        Intent intent = new Intent();
        if (serviceType == ServiceType.OCRSERVICE) {
            str = ConfigKt.OCRSERVICE_PACKAGE_NAME;
        } else {
            str = "com.oplus.aiunit";
        }
        this.serviceType = serviceType;
        Context context = null;
        if (this.serviceProtocol == 0) {
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            this.serviceProtocol = AIProtocol.getServiceProtocol(context2, str);
        }
        intent.setComponent(new ComponentName(str, "com.oplus.aiunit.core.AIUnitService"));
        intent.setAction("oplus.intent.action.AIUNIT_SERVICE");
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        intent.setType(context3.getPackageName());
        String format = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault()).format(Calendar.getInstance().getTime());
        if (ApiVersionUtils.isQ()) {
            intent.setIdentifier(format);
        }
        Context context4 = this.context;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        intent.putExtras(AIProtocol.getExtras(context4));
        AILog aILog = AILog.INSTANCE;
        if (aILog.getDebugMode() || aILog.isDebugging()) {
            Context context5 = this.context;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context5 = null;
            }
            AILog.printD("ServiceManager", "start connect " + new Triple(serviceType, str, Integer.valueOf(AIUtil.getVersionCode(context5, str))) + " protocol = " + this.serviceProtocol + " at " + format);
        }
        AILog.i("ServiceManager", "connectService before bindService type:" + serviceType);
        this.timeMonitor.start();
        Context context6 = this.context;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context = context6;
        }
        context.bindService(intent, 513, this.executor, this.serviceConnection);
        setState(ConnectState.CONNECTING);
        this.mainHandler.removeMessages(100);
        this.mainHandler.sendEmptyMessageDelayed(100, DELAY_HANDLE_CONNECT_TIMEOUT);
    }

    private final boolean containConnectionCallback(ConnectionCallback connectionCallback) {
        boolean z;
        List<WeakReference<ConnectionCallback>> list = this.connectionCallbackList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == connectionCallback) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private final IUnit driveUnit(String str, ParamPackage paramPackage) {
        return (IUnit) runLockAction(str, new Function0<IUnit>(this, str, paramPackage) { // from class: com.oplus.aiunit.core.service.ServiceManager$driveUnit$1
            final /* synthetic */ String $detectName;
            final /* synthetic */ ParamPackage $param;
            final /* synthetic */ ServiceManager this$0;

            {
                this.this$0 = r1;
                this.$detectName = r2;
                this.$param = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final IUnit invoke() {
                boolean z = true;
                IUnit iUnit = this.this$0.acquireExistUnit(this.$detectName, true);
                if (iUnit == null) {
                    try {
                        ParamPackage paramPackage2 = this.$param;
                        if (paramPackage2 == null) {
                            AILog.w("ServiceManager", "driveUnit create new param!");
                            paramPackage2 = new ParamPackage();
                        }
                        Context context = this.this$0.context;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        paramPackage2.setParam(ParamsKt.PARAM_KEY_PACKAGE_NAME, context.getPackageName());
                        Context context2 = this.this$0.context;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = null;
                        }
                        paramPackage2.setParam(ParamsKt.PARAM_KEY_PACKAGE_VERSION, Integer.valueOf(AIUtil.getMyAppVersion(context2)));
                        paramPackage2.setParam(ParamsKt.PARAM_KEY_SDK_VERSION, Integer.valueOf(AIProtocol.getClientProtocol()));
                        paramPackage2.setParam(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, "2.0.7-betad58795f");
                        paramPackage2.setParam("package::unit_name", this.$detectName);
                        paramPackage2.setParam(ParamsKt.PARAM_KEY_UNIT_LISTENER, this.this$0.unitStatusProxy);
                        IService iService = this.this$0.getService();
                        String str2 = this.$detectName;
                        AILog aILog = AILog.INSTANCE;
                        if (aILog.isLogOn() || aILog.getDebugMode()) {
                            StringBuilder sb = new StringBuilder("driveUnit ");
                            sb.append(str2);
                            sb.append(' ');
                            sb.append(paramPackage2);
                            sb.append(". init = ");
                            sb.append(iService != null);
                            AILog.printI("ServiceManager", sb.toString());
                        }
                        if (iService == null) {
                            paramPackage2.setParam(ParamsKt.PARAM_KEY_ERROR_CODE, Integer.valueOf(ErrorCode.kErrorNotInit.value()));
                        }
                        iUnit = iService != null ? iService.drive(paramPackage2) : null;
                        StringBuilder sb2 = new StringBuilder("driveUnit: success = ");
                        if (iUnit == null) {
                            z = false;
                        }
                        sb2.append(z);
                        AILog.i("ServiceManager", sb2.toString());
                        if (iUnit != null) {
                            this.this$0.addUnit(this.$detectName, iUnit);
                        }
                    } catch (RemoteException e) {
                        AILog.e("ServiceManager", "driveUnit " + this.$detectName + " err", e);
                    }
                }
                return iUnit;
            }
        });
    }

    public static /* synthetic */ IUnit driveUnit$default(ServiceManager serviceManager, String str, ParamPackage paramPackage, int i, Object obj) {
        if ((i & 2) != 0) {
            paramPackage = null;
        }
        return serviceManager.driveUnit(str, paramPackage);
    }

    private final List<ConnectionCallback> getAllCallbacks() {
        List<WeakReference<ConnectionCallback>> list = this.connectionCallbackList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ConnectionCallback connectionCallback = (ConnectionCallback) ((WeakReference) it.next()).get();
            if (connectionCallback != null) {
                arrayList.add(connectionCallback);
            }
        }
        return arrayList;
    }

    public final String getNameSafely(IUnit iUnit, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(iUnit.getName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return str;
        }
        return str2;
    }

    public final IService getService() {
        synchronized (this.serviceLock) {
            if (this.mService != null) {
                return this.mService;
            }
            AILog.w("ServiceManager", "getService: service is invalid, need to rebind");
            if (!Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                if (this.serviceLatch.getCount() <= 0) {
                    this.serviceLatch = new CountDownLatch(1);
                }
                connectService(this.serviceType);
                try {
                    this.serviceLatch.await(DELAY_HANDLE_CONNECT_TIMEOUT, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    AILog.e("ServiceManager", "getService connect wait exception. " + e.getMessage());
                }
            }
            Unit unit = Unit.INSTANCE;
            return this.mService;
        }
    }

    public final boolean getUnitActiveCompat(IUnit iUnit) {
        try {
            if (!AIProtocol.isAIGCCloud(this.serviceProtocol)) {
                return true;
            }
            AILog aILog = AILog.INSTANCE;
            if (aILog.getDebugMode() || aILog.isDebugging()) {
                AILog.printD("ServiceManager", "getUnitActiveCompat isAIGCCloud isUnitActive:" + this.isUnitActive);
            }
            Boolean bool = this.isUnitActive;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean isActive = iUnit.isActive();
            this.isUnitActive = Boolean.valueOf(isActive);
            return isActive;
        } catch (DeadObjectException e) {
            AILog.e("ServiceManager", "getUnitActiveCompat DeadObjectException " + e.getMessage());
            return false;
        } catch (Throwable th) {
            AILog.e("ServiceManager", "getUnitActiveCompat " + iUnit + " call isActive err. " + th.getMessage());
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x001b A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000e, B:13:0x001b), top: B:18:0x0000 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getUnitNameCompat(com.oplus.aiunit.core.IUnit r2, java.lang.String r3) {
        /*
            r1 = this;
            int r1 = r1.serviceProtocol     // Catch: all -> 0x0020
            boolean r1 = com.oplus.aiunit.core.protocol.AIProtocol.isAIGCCloud(r1)     // Catch: all -> 0x0020
            if (r1 == 0) goto L_0x0039
            java.lang.String r1 = r2.getName()     // Catch: all -> 0x0020
            if (r1 == 0) goto L_0x0017
            int r2 = r1.length()     // Catch: all -> 0x0020
            if (r2 != 0) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r2 = 0
            goto L_0x0018
        L_0x0017:
            r2 = 1
        L_0x0018:
            if (r2 == 0) goto L_0x001b
            goto L_0x0039
        L_0x001b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: all -> 0x0020
            r3 = r1
            goto L_0x0039
        L_0x0020:
            r1 = move-exception
            java.lang.String r2 = "getUnitNameCompat "
            java.lang.String r0 = " err. "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.yxh.a(r2, r3, r0)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "ServiceManager"
            com.oplus.aiunit.core.utils.AILog.e(r2, r1)
        L_0x0039:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.core.service.ServiceManager.getUnitNameCompat(com.oplus.aiunit.core.IUnit, java.lang.String):java.lang.String");
    }

    private final void handleConnectTimeout() {
        if (isConnecting()) {
            AILog.e("ServiceManager", "handleConnectTimeout");
            setState(ConnectState.DISCONNECT);
            notifyConnectFailed(ErrorCode.kErrorTimeOut.value());
        }
    }

    public static final void init$lambda$2(ConnectionCallback connectionCallback) {
        if (connectionCallback != null) {
            connectionCallback.onServiceConnect();
        }
    }

    public static final void init$lambda$3(ConnectionCallback connectionCallback) {
        if (connectionCallback != null) {
            connectionCallback.onServiceConnecting();
        }
    }

    private final synchronized boolean isConnecting() {
        boolean z;
        if (this.connectState == ConnectState.CONNECTING) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    private final synchronized boolean isDisconnect() {
        boolean z;
        if (this.connectState == ConnectState.DISCONNECT) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public static final boolean mainHandler$lambda$0(ServiceManager serviceManager, Message message) {
        Intrinsics.checkNotNullParameter(serviceManager, "this$0");
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        if (message.what == 100) {
            serviceManager.handleConnectTimeout();
            return true;
        }
        AILog.w("ServiceManager", "handleMessage no usable msg for " + message.what);
        return true;
    }

    public final void notifyConnectFailed(int i) {
        this.executor.execute(new vpl(i, 1, getAllCallbacks()));
    }

    public static final void notifyConnectFailed$lambda$11(List list, int i) {
        Intrinsics.checkNotNullParameter(list, "$cList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ConnectionCallback) it.next()).onServiceConnectFailed(i);
        }
    }

    public final void notifyConnectSuccess() {
        this.executor.execute(new am2(getAllCallbacks(), 1));
    }

    public static final void notifyConnectSuccess$lambda$9(List list) {
        Intrinsics.checkNotNullParameter(list, "$cList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ConnectionCallback) it.next()).onServiceConnect();
        }
    }

    public final void notifyDisconnect() {
        this.executor.execute(new bf8(getAllCallbacks(), 2));
    }

    public static final void notifyDisconnect$lambda$13(List list) {
        Intrinsics.checkNotNullParameter(list, "$cList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ConnectionCallback) it.next()).onServiceDisconnect();
        }
    }

    private final void removeAllCallbacks() {
        this.connectionCallbackList.clear();
    }

    public static final boolean removeConnectionCallback$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void removeDestroyUnit(String str) {
        List<IUnit> list = this.detectorMap.get(str);
        if (list != null) {
            list.removeIf(new zyj(new Function1<IUnit, Boolean>(this) { // from class: com.oplus.aiunit.core.service.ServiceManager$removeDestroyUnit$1
                final /* synthetic */ ServiceManager this$0;

                {
                    this.this$0 = r1;
                }

                public final Boolean invoke(IUnit iUnit) {
                    Intrinsics.checkNotNullParameter(iUnit, "it");
                    return Boolean.valueOf(!this.this$0.getUnitActiveCompat(iUnit));
                }
            }, 0));
        }
    }

    public static final boolean removeDestroyUnit$lambda$26(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean removeStateCallback$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final <T> T runLockAction(String str, Function0<? extends T> function0) {
        Object obj;
        T t;
        synchronized (this.lockMap) {
            obj = this.lockMap.get(str);
            if (obj == null) {
                obj = new Object();
                this.lockMap.put(str, obj);
            }
            Unit unit = Unit.INSTANCE;
        }
        synchronized (obj) {
            t = (T) function0.invoke();
        }
        return t;
    }

    public final synchronized void setState(ConnectState connectState) {
        this.connectState = connectState;
    }

    public final void unbind() {
        Boolean bool;
        synchronized (this.serviceLock) {
            IService iService = this.mService;
            if (iService != null) {
                AILog.i("ServiceManager", "unbind");
                Result.Companion companion = Result.Companion;
                IBinder asBinder = iService.asBinder();
                if (asBinder != null) {
                    bool = Boolean.valueOf(asBinder.unlinkToDeath(this, 0));
                } else {
                    bool = null;
                }
                Result.m99constructorimpl(bool);
                Context context = this.context;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                context.unbindService(this.serviceConnection);
                Result.m99constructorimpl(Unit.INSTANCE);
                this.mService = null;
            }
        }
    }

    private final void updateStateCallback(String str, DetectStateCallback detectStateCallback) {
        boolean z;
        if (detectStateCallback != null) {
            List<WeakReference<DetectStateCallback>> list = this.detectStateCallback.get(str);
            if (list == null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(new WeakReference(detectStateCallback));
                this.detectStateCallback.put(str, copyOnWriteArrayList);
                return;
            }
            boolean z2 = false;
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((WeakReference) it.next()).get() == detectStateCallback) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            z2 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!z2) {
                list.add(new WeakReference<>(detectStateCallback));
            }
        }
    }

    public static /* synthetic */ void updateStateCallback$default(ServiceManager serviceManager, String str, DetectStateCallback detectStateCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            detectStateCallback = null;
        }
        serviceManager.updateStateCallback(str, detectStateCallback);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0056 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.core.base.AIDetector<I extends com.oplus.aiunit.core.base.FrameInputSlot, O extends com.oplus.aiunit.core.base.FrameOutputSlot> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // com.oplus.aiunit.core.service.IServiceManager
    @Deprecated(message = "no longer use")
    public <I extends FrameInputSlot, O extends FrameOutputSlot> int access(AIDetector<I, O> aIDetector) {
        AIDetector aIDetector2;
        int i;
        Intrinsics.checkNotNullParameter(aIDetector, "detector");
        IService service = getService();
        ParamPackage paramPackage = new ParamPackage();
        paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION, Integer.valueOf(aIDetector.getProtocol()));
        paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, "2.0.7-betad58795f");
        paramPackage.setParam("package::unit_name", aIDetector.getName());
        paramPackage.setParam(ParamsKt.PARAM_KEY_API_LEVEL, Integer.valueOf(aIDetector.getApiLevel()));
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        paramPackage.setParam(ParamsKt.PARAM_KEY_PACKAGE_VERSION, Integer.valueOf(AIUtil.getMyAppVersion(context)));
        paramPackage.setDetectorExtras(aIDetector.getExtras());
        try {
            if (service != null) {
                i = service.access(paramPackage);
                aIDetector2 = aIDetector;
            } else {
                i = ErrorCode.kErrorInvalidServiceState.value();
                aIDetector2 = aIDetector;
            }
        } catch (RemoteException unused) {
            i = ErrorCode.kErrorRemoteDead.value();
            aIDetector2 = aIDetector;
        }
        aIDetector = (AIDetector<I, O>) ("access " + aIDetector2.getName() + ": " + i);
        AILog.d("ServiceManager", (String) aIDetector);
        return i;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int acquire(ParamPackage paramPackage) {
        IService service = getService();
        if (service != null) {
            return service.acquire(paramPackage);
        }
        return ErrorCode.kErrorInvalidServiceState.value();
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void addConnectionCallback(ConnectionCallback connectionCallback) {
        Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
        if (!containConnectionCallback(connectionCallback)) {
            this.connectionCallbackList.add(new WeakReference<>(connectionCallback));
        }
        AILog.i("ServiceManager", "addCallback: size = " + this.connectionCallbackList.size());
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int attach(ConfigPackage configPackage) {
        IService service = getService();
        if (service != null) {
            return service.attach(configPackage);
        }
        return ErrorCode.kErrorInvalidServiceState.value();
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int authorize(ParamPackage paramPackage) {
        int i;
        AILog.i("ServiceManager", "authorize");
        synchronized (this.serviceLock) {
            try {
                IService iService = this.mService;
                if (iService != null) {
                    i = iService.authorize(paramPackage);
                } else {
                    i = ErrorCode.kErrorInvalidServiceState.value();
                }
            } catch (RemoteException e) {
                AILog.e("ServiceManager", "Authorize failed: " + e.getMessage());
                throw e;
            }
        }
        return i;
    }

    public final ParamPackage authorizeAfterConnect() {
        AILog.d("ServiceManager", "authorizeAfterConnect");
        int value = ErrorCode.kErrorNone.value();
        ParamPackage paramPackage = new ParamPackage();
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Bundle extras = AIProtocol.getExtras(context);
        Set<String> keySet = extras.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "keySet(...)");
        for (String str : keySet) {
            paramPackage.setParam(str, extras.get(str));
        }
        paramPackage.setParam(ParamsKt.PARAM_INIT_START_TIME, Long.valueOf(this.timeMonitor.getStartTime()));
        paramPackage.setParam(ParamsKt.PARAM_INIT_DURATION_TIME, Long.valueOf(this.timeMonitor.time()));
        try {
            value = authorize(paramPackage);
        } catch (RemoteException e) {
            AILog.e("ServiceManager", "authorizeAfterConnect occurred error. " + e.getMessage());
        }
        paramPackage.setParam(ParamsKt.PARAM_KEY_ERROR_CODE, Integer.valueOf(value));
        return paramPackage;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        Boolean bool;
        IBinder asBinder;
        AILog.w("ServiceManager", "binderDied");
        setState(ConnectState.DISCONNECT);
        notifyDisconnect();
        synchronized (this.serviceLock) {
            try {
                Result.Companion companion = Result.Companion;
                IService iService = this.mService;
                if (iService == null || (asBinder = iService.asBinder()) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(asBinder.unlinkToDeath(this, 0));
                }
                Result.m99constructorimpl(bool);
                AuthClient authClient = this.authClient;
                if (authClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authClient");
                    authClient = null;
                }
                authClient.release();
                this.detectorMap.clear();
                this.mService = null;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public synchronized void destroy() {
        AILog.i("ServiceManager", "destroy: state = " + this.connectState + ", connect size = " + this.connectionCallbackList.size());
        if (this.connectionCallbackList.size() > 1) {
            AILog.i("ServiceManager", "skip destroy: current connect size > 1");
            return;
        }
        if (!isDisconnect()) {
            setState(ConnectState.DISCONNECT);
            notifyDisconnect();
            unbind();
            this.mainHandler.removeMessages(100);
            this.detectorMap.clear();
            this.detectStateCallback.clear();
            removeAllCallbacks();
            AuthClient authClient = this.authClient;
            if (authClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authClient");
                authClient = null;
            }
            authClient.release();
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int detach(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "detectName");
        Integer num = (Integer) runLockAction(str2, new Function0<Integer>(this, str2, str) { // from class: com.oplus.aiunit.core.service.ServiceManager$detach$1
            final /* synthetic */ String $configUuid;
            final /* synthetic */ String $detectName;
            final /* synthetic */ ServiceManager this$0;

            {
                this.this$0 = r1;
                this.$detectName = r2;
                this.$configUuid = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                IUnit acquireExistUnit$default = ServiceManager.acquireExistUnit$default(this.this$0, this.$detectName, false, 2, null);
                int detach = acquireExistUnit$default != null ? acquireExistUnit$default.detach(this.$configUuid) : ErrorCode.kErrorInvalidServiceState.value();
                AILog.i("ServiceManager", "detach " + this.$detectName + " errCode: " + detach);
                this.this$0.removeUnit(this.$detectName);
                return Integer.valueOf(detach);
            }
        });
        if (num != null) {
            return num.intValue();
        }
        return ErrorCode.kErrorNone.value();
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int driveAndAttach(ConfigPackage configPackage, String str, DetectStateCallback detectStateCallback) {
        ParamPackage paramPackage;
        int i;
        ParamPackage paramPackage2;
        ParamPackage paramPackage3;
        Intrinsics.checkNotNullParameter(str, "detectName");
        AILog.i("ServiceManager", "driveAndAttach " + str);
        updateStateCallback(str, detectStateCallback);
        if (configPackage != null) {
            paramPackage = configPackage.getParamPackage();
        } else {
            paramPackage = null;
        }
        IUnit driveUnit = driveUnit(str, paramPackage);
        if (configPackage == null || (paramPackage3 = configPackage.getParamPackage()) == null) {
            i = ErrorCode.kErrorNone.value();
        } else {
            i = paramPackage3.getParamInt(ParamsKt.PARAM_KEY_ERROR_CODE);
        }
        AILog.i("ServiceManager", "driveAndAttach " + str + " driveCode: " + i);
        ErrorCode errorCode = ErrorCode.kErrorNone;
        if (i == errorCode.value()) {
            if (driveUnit != null) {
                i = driveUnit.attach(configPackage);
            } else if (configPackage == null || (paramPackage2 = configPackage.getParamPackage()) == null) {
                i = ErrorCode.kErrorNotReady.value();
            } else {
                i = paramPackage2.getParamInt(ParamsKt.PARAM_KEY_ERROR_CODE);
            }
        }
        StringBuilder b = xr4.b("driveAndAttach ", str, " attachCode: ", i, ", unit: ");
        b.append(driveUnit);
        AILog.i("ServiceManager", b.toString());
        if (driveUnit == null || i != errorCode.value()) {
            this.detectorMap.remove(str);
            if (detectStateCallback != null) {
                detectStateCallback.onAllFail(str, i, "driveAndAttach failed");
            }
        } else if (AIProtocol.isTelAI(this.serviceProtocol)) {
            Bundle runningUnitInfo = getRunningUnitInfo(str);
            if (runningUnitInfo == null) {
                runningUnitInfo = new Bundle();
            }
            if (detectStateCallback != null) {
                AIConfig aIConfig = AIConfig.Companion.get(runningUnitInfo);
                aIConfig.setDetectName(str);
                detectStateCallback.onStart(aIConfig);
            }
        } else if (detectStateCallback != null) {
            detectStateCallback.onStart();
        }
        return i;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public Bundle getRunningUnitInfo(String str) {
        Object obj;
        Bundle bundle;
        IUnit acquireExistUnit;
        Intrinsics.checkNotNullParameter(str, "detectName");
        Bundle bundle2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (!AIProtocol.isAIGCLocal(this.serviceProtocol) || (acquireExistUnit = acquireExistUnit(str, true)) == null) {
                bundle = null;
            } else {
                bundle = new Bundle();
                acquireExistUnit.getRunningInfo(bundle);
            }
            obj = Result.m99constructorimpl(bundle);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            AILog.e("ServiceManager", "getRunningUnitInfo " + str + " err", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bundle2 = obj;
        }
        return bundle2;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void infer(FramePackage framePackage) {
        IService service = getService();
        if (service != null) {
            service.infer(framePackage);
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public synchronized void init(Context context, ConnectionCallback connectionCallback, ServiceType serviceType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceType, "type");
        if (!(context instanceof Application)) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.context = applicationContext;
        } else {
            this.context = context;
        }
        if (connectionCallback != null) {
            addConnectionCallback(connectionCallback);
        }
        if (this.authClient == null) {
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            this.authClient = new AuthClient(context2);
        }
        if (isConnected()) {
            AILog.i("ServiceManager", "init with service has connected.");
            this.executor.execute(new vl3(connectionCallback, 1));
        } else if (isConnecting()) {
            AILog.i("ServiceManager", "init with service is connecting.");
            this.executor.execute(new aql(connectionCallback, 2));
        } else if (isDisconnect()) {
            AILog.i("ServiceManager", "init with service is isDisconnect. type:" + serviceType);
            connectService(serviceType);
        } else {
            AILog.i("ServiceManager", "init else type:" + serviceType);
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean isActive(ParamPackage paramPackage) {
        IService service = getService();
        if (service != null) {
            return service.isActive(paramPackage);
        }
        return false;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public synchronized boolean isConnected() {
        boolean z;
        if (this.connectState == ConnectState.CONNECTED) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean isStarted(String str) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        if (acquireExistUnit(str, true) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void prepare(ParamPackage paramPackage) {
        IService service = getService();
        if (service != null) {
            service.prepare(paramPackage);
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int process(FramePackage framePackage, String str) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        ParamPackage paramPackage = null;
        IUnit acquireExistUnit$default = acquireExistUnit$default(this, str, false, 2, null);
        if (acquireExistUnit$default == null) {
            if (framePackage != null) {
                framePackage.setErrorCode(ErrorCode.kErrorDetectNotInit);
            }
            if (framePackage != null) {
                framePackage.setParam(ParamsKt.PARAM_KEY_PROCESS_RETRY, 1);
            }
            StringBuilder a2 = yxh.a("process failed: ", str, ", errCode = ");
            ErrorCode errorCode = ErrorCode.kErrorDetectNotInit;
            a2.append(errorCode);
            AILog.w("ServiceManager", a2.toString());
            return errorCode.value();
        } else if (AIProtocol.isGlobalDep(this.serviceProtocol) || !AIProtocol.isAIGCCloud(this.serviceProtocol) || !Intrinsics.areEqual(this.isUnitActive, Boolean.FALSE)) {
            AILog aILog = AILog.INSTANCE;
            if (aILog.getDebugMode() || aILog.isDebugging()) {
                StringBuilder sb = new StringBuilder("process ");
                sb.append(str);
                sb.append(' ');
                if (framePackage != null) {
                    paramPackage = framePackage.getParamPackage();
                }
                sb.append(paramPackage);
                sb.append(". acquire = ");
                sb.append(acquireExistUnit$default);
                AILog.printD("ServiceManager", sb.toString());
            }
            if (framePackage != null) {
                framePackage.setParam(ParamsKt.PARAM_KEY_PROCESS_SERVICE_PROTOCOL, Integer.valueOf(this.serviceProtocol));
            }
            int process = acquireExistUnit$default.process(framePackage);
            if (AIProtocol.isGlobalDep(this.serviceProtocol) && process != ErrorCode.kErrorNone.value()) {
                removeDestroyUnit(str);
                ErrorCode find = ErrorCode.find(process);
                if (framePackage != null) {
                    framePackage.setErrorCode(find);
                }
                if (aILog.getDebugMode() || aILog.isDebugging()) {
                    AILog.printD("ServiceManager", "process: code:" + process + " getRunningInfo errCode = " + process);
                }
            }
            return process;
        } else {
            removeDestroyUnit(str);
            if (framePackage != null) {
                framePackage.setErrorCode(ErrorCode.kErrorDetectNotAvailable);
            }
            if (framePackage != null) {
                framePackage.setParam(ParamsKt.PARAM_KEY_PROCESS_RETRY, 1);
            }
            StringBuilder a3 = yxh.a("process ", str, " isActive = ");
            a3.append(this.isUnitActive);
            a3.append('!');
            AILog.w("ServiceManager", a3.toString());
            return ErrorCode.kErrorDetectNotAvailable.value();
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void release(ParamPackage paramPackage) {
        IService service = getService();
        if (service != null) {
            service.release(paramPackage);
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void removeConnectionCallback(ConnectionCallback connectionCallback) {
        Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
        this.connectionCallbackList.removeIf(new azj(new Function1<WeakReference<ConnectionCallback>, Boolean>(connectionCallback) { // from class: com.oplus.aiunit.core.service.ServiceManager$removeConnectionCallback$1
            final /* synthetic */ ConnectionCallback $callback;

            {
                this.$callback = r1;
            }

            public final Boolean invoke(WeakReference<ConnectionCallback> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                ConnectionCallback connectionCallback2 = weakReference.get();
                return Boolean.valueOf(connectionCallback2 == null || connectionCallback2 == this.$callback);
            }
        }, 0));
        if (this.connectionCallbackList.isEmpty()) {
            AILog.i("ServiceManager", "remove: connectionCallbackList is empty, could destroy");
            destroy();
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean removeStateCallback(String str, DetectStateCallback detectStateCallback) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(detectStateCallback, Constants.METHOD_CALLBACK);
        List<WeakReference<DetectStateCallback>> list = this.detectStateCallback.get(str);
        if (list != null) {
            return list.removeIf(new bzj(new Function1<WeakReference<DetectStateCallback>, Boolean>(detectStateCallback) { // from class: com.oplus.aiunit.core.service.ServiceManager$removeStateCallback$1
                final /* synthetic */ DetectStateCallback $callback;

                {
                    this.$callback = r1;
                }

                public final Boolean invoke(WeakReference<DetectStateCallback> weakReference) {
                    Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                    DetectStateCallback detectStateCallback2 = weakReference.get();
                    return Boolean.valueOf(detectStateCallback2 == null || detectStateCallback2 == this.$callback);
                }
            }, 0));
        }
        return false;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean removeUnit(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "detectName");
        if (this.detectorMap.remove(str) != null) {
            z = true;
        } else {
            z = false;
        }
        AILog.d("ServiceManager", "removeUnit: detectName = " + str + ", result = " + z);
        return z;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int detach(String str) {
        Intrinsics.checkNotNullParameter(str, "configUuid");
        IService service = getService();
        return service != null ? service.detach(str) : ErrorCode.kErrorInvalidServiceState.value();
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int process(FramePackage framePackage) {
        IService service = getService();
        return service != null ? service.process(framePackage) : ErrorCode.kErrorInvalidServiceState.value();
    }
}
