package com.oplus.faceapi;

import android.util.Log;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ynb;
import com.oplus.faceapi.model.IFaceFeatureInfo;
import com.oplus.facedetectionapi.model.ResultCode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class FaceClusterProxy extends FaceHandleBase {
    private static final boolean DEBUG = false;
    private static final String TAG = "FaceClusterProxy";
    private static FaceClusterProxy sFaceClusterProxy;
    private FaceVerify mFaceVerify;
    private int mDefalutMaxClusterFaceSize = 10000;
    private int mMinSampleCount = 20;
    private int mMaxSampleCount = 100;
    private ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> mGroupResults = null;
    private float verifyThreshold = 0.9f;

    private FaceClusterProxy(String str) {
        init(str);
    }

    private ConcurrentHashMap<Integer, List<Integer>> cloneHashMapData(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap) {
        ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap2 = new ConcurrentHashMap<>();
        for (Integer num : concurrentHashMap.keySet()) {
            concurrentHashMap2.put(num, (List) ((ArrayList) concurrentHashMap.get(num)).clone());
        }
        return concurrentHashMap2;
    }

    private int faceClusterSample(List<IFaceFeatureInfo> list, int[] iArr) {
        int i;
        List<IFaceFeatureInfo> list2 = list;
        int i2 = this.mDefalutMaxClusterFaceSize;
        int size = list.size();
        Log.d(TAG, "FaceCluster featureSize:" + size);
        ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap = new ConcurrentHashMap<>();
        ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap2 = new ConcurrentHashMap<>();
        this.mGroupResults = new ConcurrentHashMap<>();
        int i3 = 0;
        ConcurrentHashMap concurrentHashMap3 = null;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = new ArrayList();
            if (i3 != 0) {
                concurrentHashMap3 = new ConcurrentHashMap();
                for (Integer num : concurrentHashMap.keySet()) {
                    for (int i5 = 0; i5 < concurrentHashMap.get(num).size(); i5++) {
                        arrayList.add(list2.get(concurrentHashMap.get(num).get(i5).intValue()));
                        if (num.intValue() == 0) {
                            concurrentHashMap3.put(concurrentHashMap.get(num).get(i5), Integer.valueOf(arrayList.size() - 1));
                        }
                    }
                }
            }
            for (int i6 = i3; i6 < i2; i6++) {
                arrayList.add(list2.get(i6));
            }
            int size2 = arrayList.size();
            int[] iArr2 = new int[size2];
            Iterator<Integer> it = concurrentHashMap.keySet().iterator();
            int i7 = 0;
            while (it.hasNext()) {
                Integer next = it.next();
                int i8 = 0;
                while (i8 < concurrentHashMap.get(next).size()) {
                    iArr2[i7] = next.intValue();
                    i7++;
                    i8++;
                    it = it;
                }
                it = it;
            }
            for (int i9 = i3; i9 < i2; i9++) {
                iArr2[i7] = iArr[i9];
                i7++;
            }
            System.currentTimeMillis();
            int faceCluste = faceCluste(arrayList, iArr2);
            if (faceCluste != ResultCode.OK.getValue()) {
                Log.e(TAG, "faceClusterSample process fail code :" + faceCluste);
                return faceCluste;
            }
            float[] fArr = new float[size2];
            getBaseClusterQualityScore(fArr);
            if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                if (concurrentHashMap2.containsKey(1)) {
                    concurrentHashMap2.remove(1);
                }
                for (Integer num2 : concurrentHashMap3.keySet()) {
                    int intValue = num2.intValue();
                    iArr[intValue] = iArr2[((Integer) concurrentHashMap3.get(Integer.valueOf(intValue))).intValue()];
                    if (concurrentHashMap2.containsKey(Integer.valueOf(iArr2[((Integer) concurrentHashMap3.get(Integer.valueOf(intValue))).intValue()]))) {
                        concurrentHashMap2.get(Integer.valueOf(iArr2[((Integer) concurrentHashMap3.get(Integer.valueOf(intValue))).intValue()])).add(Integer.valueOf(intValue));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(intValue));
                        concurrentHashMap2.put(Integer.valueOf(iArr2[((Integer) concurrentHashMap3.get(Integer.valueOf(intValue))).intValue()]), arrayList2);
                    }
                }
                concurrentHashMap3.clear();
                concurrentHashMap3 = null;
            }
            int hashMapDataSize = getHashMapDataSize(concurrentHashMap);
            int i10 = i3;
            while (i10 < i2) {
                iArr[i10] = iArr2[hashMapDataSize];
                ConcurrentHashMap<Integer, Float> concurrentHashMap4 = new ConcurrentHashMap<>();
                concurrentHashMap4.put(Integer.valueOf(iArr[i10]), Float.valueOf(fArr[hashMapDataSize]));
                this.mGroupResults.put(Integer.valueOf(i10), concurrentHashMap4);
                hashMapDataSize++;
                new ArrayList();
                if (concurrentHashMap2.containsKey(Integer.valueOf(iArr[i10]))) {
                    concurrentHashMap2.get(Integer.valueOf(iArr[i10])).add(Integer.valueOf(i10));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Integer.valueOf(i10));
                    concurrentHashMap2.put(Integer.valueOf(iArr[i10]), arrayList3);
                }
                i10++;
                fArr = fArr;
            }
            if (size == i2) {
                concurrentHashMap.clear();
                concurrentHashMap2.clear();
                Log.d(TAG, "FaceCluster end");
                return faceCluste;
            }
            i4 += i2 - i3;
            int i11 = size - i4;
            concurrentHashMap = getClusterSampleMethod(concurrentHashMap2, i11);
            int increClusterLength = getIncreClusterLength(concurrentHashMap);
            if (increClusterLength <= 0) {
                Log.d(TAG, "runCompareFeatureMode");
                int runCompareFeatureMode = runCompareFeatureMode(list, iArr);
                concurrentHashMap.clear();
                concurrentHashMap2.clear();
                return runCompareFeatureMode;
            }
            if (increClusterLength >= i11) {
                i = i11 + i2;
            } else {
                i = increClusterLength + i2;
            }
            i3 = i2;
            i2 = i;
            list2 = list;
        }
    }

    private float getBestSampleRate(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap, int i) {
        int i2;
        int i3;
        int i4;
        int hashMapDataSize = getHashMapDataSize(concurrentHashMap);
        float f = 0.8f;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i2 = 0;
            for (Integer num : concurrentHashMap.keySet()) {
                List<Integer> list = concurrentHashMap.get(num);
                if (num.intValue() != 0 && num.intValue() != 2) {
                    float f2 = 1.0f - f;
                    if (Math.round(((float) list.size()) * f2) == list.size()) {
                        i4 = 1;
                    } else {
                        i4 = Math.round(((float) list.size()) * f2);
                    }
                    i2 += i4;
                } else if (num.intValue() == 2) {
                    i5 = list.size();
                } else if (num.intValue() == 0) {
                    i6 = list.size();
                }
            }
            i3 = this.mDefalutMaxClusterFaceSize - ((hashMapDataSize - i2) - i5);
            float f3 = 0.1f;
            if (i3 <= 0 && f > 0.1f) {
                float f4 = f - 0.2f;
                if (f4 != 0.0f) {
                    f3 = f4;
                }
                f = getFormatValue(f3);
            } else if (i3 <= 0 && f == 0.1f) {
                f = 0.0f;
                break;
            } else if (i3 > 0) {
                break;
            }
        }
        StringBuilder a2 = bl2.a("getBestClusterSampleMothodIndex hadGroupSize:", hashMapDataSize, " overSampleCount:", i2, " unGroupSize:");
        u61.b(a2, i, " group2Size:", i5, " group0Size:");
        a2.append(i6);
        a2.append(" rate:");
        a2.append(f);
        a2.append(" sampleCdt1:");
        a2.append(i3);
        a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        Log.d(TAG, a2.toString());
        return f;
    }

    private ConcurrentHashMap<Integer, List<Integer>> getClusterSampleMethod(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap, int i) {
        ConcurrentHashMap<Integer, List<Integer>> resetGroupId = resetGroupId(cloneHashMapData(concurrentHashMap));
        float bestSampleRate = getBestSampleRate(resetGroupId, i);
        if (bestSampleRate != 0.0f) {
            useCommonClusterSample(resetGroupId, bestSampleRate);
        } else {
            useExtremeClusterSample(resetGroupId, 2);
        }
        return resetGroupId;
    }

    private float getFormatValue(float f) {
        return Float.valueOf(new DecimalFormat("##0.0").format((double) f)).floatValue();
    }

    private int getHashMapDataSize(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap) {
        int i = 0;
        for (Integer num : concurrentHashMap.keySet()) {
            i += concurrentHashMap.get(num).size();
        }
        return i;
    }

    private int getIncreClusterLength(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap) {
        int hashMapDataSize = getHashMapDataSize(concurrentHashMap);
        int i = this.mDefalutMaxClusterFaceSize - hashMapDataSize;
        StringBuilder sb = new StringBuilder("FaceCluster mDefalutMaxClusterFace:");
        u61.b(sb, this.mDefalutMaxClusterFaceSize, " size:", hashMapDataSize, " incre size:");
        ci5.a(sb, i, TAG);
        return i;
    }

    public static FaceClusterProxy getInstance(String str) {
        if (sFaceClusterProxy == null) {
            sFaceClusterProxy = new FaceClusterProxy(str);
        }
        return sFaceClusterProxy;
    }

    private void init(String str) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateCluster(str);
        Log.v(TAG, "FaceCreateCluster handle:" + this.mCvFaceHandle);
    }

    private boolean isNeedToCluster(int[] iArr) {
        for (int i : iArr) {
            if (i == 0) {
                return true;
            }
        }
        return false;
    }

    private void printInfo(ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap) {
        for (Integer num : concurrentHashMap.keySet()) {
            for (Integer num2 : concurrentHashMap.get(num).keySet()) {
                Log.d(TAG, "printInfo groupInfo.get(key:" + num + "+).get(key2:" + num2 + ")" + concurrentHashMap.get(num).get(num2));
            }
        }
    }

    private void removeFeatures(Iterator<Integer> it, int i) {
        int i2 = 0;
        while (it.hasNext()) {
            it.next();
            if (i2 >= i) {
                it.remove();
            }
            i2++;
        }
    }

    private ConcurrentHashMap<Integer, List<Integer>> resetGroupId(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap) {
        Iterator<Integer> it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            List<Integer> list = concurrentHashMap.get(next);
            if (next.intValue() == 1) {
                Log.d(TAG, "resetGroupId key=1 size:" + list.size());
                if (concurrentHashMap.containsKey(0)) {
                    concurrentHashMap.get(0).addAll(list);
                } else {
                    concurrentHashMap.put(0, list);
                }
                it.remove();
            }
        }
        return concurrentHashMap;
    }

    private ConcurrentHashMap<Integer, List<ConcurrentHashMap<Integer, Float>>> resetGroupInfo() {
        ConcurrentHashMap<Integer, List<ConcurrentHashMap<Integer, Float>>> concurrentHashMap = new ConcurrentHashMap<>();
        for (int i = 0; i < this.mGroupResults.size(); i++) {
            ConcurrentHashMap<Integer, Float> concurrentHashMap2 = this.mGroupResults.get(Integer.valueOf(i));
            if (this.mGroupResults.get(Integer.valueOf(i)) != null && this.mGroupResults.get(Integer.valueOf(i)).size() > 0) {
                for (Integer num : concurrentHashMap2.keySet()) {
                    ConcurrentHashMap<Integer, Float> concurrentHashMap3 = new ConcurrentHashMap<>();
                    concurrentHashMap3.put(Integer.valueOf(i), concurrentHashMap2.get(num));
                    if (concurrentHashMap.containsKey(num)) {
                        concurrentHashMap.get(num).add(concurrentHashMap3);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(concurrentHashMap3);
                        concurrentHashMap.put(num, arrayList);
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    private int runCompareFeatureMode(List<IFaceFeatureInfo> list, int[] iArr) {
        int i;
        if (this.mFaceVerify == null) {
            Log.e(TAG, "FaceClusterProxy FaceVerify is null");
            return -1;
        }
        int i2 = -1;
        for (int i3 : iArr) {
            if (i2 <= i3) {
                i2 = i3;
            }
        }
        float[] fArr = null;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == 0) {
                float f = 0.0f;
                int i5 = 0;
                int i6 = -1;
                while (true) {
                    if (i5 >= iArr.length) {
                        break;
                    }
                    if (!(i4 == i5 || (i = iArr[i5]) == 0 || i == 2)) {
                        float[] fArr2 = new float[2];
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(list.get(i4));
                        arrayList.add(list.get(i5));
                        faceCluste(arrayList, new int[2]);
                        getBaseClusterQualityScore(fArr2);
                        if (fArr2[0] < 0.2f) {
                            iArr[i4] = 2;
                            ConcurrentHashMap<Integer, Float> concurrentHashMap = new ConcurrentHashMap<>();
                            concurrentHashMap.put(Integer.valueOf(iArr[i4]), Float.valueOf(fArr2[0]));
                            this.mGroupResults.put(Integer.valueOf(i4), concurrentHashMap);
                            Log.i(TAG, "runCompareFeatureMode low quality face，index:" + i4 + ",group id set 2");
                            fArr = fArr2;
                            break;
                        }
                        FaceVerify faceVerify = this.mFaceVerify;
                        if (faceVerify == null) {
                            Log.e(TAG, "runCompareFeatureMode mFaceVerify == null");
                            return -1;
                        }
                        float compareFeature = faceVerify.compareFeature(list.get(i4).getFeature(), list.get(i5).getFeature());
                        if (compareFeature >= f) {
                            f = compareFeature;
                            i6 = i5;
                        }
                        fArr = fArr2;
                    }
                    i5++;
                }
                if (f >= this.verifyThreshold) {
                    int i7 = iArr[i6];
                    if (i7 == 1) {
                        i2++;
                        iArr[i4] = i2;
                        iArr[i6] = i2;
                    } else {
                        iArr[i4] = i7;
                    }
                } else {
                    iArr[i4] = 1;
                }
                ConcurrentHashMap<Integer, Float> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(Integer.valueOf(iArr[i4]), Float.valueOf(fArr[0]));
                this.mGroupResults.put(Integer.valueOf(i4), concurrentHashMap2);
            }
        }
        return 0;
    }

    private List<ConcurrentHashMap<Integer, Float>> sortResult(List<ConcurrentHashMap<Integer, Float>> list) {
        Collections.sort(list, new Comparator<ConcurrentHashMap<Integer, Float>>() { // from class: com.oplus.faceapi.FaceClusterProxy.1
            public int compare(ConcurrentHashMap<Integer, Float> concurrentHashMap, ConcurrentHashMap<Integer, Float> concurrentHashMap2) {
                Iterator<Integer> it = concurrentHashMap.keySet().iterator();
                float f = 0.0f;
                float f2 = 0.0f;
                while (it.hasNext()) {
                    f2 = concurrentHashMap.get(it.next()).floatValue();
                }
                Iterator<Integer> it2 = concurrentHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    f = concurrentHashMap2.get(it2.next()).floatValue();
                }
                if (f2 == f) {
                    return 0;
                }
                return f2 < f ? 1 : -1;
            }
        });
        return list;
    }

    private List<ConcurrentHashMap<Integer, Float>> sortResultByDown(List<ConcurrentHashMap<Integer, Float>> list) {
        Collections.sort(list, new Comparator<ConcurrentHashMap<Integer, Float>>() { // from class: com.oplus.faceapi.FaceClusterProxy.2
            public int compare(ConcurrentHashMap<Integer, Float> concurrentHashMap, ConcurrentHashMap<Integer, Float> concurrentHashMap2) {
                Iterator<Integer> it = concurrentHashMap.keySet().iterator();
                float f = 0.0f;
                float f2 = 0.0f;
                while (it.hasNext()) {
                    f2 = concurrentHashMap.get(it.next()).floatValue();
                }
                Iterator<Integer> it2 = concurrentHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    f = concurrentHashMap2.get(it2.next()).floatValue();
                }
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                if (i == 0) {
                    return 0;
                }
                return i > 0 ? 1 : -1;
            }
        });
        return list;
    }

    private void useCommonClusterSample(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap, float f) {
        Iterator<Integer> it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() != 0) {
                if (next.intValue() == 2) {
                    it.remove();
                } else {
                    List<Integer> list = concurrentHashMap.get(next);
                    Iterator<Integer> it2 = list.iterator();
                    int round = Math.round(((float) list.size()) * f);
                    if (round == 0) {
                        round = 1;
                    }
                    removeFeatures(it2, round);
                }
            }
        }
    }

    private void useExtremeClusterSample(ConcurrentHashMap<Integer, List<Integer>> concurrentHashMap, int i) {
        Iterator<Integer> it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() != 0) {
                if (next.intValue() == 2) {
                    it.remove();
                } else {
                    List<Integer> list = concurrentHashMap.get(next);
                    Iterator<Integer> it2 = list.iterator();
                    if (list.size() > i) {
                        removeFeatures(it2, i);
                    }
                }
            }
        }
    }

    public int faceCluste(List<IFaceFeatureInfo> list, int[] iArr) {
        if (iArr == null || list == null || iArr.length != list.size() || list.size() <= 0) {
            Log.e(TAG, "group  Illegal param !!!");
            return -1;
        }
        int size = list.size();
        byte[][] bArr = new byte[size];
        for (int i = 0; i < size; i++) {
            bArr[i] = list.get(i).getFeature();
        }
        FaceLibrary.cvFaceCluster(this.mCvFaceHandle, bArr, iArr, this.mResultCode);
        return this.mResultCode[0];
    }

    public int faceClusterEx(List<IFaceFeatureInfo> list, int[] iArr) {
        if (iArr == null || list == null || iArr.length != list.size()) {
            Log.e(TAG, "group  Illegal param !!!");
            return -1;
        } else if (list.size() <= this.mDefalutMaxClusterFaceSize) {
            ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap = this.mGroupResults;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                this.mGroupResults = null;
            }
            return faceCluste(list, iArr);
        } else {
            Log.d(TAG, "run faceClusterSample count:" + list.size());
            return faceClusterSample(list, iArr);
        }
    }

    public void getBaseClusterQualityScore(float[] fArr) {
        FaceLibrary.getClusterQualityScore(this.mCvFaceHandle, fArr, this.mResultCode);
        checkResultCode();
    }

    public int getBestCover(int i) {
        return getBestCover(i, 1)[0];
    }

    public void getClusterQualityScore(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            Log.e(TAG, "FaceCluster getClusterQualityScore quality_scores array is invail");
            return;
        }
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap = this.mGroupResults;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            FaceLibrary.getClusterQualityScore(this.mCvFaceHandle, fArr, this.mResultCode);
            checkResultCode();
            return;
        }
        for (int i = 0; i < this.mGroupResults.size(); i++) {
            if (this.mGroupResults.get(Integer.valueOf(i)) != null && this.mGroupResults.size() > 0) {
                for (Integer num : this.mGroupResults.get(Integer.valueOf(i)).keySet()) {
                    fArr[i] = this.mGroupResults.get(Integer.valueOf(i)).get(num).floatValue();
                }
            }
        }
    }

    public int[] getNoneRepresentative(int i, int i2) {
        if (i2 <= 0 || i <= 0) {
            Log.e(TAG, "getBestCover  Illegal param !!! clusterId:" + i + " top:" + i2);
            return null;
        }
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = -1;
        }
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap = this.mGroupResults;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            FaceLibrary.getNoneRepresentative(this.mCvFaceHandle, i, i2, iArr, this.mResultCode);
            if (this.mResultCode[0] != 0) {
                ynb.a(new StringBuilder("getBestCover result code : "), this.mResultCode[0], TAG);
            }
        } else {
            ConcurrentHashMap<Integer, List<ConcurrentHashMap<Integer, Float>>> resetGroupInfo = resetGroupInfo();
            if (!resetGroupInfo.containsKey(Integer.valueOf(i))) {
                Log.e(TAG, "FaceCluserProxy getBestCover clusterId:" + i + " is not exist");
                return iArr;
            }
            List<ConcurrentHashMap<Integer, Float>> list = resetGroupInfo.get(Integer.valueOf(i));
            if (list.size() < i2) {
                Log.w(TAG, "getBestCover The top parm is error,actually the max size is:" + list.size() + ",reset size");
                int[] iArr2 = new int[list.size()];
                for (int i4 = 0; i4 < list.size(); i4++) {
                    iArr2[i4] = -1;
                }
                iArr = iArr2;
            }
            List<ConcurrentHashMap<Integer, Float>> sortResultByDown = sortResultByDown(list);
            for (int i5 = 0; i5 < sortResultByDown.size(); i5++) {
                if (i5 < i2) {
                    for (Integer num : sortResultByDown.get(i5).keySet()) {
                        iArr[i5] = num.intValue();
                    }
                }
            }
        }
        return iArr;
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        FaceLibrary.cvFaceDestroyCluster(this.mCvFaceHandle);
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap = this.mGroupResults;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            this.mGroupResults = null;
        }
        sFaceClusterProxy = null;
    }

    public void setClusterAffinityThreshold(float f) {
        FaceLibrary.setClusterAffinityThreshold(this.mCvFaceHandle, f, this.mResultCode);
        checkResultCode();
    }

    public void setClusterGoodPicThreshold(float f) {
        FaceLibrary.setClusterGoodPicThreshold(this.mCvFaceHandle, f, this.mResultCode);
        checkResultCode();
    }

    public void setClusterPasserByThreshold(int i) {
        FaceLibrary.setClusterPasserByThreshold(this.mCvFaceHandle, i, this.mResultCode);
        checkResultCode();
    }

    public void setClusterQualityThreshold(float f) {
        FaceLibrary.setClusterQualityThreshold(this.mCvFaceHandle, f, this.mResultCode);
        checkResultCode();
    }

    public void setCompareThreshold(float f) {
        this.verifyThreshold = f;
    }

    public void setFaceClusterParameter(int i, int i2, int i3) {
        this.mDefalutMaxClusterFaceSize = i;
        this.mMinSampleCount = i2;
        this.mMaxSampleCount = i3;
        StringBuilder sb = new StringBuilder("mDefalutMaxClusterFace:");
        sb.append(this.mDefalutMaxClusterFaceSize);
        sb.append(" mMinSampleCount:");
        sb.append(this.mMinSampleCount);
        sb.append(" mMaxSampleCount:");
        ci5.a(sb, this.mMaxSampleCount, TAG);
    }

    public void setSleepTime(int i) {
        FaceLibrary.setSleepTime(this.mCvFaceHandle, i);
    }

    public void setVerifyInstance(FaceVerify faceVerify) {
        this.mFaceVerify = faceVerify;
    }

    public int[] getBestCover(int i, int i2) {
        if (i2 <= 0 || i <= 0) {
            Log.e(TAG, "getBestCover  Illegal param !!!");
            return null;
        }
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = -1;
        }
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Float>> concurrentHashMap = this.mGroupResults;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            FaceLibrary.getRepresentative(this.mCvFaceHandle, i, i2, iArr, this.mResultCode);
            if (this.mResultCode[0] != 0) {
                ynb.a(new StringBuilder("getBestCover result code : "), this.mResultCode[0], TAG);
            }
        } else {
            ConcurrentHashMap<Integer, List<ConcurrentHashMap<Integer, Float>>> resetGroupInfo = resetGroupInfo();
            if (!resetGroupInfo.containsKey(Integer.valueOf(i))) {
                Log.e(TAG, "FaceCluserProxy getBestCover clusterId:" + i + " is not exist");
                return iArr;
            }
            List<ConcurrentHashMap<Integer, Float>> list = resetGroupInfo.get(Integer.valueOf(i));
            if (list.size() < i2) {
                Log.w(TAG, "getBestCover The top parm is error,actually the max size is:" + list.size() + ",reset size");
                int[] iArr2 = new int[list.size()];
                for (int i4 = 0; i4 < list.size(); i4++) {
                    iArr2[i4] = -1;
                }
                iArr = iArr2;
            }
            List<ConcurrentHashMap<Integer, Float>> sortResult = sortResult(list);
            for (int i5 = 0; i5 < sortResult.size(); i5++) {
                if (i5 < i2) {
                    for (Integer num : sortResult.get(i5).keySet()) {
                        iArr[i5] = num.intValue();
                    }
                }
            }
        }
        return iArr;
    }

    public int faceCluste(byte[][] bArr, int[] iArr) {
        if (iArr == null || bArr == null || iArr.length != bArr.length) {
            Log.e(TAG, "group  Illegal param !!!");
            return -1;
        }
        FaceLibrary.cvFaceCluster(this.mCvFaceHandle, bArr, iArr, this.mResultCode);
        return this.mResultCode[0];
    }

    public int faceCluste(List<IFaceFeatureInfo> list, int[] iArr, List<byte[]> list2, List<byte[]> list3) {
        byte[][] bArr;
        if (iArr == null || list == null || iArr.length != list.size() || list.size() <= 0) {
            Log.e(TAG, "group  Illegal param !!!");
            return -1;
        }
        int size = list.size();
        byte[][] bArr2 = new byte[size];
        for (int i = 0; i < size; i++) {
            bArr2[i] = list.get(i).getFeature();
        }
        if (list2 != null) {
            int size2 = list2.size();
            byte[][] bArr3 = new byte[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                bArr3[i2] = list2.get(i2);
            }
            bArr = bArr3;
        } else {
            bArr = null;
        }
        byte[][] cvFaceClusterV2 = FaceLibrary.cvFaceClusterV2(this.mCvFaceHandle, bArr2, iArr, bArr, this.mResultCode);
        if (cvFaceClusterV2 != null) {
            for (byte[] bArr4 : cvFaceClusterV2) {
                list3.add(bArr4);
            }
        }
        return this.mResultCode[0];
    }
}
