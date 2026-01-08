package com.oplus.camera.livephoto.inversetmc;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.vision.j5i;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes7.dex */
public class LivePhotoInverseTMCAPI {
    public static final int BUFFER_SIZE = 8192;
    public static final int CONSTANT_16 = 16;
    public static final String EMPTY_STRING = "";
    public static final int HEX_100 = 256;
    public static final int HEX_FF = 255;
    public static final String ITMCLIBNAME = "libOPAlgoCamITMC.so";
    public static final int SUB_INDEX = 1;
    public static final String TAG = "inversetonemapping";
    private InverseToneMappingJNI coverProXDRJni = new InverseToneMappingJNI();

    private HdrXmpInfo GainMapInfoTransfer(GainmapInfo gainmapInfo) {
        HdrXmpInfo hdrXmpInfo = new HdrXmpInfo();
        double log = Math.log(2.0d);
        double log2 = Math.log(((double) gainmapInfo.mGainmapRatioMax[0]) / log);
        hdrXmpInfo.gainMapMax = ((double) ((float) (Math.log(((double) gainmapInfo.mGainmapRatioMax[2]) / log) + (Math.log(((double) gainmapInfo.mGainmapRatioMax[1]) / log) + log2)))) / 3.0d;
        hdrXmpInfo.gainMapMin = ((double) ((float) (Math.log(((double) gainmapInfo.mGainmapRatioMin[2]) / log) + (Math.log(((double) gainmapInfo.mGainmapRatioMin[1]) / log) + Math.log(((double) gainmapInfo.mGainmapRatioMin[0]) / log))))) / 3.0d;
        float[] fArr = gainmapInfo.mGainmapGamma;
        hdrXmpInfo.mapGamma = ((double) ((float) ((1.0d / ((double) fArr[2])) + ((1.0d / ((double) fArr[1])) + (1.0d / ((double) fArr[0])))))) / 3.0d;
        float[] fArr2 = gainmapInfo.mEpsilonHdr;
        hdrXmpInfo.offsetHdr = ((double) ((fArr2[0] + fArr2[1]) + fArr2[2])) / 3.0d;
        float[] fArr3 = gainmapInfo.mEpsilonSdr;
        hdrXmpInfo.offsetSdr = ((double) ((fArr3[0] + fArr3[1]) + fArr3[2])) / 3.0d;
        hdrXmpInfo.hdrCapacityMax = (double) ((float) (Math.log((double) gainmapInfo.mDisplayRatioHdr) / log));
        hdrXmpInfo.hdrCapacityMin = (double) ((float) (Math.log((double) gainmapInfo.mDisplayRatioSdr) / log));
        System.out.println(gainmapInfo);
        System.out.println(hdrXmpInfo);
        return hdrXmpInfo;
    }

    private String computeMD5(String str) {
        int i;
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            String sb2 = sb.toString();
            fileInputStream.close();
            return sb2;
        } catch (IOException e) {
            Log.e(TAG, "computeMD5 error e=" + e);
            return "";
        }
    }

    @SuppressLint({"NewApi"})
    private int copyLib(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        try {
            Files.copy(new File(str).toPath(), file.toPath(), new CopyOption[0]);
            return 0;
        } catch (IOException unused) {
            Log.e(TAG, " copy error: " + str);
            return -1;
        }
    }

    public int cancelProcess() {
        return this.coverProXDRJni.cancel();
    }

    public int closeLib() {
        return this.coverProXDRJni.closeLib();
    }

    public long getVersion() {
        return this.coverProXDRJni.getVersion();
    }

    public int init() {
        return this.coverProXDRJni.init();
    }

    public boolean isSupport() {
        return true;
    }

    public int openLib(String str) {
        if (str == null) {
            Log.e(TAG, "dstPath is null");
            return -1;
        } else if (!j5i.a(str)) {
            Log.e(TAG, str.concat(" doesn't exist"));
            return -1;
        } else {
            System.load(str.concat("/libcvwarp.so"));
            System.load(str.concat("/libdlib.so"));
            return this.coverProXDRJni.openLib(str.concat("/libOPAlgoCamITMC.so"));
        }
    }

    public int processNewImage(Bitmap bitmap, Bitmap bitmap2, GainmapInfo gainmapInfo) {
        return this.coverProXDRJni.processImage(bitmap, bitmap2, GainMapInfoTransfer(gainmapInfo));
    }

    public int readCoverImage(Bitmap bitmap, Bitmap bitmap2, GainmapInfo gainmapInfo) {
        return this.coverProXDRJni.readImage(bitmap, bitmap2, GainMapInfoTransfer(gainmapInfo));
    }

    public int unInit() {
        return this.coverProXDRJni.unInit();
    }
}
