package com.oplus.aiunit.core;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.AICallback;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectInfo;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.b9;
import com.oplus.aiunit.vision.fz2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIConnector.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007*\u0001\u0010\b&\u0018\u0000 J*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005:\u0002IJB)\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0014J\b\u0010'\u001a\u00020 H\u0016J\u0006\u0010(\u001a\u00020%J\u0006\u0010)\u001a\u00020%J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020\u000bJ\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020+J\u0006\u00102\u001a\u000200J\u0006\u00103\u001a\u00020+J\b\u00104\u001a\u00020\u000bH\u0007J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020 H\u0002J\u0006\u00107\u001a\u00020%J\b\u00108\u001a\u000209H\u0007J\u000e\u0010:\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0014J\b\u0010;\u001a\u00020%H\u0016J\b\u0010<\u001a\u00020%H\u0002J!\u0010=\u001a\u0004\u0018\u0001H>\"\u0004\b\u0002\u0010>2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H>0@¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020DH\u0016J\u0006\u0010E\u001a\u00020+J\b\u0010F\u001a\u00020%H\u0016J\u0006\u0010G\u001a\u00020%J\u0006\u0010H\u001a\u00020%R\u0014\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010X\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0007X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u00020 8DX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#¨\u0006K"}, d2 = {"Lcom/oplus/aiunit/core/AIConnector;", "I", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "", "ctx", "Landroid/content/Context;", "detector", "Lcom/oplus/aiunit/core/base/FrameDetector;", "TAG", "", "(Landroid/content/Context;Lcom/oplus/aiunit/core/base/FrameDetector;Ljava/lang/String;)V", "getTAG", "()Ljava/lang/String;", "aiCallback", "com/oplus/aiunit/core/AIConnector$aiCallback$1", "Lcom/oplus/aiunit/core/AIConnector$aiCallback$1;", "callbackList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/oplus/aiunit/core/callback/AICallback;", "context", "getContext", "()Landroid/content/Context;", "getDetector", "()Lcom/oplus/aiunit/core/base/FrameDetector;", "initLatch", "Ljava/util/concurrent/CountDownLatch;", "isConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStarted", "isSupported", "", "()Z", "setSupported", "(Z)V", "add", "", Constants.METHOD_CALLBACK, "checkSupported", IndexProtocol.METHOD_CLEAR, com.oplus.channel.client.data.Action.LIFE_CIRCLE_VALUE_DESTROY, "getApi", "", "getDetectData", "Lcom/oplus/aiunit/core/data/DetectData;", "getDetectName", "getExtras", "Landroid/os/Bundle;", "getProtocol", "getRunningInfo", "getRunningType", "getUnitName", "initState", "isSync", "initSync", AIAskManager.KEY_QUERY, "Lcom/oplus/aiunit/core/data/DetectInfo;", EventType.STATE_PACKAGE_CHANGED_REMOVE, "removeUnitCache", "resetState", "runAction", "R", TrackHelper.KEY_ACTION_NAME, "Lcom/oplus/aiunit/core/AIConnector$Action;", "(Lcom/oplus/aiunit/core/AIConnector$Action;)Ljava/lang/Object;", "setSharedMemoryPool", "pool", "", "start", com.oplus.channel.client.data.Action.LIFE_CIRCLE_VALUE_STOP, "stopAndClear", "stopAsync", "Action", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,350:1\n17#2,6:351\n*S KotlinDebug\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector\n*L\n191#1:351,6\n*E\n"})
/* loaded from: classes6.dex */
public abstract class AIConnector<I extends FrameInputSlot, O extends FrameOutputSlot> {
    private static final long AWAIT_TIME_MAX;
    public static final Companion Companion = new Companion(null);
    private final String TAG;
    private final Context context;
    private final FrameDetector<I, O> detector;
    private volatile boolean isSupported;
    private CountDownLatch initLatch = new CountDownLatch(1);
    private final AtomicBoolean isConnected = new AtomicBoolean(false);
    private final AtomicBoolean isStarted = new AtomicBoolean(false);
    private final CopyOnWriteArrayList<AICallback> callbackList = new CopyOnWriteArrayList<>();
    private final AIConnector$aiCallback$1 aiCallback = new AIConnector$aiCallback$1(this);

    /* compiled from: AIConnector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u0004\u0018\u00018\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u00028\u0002H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/core/AIConnector$Action;", "R", "", "failure", "code", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", NotificationCompat.CATEGORY_MESSAGE, "", "(Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)Ljava/lang/Object;", "run", "()Ljava/lang/Object;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public interface Action<R> {

        /* compiled from: AIConnector.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class DefaultImpls {
            public static <R> R failure(Action<R> action, ErrorCode errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                return null;
            }
        }

        R failure(ErrorCode errorCode, String str);

        R run();
    }

    /* compiled from: AIConnector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/core/AIConnector$Companion;", "", "()V", "AWAIT_TIME_MAX", "", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AIConnector(Context context, FrameDetector<I, O> frameDetector, String str) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(frameDetector, "detector");
        Intrinsics.checkNotNullParameter(str, "TAG");
        this.detector = frameDetector;
        this.TAG = str;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        new Thread(new fz2(this, 1)).start();
    }

    public static final void _init_$lambda$0(AIConnector aIConnector) {
        Intrinsics.checkNotNullParameter(aIConnector, "this$0");
        aIConnector.initState(false);
    }

    private final synchronized void initState(boolean z) {
        if (Trace.isEnabled()) {
            Trace.beginSection("AIConnector(" + this.TAG + ")#initState isSync=" + z);
        }
        if (!this.isConnected.get() || !AIUnit.Companion.isConnected()) {
            synchronized (this.initLatch) {
                if (this.initLatch.getCount() <= 0) {
                    this.initLatch = new CountDownLatch(1);
                }
                Unit unit = Unit.INSTANCE;
            }
            AIUnit.Companion.init(this.context, this.aiCallback, AILog.INSTANCE.getDebugMode());
            if (z && !Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                try {
                    this.initLatch.await(3, TimeUnit.SECONDS);
                } catch (Exception e) {
                    this.isConnected.set(AIUnit.Companion.isConnected());
                    String str = this.TAG;
                    AILog.w(str, "initState connect wait exception. " + e.getMessage());
                }
            }
        }
        String str2 = this.TAG;
        AILog.d(str2, "initState: isConnected = " + this.isConnected);
        if (Trace.isEnabled()) {
            Trace.endSection();
        }
    }

    private final void resetState() {
        this.isStarted.set(false);
        this.isConnected.set(false);
    }

    public static final void stopAsync$lambda$5(AIConnector aIConnector) {
        Intrinsics.checkNotNullParameter(aIConnector, "this$0");
        aIConnector.stop();
    }

    public final void add(AICallback aICallback) {
        Intrinsics.checkNotNullParameter(aICallback, Constants.METHOD_CALLBACK);
        if (!this.callbackList.contains(this.aiCallback)) {
            this.callbackList.add(aICallback);
        }
    }

    public boolean checkSupported() {
        AIUnit.Companion companion = AIUnit.Companion;
        Context context = this.context;
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.isSupported = companion.isDetectSupported(context, name, getExtras());
        return isSupported();
    }

    public final synchronized void clear() {
        this.callbackList.clear();
        this.detector.removeUnit();
        AIUnit.Companion.remove(this.aiCallback);
        boolean removeCallback = this.detector.removeCallback(this.aiCallback);
        String str = this.TAG;
        AILog.i(str, "clear removeInner " + removeCallback);
        resetState();
    }

    public final synchronized void destroy() {
        String str = this.TAG;
        AILog.i(str, "destroy: " + this.detector.getName() + ", isStarted = " + this.isStarted + ", isConnected = " + this.isConnected);
        stopAndClear();
    }

    public final int getApi() {
        return this.detector.getApiLevel();
    }

    public final Context getContext() {
        return this.context;
    }

    public final DetectData getDetectData() {
        DetectData detectData = this.detector.getDetectData();
        Intrinsics.checkNotNullExpressionValue(detectData, "getDetectData(...)");
        return detectData;
    }

    public final String getDetectName() {
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final FrameDetector<I, O> getDetector() {
        return this.detector;
    }

    public final Bundle getExtras() {
        Bundle extras = this.detector.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        return extras;
    }

    public final int getProtocol() {
        return this.detector.getProtocol();
    }

    public final Bundle getRunningInfo() {
        Bundle unstableRunningInfo = this.detector.getUnstableRunningInfo();
        Intrinsics.checkNotNullExpressionValue(unstableRunningInfo, "getUnstableRunningInfo(...)");
        return unstableRunningInfo;
    }

    public final int getRunningType() {
        return this.detector.getUnstableRunningType();
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectName", imports = {}))
    public final String getUnitName() {
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final synchronized void initSync() {
        initState(true);
        if (this.isConnected.get()) {
            start();
        }
    }

    public final boolean isSupported() {
        if (!this.isSupported) {
            AIUnit.Companion companion = AIUnit.Companion;
            Context context = this.context;
            String name = this.detector.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.isSupported = companion.isDetectSupported(context, name, getExtras());
        }
        return this.isSupported;
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
    public final DetectInfo query() {
        DetectInfo query = this.detector.query();
        Intrinsics.checkNotNullExpressionValue(query, "query(...)");
        return query;
    }

    public final boolean remove(AICallback aICallback) {
        Intrinsics.checkNotNullParameter(aICallback, Constants.METHOD_CALLBACK);
        return this.callbackList.remove(aICallback);
    }

    public void removeUnitCache() {
        this.detector.removeUnit();
    }

    public final <R> R runAction(Action<R> action) {
        Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("AIConnector(" + this.TAG + ")#runAction");
            }
            AILog.d(this.TAG, "runAction for " + getDetectName());
            long currentTimeMillis = System.currentTimeMillis();
            initState(true);
            if (!this.isConnected.get()) {
                AILog.w(this.TAG, "runAction no connected!");
                return action.failure(ErrorCode.kErrorInvalidServiceState, "service no connected");
            }
            int start = start();
            if (!this.isStarted.get()) {
                AILog.w(this.TAG, "runAction no started!");
                ErrorCode find = ErrorCode.find(start);
                Intrinsics.checkNotNullExpressionValue(find, "find(...)");
                R failure = action.failure(find, "unit start failed");
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return failure;
            }
            Result.Companion companion = Result.Companion;
            R r = (R) Result.m99constructorimpl(action.run());
            Throwable r5 = Result.m102exceptionOrNullimpl(r);
            if (r5 != null) {
                action.failure(ErrorCode.kErrorProcessFail, "runAction failed: " + r5.getMessage());
            }
            if (Result.m105isFailureimpl(r)) {
                r = null;
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            AILog.i(this.TAG, "runAction: " + getDetectName() + " cost time " + (currentTimeMillis2 - currentTimeMillis) + " ms");
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            return r;
        } finally {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
        }
    }

    public void setSharedMemoryPool(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "pool");
        this.detector.setConfigMemoryPool(iArr);
    }

    public final void setSupported(boolean z) {
        this.isSupported = z;
    }

    public final synchronized int start() {
        if (Trace.isEnabled()) {
            Trace.beginSection("AIConnector(" + this.TAG + ")#start");
        }
        initState(true);
        if (!this.isStarted.get() || !this.detector.checkActive().booleanValue()) {
            this.detector.addCallback(this.aiCallback);
            Ref.IntRef intRef = new Ref.IntRef();
            long currentTimeMillis = System.currentTimeMillis();
            intRef.element = this.detector.start();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            String str = this.TAG;
            AILog.i(str, "start code = " + intRef.element + ", cost time = " + currentTimeMillis2);
            if (intRef.element == 0) {
                this.isStarted.set(true);
            }
            int i = intRef.element;
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            return i;
        }
        if (Trace.isEnabled()) {
            Trace.endSection();
        }
        return 0;
    }

    public synchronized void stop() {
        String str = this.TAG;
        AILog.i(str, "stop: " + this.detector.getName() + ", isStarted = " + this.isStarted + ", isConnected = " + this.isConnected);
        if (this.isStarted.get()) {
            this.detector.stop();
            this.isStarted.set(false);
        }
        if (this.isConnected.get()) {
            this.isConnected.set(false);
        }
    }

    public final synchronized void stopAndClear() {
        stop();
        clear();
    }

    public final void stopAsync() {
        this.detector.getExecutor().execute(new b9(this, 0));
    }
}
