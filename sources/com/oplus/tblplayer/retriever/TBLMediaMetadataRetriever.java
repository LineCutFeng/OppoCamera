package com.oplus.tblplayer.retriever;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.zr2;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetrieverException;
import java.io.FileDescriptor;

/* loaded from: classes8.dex */
public class TBLMediaMetadataRetriever implements IMediaMetadataRetriever {
    private static final int COLOR_PRIMARIES_DISPLAY_P3 = 10;
    private static final String TAG = "TBLMetadataRetriever";
    private String[] mFFmpegRetrieverKeyCodeArray = {null, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, FFmpegMediaMetadataRetriever.METADATA_KEY_ARTIST, null, FFmpegMediaMetadataRetriever.METADATA_KEY_COMPOSER, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, FFmpegMediaMetadataRetriever.METADATA_KEY_GENRE, "title", null, "duration", FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, null, null, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM_ARTIST, FFmpegMediaMetadataRetriever.METADATA_KEY_DISC, null, null, null, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT, "bitrate", "language", null, null, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, FFmpegMediaMetadataRetriever.METADATA_KEY_FRAMERATE, null, null, null, null, null, null, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_FRAME_COUNT, null, null, FFmpegMediaMetadataRetriever.METADATA_KEY_COLOR_STANDARD, FFmpegMediaMetadataRetriever.METADATA_KEY_COLOR_TRANSFER, FFmpegMediaMetadataRetriever.METADATA_KEY_COLOR_RANGE, null, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_BIT_DEPTH};
    private FFmpegMediaMetadataRetriever mInternalRetriever;

    public TBLMediaMetadataRetriever() {
        try {
            this.mInternalRetriever = new FFmpegMediaMetadataRetriever();
        } catch (FFmpegMediaMetadataRetrieverException e) {
            Log.e(TAG, "create ffmpeg metadata retriever failed " + e.getMessage());
        }
    }

    private String convertUri2AbsolutePath(Context context, Uri uri) {
        Cursor query;
        String str = null;
        if ("content".equals(uri.getScheme()) && (query = context.getContentResolver().query(uri, null, null, null, null)) != null) {
            if (query.moveToFirst()) {
                str = query.getString(query.getColumnIndexOrThrow("_data"));
            }
            query.close();
        }
        return str;
    }

    private String getOptionString(int i) {
        if (i == 0) {
            return "PREVIOUS_SYNC";
        }
        if (i == 1) {
            return "NEXT_SYNC";
        }
        if (i == 2) {
            return "CLOSEST_SYNC";
        }
        if (i != 3) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "CLOSEST";
    }

    @Deprecated
    private Bitmap rotateBitmap(Bitmap bitmap) {
        int i;
        if (bitmap != null) {
            String extractMetadata = this.mInternalRetriever.extractMetadata(FFmpegMediaMetadataRetriever.METADATA_KEY_COLOR_PRIMARIES);
            int i2 = 0;
            if (!TextUtils.isEmpty(extractMetadata)) {
                i = Integer.parseInt(extractMetadata);
            } else {
                i = 0;
            }
            if (i == 10) {
                bitmap.setColorSpace(ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
            }
            String extractMetadata2 = this.mInternalRetriever.extractMetadata(FFmpegMediaMetadataRetriever.METADATA_KEY_DISPLAY_ROTATION);
            if (!TextUtils.isEmpty(extractMetadata2)) {
                i2 = Integer.parseInt(extractMetadata2);
            }
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder a2 = be8.a("rotateBitmap: rotation = ", i2, ", ori.getWidth = ");
            a2.append(bitmap.getWidth());
            a2.append(", ori.getHeight = ");
            a2.append(bitmap.getHeight());
            Log.d(TAG, a2.toString());
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i2 != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate((float) i2);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                bitmap.recycle();
                Log.d(TAG, "rotateBitmap: cost time ms is " + (System.currentTimeMillis() - currentTimeMillis));
                return createBitmap;
            }
        }
        return bitmap;
    }

    private String transformMetadataKeyCode(int i) {
        if (i < 0 || i >= 40) {
            return null;
        }
        return this.mFFmpegRetrieverKeyCodeArray[i];
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public String extractMetadata(int i) {
        String transformMetadataKeyCode = transformMetadataKeyCode(i);
        if (transformMetadataKeyCode != null) {
            return this.mInternalRetriever.extractMetadata(transformMetadataKeyCode);
        }
        return null;
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getCoverPicture(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder("getCoverPicture: option ");
        q2o.a(sb, getOptionString(i), ",dstWidth ", i2, ",dstHeight ");
        ci5.a(sb, i3, TAG);
        return rotateBitmap(this.mInternalRetriever.getScaledFrameAtTime(0, i, i2, i3, true));
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public byte[] getEmbeddedPicture() {
        return this.mInternalRetriever.getEmbeddedPicture();
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getFrameAtTime(long j, int i) {
        StringBuilder a2 = gq.a("getFrameAtTime: timeUs ", j, ",option ");
        a2.append(getOptionString(i));
        Log.d(TAG, a2.toString());
        return rotateBitmap(this.mInternalRetriever.getFrameAtTime(j, i));
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getScaledFrameAtTime(long j, int i, int i2, int i3) {
        StringBuilder a2 = gq.a("getScaledFrameAtTime: timeUs ", j, ",option ");
        q2o.a(a2, getOptionString(i), ",dstWidth ", i2, ",dstHeight ");
        ci5.a(a2, i3, TAG);
        return rotateBitmap(this.mInternalRetriever.getScaledFrameAtTime(j, i, i2, i3, false));
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void release() {
        this.mInternalRetriever.release();
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(String str) {
        Log.d(TAG, "setDataSource: path = " + str);
        this.mInternalRetriever.setDataSource(str);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setTargetImageFormat(int i) {
        zr2.c("setTargetImageFormat: ", i, TAG);
        this.mInternalRetriever.setTargetImageFormat(i);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor) {
        Log.d(TAG, "setDataSource: fd = " + fileDescriptor);
        this.mInternalRetriever.setDataSource(fileDescriptor);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        Log.d(TAG, "setDataSource: fd = " + fileDescriptor + " [" + j + ", " + j2 + "]");
        this.mInternalRetriever.setDataSource(fileDescriptor, j, j2);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(Context context, Uri uri) {
        Log.d(TAG, "setDataSource: content path = " + uri);
        this.mInternalRetriever.setDataSource(context, uri);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getFrameAtTime(long j) {
        Log.d(TAG, "getFrameAtTime: timeUs " + j);
        return rotateBitmap(this.mInternalRetriever.getFrameAtTime(j));
    }
}
