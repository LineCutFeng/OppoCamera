package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.eraser.client.PasserbyRecognitionClient;
import com.oplus.aiunit.eraser.data.PasserbyRecognitionResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.PasserbyInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationMetadata;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class AIPasserbyDetectClient {
    private static final String PASSERBY_TAG = "passerby";
    private static final String TAG = e93.d("AIPasserbyDetectClient");
    private final PasserbyRecognitionClient mClient;

    public AIPasserbyDetectClient(Context context) {
        this.mClient = new PasserbyRecognitionClient(context);
    }

    private SegmentResult parsePasserbyResult(@NonNull PasserbyRecognitionResult passerbyRecognitionResult) {
        boolean z;
        String str;
        Bitmap bitmap = passerbyRecognitionResult.getBitmap();
        if (bitmap == null) {
            cj0.f(TAG, "[parsePasserbyResult] error, mask is null", null);
            return null;
        }
        int[] passerById = passerbyRecognitionResult.getPasserById();
        if (passerById == null) {
            cj0.f(TAG, "[parsePasserbyResult] error, passerById is null", null);
            return null;
        }
        int[] passerByInfo = passerbyRecognitionResult.getPasserByInfo();
        if (passerByInfo == null) {
            cj0.f(TAG, "[parsePasserbyResult] error, passerbyInfo is null", null);
            return null;
        } else if (passerById.length == 0 || passerById.length != passerByInfo.length) {
            cj0.f(TAG, "[parsePasserbyResult] error, layers size is invalid: " + passerById.length + ", infoSize: " + passerByInfo.length, null);
            return null;
        } else {
            int asInt = Arrays.stream(passerById).max().getAsInt();
            byte[] convertMaskToByteArray = EliminateMaskHelper.convertMaskToByteArray(bitmap);
            int[] parseLayerArea = EliminateMaskHelper.parseLayerArea(convertMaskToByteArray, asInt + 1);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < passerById.length; i++) {
                if (passerByInfo[i] == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = PASSERBY_TAG;
                } else {
                    str = "";
                }
                int i2 = passerById[i];
                arrayList.add(new SegmentationLayer(parseLayerArea[i2], i2, str));
            }
            return new SegmentResult(bitmap, convertMaskToByteArray, new SegmentationMetadata(arrayList, null));
        }
    }

    public PasserbyInfo detect(Bitmap bitmap, Bitmap bitmap2, SegmentData segmentData) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            PasserbyRecognitionResult processStage = this.mClient.processStage(bitmap, bitmap2, segmentData);
            if (processStage == null) {
                cj0.f(TAG, "[detect] error, result is null", null);
                return null;
            }
            SegmentResult parsePasserbyResult = parsePasserbyResult(processStage);
            String str = TAG;
            cj0.c(str, "[detect] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            if (parsePasserbyResult == null) {
                cj0.f(str, "[detect] error, parsedPasserbyResult is null", null);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (SegmentationLayer segmentationLayer : parsePasserbyResult.getMaskMetadata().getLayers()) {
                LayerInfo layerInfo = new LayerInfo();
                layerInfo.setId(segmentationLayer.getMaskFlag());
                layerInfo.setPasserby(segmentationLayer.isPasserby());
                arrayList.add(layerInfo);
            }
            return new PasserbyInfo(parsePasserbyResult, arrayList);
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[detect] error, "), TAG, null);
            return null;
        }
    }

    public void release() {
        this.mClient.stopAndClear();
    }
}
