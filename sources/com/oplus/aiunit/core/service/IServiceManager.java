package com.oplus.aiunit.core.service;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* compiled from: IServiceManager.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u0000 22\u00020\u0001:\u00012J0\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005\"\b\b\u0001\u0010\u0006*\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00060\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\u0015\u001a\u00020\u000eH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u001a\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0018H&J$\u0010\u001a\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H&J\u0012\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H&J\"\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010%\u001a\u00020&H&J\u0012\u0010'\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010)\u001a\u00020(H&J\u0010\u0010*\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0018H&J\u0012\u0010+\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0012\u0010,\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H&J\u001a\u0010,\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\u0018H&J\u0012\u0010-\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u001cH&J\u0010\u00101\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0018H&¨\u00063"}, d2 = {"Lcom/oplus/aiunit/core/service/IServiceManager;", "", "access", "", "I", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "detector", "Lcom/oplus/aiunit/core/base/AIDetector;", "acquire", "paramPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "addConnectionCallback", "", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "attach", "configPackage", "Lcom/oplus/aiunit/core/ConfigPackage;", "authorize", Action.LIFE_CIRCLE_VALUE_DESTROY, "detach", "configUuid", "", "detectName", "driveAndAttach", "detectStateCallback", "Lcom/oplus/aiunit/core/callback/DetectStateCallback;", "getRunningUnitInfo", "Landroid/os/Bundle;", "infer", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "init", "context", "Landroid/content/Context;", "type", "Lcom/oplus/aiunit/core/data/ServiceType;", "isActive", "", "isConnected", "isStarted", "prepare", "process", "release", "removeConnectionCallback", "removeStateCallback", "name", "removeUnit", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface IServiceManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TAG = "ServiceManager";

    static IServiceManager getInstance() {
        return Companion.getInstance();
    }

    <I extends FrameInputSlot, O extends FrameOutputSlot> int access(AIDetector<I, O> aIDetector);

    int acquire(ParamPackage paramPackage);

    void addConnectionCallback(ConnectionCallback connectionCallback);

    int attach(ConfigPackage configPackage);

    int authorize(ParamPackage paramPackage);

    void destroy();

    int detach(String str);

    int detach(String str, String str2);

    int driveAndAttach(ConfigPackage configPackage, String str, DetectStateCallback detectStateCallback);

    Bundle getRunningUnitInfo(String str);

    void infer(FramePackage framePackage);

    void init(Context context, ConnectionCallback connectionCallback, ServiceType serviceType);

    boolean isActive(ParamPackage paramPackage);

    boolean isConnected();

    boolean isStarted(String str);

    void prepare(ParamPackage paramPackage);

    int process(FramePackage framePackage);

    int process(FramePackage framePackage, String str);

    void release(ParamPackage paramPackage);

    void removeConnectionCallback(ConnectionCallback connectionCallback);

    boolean removeStateCallback(String str, DetectStateCallback detectStateCallback);

    boolean removeUnit(String str);

    /* compiled from: IServiceManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\u00020\u00068FX\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/core/service/IServiceManager$Companion;", "", "()V", "TAG", "", "instance", "Lcom/oplus/aiunit/core/service/IServiceManager;", "getInstance$annotations", "getInstance", "()Lcom/oplus/aiunit/core/service/IServiceManager;", "instance$delegate", "Lkotlin/Lazy;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public static final String TAG = "ServiceManager";
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Lazy<ServiceManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) IServiceManager$Companion$instance$2.INSTANCE);

        private Companion() {
        }

        public final IServiceManager getInstance() {
            return instance$delegate.getValue();
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }
    }
}
