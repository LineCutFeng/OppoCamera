package com.oplus.tbluniformeditor.plugins.aieliminate.function;

import android.graphics.Bitmap;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.CompletionInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateOptions;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminatePath;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateState;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.PasserbyInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentState;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.EliminateAlgoHelper;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public class AIEliminateAlgoImpl implements IPluginFuncDelegate {
    private static final int DEFAULT_EXTRACT_FLAG = -1;
    private static final int MAX_COMPLETING_PROGRESS = 100;
    private static final float MINIMUM_STROKE_WIDTH = 1.0f;
    private static final String TAG = e93.d("AIEliminateAlgoImpl");
    private AIEliminateEngine mAIEliminateEngine;
    private final PluginContext mContext;
    private final AtomicBoolean mIsSegmentCancelled = new AtomicBoolean(false);
    private final AtomicBoolean mIsCompleteCancelled = new AtomicBoolean(false);
    private volatile boolean mHasInitialized = false;

    /* renamed from: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl$6  reason: invalid class name */
    /* loaded from: classes12.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState;
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState;

        static {
            int[] iArr = new int[EliminateState.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState = iArr;
            try {
                iArr[EliminateState.TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_PROCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_SERVICE_BUSY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_LOW_MEMORY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_HIGH_TEMPERATURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_OVERLOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_POWER_SAVE_MODEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_LOW_POWER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_REACH_DAY_LIMIT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.INITIAL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.LAYER_RECOGNIZE_START.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.LAYER_RECOGNIZED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.COMPLETING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.PRE_COMPLETE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[EliminateState.SUCCESS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            int[] iArr2 = new int[SegmentState.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState = iArr2;
            try {
                iArr2[SegmentState.TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_PROCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_SERVICE_BUSY.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_LOW_MEMORY.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_HIGH_TEMPERATURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_OVERLOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_POWER_SAVE_MODEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_LOW_POWER.ordinal()] = 10;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_REACH_DAY_LIMIT.ordinal()] = 11;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.INITIAL.ordinal()] = 13;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.SEGMENTING.ordinal()] = 14;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[SegmentState.SUCCESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused34) {
            }
        }
    }

    /* loaded from: classes12.dex */
    public interface CompleteResultListener {
        void onCompleteResult(int i, CompletionInfo completionInfo);
    }

    /* loaded from: classes12.dex */
    public interface SegmentResultListener {
        void onSegmentResult(int i, SegmentationInfo segmentationInfo);
    }

    public AIEliminateAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
        this.mAIEliminateEngine = new AIEliminateEngine(pluginContext.getContext());
    }

    private boolean checkEliminatePathError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, EliminatePath eliminatePath, boolean z, boolean z2) {
        if (z2) {
            cj0.c(TAG, "[checkEliminatePath] eliminateAllPasserby, needn't check");
            return false;
        }
        List<PointF> points = eliminatePath.getPoints();
        if (points == null) {
            cj0.f(TAG, "[checkEliminatePath] error, points is null", null);
            setExecuteResultInfo(iPluginArgumentsAccessor, 303);
            return true;
        }
        float strokeWidth = eliminatePath.getStrokeWidth();
        if (z) {
            if (points.isEmpty()) {
                cj0.f(TAG, "[checkEliminatePath] error, points size is invalid", null);
                setExecuteResultInfo(iPluginArgumentsAccessor, 303);
                return true;
            }
        } else if (points.size() < 2) {
            cj0.f(TAG, "[checkEliminatePath] error, points size is invalid", null);
            setExecuteResultInfo(iPluginArgumentsAccessor, 303);
            return true;
        }
        if (strokeWidth >= 1.0f) {
            return false;
        }
        cj0.f(TAG, "[checkEliminatePath] error, stroke width is invalid", null);
        setExecuteResultInfo(iPluginArgumentsAccessor, 303);
        return true;
    }

    private static boolean checkEliminateTypeError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, String str) {
        if (!iyl.a(str) && (str.equals(Constant.PARAM_VALUE_TYPE_CIRCLE) || str.equals(Constant.PARAM_VALUE_TYPE_MANUAL) || str.equals(Constant.PARAM_VALUE_TYPE_PASSERBY))) {
            return false;
        }
        cj0.f(TAG, "[checkEliminateType] error, eliminateType is invalid", null);
        setExecuteResultInfo(iPluginArgumentsAccessor, 303);
        return true;
    }

    private boolean checkPasserbyInfoError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, PasserbyInfo passerbyInfo) {
        if (passerbyInfo != null) {
            return false;
        }
        cj0.f(TAG, "[checkPasserbyInfo] error, passerbyInfo is invalid", null);
        setExecuteResultInfo(iPluginArgumentsAccessor, 303);
        return true;
    }

    private boolean checkRequesterError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, IExecuteRequester iExecuteRequester) {
        if (iExecuteRequester != null) {
            return false;
        }
        cj0.m(TAG, "[checkRequester], currentRequester is null", null);
        setExecuteResultInfo(iPluginArgumentsAccessor, Constant.CODE_EXECUTE_REQUESTER_NULL);
        return true;
    }

    private boolean checkSegmentationInfoError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SegmentationInfo segmentationInfo) {
        if (segmentationInfo != null && segmentationInfo.isSuccess()) {
            return false;
        }
        cj0.f(TAG, "[checkSegmentationInfo] segmentationInfo is invalid", null);
        setExecuteResultInfo(iPluginArgumentsAccessor, 303);
        return true;
    }

    private void completePhoto(@NonNull final CompleteResultListener completeResultListener, @NonNull final IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, String str, EliminateOptions eliminateOptions, int[] iArr, CountDownLatch countDownLatch) {
        if (this.mIsCompleteCancelled.get()) {
            String str2 = TAG;
            cj0.f(str2, "[completePhoto] before complete, is cancelled: " + this.mIsCompleteCancelled.get(), null);
            iArr[0] = 321;
            countDownLatch.countDown();
            return;
        }
        this.mAIEliminateEngine.createEliminateRequester(bitmap, str, eliminateOptions, new AIEliminateEngine.EliminateListener() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.5
            @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine.EliminateListener
            public void onEliminateStatusChange(EliminateStatus eliminateStatus) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constant.STORE_KEY_CURRENT_COMPLETE_REQUESTER, eliminateStatus.getRequester());
                AIEliminateAlgoImpl.this.dealCompleteResultByState(eliminateStatus, completeResultListener, iPluginArgumentsAccessor);
            }
        }).execute();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002e, code lost:
        com.oplus.aiunit.vision.cj0.c(com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG, "[completePhotoSync] request is cancelled, stopping wait");
        r9[0] = 321;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int completePhotoSync(@androidx.annotation.NonNull final com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r11, @androidx.annotation.NonNull final com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo r12, java.lang.String r13, com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateOptions r14) {
        /*
            r10 = this;
            java.util.concurrent.CountDownLatch r8 = new java.util.concurrent.CountDownLatch
            r0 = 1
            r8.<init>(r0)
            r0 = -1
            int[] r9 = new int[]{r0}
            com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl$4 r6 = new com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl$4
            r0 = r6
            r1 = r10
            r2 = r12
            r3 = r9
            r4 = r11
            r5 = r8
            r0.<init>(r2, r3, r4, r5)
            android.graphics.Bitmap r3 = r12.getInputBitmap()
            r0 = r10
            r1 = r6
            r2 = r11
            r4 = r13
            r5 = r14
            r6 = r9
            r7 = r8
            r0.completePhoto(r1, r2, r3, r4, r5, r6, r7)
        L_0x0024:
            r11 = 0
            r12 = 0
            java.util.concurrent.atomic.AtomicBoolean r13 = r10.mIsCompleteCancelled     // Catch: InterruptedException -> 0x0045
            boolean r13 = r13.get()     // Catch: InterruptedException -> 0x0045
            if (r13 == 0) goto L_0x003a
            java.lang.String r13 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG     // Catch: InterruptedException -> 0x0045
            java.lang.String r14 = "[completePhotoSync] request is cancelled, stopping wait"
            com.oplus.aiunit.vision.cj0.c(r13, r14)     // Catch: InterruptedException -> 0x0045
            r13 = 321(0x141, float:4.5E-43)
            r9[r12] = r13     // Catch: InterruptedException -> 0x0045
            goto L_0x004f
        L_0x003a:
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: InterruptedException -> 0x0045
            r0 = 100
            boolean r13 = r8.await(r0, r13)     // Catch: InterruptedException -> 0x0045
            if (r13 == 0) goto L_0x0024
            goto L_0x004f
        L_0x0045:
            r13 = move-exception
            java.lang.String r14 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r13 = r13.getMessage()
            com.oplus.aiunit.vision.cj0.f(r14, r13, r11)
        L_0x004f:
            r13 = r9[r12]
            if (r13 != 0) goto L_0x005b
            java.lang.String r11 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r13 = "[completePhotoSync] result is available, complete success"
            com.oplus.aiunit.vision.cj0.c(r11, r13)
            goto L_0x0062
        L_0x005b:
            java.lang.String r13 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r14 = "[completePhotoSync] complete fail"
            com.oplus.aiunit.vision.cj0.f(r13, r14, r11)
        L_0x0062:
            java.util.concurrent.atomic.AtomicBoolean r10 = r10.mIsCompleteCancelled
            r10.set(r12)
            r10 = r9[r12]
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.completePhotoSync(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo, java.lang.String, com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateOptions):int");
    }

    /* access modifiers changed from: private */
    public boolean copyBitmapByBuffer(Bitmap bitmap, Bitmap bitmap2) {
        int i;
        if (BitmapUtil.b(bitmap) || BitmapUtil.b(bitmap2)) {
            cj0.f(TAG, "[copyBitmapByBuffer] fail, src or dst bitmap is invalid.", null);
            return false;
        } else if (bitmap.getConfig() != bitmap2.getConfig()) {
            cj0.f(TAG, "[copyBitmapByBuffer] fail, src and dst bitmap config different", null);
            return false;
        } else {
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                i = 1;
            } else {
                i = 4;
            }
            try {
                ByteBuffer allocate = ByteBuffer.allocate(bitmap2.getWidth() * bitmap2.getHeight() * i);
                if (!BitmapUtil.b(bitmap) && !BitmapUtil.b(bitmap2)) {
                    bitmap.copyPixelsToBuffer(allocate);
                    allocate.position(0);
                    bitmap2.copyPixelsFromBuffer(allocate);
                    allocate.clear();
                    return true;
                }
                cj0.f(TAG, "[copyBitmapByBuffer] bitmap recycled before copy copyPixelsToBuffer", null);
                allocate.clear();
                return false;
            } catch (Exception | OutOfMemoryError e) {
                cj0.f(TAG, "[copyBitmapByBuffer] fail: " + e.getMessage(), null);
                return false;
            }
        }
    }

    /* access modifiers changed from: private */
    public void dealCompleteResultByState(@NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        switch (AnonymousClass6.$SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[eliminateStatus.getEliminateState().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                onEliminateError(eliminateStatus, completeResultListener);
                return;
            case 14:
                onEliminateInitial(iPluginArgumentsAccessor);
                return;
            case 15:
                onEliminateLayerRecognizeStart(iPluginArgumentsAccessor);
                return;
            case 16:
                onEliminateLayerRecognized(iPluginArgumentsAccessor, eliminateStatus, completeResultListener);
                return;
            case 17:
                onEliminateCompleting(iPluginArgumentsAccessor, eliminateStatus, completeResultListener);
                return;
            case 18:
                onEliminatePreComplete(iPluginArgumentsAccessor, eliminateStatus, completeResultListener);
                return;
            case 19:
                onEliminateSuccess(eliminateStatus, completeResultListener);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    public void dealSegmentResultByState(@NonNull SegmentStatus segmentStatus, @NonNull SegmentResultListener segmentResultListener, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        switch (AnonymousClass6.$SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[segmentStatus.getSegmentState().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                onSegmentError(segmentStatus, segmentResultListener);
                return;
            case 13:
                onSegmentInitial(iPluginArgumentsAccessor);
                return;
            case 14:
                onPhotoSegmenting(iPluginArgumentsAccessor, segmentStatus, segmentResultListener);
                return;
            case 15:
                onSegmentSuccess(segmentStatus, segmentResultListener);
                return;
            default:
                return;
        }
    }

    private int detectPasserby(@NonNull final IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull final SourceInfo sourceInfo, @NonNull SegmentationInfo segmentationInfo, int i) {
        final int[] iArr = {-1};
        if (segmentationInfo.isContentSensitive()) {
            cj0.m(TAG, "[detectPasserby] image is sensitive, don't detect", null);
            iArr[0] = 332;
            return Constant.CODE_CONTENT_NOT_SUPPORT;
        } else if (!segmentationInfo.isImageSizeSupport()) {
            cj0.m(TAG, "[detectPasserby] image size is not support", null);
            iArr[0] = 335;
            return Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE;
        } else {
            this.mAIEliminateEngine.detectPasserby(sourceInfo.getInputBitmap(), segmentationInfo, i, new AIEliminateEngine.PasserbyDetectListener() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.3
                @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine.PasserbyDetectListener
                public void invoke(PasserbyInfo passerbyInfo) {
                    if (passerbyInfo != null) {
                        EliminateAlgoHelper.setPasserbyLayerMapToPipeline(iPluginArgumentsAccessor, passerbyInfo);
                        EliminateAlgoHelper.setPasserbyInfoMapToPipeline(iPluginArgumentsAccessor, passerbyInfo);
                        if (passerbyInfo.isPasserbyExist()) {
                            cj0.c(AIEliminateAlgoImpl.TAG, "[detectPasserby] detect success, has passerby");
                            if (AIEliminateAlgoImpl.this.copyBitmapByBuffer(sourceInfo.getInputBitmap(), sourceInfo.getOutputBitmap())) {
                                iArr[0] = 0;
                            } else {
                                iArr[0] = 1;
                            }
                        } else {
                            cj0.m(AIEliminateAlgoImpl.TAG, "[detectPasserby] no passerby exist", null);
                            iArr[0] = 336;
                        }
                    } else {
                        cj0.f(AIEliminateAlgoImpl.TAG, "[detectPasserby] detect fail", null);
                        iArr[0] = 1;
                    }
                }
            });
            return iArr[0];
        }
    }

    private boolean executeCompleteCancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.m(TAG, "executeCompleteCancel", null);
        this.mIsCompleteCancelled.set(true);
        IExecuteRequester iExecuteRequester = (IExecuteRequester) iPluginArgumentsAccessor.getArg(Constant.STORE_KEY_CURRENT_COMPLETE_REQUESTER, null);
        if (!checkRequesterError(iPluginArgumentsAccessor, iExecuteRequester)) {
            iExecuteRequester.cancel();
        }
        return true;
    }

    private boolean executePasserbyDetect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo) {
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_LAYER_EXTRACT_SIZE, -1)).intValue();
        SegmentationInfo segmentationInfo = EliminateAlgoHelper.getSegmentationInfo(iPluginArgumentsAccessor);
        if (checkSegmentationInfoError(iPluginArgumentsAccessor, segmentationInfo)) {
            return false;
        }
        int detectPasserby = detectPasserby(iPluginArgumentsAccessor, sourceInfo, segmentationInfo, intValue);
        setExecuteResultInfo(iPluginArgumentsAccessor, detectPasserby);
        if (detectPasserby == 0) {
            return true;
        }
        return false;
    }

    private boolean executePhotoComplete(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_AI_ELIMINATE_TYPE, "");
        if (checkEliminateTypeError(iPluginArgumentsAccessor, str)) {
            return false;
        }
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_LAYER_EXTRACT_SIZE, -1)).intValue();
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_IS_INTERACTIVE_SEGMENT_SUPPORT, bool)).booleanValue();
        boolean booleanValue2 = ((Boolean) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_IS_ELIMINATE_ALL_PASSERBY, bool)).booleanValue();
        float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_AI_ELIMINATE_STROKE_WIDTH, Float.valueOf(0.0f))).floatValue();
        EliminatePath eliminatePath = new EliminatePath();
        eliminatePath.setPoints((List) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_AI_ELIMINATE_POINT, null));
        eliminatePath.setStrokeWidth(floatValue);
        PasserbyInfo passerbyInfo = EliminateAlgoHelper.getPasserbyInfo(iPluginArgumentsAccessor);
        if (str.equals(Constant.PARAM_VALUE_TYPE_PASSERBY)) {
            if (checkEliminatePathError(iPluginArgumentsAccessor, eliminatePath, true, booleanValue2) || checkPasserbyInfoError(iPluginArgumentsAccessor, passerbyInfo)) {
                return false;
            }
        } else if (checkEliminatePathError(iPluginArgumentsAccessor, eliminatePath, false, false)) {
            return false;
        }
        SegmentationInfo segmentationInfo = EliminateAlgoHelper.getSegmentationInfo(iPluginArgumentsAccessor);
        if (checkSegmentationInfoError(iPluginArgumentsAccessor, segmentationInfo)) {
            return false;
        }
        int completePhotoSync = completePhotoSync(iPluginArgumentsAccessor, sourceInfo, str, new EliminateOptions(segmentationInfo, null, eliminatePath, passerbyInfo, booleanValue2, booleanValue, intValue));
        setExecuteResultInfo(iPluginArgumentsAccessor, completePhotoSync);
        if (completePhotoSync == 0) {
            return true;
        }
        return false;
    }

    private boolean executePhotoSegment(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo) {
        int segmentPhotoSync = segmentPhotoSync(iPluginArgumentsAccessor, sourceInfo);
        setExecuteResultInfo(iPluginArgumentsAccessor, segmentPhotoSync);
        if (segmentPhotoSync == 0) {
            return true;
        }
        return false;
    }

    private boolean executeSegmentCancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.m(TAG, "executeSegmentCancel", null);
        this.mIsSegmentCancelled.set(true);
        IExecuteRequester iExecuteRequester = (IExecuteRequester) iPluginArgumentsAccessor.getArg(Constant.STORE_KEY_CURRENT_SEGMENT_REQUESTER, null);
        if (!checkRequesterError(iPluginArgumentsAccessor, iExecuteRequester)) {
            iExecuteRequester.cancel();
        }
        return true;
    }

    public static String getExecuteMessage(int i) {
        if (i == -1) {
            return "";
        }
        if (i == 0) {
            return "success";
        }
        if (i == 1) {
            return "fail";
        }
        if (i == 303) {
            return "invalid argument";
        }
        switch (i) {
            case Constant.CODE_EXECUTE_CANCELED:
                return Constant.MSG_EXECUTE_CANCELED;
            case Constant.CODE_EXECUTE_TIMEOUT:
                return Constant.MSG_EXECUTE_TIMEOUT;
            case Constant.CODE_PROCESS_ERROR:
                return Constant.MSG_PROCESS_ERROR;
            case Constant.CODE_SERVICE_BUSY:
                return Constant.MSG_SERVICE_BUSY;
            case Constant.CODE_NETWORK_UNAVAILABLE:
                return Constant.MSG_NETWORK_UNAVAILABLE;
            case Constant.CODE_LOW_MEMORY_ERROR:
                return Constant.MSG_LOW_MEMORY_ERROR;
            case Constant.CODE_HIGH_TEMPERATURE_ERROR:
                return Constant.MSG_HIGH_TEMPERATURE_ERROR;
            case Constant.CODE_OVERLOAD_ERROR:
                return Constant.MSG_OVERLOAD_ERROR;
            case Constant.CODE_POWER_SAVE_MODEL_ERROR:
                return Constant.MSG_POWER_SAVE_MODEL_ERROR;
            case 330:
                return Constant.MSG_LOW_POWER_ERROR;
            case Constant.CODE_REACH_DAY_LIMIT_ERROR:
                return Constant.MSG_REACH_DAY_LIMIT_ERROR;
            case Constant.CODE_CONTENT_NOT_SUPPORT:
                return Constant.MSG_CONTENT_NOT_SUPPORT;
            case Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID:
                return Constant.MSG_SEGMENT_SEGMENTING_PROGRESS_INVALID;
            case Constant.CODE_SEGMENT_RESULT_NULL:
                return Constant.MSG_SEGMENT_RESULT_NULL;
            case Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE:
                return Constant.MSG_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE;
            case 336:
                return Constant.MSG_NO_PASSERBY_DETECTED;
            case Constant.CODE_COMPLETE_SELECT_INCOMPLETE_PERSON:
                return Constant.MSG_COMPLETE_SELECT_INCOMPLETE_PERSON;
            case Constant.CODE_COMPLETE_RECOGNIZED_LAYER_NULL:
                return Constant.MSG_COMPLETE_RECOGNIZED_LAYER_NULL;
            case Constant.CODE_COMPLETE_COMPLETING_PROGRESS_INVALID:
                return Constant.MSG_COMPLETE_COMPLETING_PROGRESS_INVALID;
            case Constant.CODE_COMPLETE_PRE_COMPLETE_LAYER_NULL:
                return Constant.MSG_COMPLETE_PRE_COMPLETE_LAYER_NULL;
            case Constant.CODE_COMPLETE_RESULT_NULL:
                return Constant.MSG_COMPLETE_RESULT_NULL;
            case Constant.CODE_EXECUTE_REQUESTER_NULL:
                return Constant.MSG_EXECUTE_REQUESTER_NULL;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private void onEliminateCompleting(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener) {
        int completeProgress = eliminateStatus.getCompleteProgress();
        if (completeProgress <= 0 || completeProgress > 100) {
            completeResultListener.onCompleteResult(Constant.CODE_COMPLETE_COMPLETING_PROGRESS_INVALID, null);
        } else {
            iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_COMPLETING_PROGRESS, Integer.valueOf(eliminateStatus.getCompleteProgress()));
        }
    }

    private void onEliminateError(@NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener) {
        int i;
        switch (AnonymousClass6.$SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$EliminateState[eliminateStatus.getEliminateState().ordinal()]) {
            case 1:
                i = Constant.CODE_EXECUTE_TIMEOUT;
                break;
            case 2:
                i = Constant.CODE_EXECUTE_CANCELED;
                break;
            case 3:
                i = Constant.CODE_PROCESS_ERROR;
                break;
            case 4:
                i = Constant.CODE_SERVICE_BUSY;
                break;
            case 5:
                i = Constant.CODE_NETWORK_UNAVAILABLE;
                break;
            case 6:
                i = Constant.CODE_LOW_MEMORY_ERROR;
                break;
            case 7:
                i = Constant.CODE_HIGH_TEMPERATURE_ERROR;
                break;
            case 8:
                i = Constant.CODE_OVERLOAD_ERROR;
                break;
            case 9:
                i = Constant.CODE_POWER_SAVE_MODEL_ERROR;
                break;
            case 10:
                i = 330;
                break;
            case 11:
                i = Constant.CODE_REACH_DAY_LIMIT_ERROR;
                break;
            case 12:
                i = Constant.CODE_CONTENT_NOT_SUPPORT;
                break;
            case 13:
                i = Constant.CODE_COMPLETE_SELECT_INCOMPLETE_PERSON;
                break;
            default:
                i = -1;
                break;
        }
        completeResultListener.onCompleteResult(i, eliminateStatus.getResult());
    }

    private void onEliminateLayerRecognizeStart(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_RECOGNIZE_START, Constant.PARAM_VALUE_LAYER_RECOGNIZE_START);
    }

    private void onEliminateLayerRecognized(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener) {
        List<LayerInfo> layerInfoList = eliminateStatus.getLayerInfoList();
        if (layerInfoList == null) {
            completeResultListener.onCompleteResult(Constant.CODE_COMPLETE_RECOGNIZED_LAYER_NULL, null);
            return;
        }
        EliminateAlgoHelper.setRecognizedLayerMapToPipeline(iPluginArgumentsAccessor, layerInfoList);
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_RECOGNIZE_IS_LAYER_SELECTED, Boolean.valueOf(eliminateStatus.isLayerSelected()));
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_RECOGNIZE_FLAG_TYPE, eliminateStatus.getFlagType());
    }

    private void onEliminatePreComplete(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener) {
        CompletionInfo result = eliminateStatus.getResult();
        if (result == null) {
            completeResultListener.onCompleteResult(Constant.CODE_COMPLETE_RESULT_NULL, null);
            return;
        }
        List<LayerInfo> layerInfoList = eliminateStatus.getLayerInfoList();
        if (layerInfoList == null) {
            completeResultListener.onCompleteResult(Constant.CODE_COMPLETE_PRE_COMPLETE_LAYER_NULL, result);
        } else {
            EliminateAlgoHelper.setPreCompleteLayerMapToPipeline(iPluginArgumentsAccessor, layerInfoList);
        }
    }

    private void onEliminateSuccess(@NonNull EliminateStatus eliminateStatus, @NonNull CompleteResultListener completeResultListener) {
        CompletionInfo result = eliminateStatus.getResult();
        if (result == null) {
            completeResultListener.onCompleteResult(Constant.CODE_COMPLETE_RESULT_NULL, null);
        } else {
            completeResultListener.onCompleteResult(0, result);
        }
    }

    private void onPhotoSegmenting(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SegmentStatus segmentStatus, @NonNull SegmentResultListener segmentResultListener) {
        int progress = segmentStatus.getProgress();
        if (progress <= 0 || progress > 100) {
            segmentResultListener.onSegmentResult(Constant.CODE_COMPLETE_COMPLETING_PROGRESS_INVALID, null);
        } else {
            iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_SEGMENTING_PROGRESS, Integer.valueOf(segmentStatus.getProgress()));
        }
    }

    private void onSegmentError(@NonNull SegmentStatus segmentStatus, @NonNull SegmentResultListener segmentResultListener) {
        int i;
        switch (AnonymousClass6.$SwitchMap$com$oplus$tbluniformeditor$plugins$aieliminate$data$SegmentState[segmentStatus.getSegmentState().ordinal()]) {
            case 1:
                i = Constant.CODE_EXECUTE_TIMEOUT;
                break;
            case 2:
                i = Constant.CODE_EXECUTE_CANCELED;
                break;
            case 3:
                i = Constant.CODE_PROCESS_ERROR;
                break;
            case 4:
                i = Constant.CODE_SERVICE_BUSY;
                break;
            case 5:
                i = Constant.CODE_NETWORK_UNAVAILABLE;
                break;
            case 6:
                i = Constant.CODE_LOW_MEMORY_ERROR;
                break;
            case 7:
                i = Constant.CODE_HIGH_TEMPERATURE_ERROR;
                break;
            case 8:
                i = Constant.CODE_OVERLOAD_ERROR;
                break;
            case 9:
                i = Constant.CODE_POWER_SAVE_MODEL_ERROR;
                break;
            case 10:
                i = 330;
                break;
            case 11:
                i = Constant.CODE_REACH_DAY_LIMIT_ERROR;
                break;
            case 12:
                i = Constant.CODE_CONTENT_NOT_SUPPORT;
                break;
            default:
                i = -1;
                break;
        }
        segmentResultListener.onSegmentResult(i, segmentStatus.getSegmentationInfo());
    }

    private void onSegmentSuccess(@NonNull SegmentStatus segmentStatus, @NonNull SegmentResultListener segmentResultListener) {
        SegmentationInfo segmentationInfo = segmentStatus.getSegmentationInfo();
        if (segmentationInfo == null) {
            segmentResultListener.onSegmentResult(Constant.CODE_SEGMENT_RESULT_NULL, null);
        } else {
            segmentResultListener.onSegmentResult(0, segmentationInfo);
        }
    }

    private void segmentPhoto(@NonNull final SegmentResultListener segmentResultListener, @NonNull final IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, int[] iArr, CountDownLatch countDownLatch) {
        if (this.mIsSegmentCancelled.get()) {
            String str = TAG;
            cj0.f(str, "[segmentPhoto] before segment, is cancelled: " + this.mIsSegmentCancelled.get(), null);
            iArr[0] = 321;
            countDownLatch.countDown();
            return;
        }
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_IS_LOCAL_ANTI_SPAM_ENABLE, Boolean.FALSE)).booleanValue();
        this.mAIEliminateEngine.createSegmentRequester(bitmap, (String) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_CONTENT_ORC_TEXT, ""), booleanValue, new AIEliminateEngine.SegmentListener() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.2
            @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine.SegmentListener
            public void onSegmentStatusChange(SegmentStatus segmentStatus) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constant.STORE_KEY_CURRENT_SEGMENT_REQUESTER, segmentStatus.getRequester());
                AIEliminateAlgoImpl.this.dealSegmentResultByState(segmentStatus, segmentResultListener, iPluginArgumentsAccessor);
            }
        }).execute();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002b, code lost:
        com.oplus.aiunit.vision.cj0.c(com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG, "[segmentPhotoSync] request is cancelled, stopping wait");
        r7[0] = 321;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int segmentPhotoSync(@androidx.annotation.NonNull final com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r10, @androidx.annotation.NonNull final com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo r11) {
        /*
            r9 = this;
            java.util.concurrent.CountDownLatch r6 = new java.util.concurrent.CountDownLatch
            r0 = 1
            r6.<init>(r0)
            r0 = -1
            int[] r7 = new int[]{r0}
            com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl$1 r8 = new com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl$1
            r0 = r8
            r1 = r9
            r2 = r11
            r3 = r7
            r4 = r10
            r5 = r6
            r0.<init>(r2, r3, r4, r5)
            android.graphics.Bitmap r3 = r11.getInputBitmap()
            r0 = r9
            r1 = r8
            r2 = r10
            r4 = r7
            r0.segmentPhoto(r1, r2, r3, r4, r5)
        L_0x0021:
            r10 = 0
            r11 = 0
            java.util.concurrent.atomic.AtomicBoolean r0 = r9.mIsSegmentCancelled     // Catch: InterruptedException -> 0x0042
            boolean r0 = r0.get()     // Catch: InterruptedException -> 0x0042
            if (r0 == 0) goto L_0x0037
            java.lang.String r0 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG     // Catch: InterruptedException -> 0x0042
            java.lang.String r1 = "[segmentPhotoSync] request is cancelled, stopping wait"
            com.oplus.aiunit.vision.cj0.c(r0, r1)     // Catch: InterruptedException -> 0x0042
            r0 = 321(0x141, float:4.5E-43)
            r7[r11] = r0     // Catch: InterruptedException -> 0x0042
            goto L_0x004c
        L_0x0037:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: InterruptedException -> 0x0042
            r1 = 100
            boolean r0 = r6.await(r1, r0)     // Catch: InterruptedException -> 0x0042
            if (r0 == 0) goto L_0x0021
            goto L_0x004c
        L_0x0042:
            r0 = move-exception
            java.lang.String r1 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r0 = r0.getMessage()
            com.oplus.aiunit.vision.cj0.f(r1, r0, r10)
        L_0x004c:
            r0 = r7[r11]
            if (r0 != 0) goto L_0x0058
            java.lang.String r10 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r0 = "[segmentPhotoSync] result is available, segment success"
            com.oplus.aiunit.vision.cj0.c(r10, r0)
            goto L_0x005f
        L_0x0058:
            java.lang.String r0 = com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.TAG
            java.lang.String r1 = "[segmentPhotoSync] segment fail"
            com.oplus.aiunit.vision.cj0.f(r0, r1, r10)
        L_0x005f:
            java.util.concurrent.atomic.AtomicBoolean r9 = r9.mIsSegmentCancelled
            r9.set(r11)
            r9 = r7[r11]
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aieliminate.function.AIEliminateAlgoImpl.segmentPhotoSync(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo):int");
    }

    private static void setExecuteResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String executeMessage = getExecuteMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, executeMessage);
        if (i != 0 && i != 336) {
            String str = TAG;
            cj0.f(str, i + EventType.EventAssociationExtra.JOINT + executeMessage, null);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[cancel] ai_eliminate_plugin");
        if (EliminateAlgoHelper.checkCancelArgError(iPluginArgumentsAccessor)) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        str.getClass();
        if (str.equals(Constant.CMD_PHOTO_COMPLETE)) {
            return executeCompleteCancel(iPluginArgumentsAccessor);
        }
        if (!str.equals(Constant.CMD_PHOTO_SEGMENT)) {
            return false;
        }
        return executeSegmentCancel(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[execute] ai_eliminate_plugin");
        SourceInfo checkAndGetSourceFromPipeline = EliminateAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null || checkAndGetSourceFromPipeline.getInputBitmap() == null || checkAndGetSourceFromPipeline.getOutputBitmap() == null) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1516767288:
                if (str.equals(Constant.CMD_PASSERBY_DETECT)) {
                    c = 0;
                    break;
                }
                break;
            case 596774475:
                if (str.equals(Constant.CMD_PHOTO_COMPLETE)) {
                    c = 1;
                    break;
                }
                break;
            case 765384673:
                if (str.equals(Constant.CMD_PHOTO_SEGMENT)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return executePasserbyDetect(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
            case 1:
                return executePhotoComplete(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
            case 2:
                return executePhotoSegment(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
            default:
                return false;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in ai_eliminate_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] fail, accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = EliminateAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            EliminateAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in ai_eliminate_plugin");
        boolean argFromPipelineDuringGetOutputInfo = EliminateAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return EliminateAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[initialize] ai_eliminate_plugin mHasInitialized: " + this.mHasInitialized);
        if (!this.mHasInitialized) {
            this.mAIEliminateEngine.ensureInitialized();
            this.mHasInitialized = this.mAIEliminateEngine.isInitialized();
        }
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        AIEliminateEngine aIEliminateEngine = this.mAIEliminateEngine;
        if (aIEliminateEngine != null) {
            aIEliminateEngine.release();
            this.mAIEliminateEngine = null;
        }
    }

    private void onEliminateInitial(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
    }

    private void onSegmentInitial(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
    }
}
