package com.heytap.cloudkit.libsync.io.transfer.download;

import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libsync.ext.ReadNetIOException;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.yfj;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class CloudDownloadSaveUtil {
    private static final int BUFFER_SIZE = 8192;
    private static final String TAG = "CloudDownloadSaveUtil";

    /* loaded from: classes6.dex */
    public interface CloudDownloadSaveProgress {
        void onProgress(long j, long j2);
    }

    /* loaded from: classes6.dex */
    public static class CloudDownloadSaveResult {
        protected final String errorMsg;
        protected boolean isMd5NotMatchError = false;
        protected final boolean isSuccess;

        public CloudDownloadSaveResult(boolean z, String str) {
            this.isSuccess = z;
            this.errorMsg = str;
        }
    }

    public static CloudDownloadSaveResult save(File file, boolean z, String str, InputStream inputStream, long j, CloudDownloadSaveProgress cloudDownloadSaveProgress) {
        try {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[8192];
                    MessageDigest instance = MessageDigest.getInstance("md5");
                    while (true) {
                        int read = inputStream.read(bArr, 0, 8192);
                        if (read == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, read);
                        instance.update(bArr, 0, read);
                        cloudDownloadSaveProgress.onProgress((long) read, j);
                    }
                    String r = yfj.r(instance.digest());
                    CloudIOLogger.i(TAG, "save getMd5:" + r + ", needCheckMd5:" + z);
                    if (!z || str.equals(r)) {
                        CloudDownloadSaveResult cloudDownloadSaveResult = new CloudDownloadSaveResult(true, "");
                        bufferedOutputStream.close();
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            CloudIOLogger.e(TAG, "save close1 " + e.getMessage());
                        }
                        return cloudDownloadSaveResult;
                    }
                    String str2 = "save getMd5:" + r + " not match fileMd5:" + str;
                    CloudIOLogger.e(TAG, str2);
                    CloudDownloadSaveResult cloudDownloadSaveResult2 = new CloudDownloadSaveResult(false, str2);
                    cloudDownloadSaveResult2.isMd5NotMatchError = true;
                    bufferedOutputStream.close();
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        CloudIOLogger.e(TAG, "save close1 " + e2.getMessage());
                    }
                    return cloudDownloadSaveResult2;
                } catch (Throwable th) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (NoSuchAlgorithmException e3) {
                String str3 = "download small file save fail , " + e3.getMessage();
                CloudIOLogger.e(TAG, str3);
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    CloudIOLogger.e(TAG, "save close1 " + e4.getMessage());
                }
                return new CloudDownloadSaveResult(false, str3);
            }
        } catch (Throwable th3) {
            try {
                inputStream.close();
            } catch (IOException e5) {
                CloudIOLogger.e(TAG, "save close1 " + e5.getMessage());
            }
            throw th3;
        }
    }

    public static CloudDownloadSaveResult writeSlice(File file, long j, boolean z, String str, InputStream inputStream, long j2, CloudDownloadSaveProgress cloudDownloadSaveProgress) {
        String str2;
        byte[] bArr;
        int i = 0;
        if (!file.exists()) {
            return new CloudDownloadSaveResult(false, "writeSlice file not exist");
        }
        CloudServerConfig cloudServerConfig = tsb.e;
        if (cloudServerConfig == null || cloudServerConfig.isDiskWriteSync) {
            str2 = "rwd";
        } else {
            str2 = "rw";
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, str2);
            randomAccessFile.seek(j);
            int i2 = 8192;
            byte[] bArr2 = new byte[8192];
            MessageDigest instance = MessageDigest.getInstance("md5");
            int i3 = 0;
            while (i3 != -1) {
                try {
                    i3 = inputStream.read(bArr2, i, i2);
                    if (i3 != -1) {
                        randomAccessFile.write(bArr2, i, i3);
                        instance.update(bArr2, i, i3);
                        bArr = bArr2;
                        cloudDownloadSaveProgress.onProgress((long) i3, j2);
                    } else {
                        bArr = bArr2;
                    }
                    bArr2 = bArr;
                    i = 0;
                    i2 = 8192;
                } catch (IOException e) {
                    throw new ReadNetIOException(e.getMessage(), e);
                }
            }
            String r = yfj.r(instance.digest());
            CloudIOLogger.d(TAG, "writeSlice getMd5:" + r + " sliceFileMd5:" + str + " totalLength:" + j2 + ", needCheckSliceMd5:" + z + " writeMode:" + str2);
            if (!z || str.equals(r)) {
                CloudIOLogger.d(TAG, "writeSlice randomAccessFile end offset:$offset,  chunkSize:${chunkBuffer.size}, $file");
                CloudDownloadSaveResult cloudDownloadSaveResult = new CloudDownloadSaveResult(true, "");
                randomAccessFile.close();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        CloudIOLogger.e(TAG, "writeSlice close is exception message:" + e2.getMessage());
                    }
                }
                return cloudDownloadSaveResult;
            }
            String str3 = "writeSlice getMd5:" + r + " not match sliceMd5:" + str;
            CloudIOLogger.e(TAG, str3);
            CloudDownloadSaveResult cloudDownloadSaveResult2 = new CloudDownloadSaveResult(false, str3);
            cloudDownloadSaveResult2.isMd5NotMatchError = true;
            randomAccessFile.close();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    CloudIOLogger.e(TAG, "writeSlice close is exception message:" + e3.getMessage());
                }
            }
            return cloudDownloadSaveResult2;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    CloudIOLogger.e(TAG, "writeSlice close is exception message:" + e4.getMessage());
                }
            }
            throw th;
        }
    }
}
