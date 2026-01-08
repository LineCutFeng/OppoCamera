package com.oplus.aiunit.core.base;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.callback.ProcessCallback;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectInfo;
import com.oplus.aiunit.core.data.Parameters;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.data.UnitState;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.FrameTag;
import com.oplus.aiunit.core.service.IServiceManager;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.b68;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.d68;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.wn4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* loaded from: classes6.dex */
public abstract class FrameDetector<I extends FrameInputSlot, O extends FrameOutputSlot> extends AIContext implements AIDetector<I, O> {
    private static final String IPC_NAME_CANCEL;
    private static final int MAX_THREAD_SIZE;
    private static final String TAG;
    protected static volatile ExecutorService mExecutor;
    protected final Context mContext;
    protected String mDetectName;
    private final IServiceManager mServiceManager = IServiceManager.getInstance();
    private final List<DetectStateCallback> mStateCallbackList = new CopyOnWriteArrayList();
    private final DetectStateCallback mInnerStateCallback = new DetectStateCallback() { // from class: com.oplus.aiunit.core.base.FrameDetector.1
        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onAllDestroy(@NonNull String str) {
            AILog.w(FrameDetector.TAG, "onAllDestroy: " + FrameDetector.this.mDetectName);
            FrameDetector.this.stopInternal();
            FrameDetector.this.mStateCallbackList.forEach(new d(str));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onAllFail(@NonNull String str, int i, @Nullable String str2) {
            StringBuilder sb = new StringBuilder("onAllFail: ");
            q2o.a(sb, FrameDetector.this.mDetectName, ", err = ", i, ", msg = ");
            sb.append(str2);
            AILog.w(FrameDetector.TAG, sb.toString());
            FrameDetector.this.stopInternal();
            FrameDetector.this.mStateCallbackList.forEach(new a(str, i, str2));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onDestroy() {
            AILog.i(FrameDetector.TAG, "onDestroy: " + FrameDetector.this.mDetectName);
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onOneDestroy(@NonNull AIConfig aIConfig) {
            AILog.i(FrameDetector.TAG, "onOneDestroy: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new b(aIConfig));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onOneFail(@NonNull AIConfig aIConfig, int i, @Nullable String str) {
            StringBuilder sb = new StringBuilder("onOneFail: ");
            q2o.a(sb, FrameDetector.this.mDetectName, ", err = ", i, ", msg = ");
            sb.append(str);
            AILog.w(FrameDetector.TAG, sb.toString());
            FrameDetector.this.mStateCallbackList.forEach(new c(aIConfig, i, str));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onStart() {
            AILog.i(FrameDetector.TAG, "onStart: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new d68());
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onStart(@NonNull AIConfig aIConfig) {
            AILog.i(FrameDetector.TAG, "onStart: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new e(aIConfig));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public void onFail(int i, @Nullable String str) {
        }
    };
    private IAIMessenger mMessenger = null;
    protected Parameters mParameters = null;
    private final IProcessCallback mIpcCancel = new InnerProcessCallback(this, IPC_NAME_CANCEL);
    private final AtomicInteger mProcessCancelling = new AtomicInteger(0);

    /* loaded from: classes6.dex */
    public static class InnerProcessCallback<I extends FrameInputSlot, O extends FrameOutputSlot> extends IProcessCallback.Stub {
        String ipcName;
        WeakReference<FrameDetector<I, O>> weakDetector;

        public InnerProcessCallback(FrameDetector<I, O> frameDetector, @NonNull String str) {
            this.weakDetector = new WeakReference<>(frameDetector);
            this.ipcName = str;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public String name() {
            String str = this.ipcName;
            if (str != null) {
                return str;
            }
            return "ipc";
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public int onCallback(ParamPackage paramPackage) {
            FrameDetector<I, O> frameDetector;
            boolean z;
            WeakReference<FrameDetector<I, O>> weakReference = this.weakDetector;
            if (weakReference != null) {
                frameDetector = weakReference.get();
            } else {
                frameDetector = null;
            }
            StringBuilder sb = new StringBuilder("onCallback$");
            sb.append(name());
            sb.append(" -> ");
            if (frameDetector != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            AILog.d(FrameDetector.TAG, sb.toString());
            if (frameDetector != null) {
                return frameDetector.doIPC(name(), paramPackage);
            }
            return 0;
        }
    }

    public FrameDetector(Context context, String str) {
        this.mContext = context;
        this.mDetectName = str;
        AILog.d(TAG, "<init> " + this.mDetectName);
    }

    public int doIPC(String str, ParamPackage paramPackage) {
        if (!str.equals(IPC_NAME_CANCEL)) {
            return 0;
        }
        int i = this.mProcessCancelling.get();
        AILog.d(TAG, "doIPC " + str + " state = " + i);
        paramPackage.setParam("package::process_cancelling", Integer.valueOf(i));
        return 0;
    }

    public static /* synthetic */ void lambda$applyFramePackage$2(FramePackage framePackage, Bundle bundle, String str) {
        framePackage.setParam(str, bundle.get(str));
    }

    public static /* synthetic */ void lambda$createConfigPackage$1(ParamPackage paramPackage, Bundle bundle, String str) {
        paramPackage.setParam(str, bundle.get(str));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.core.base.FrameInputSlot */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$processAsync$0(FrameInputSlot frameInputSlot, ProcessCallback processCallback) {
        O createOutputSlot = createOutputSlot();
        ErrorCode process = process(frameInputSlot, createOutputSlot);
        if (processCallback != null) {
            processCallback.onResult(createOutputSlot, process.value());
        }
    }

    public /* synthetic */ void lambda$startDetectAsync$3() {
        startDetectInternal(this.mInnerStateCallback);
    }

    private void removeInnerCallback() {
        boolean removeStateCallback = this.mServiceManager.removeStateCallback(getName(), this.mInnerStateCallback);
        AILog.i(TAG, "removeInnerCallback " + removeStateCallback);
    }

    private int startDetectInternal(DetectStateCallback detectStateCallback) {
        AILog.d(TAG, "startDetectInternal " + this.mDetectName);
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("FrameDetector(" + this.mDetectName + ")#startDetectInternal");
            }
            DetectData detectData = AISettings.getDetectData(this.mContext, this.mDetectName, getExtras());
            if (!detectData.isSupport()) {
                int state = detectData.getState();
                AILog.w(TAG, "start remote not support for state = " + state);
                int value = UnitState.toErrorCode(state).value();
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return value;
            }
            try {
                ConfigPackage createConfigPackage = createConfigPackage();
                if (!(createConfigPackage == null || createConfigPackage.getParamPackage() == null || this.mParameters == null)) {
                    createConfigPackage.getParamPackage().mergeParam(this.mParameters.applyParam());
                }
                int driveAndAttach = this.mServiceManager.driveAndAttach(createConfigPackage, this.mDetectName, detectStateCallback);
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return driveAndAttach;
            } catch (Exception e) {
                AILog.e(TAG, "start remote failed.", e);
                int value2 = ErrorCode.kErrorInvalidServiceState.value();
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return value2;
            }
        } catch (Throwable th) {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            throw th;
        }
    }

    private int startDetectInternalWithConfig(DetectStateCallback detectStateCallback) {
        try {
            return this.mServiceManager.driveAndAttach(applyConfigPackage(), this.mDetectName, detectStateCallback);
        } catch (Throwable th) {
            AILog.e(TAG, "startDetectInternalWithConfig " + th.getMessage());
            return ErrorCode.kErrorProcessFail.value();
        }
    }

    /* JADX INFO: finally extract failed */
    public int stopInternal() {
        try {
            AILog.i(TAG, "stopInternal");
            this.mProcessCancelling.set(1);
            try {
                int detach = this.mServiceManager.detach(destroyConfigPackage(), getName());
                removeInnerCallback();
                return detach;
            } catch (Exception e) {
                AILog.e(TAG, "stopInternal RemoteException " + e);
                removeInnerCallback();
                return ErrorCode.kErrorInvalidServiceState.value();
            }
        } catch (Throwable th) {
            removeInnerCallback();
            throw th;
        }
    }

    public void addCallback(@NonNull DetectStateCallback detectStateCallback) {
        if (!this.mStateCallbackList.contains(detectStateCallback)) {
            this.mStateCallbackList.add(detectStateCallback);
        }
    }

    public ConfigPackage applyConfigPackage() {
        ConfigPackage configPackage = super.getConfigPackage();
        if (configPackage == null) {
            AILog.i(TAG, "applyConfigPackage: need to recreate config package");
            configPackage = createConfigPackage();
            if (!(configPackage == null || configPackage.getParamPackage() == null || this.mParameters == null)) {
                configPackage.getParamPackage().mergeParam(this.mParameters.applyParam());
            }
        }
        return configPackage;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    @Nullable
    public FramePackage applyFramePackage() {
        applyConfigPackage();
        FramePackage applyFramePackage = super.applyFramePackage();
        if (applyFramePackage != null) {
            Bundle extras = AIProtocol.getExtras(this.mContext);
            extras.keySet().forEach(new Consumer(extras, applyFramePackage) { // from class: com.oplus.aiunit.vision.a68

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ FramePackage f1802a;
                public final /* synthetic */ Bundle b;

                {
                    this.f1802a = r2;
                    this.b = r1;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FrameDetector.lambda$applyFramePackage$2(this.f1802a, this.b, (String) obj);
                }
            });
            applyFramePackage.getParamPackage().setDetectorExtras(getExtras());
            applyFramePackage.setParam(ParamsKt.PARAM_KEY_API_LEVEL, Integer.valueOf(getApiLevel()));
            applyFramePackage.setParam("package::unit_name", this.mDetectName);
        }
        return applyFramePackage;
    }

    public Boolean checkActive() {
        boolean isStarted = this.mServiceManager.isStarted(this.mDetectName);
        AILog.i(TAG, "checkActive: " + isStarted);
        return Boolean.valueOf(isStarted);
    }

    public void clearCallbacks() {
        this.mStateCallbackList.clear();
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public ConfigPackage createConfigPackage() {
        AILog.d(TAG, "createConfigPackage " + this.mDetectName);
        ConfigPackage createConfigPackage = super.createConfigPackage();
        Bundle extras = AIProtocol.getExtras(this.mContext);
        ParamPackage paramPackage = createConfigPackage.getParamPackage();
        extras.keySet().forEach(new Consumer(extras) { // from class: com.oplus.aiunit.vision.c68
            public final /* synthetic */ Bundle b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FrameDetector.lambda$createConfigPackage$1(ParamPackage.this, this.b, (String) obj);
            }
        });
        paramPackage.setDetectorExtras(getExtras());
        paramPackage.setParam(ParamsKt.PARAM_KEY_API_LEVEL, Integer.valueOf(getApiLevel()));
        paramPackage.setParam("package::unit_name", this.mDetectName);
        paramPackage.setParam(ParamsKt.PARAM_KEY_DETECT_NAME_NEW, this.mDetectName);
        IAIMessenger iAIMessenger = this.mMessenger;
        if (iAIMessenger != null) {
            paramPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_MESSENGER, iAIMessenger);
        }
        return createConfigPackage;
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public I createInputSlot() {
        return (I) new FrameInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public O createOutputSlot() {
        return (O) new FrameOutputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 207;
    }

    public DetectData getDetectData() {
        return AIUnit.getDetectData(this.mContext, this.mDetectName, getExtras());
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public int getDetectorState() {
        return AIUnit.getUnitState(this.mContext, this.mDetectName, getExtras());
    }

    public ExecutorService getExecutor() {
        if (mExecutor == null) {
            synchronized (FrameDetector.class) {
                if (mExecutor == null) {
                    mExecutor = Executors.newFixedThreadPool(3);
                }
            }
        }
        return mExecutor;
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    @NonNull
    public Bundle getExtras() {
        Bundle extras = AIProtocol.getExtras(this.mContext);
        extras.putInt(ParamsKt.PARAM_KEY_API_LEVEL, getApiLevel());
        return extras;
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public String getName() {
        return this.mDetectName;
    }

    public Parameters getParameters() {
        Parameters parameters = this.mParameters;
        if (parameters != null) {
            return parameters.clone();
        }
        return null;
    }

    public Bundle getUnstableRunningInfo() {
        return AIUnit.getUnstableRunningInfo(this.mContext, this.mDetectName, getExtras());
    }

    public int getUnstableRunningType() {
        return AIUnit.getUnstableRunningInfo(this.mContext, this.mDetectName).getInt(ParamsKt.PARAM_KEY_DETECT_DATA_RUN_TYPE);
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public boolean isSupported() {
        try {
            return AIUnit.isDetectSupported(this.mContext, this.mDetectName, getExtras());
        } catch (Exception e) {
            it1.b(e, new StringBuilder("isSupported: "), TAG);
            return false;
        }
    }

    public void postProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        AILog.d(TAG, "postProcess");
        boolean readInOutBigDataFromShareMemory = framePackage.readInOutBigDataFromShareMemory();
        AILog.d(TAG, "postProcess read some data from share memory " + readInOutBigDataFromShareMemory);
        framePackage.clearJsonMemory();
        frameOutputSlot.setFramePackage(framePackage);
        frameOutputSlot.setJsonResult(framePackage.getParamStr("package::json_result"));
        frameOutputSlot.setStatistics(framePackage.getParamStr("package::statistics"));
        try {
            frameOutputSlot.clearBitmaps();
            Map<Integer, FrameTag> outputTags = FrameTag.getOutputTags(framePackage.getParamStr("package::frame_tag_group"));
            for (int i = 0; i < frameOutputSlot.getFrameListSize(); i++) {
                FrameTag frameTag = outputTags.get(Integer.valueOf(i));
                if (frameTag == null) {
                    AILog.e(TAG, "invalid frame tag.");
                    return;
                }
                FrameUnit frameUnit = frameOutputSlot.getFrameUnit(i);
                if (frameUnit == null) {
                    AILog.e(TAG, "invalid src unit after process");
                    return;
                }
                List<FrameTag.FrameFragment> fragments = frameTag.getFragments();
                if (!fragments.isEmpty()) {
                    for (FrameTag.FrameFragment frameFragment : fragments) {
                        frameOutputSlot.convertBitmap(new FrameUnit(frameUnit, frameFragment));
                    }
                } else {
                    FrameUnit frameUnit2 = framePackage.getFrameUnit(frameTag.getPackageOrder().intValue());
                    if (frameUnit2 == null) {
                        AILog.e(TAG, "invalid dst unit after process");
                    } else {
                        frameUnit.move(frameUnit2);
                        frameOutputSlot.convertBitmap(frameUnit);
                    }
                }
            }
        } finally {
            frameInputSlot.cleanAutoFrameUnit();
            frameOutputSlot.cleanAutoFrameUnit();
        }
    }

    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        AILog.d(TAG, "preProcess");
        framePackage.setParam("package::json_source", frameInputSlot.getJsonSource());
        int frameListSize = frameInputSlot.getFrameListSize();
        ArrayList arrayList = new ArrayList();
        AILog.d(TAG, "frame list size " + frameListSize);
        int i = 0;
        while (i < frameListSize) {
            FrameUnit frameUnit = frameInputSlot.getFrameUnit(i);
            if (frameUnit != null) {
                if (frameUnit.isFragment() || frameUnit.isFragmentParent()) {
                    FrameUnit findFragmentParent = frameInputSlot.findFragmentParent(frameUnit);
                    List<FrameUnit> findFragmentChildList = frameInputSlot.findFragmentChildList(frameUnit);
                    if (!(findFragmentParent == null || findFragmentChildList == null)) {
                        FrameTag frameTag = new FrameTag(Integer.valueOf(framePackage.getFrameUnitList().size()), Integer.valueOf(i), "input", findFragmentParent.getTag());
                        arrayList.add(frameTag);
                        framePackage.setFrameUnit(i, findFragmentParent);
                        int i2 = 0;
                        for (FrameUnit frameUnit2 : findFragmentChildList) {
                            findFragmentParent.setData(frameUnit2.getData(), i2);
                            frameTag.addChildFrameUnit(frameUnit2, i2);
                            i2 += frameUnit2.getFrameSize();
                        }
                        i += findFragmentChildList.size() + 1;
                    }
                } else {
                    framePackage.setFrameUnit(i, frameUnit);
                    arrayList.add(new FrameTag(Integer.valueOf(i), Integer.valueOf(i), "input", frameUnit.getTag()));
                    i++;
                }
            }
        }
        int size = framePackage.getFrameUnitList().size();
        for (int i3 = 0; i3 < frameOutputSlot.getFrameListSize(); i3++) {
            FrameUnit frameUnit3 = frameOutputSlot.getFrameUnit(i3);
            if (frameUnit3 != null) {
                int i4 = size + i3;
                framePackage.setFrameUnit(i4, frameUnit3);
                arrayList.add(new FrameTag(Integer.valueOf(i4), Integer.valueOf(i3), "output", frameUnit3.getTag()));
            } else {
                AILog.e(TAG, "output frame index " + i3 + " is null.");
                framePackage.setErrorCode(ErrorCode.kErrorParamLengthMismatch);
                return;
            }
        }
        framePackage.setParam("package::frame_tag_group", FrameTag.listToJson(arrayList).toString());
        AILog.d(TAG, "preProcess move some data to share memory " + framePackage.moveInOutBigDataToShareMemory());
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public ErrorCode process(@NonNull I i, @NonNull O o) {
        FramePackage framePackage;
        Parameters parameters;
        try {
            checkMainThread();
            long currentTimeMillis = System.currentTimeMillis();
            framePackage = null;
            try {
                i.setProcessCallback(this.mIpcCancel);
                if (getConfigPackage() == null || !checkActive().booleanValue()) {
                    AILog.i(TAG, "process start first");
                    int startDetectInternalWithConfig = startDetectInternalWithConfig(this.mInnerStateCallback);
                    if (startDetectInternalWithConfig != ErrorCode.kErrorNone.value()) {
                        ErrorCode find = ErrorCode.find(startDetectInternalWithConfig);
                        i.cleanAutoFrameUnit();
                        o.cleanAutoFrameUnit();
                        return find;
                    }
                }
                ErrorCode errorCode = i.getErrorCode();
                if (errorCode != ErrorCode.kErrorNone) {
                    AILog.e(TAG, "some error occurs at input slot, with code " + errorCode);
                    i.cleanAutoFrameUnit();
                    o.cleanAutoFrameUnit();
                    return errorCode;
                }
                FramePackage applyFramePackage = applyFramePackage();
                if (applyFramePackage == null) {
                    ErrorCode errorCode2 = ErrorCode.kErrorNotReady;
                    i.cleanAutoFrameUnit();
                    o.cleanAutoFrameUnit();
                    if (applyFramePackage != null) {
                        applyFramePackage.clearJsonMemory();
                    }
                    return errorCode2;
                }
                if (!(applyFramePackage.getParamPackage() == null || (parameters = this.mParameters) == null)) {
                    applyFramePackage.mergeParam(parameters.applyParam());
                }
                applyFramePackage.mergeParam(i.getCustomParam());
                preProcess(i, o, applyFramePackage);
                process(applyFramePackage);
                postProcess(i, o, applyFramePackage);
                long currentTimeMillis2 = System.currentTimeMillis();
                ErrorCode errorCode3 = applyFramePackage.getErrorCode();
                AILog.i(TAG, "process: errorCode = " + errorCode3 + ", cost time = " + (currentTimeMillis2 - currentTimeMillis) + " ms");
                i.cleanAutoFrameUnit();
                o.cleanAutoFrameUnit();
                applyFramePackage.clearJsonMemory();
                return errorCode3;
            } catch (Exception e) {
                AILog.e(TAG, "process failed. " + e);
                i.cleanAutoFrameUnit();
                o.cleanAutoFrameUnit();
                if (0 != 0) {
                    framePackage.clearJsonMemory();
                }
                return ErrorCode.UNKNOWN;
            }
        } catch (Throwable th) {
            i.cleanAutoFrameUnit();
            o.cleanAutoFrameUnit();
            if (0 != 0) {
                framePackage.clearJsonMemory();
            }
            throw th;
        }
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public void processAsync(@NonNull I i, ProcessCallback<O> processCallback) {
        getExecutor().execute(new b68(0, this, i, processCallback));
    }

    @Deprecated
    public DetectInfo query() {
        return AIUnit.queryDetectInfo(this.mContext, this.mDetectName);
    }

    public boolean removeCallback(@NonNull DetectStateCallback detectStateCallback) {
        return this.mStateCallbackList.remove(detectStateCallback);
    }

    public Boolean removeUnit() {
        return Boolean.valueOf(this.mServiceManager.removeUnit(this.mDetectName));
    }

    @Deprecated
    public int setDetectStateCallback(DetectStateCallback detectStateCallback) {
        addCallback(detectStateCallback);
        return ErrorCode.kErrorNone.value();
    }

    public void setMessenger(IAIMessenger iAIMessenger) {
        this.mMessenger = iAIMessenger;
    }

    public void setParameters(Parameters parameters) {
        this.mParameters = parameters;
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public int start() {
        AILog.d(TAG, "start " + this.mDetectName);
        checkMainThread();
        return startDetectInternal(this.mInnerStateCallback);
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public void startDetectAsync(@NonNull DetectStateCallback detectStateCallback) {
        AILog.d(TAG, "startDetectAsync " + this.mDetectName);
        addCallback(detectStateCallback);
        getExecutor().execute(new bk3(this, 1));
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public int stop() {
        checkMainThread();
        return stopInternal();
    }

    @Override // com.oplus.aiunit.core.base.AIDetector
    public void stopAsync() {
        getExecutor().execute(new wn4(this, 2));
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public void process(FramePackage framePackage) {
        ErrorCode errorCode = framePackage.getErrorCode();
        ErrorCode errorCode2 = ErrorCode.kErrorNone;
        if (errorCode != errorCode2) {
            AILog.e(TAG, "existing error occurred already," + framePackage.getErrorCode());
            return;
        }
        try {
            this.mProcessCancelling.set(0);
            int process = this.mServiceManager.process(framePackage, getName());
            if (process != errorCode2.value()) {
                if (framePackage.getParamInt(ParamsKt.PARAM_KEY_PROCESS_RETRY) == 1) {
                    AILog.i(TAG, "process retry and start because " + process);
                    int startDetectInternalWithConfig = startDetectInternalWithConfig(this.mInnerStateCallback);
                    if (startDetectInternalWithConfig != errorCode2.value()) {
                        framePackage.setErrorCode(ErrorCode.find(startDetectInternalWithConfig));
                        AILog.e(TAG, "process retry but start fail for " + startDetectInternalWithConfig);
                        return;
                    }
                    process = this.mServiceManager.process(framePackage, getName());
                } else {
                    framePackage.setErrorCode(ErrorCode.find(process));
                }
            }
            AILog.d(TAG, "process code = " + process);
        } catch (Throwable th) {
            AILog.e(TAG, "process remote failed. " + th);
            framePackage.setErrorCode(ErrorCode.kErrorRemoteDead);
        }
    }
}
