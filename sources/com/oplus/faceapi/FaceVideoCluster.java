package com.oplus.faceapi;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.faceapi.model.FaceFeature;
import com.oplus.faceapi.model.FaceVideoFragmentInfo;
import com.oplus.faceapi.model.FaceVideoInfo;
import com.oplus.faceapi.model.IFaceFeatureInfo;
import com.oplus.facedetectionapi.FaceDetectionLibrary;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;
import com.oplus.facedetectionapi.utils.ColorConvertUtil;
import com.oplus.gallery.frameextractor_lib.VideoFrameExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes5.dex */
public class FaceVideoCluster {
    private static final String TAG = "VideoFaceCluster";
    private long detect_handle = 0;
    private long verify_handle = 0;
    private long attribute_handle = 0;

    public FaceVideoCluster(String str, String str2, String str3) {
        init(str, str2, str3);
    }

    private Bitmap createScaleBitmap(Bitmap bitmap, int i) {
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= i && height <= i) {
            return bitmap;
        }
        if (width > height) {
            i2 = i;
        } else {
            i2 = (int) ((((float) width) * ((float) i)) / ((float) height));
        }
        if (height <= width) {
            i = (int) ((((float) height) * ((float) i)) / ((float) width));
        }
        if (height == i && width == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i2) / ((float) bitmap.getWidth()), ((float) i) / ((float) bitmap.getHeight()));
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private void getQualityPeakIndex(int[] iArr, List<FaceVideoInfo> list, int[] iArr2, int[] iArr3, int[] iArr4) {
        if (!(iArr2.length == 0 || iArr3.length == 0 || iArr4.length == 0)) {
            int length = iArr.length;
            int length2 = iArr2.length;
            float[] fArr = new float[length2];
            iArr3[0] = 0;
            for (int i = 0; i < length2; i++) {
                iArr4[i] = 0;
                fArr[i] = 0.0f;
            }
            for (int i2 = 0; i2 < length2; i2++) {
                for (int i3 = 0; i3 < length; i3++) {
                    if (iArr[i3] == iArr2[i2]) {
                        if (list.get(i3).quality > fArr[i2]) {
                            fArr[i2] = list.get(i3).quality;
                            iArr3[i2] = i3;
                        }
                        iArr4[i2] = iArr4[i2] + 1;
                    }
                }
            }
        }
    }

    public static void getVideoKeyBuffer(String str, Bitmap bitmap, long j, int i) {
        if (!TextUtils.isEmpty(str)) {
            VideoFrameExtractor videoFrameExtractor = new VideoFrameExtractor();
            videoFrameExtractor.setDataSource(str);
            String extractMetadata = videoFrameExtractor.extractMetadata(1);
            if (extractMetadata == null) {
                Log.w(TAG, "get duration is null!!!");
                return;
            }
            long parseLong = Long.parseLong(extractMetadata);
            String extractMetadata2 = videoFrameExtractor.extractMetadata(5);
            if (extractMetadata2 == null) {
                Log.w(TAG, "get frame counts is null!!!");
                return;
            }
            long parseLong2 = parseLong / Long.parseLong(extractMetadata2);
            String extractMetadata3 = videoFrameExtractor.extractMetadata(2);
            if (extractMetadata3 == null) {
                Log.w(TAG, "get image width is null!!!");
                return;
            }
            Integer.parseInt(extractMetadata3);
            String extractMetadata4 = videoFrameExtractor.extractMetadata(3);
            if (extractMetadata4 == null) {
                Log.w(TAG, "get image height is null!!!");
                return;
            }
            Integer.parseInt(extractMetadata4);
            long j2 = 1000 / parseLong2;
            FaceOrientation faceOrientation = FaceOrientation.UP;
            CvPixelFormat cvPixelFormat = CvPixelFormat.GRAY8;
            System.currentTimeMillis();
            if (videoFrameExtractor.extractFrames(j * 1000, 3) == null) {
                Log.w(TAG, "extract bitmap is null!!!");
            }
        }
    }

    public static int getVideoKeyFrameCount(String str) {
        return 0;
    }

    public static int[] getVideoSize(String str) {
        VideoFrameExtractor videoFrameExtractor = new VideoFrameExtractor();
        videoFrameExtractor.setDataSource(str);
        return new int[]{Integer.parseInt(videoFrameExtractor.extractMetadata(2)), Integer.parseInt(videoFrameExtractor.extractMetadata(3))};
    }

    private void init(String str, String str2, String str3) {
        FaceConfig.FaceImageResize faceImageResize = FaceConfig.FaceImageResize.DEFAULT_CONFIG;
        this.detect_handle = FaceDetectionLibrary.cvFaceCreateDetector("", faceImageResize.getValue() | FaceConfig.FaceKeyPointCount.POINT_COUNT_106.getValue());
        this.verify_handle = FaceLibrary.cvFaceCreateVerify("");
        this.attribute_handle = FaceLibrary.cvFaceCreateAttribute("", faceImageResize.getValue() | FaceConfig.FaceKeyPointCount.POINT_COUNT_240.getValue());
    }

    private Rect scaleToOrigin(Rect rect, float f) {
        if (f == 0.0f) {
            return rect;
        }
        rect.left = (int) (((float) rect.left) / f);
        rect.right = (int) (((float) rect.right) / f);
        rect.top = (int) (((float) rect.top) / f);
        rect.bottom = (int) (((float) rect.bottom) / f);
        return rect;
    }

    public byte[][] cvVideoCluster(String str) {
        FaceVideoInfo[] videoCluster;
        byte[][] bArr = null;
        if (!(str == null || str.equals("") || (videoCluster = videoCluster(str)) == null || videoCluster.length == 0)) {
            int length = videoCluster.length;
            bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = videoCluster[i].feature;
            }
        }
        return bArr;
    }

    public FaceVideoInfo[] getVideoFeatures(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation) {
        int[] iArr = new int[1];
        FaceInfo[] cvFaceDetectBytes = FaceDetectionLibrary.cvFaceDetectBytes(this.detect_handle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), iArr);
        FaceVideoInfo[] faceVideoInfoArr = new FaceVideoInfo[cvFaceDetectBytes.length];
        for (int i4 = 0; i4 < cvFaceDetectBytes.length; i4++) {
            FaceAttrInfo cvFaceMatrixAttributeBytes = FaceLibrary.cvFaceMatrixAttributeBytes(this.attribute_handle, bArr, cvPixelFormat.getValue(), i, i2, i3, cvFaceDetectBytes[i4], iArr);
            byte[] cvFaceGetFeatureBytes = FaceLibrary.cvFaceGetFeatureBytes(this.verify_handle, bArr, cvPixelFormat.getValue(), i, i2, i3, cvFaceDetectBytes[i4], iArr);
            FaceVideoInfo faceVideoInfo = faceVideoInfoArr[i4];
            faceVideoInfo.feature = cvFaceGetFeatureBytes;
            faceVideoInfo.quality = (float) cvFaceMatrixAttributeBytes.quality;
            faceVideoInfo.groupId = 0;
            FaceInfo faceInfo = cvFaceDetectBytes[i4];
            faceVideoInfo.rect = faceInfo.faceRect;
            faceVideoInfo.score = faceInfo.score;
            faceVideoInfo.yaw = faceInfo.yaw;
            faceVideoInfo.roll = faceInfo.roll;
            faceVideoInfo.pitch = faceInfo.pitch;
        }
        return faceVideoInfoArr;
    }

    public void release() {
        FaceDetectionLibrary.cvFaceDestroyDetector(this.detect_handle);
        FaceLibrary.cvFaceDestroyAttribute(this.attribute_handle);
        FaceLibrary.cvFaceDestroyVerify(this.verify_handle);
    }

    public FaceVideoInfo[] videoCluster(String str, int i) {
        return new FaceVideoInfo[0];
    }

    public FaceVideoInfo[][] videoFragmentCluster(String str, long j, long j2) {
        FaceVideoFragmentInfo[] videoFragmentCluster = videoFragmentCluster(str, new long[]{j, j2}, 1);
        if (videoFragmentCluster == null || videoFragmentCluster.length <= 0) {
            return null;
        }
        int length = videoFragmentCluster.length;
        FaceVideoInfo[][] faceVideoInfoArr = new FaceVideoInfo[length];
        for (int i = 0; i < length; i++) {
            faceVideoInfoArr[i] = videoFragmentCluster[i].videoFaceInfos;
        }
        return faceVideoInfoArr;
    }

    public FaceVideoInfo[] videoCluster(String str) {
        long j;
        long j2;
        long j3;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j4;
        CvPixelFormat cvPixelFormat;
        FaceVideoCluster faceVideoCluster = this;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        VideoFrameExtractor videoFrameExtractor = new VideoFrameExtractor();
        videoFrameExtractor.setDataSource(str);
        String extractMetadata = videoFrameExtractor.extractMetadata(1);
        String str2 = TAG;
        if (extractMetadata == null) {
            Log.w(str2, "get duration is null!!!");
            return null;
        }
        long parseLong = Long.parseLong(extractMetadata);
        String extractMetadata2 = videoFrameExtractor.extractMetadata(5);
        if (extractMetadata2 == null) {
            Log.w(str2, "get frame counts is null!!!");
            return null;
        }
        long parseLong2 = Long.parseLong(extractMetadata2);
        if (parseLong2 == 0) {
            Log.w(str2, "get frame counts is 0!!!");
            return null;
        }
        String extractMetadata3 = videoFrameExtractor.extractMetadata(4);
        if (TextUtils.isEmpty(extractMetadata3)) {
            j2 = 1000 / (parseLong / parseLong2);
            j = parseLong;
        } else {
            j = parseLong;
            j2 = (long) Float.parseFloat(extractMetadata3);
        }
        Log.i(str2, "fps :" + j2);
        if (j2 == 0) {
            Log.w(str2, "get frame fps failed!!!");
            return null;
        } else if (j2 > 65) {
            Log.w(str2, "The frame rate exceeds the maximum limit!!!");
            return null;
        } else {
            String extractMetadata4 = videoFrameExtractor.extractMetadata(2);
            if (extractMetadata4 == null) {
                Log.w(str2, "get image width is null!!!");
                return null;
            }
            Integer.parseInt(extractMetadata4);
            String extractMetadata5 = videoFrameExtractor.extractMetadata(3);
            if (extractMetadata5 == null) {
                Log.w(str2, "get image height is null!!!");
                return null;
            }
            Integer.parseInt(extractMetadata5);
            long j5 = 1000 / j2;
            if (j5 == 0) {
                Log.w(str2, "get frame duration error, fps:" + j2);
                return null;
            }
            int i2 = (int) j2;
            FaceOrientation faceOrientation = FaceOrientation.UP;
            CvPixelFormat cvPixelFormat2 = CvPixelFormat.BGR888;
            ArrayList arrayList4 = new ArrayList();
            int i3 = 0;
            int i4 = 1;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            while (true) {
                long j9 = (long) i4;
                long j10 = j9 * j5;
                if (j10 > j || j9 > parseLong2) {
                    break;
                }
                i3++;
                long currentTimeMillis = System.currentTimeMillis();
                Bitmap extractFrames = videoFrameExtractor.extractFrames(j10 * 1000, 3);
                if (extractFrames == null) {
                    Log.w(str2, "extract bitmap is null!!!");
                    return null;
                }
                int width = extractFrames.getWidth();
                Bitmap createScaleBitmap = faceVideoCluster.createScaleBitmap(extractFrames, 960);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                j6 += currentTimeMillis2;
                if (j6 > 180000) {
                    Log.w(str2, "Video scanning time exceeds the maximum limit time.");
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(i3);
                sb.append("/");
                sb.append(i4);
                ArrayList arrayList5 = arrayList4;
                sb.append(" frame extract video latency: ");
                sb.append(currentTimeMillis2);
                sb.append("(averge:");
                long j11 = j10;
                long j12 = (long) i3;
                FaceOrientation faceOrientation2 = faceOrientation;
                sb.append(j6 / j12);
                sb.append(" ms)");
                Log.d(str2, sb.toString());
                int width2 = createScaleBitmap.getWidth();
                int height = createScaleBitmap.getHeight();
                ArrayList arrayList6 = arrayList3;
                float f = ((float) width2) / ((float) width);
                byte[] bArr = new byte[createScaleBitmap.getHeight() * createScaleBitmap.getWidth() * 3];
                long currentTimeMillis3 = System.currentTimeMillis();
                ColorConvertUtil.getBGRFromBitmap(createScaleBitmap, bArr);
                long currentTimeMillis4 = System.currentTimeMillis();
                long j13 = currentTimeMillis4 - currentTimeMillis3;
                j7 += j13;
                Log.d(str2, i3 + "/" + i4 + " frame convert bitmap video latency: " + j13 + "(averge:" + (j7 / j12) + " ms)");
                int[] iArr = new int[1];
                FaceInfo[] cvFaceDetectBytes = FaceDetectionLibrary.cvFaceDetectBytes(faceVideoCluster.detect_handle, bArr, cvPixelFormat2.getValue(), width2, height, 3, faceOrientation2.getValue(), iArr);
                if (cvFaceDetectBytes != null) {
                    int i5 = 0;
                    while (i5 < cvFaceDetectBytes.length) {
                        FaceAttrInfo cvFaceMatrixAttributeBytes = FaceLibrary.cvFaceMatrixAttributeBytes(faceVideoCluster.attribute_handle, bArr, cvPixelFormat2.getValue(), width2, height, 3, cvFaceDetectBytes[i5], iArr);
                        if (((float) cvFaceMatrixAttributeBytes.cover) / 100.0f > 0.6f) {
                            str2 = str2;
                            j3 = j12;
                            byte[] cvFaceGetFeatureBytes = FaceLibrary.cvFaceGetFeatureBytes(faceVideoCluster.verify_handle, bArr, cvPixelFormat2.getValue(), width2, height, 3, cvFaceDetectBytes[i5], iArr);
                            FaceVideoInfo faceVideoInfo = new FaceVideoInfo();
                            faceVideoInfo.feature = cvFaceGetFeatureBytes;
                            faceVideoInfo.groupId = 0;
                            i = width2;
                            faceVideoInfo.rect = faceVideoCluster.scaleToOrigin(cvFaceDetectBytes[i5].faceRect, f);
                            FaceInfo faceInfo = cvFaceDetectBytes[i5];
                            faceVideoInfo.score = faceInfo.score;
                            faceVideoInfo.yaw = faceInfo.yaw;
                            faceVideoInfo.roll = faceInfo.roll;
                            faceVideoInfo.pitch = faceInfo.pitch;
                            faceVideoInfo.age = cvFaceMatrixAttributeBytes.age;
                            faceVideoInfo.sex = cvFaceMatrixAttributeBytes.sex;
                            faceVideoInfo.attr_info = cvFaceMatrixAttributeBytes;
                            faceVideoInfo.face_count = cvFaceDetectBytes.length;
                            cvPixelFormat = cvPixelFormat2;
                            j4 = j11;
                            faceVideoInfo.time = j4;
                            faceVideoInfo.quality = ((float) cvFaceMatrixAttributeBytes.cover) / 100.0f;
                            arrayList2 = arrayList6;
                            arrayList2.add(faceVideoInfo);
                            FaceFeature faceFeature = new FaceFeature();
                            faceFeature.setFeature(cvFaceGetFeatureBytes);
                            arrayList = arrayList5;
                            arrayList.add(faceFeature);
                        } else {
                            i = width2;
                            cvPixelFormat = cvPixelFormat2;
                            str2 = str2;
                            j3 = j12;
                            arrayList = arrayList5;
                            j4 = j11;
                            arrayList2 = arrayList6;
                        }
                        i5++;
                        j11 = j4;
                        arrayList6 = arrayList2;
                        arrayList5 = arrayList;
                        width2 = i;
                        faceOrientation2 = faceOrientation2;
                        j12 = j3;
                        cvPixelFormat2 = cvPixelFormat;
                        faceVideoCluster = this;
                    }
                }
                long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis4;
                j8 += currentTimeMillis5;
                Log.d(str2, i3 + "/" + i4 + " frame scan video latency: " + currentTimeMillis5 + "(averge:" + (j8 / j12) + " ms)");
                i4 += i2;
                cvPixelFormat2 = cvPixelFormat2;
                arrayList3 = arrayList6;
                arrayList4 = arrayList5;
                parseLong2 = parseLong2;
                i2 = i2;
                faceOrientation = faceOrientation2;
                faceVideoCluster = this;
                videoFrameExtractor = videoFrameExtractor;
            }
            if (arrayList4.size() <= 0) {
                return null;
            }
            int[] iArr2 = new int[arrayList4.size()];
            int[] iArr3 = new int[1];
            byte[][] bArr2 = new byte[arrayList4.size()];
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                bArr2[i6] = ((IFaceFeatureInfo) arrayList4.get(i6)).getFeature();
            }
            long cvFaceCreateCluster = FaceLibrary.cvFaceCreateCluster("");
            FaceLibrary.cvFaceCluster(cvFaceCreateCluster, bArr2, iArr2, iArr3);
            FaceLibrary.cvFaceDestroyCluster(cvFaceCreateCluster);
            int[] array = Arrays.stream(iArr2).sorted().distinct().toArray();
            int[] iArr4 = new int[array.length];
            int[] iArr5 = new int[array.length];
            getQualityPeakIndex(iArr2, arrayList3, array, iArr4, iArr5);
            int asInt = Arrays.stream(iArr5).max().getAsInt();
            ArrayList arrayList7 = new ArrayList();
            if (array.length == 1) {
                arrayList7.add((FaceVideoInfo) arrayList3.get(iArr4[0]));
            } else {
                for (int i7 = 0; i7 < array.length; i7++) {
                    int i8 = iArr5[i7];
                    if (i8 == asInt || ((float) i8) / ((float) i3) > 0.2f) {
                        arrayList7.add((FaceVideoInfo) arrayList3.get(iArr4[i7]));
                    }
                }
            }
            return (FaceVideoInfo[]) arrayList7.toArray(new FaceVideoInfo[arrayList7.size()]);
        }
    }

    private FaceVideoFragmentInfo[] videoFragmentCluster(String str, long[] jArr, int i) {
        if (str == null || str.equals("") || jArr.length / 2 != i) {
            return null;
        }
        return new FaceVideoFragmentInfo[0];
    }

    public void breakVideoCluster() {
    }

    public static Bitmap getVideoKeyBuffer(String str, long j, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        VideoFrameExtractor videoFrameExtractor = new VideoFrameExtractor();
        videoFrameExtractor.setDataSource(str);
        String extractMetadata = videoFrameExtractor.extractMetadata(1);
        if (extractMetadata == null) {
            Log.w(TAG, "get duration is null!!!");
            return null;
        }
        long parseLong = Long.parseLong(extractMetadata);
        String extractMetadata2 = videoFrameExtractor.extractMetadata(5);
        if (extractMetadata2 == null) {
            Log.w(TAG, "get frame counts is null!!!");
            return null;
        }
        long parseLong2 = parseLong / Long.parseLong(extractMetadata2);
        String extractMetadata3 = videoFrameExtractor.extractMetadata(2);
        if (extractMetadata3 == null) {
            Log.w(TAG, "get image width is null!!!");
            return null;
        }
        Integer.parseInt(extractMetadata3);
        String extractMetadata4 = videoFrameExtractor.extractMetadata(3);
        if (extractMetadata4 == null) {
            Log.w(TAG, "get image height is null!!!");
            return null;
        }
        Integer.parseInt(extractMetadata4);
        long j2 = 1000 / parseLong2;
        FaceOrientation faceOrientation = FaceOrientation.UP;
        CvPixelFormat cvPixelFormat = CvPixelFormat.GRAY8;
        System.currentTimeMillis();
        Bitmap extractFrames = videoFrameExtractor.extractFrames(j * 1000, 3);
        if (extractFrames != null) {
            return extractFrames;
        }
        Log.w(TAG, "extract bitmap is null!!!");
        return null;
    }
}
