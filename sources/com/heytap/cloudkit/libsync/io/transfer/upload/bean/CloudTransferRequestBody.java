package com.heytap.cloudkit.libsync.io.transfer.upload.bean;

import android.content.Context;
import android.net.Uri;
import androidx.webkit.internal.AssetHelper;
import com.heytap.cloudkit.libcommon.netrequest.bean.ICloudRequestBody;
import com.heytap.cloudkit.libcommon.netrequest.bean.ProgressHandler;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.file.ContentFileReadSlice;
import com.heytap.cloudkit.libsync.io.file.FileReadSlice;
import com.heytap.cloudkit.libsync.io.file.IReadFileSlice;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.yfj;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public class CloudTransferRequestBody extends RequestBody implements ICloudRequestBody {
    private static final String TAG = "CloudTransferRequestBody";
    private String calculateMd5;
    private final CloudIOFile cloudIOFile;
    private final long fileOffsetStart;
    private final int fileTransferChunkSize;
    private final ProgressHandler mProgress;
    private IReadFileSlice readFileSlice;
    private boolean isWriteForHead = false;
    private int writeHeadLength = 0;
    public long mTotalBytesCount = 0;

    /* loaded from: classes6.dex */
    public final class CountingSink extends ForwardingSink {
        public CountingSink(Sink sink) {
            super(sink);
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j) {
            super.write(buffer, j);
            CloudTransferRequestBody cloudTransferRequestBody = CloudTransferRequestBody.this;
            if (cloudTransferRequestBody.mTotalBytesCount == 0) {
                cloudTransferRequestBody.mTotalBytesCount = cloudTransferRequestBody.contentLength();
            }
            if (CloudTransferRequestBody.this.mProgress != null) {
                CloudTransferRequestBody cloudTransferRequestBody2 = CloudTransferRequestBody.this;
                if (cloudTransferRequestBody2.mTotalBytesCount != 0) {
                    cloudTransferRequestBody2.mProgress.onProgress(j, CloudTransferRequestBody.this.mTotalBytesCount);
                }
            }
            if (CloudTransferRequestBody.this.mTotalBytesCount == 0) {
                el3.b(CloudTransferRequestBody.TAG, "mTotalBytesCount is empty");
            }
        }
    }

    public CloudTransferRequestBody(CloudIOFile cloudIOFile, long j, int i, ProgressHandler progressHandler) {
        this.cloudIOFile = cloudIOFile;
        this.fileOffsetStart = j;
        this.fileTransferChunkSize = i;
        this.mProgress = progressHandler;
    }

    private void writeChunkToHead(BufferedSink bufferedSink, int i) {
        byte[] bArr = new byte[i];
        try {
            this.readFileSlice.readFileSlice(this.fileOffsetStart, bArr);
            bufferedSink.write(bArr);
        } catch (IOException e) {
            CloudIOLogger.e(TAG, "writeChunkToHead " + e + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + e.getMessage());
            throw e;
        }
    }

    private void writeSliceChunkTo(BufferedSink bufferedSink) {
        boolean z;
        byte[] bArr;
        int uploadTransferSize = CloudFileIOUtil.getUploadTransferSize();
        long j = (long) uploadTransferSize;
        long j2 = this.fileOffsetStart;
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            long j3 = j2;
            byte[] bArr2 = new byte[uploadTransferSize];
            int i = 1;
            for (int sliceCount = CloudSliceRuleController.getSliceCount((long) this.fileTransferChunkSize, j); i <= sliceCount; sliceCount = sliceCount) {
                if (i == sliceCount) {
                    z = true;
                } else {
                    z = false;
                }
                long chunkSize = CloudSliceRuleController.getChunkSize(z, j, sliceCount, (long) this.fileTransferChunkSize);
                if (chunkSize != j) {
                    bArr = new byte[(int) chunkSize];
                } else {
                    bArr = bArr2;
                }
                this.readFileSlice.readFileSlice(j3, bArr);
                bufferedSink.write(bArr);
                j3 += (long) bArr.length;
                instance.update(bArr, 0, bArr.length);
                i++;
                bArr2 = bArr;
            }
            String r = yfj.r(instance.digest());
            this.calculateMd5 = r;
            CloudIOLogger.i(TAG, "writeSliceChunkTo md5:" + r + ",chunkSize:" + uploadTransferSize);
            bufferedSink.write(r.getBytes());
        } catch (NoSuchAlgorithmException e) {
            CloudIOLogger.e(TAG, "writeSliceTo " + e + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + e.getMessage());
            throw new ConnectionShutdownException();
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return -1;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return MediaType.parse(AssetHelper.DEFAULT_MIME_TYPE);
    }

    public String getCalculateMd5() {
        return this.calculateMd5;
    }

    @Override // com.heytap.cloudkit.libcommon.netrequest.bean.ICloudRequestBody
    public void setWriteForHead(boolean z) {
        this.isWriteForHead = z;
    }

    @Override // com.heytap.cloudkit.libcommon.netrequest.bean.ICloudRequestBody
    public void setWriteLengthForHead(int i) {
        this.writeHeadLength = i;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) {
        int i;
        Uri parse = Uri.parse(this.cloudIOFile.getFileUri());
        Context context = tsb.b;
        if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(parse.getScheme())) {
            this.readFileSlice = new FileReadSlice(new RandomAccessFile(new File(parse.getPath()), "r"));
        } else {
            this.readFileSlice = new ContentFileReadSlice(context.getContentResolver().openAssetFileDescriptor(parse, "r", null));
        }
        try {
            if (!this.isWriteForHead || (i = this.writeHeadLength) <= 0) {
                BufferedSink buffer = Okio.buffer(new CountingSink(bufferedSink));
                writeSliceChunkTo(buffer);
                buffer.flush();
                return;
            }
            writeChunkToHead(bufferedSink, i);
            bufferedSink.flush();
        } finally {
            this.readFileSlice.close();
        }
    }
}
