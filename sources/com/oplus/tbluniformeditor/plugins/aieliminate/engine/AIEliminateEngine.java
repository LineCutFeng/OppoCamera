package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateOptions;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminatePath;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateRequesterParams;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.PasserbyInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class AIEliminateEngine {
    private static final int DEFAULT_MASK_SIZE = 512;
    private static final float MINIMUM_STROKE_WIDTH = 1.0f;
    private static final String TAG = e93.d("AIEliminateEngine");
    private final EliminateClientManager mClientManager;
    private final Context mContext;
    private final EffectParamsHelper mEffectParamsHelper;
    private boolean mIsInitialized;
    private float mScaleFactor = -1.0f;

    /* loaded from: classes12.dex */
    public interface EliminateListener {
        void onEliminateStatusChange(EliminateStatus eliminateStatus);
    }

    /* loaded from: classes12.dex */
    public interface PasserbyDetectListener {
        void invoke(PasserbyInfo passerbyInfo);
    }

    /* loaded from: classes12.dex */
    public interface SegmentListener {
        void onSegmentStatusChange(SegmentStatus segmentStatus);
    }

    public AIEliminateEngine(Context context) {
        this.mContext = context;
        EliminateClientManager eliminateClientManager = new EliminateClientManager(context);
        this.mClientManager = eliminateClientManager;
        this.mEffectParamsHelper = new EffectParamsHelper(eliminateClientManager);
    }

    private void initEliminateScaleFactor(Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        String str = TAG;
        cj0.c(str, "maskMinSize = 512, imageMinSize = " + min);
        if (min != 0) {
            this.mScaleFactor = ((float) 512) / ((float) min);
        }
        cj0.c(str, "EliminateScaleFactor = " + this.mScaleFactor);
    }

    private EliminatePath mapToEliminateArea(EliminateOptions eliminateOptions) {
        EliminatePath eliminatePath;
        if (eliminateOptions.isEliminateAllPasserby() || (eliminatePath = eliminateOptions.getEliminatePath()) == null) {
            return null;
        }
        EliminatePath eliminatePath2 = new EliminatePath();
        if (!eliminatePath.getPoints().isEmpty()) {
            for (PointF pointF : eliminatePath.getPoints()) {
                float f = pointF.x;
                float f2 = this.mScaleFactor;
                eliminatePath2.addPoint(new PointF(f * f2, pointF.y * f2));
            }
            eliminatePath2.setStrokeWidth(Math.max(eliminatePath.getStrokeWidth() * this.mScaleFactor, 1.0f));
        }
        return eliminatePath2;
    }

    private void parseLayerInfo(@NonNull Bitmap bitmap, @NonNull PasserbyInfo passerbyInfo, int i) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (LayerInfo layerInfo : passerbyInfo.getLayerInfoList()) {
            if (layerInfo.isPasserby()) {
                arrayList.add(layerInfo);
                arrayList2.add(Integer.valueOf(layerInfo.getId()));
            }
        }
        if (arrayList2.isEmpty()) {
            cj0.c(TAG, "[parseLayerInfo] passerbyLayerIds is empty");
            return;
        }
        String str = TAG;
        cj0.c(str, "[parseLayerInfo] splitAlpha8Layer for all passerbyLayers");
        List<Bitmap> splitAlpha8Layer = splitAlpha8Layer(passerbyInfo, arrayList2, true);
        if (splitAlpha8Layer == null) {
            cj0.f(str, "[parseLayerInfo] can't split layers", null);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < splitAlpha8Layer.size(); i2++) {
            LayerInfo extractSelectedLayer = this.mEffectParamsHelper.extractSelectedLayer(bitmap, splitAlpha8Layer.get(i2), true, i);
            if (extractSelectedLayer == null) {
                cj0.f(TAG, "[parseLayerInfo] extractSelectedLayer is null", null);
                return;
            }
            LayerInfo layerInfo2 = new LayerInfo();
            layerInfo2.setId(((Integer) arrayList2.get(i2)).intValue());
            layerInfo2.setMaskBitmap(extractSelectedLayer.getMaskBitmap());
            layerInfo2.setContentBitmap(extractSelectedLayer.getContentBitmap());
            layerInfo2.setPoints(extractSelectedLayer.getPoints());
            layerInfo2.setMaskRect(extractSelectedLayer.getMaskRect());
            layerInfo2.setPasserby(((LayerInfo) arrayList.get(i2)).isPasserby());
            layerInfo2.setEliminated(((LayerInfo) arrayList.get(i2)).isEliminated());
            arrayList3.add(layerInfo2);
        }
        String str2 = TAG;
        cj0.c(str2, "[parseLayerInfo] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        passerbyInfo.setLayerInfoList(arrayList3);
    }

    private List<Bitmap> splitAlpha8Layer(PasserbyInfo passerbyInfo, List<Integer> list, boolean z) {
        return EliminateMaskFilter.splitAlpha8Layer(passerbyInfo.getSegmentResult().getMaskArray(), passerbyInfo.getSegmentResult().getMask().getWidth(), passerbyInfo.getSegmentResult().getMask().getHeight(), list, z);
    }

    public IExecuteRequester createEliminateRequester(Bitmap bitmap, String str, EliminateOptions eliminateOptions, EliminateListener eliminateListener) {
        initEliminateScaleFactor(bitmap);
        EliminateRequesterParams eliminateRequesterParams = new EliminateRequesterParams(bitmap, mapToEliminateArea(eliminateOptions), eliminateOptions.getSegmentationInfo(), eliminateOptions.getTextBitmap(), eliminateOptions.getPasserbyInfo(), eliminateOptions.isEliminateAllPasserby(), eliminateOptions.isInteractiveSegmentationSupport(), eliminateOptions.getExtractSize());
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -604954694:
                if (str.equals(Constant.PARAM_VALUE_TYPE_PASSERBY)) {
                    c = 0;
                    break;
                }
                break;
            case 689282165:
                if (str.equals(Constant.PARAM_VALUE_TYPE_CIRCLE)) {
                    c = 1;
                    break;
                }
                break;
            case 968083307:
                if (str.equals(Constant.PARAM_VALUE_TYPE_MANUAL)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new PasserbyEliminateRequester(this.mClientManager, eliminateRequesterParams, eliminateListener);
            case 1:
                return new CircleEliminateRequester(this.mClientManager, eliminateRequesterParams, eliminateListener);
            case 2:
                return new ManualEliminateRequester(this.mClientManager, eliminateRequesterParams, eliminateListener);
            default:
                return null;
        }
    }

    public IExecuteRequester createSegmentRequester(Bitmap bitmap, String str, boolean z, SegmentListener segmentListener) {
        return new SegmentRequester(this.mClientManager.getSegmentationClient(), segmentListener, bitmap, str, z);
    }

    public void detectPasserby(@NonNull Bitmap bitmap, @NonNull SegmentationInfo segmentationInfo, int i, PasserbyDetectListener passerbyDetectListener) {
        SegmentResult segmentResult = segmentationInfo.getSegmentResult();
        if (segmentResult == null) {
            cj0.f(TAG, "[detectPasserby] segmentResult is null, unnecessary to detect", null);
            passerbyDetectListener.invoke(null);
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        SegmentData labels = segmentResult.getMaskMetadata().getLabels();
        if (labels == null) {
            cj0.f(TAG, "[detectPasserby] segmentData is null, can't detect", null);
            passerbyDetectListener.invoke(null);
            return;
        }
        PasserbyInfo detect = this.mClientManager.getPasserbyDetectClient().detect(bitmap, segmentResult.getMask(), labels);
        if (detect == null) {
            cj0.m(TAG, "[detectPasserby] originPasserbyInfo is null, no passerby detected", null);
            passerbyDetectListener.invoke(new PasserbyInfo());
            return;
        }
        parseLayerInfo(bitmap, detect, i);
        String str = TAG;
        cj0.c(str, "[detectPasserby] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        passerbyDetectListener.invoke(detect);
    }

    public void ensureInitialized() {
        if (!this.mIsInitialized) {
            init();
        }
    }

    public void init() {
        boolean z;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.mContext;
            if (cj0.i() >= 40) {
                z = true;
            } else {
                z = false;
            }
            AILog.init(context, z);
            this.mClientManager.init();
            this.mIsInitialized = true;
            cj0.c(TAG, "[init] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[init] error, "), TAG, null);
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void release() {
        if (this.mIsInitialized) {
            try {
                this.mClientManager.release();
                this.mIsInitialized = false;
            } catch (Exception e) {
                yge.b(e, new StringBuilder("[release] error, "), TAG, null);
            }
        }
    }
}
