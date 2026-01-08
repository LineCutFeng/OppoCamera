package com.oplus.tblplayer.retriever;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;

/* loaded from: classes8.dex */
public class MediaMetadataRetrieverWrapper implements IMediaMetadataRetriever {
    private static final String TAG = "TBLMetadataRetriever";
    private MediaMetadataRetriever mInternalRetriever = new MediaMetadataRetriever();

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public String extractMetadata(int i) {
        return this.mInternalRetriever.extractMetadata(i);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getCoverPicture(int i, int i2, int i3) {
        return this.mInternalRetriever.getScaledFrameAtTime(0, i, i2, i3);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public byte[] getEmbeddedPicture() {
        return this.mInternalRetriever.getEmbeddedPicture();
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getFrameAtTime(long j, int i) {
        return this.mInternalRetriever.getFrameAtTime(j, i);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getScaledFrameAtTime(long j, int i, int i2, int i3) {
        return this.mInternalRetriever.getScaledFrameAtTime(j, i, i2, i3);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void release() {
        try {
            this.mInternalRetriever.release();
        } catch (IOException e) {
            Log.e(TAG, "Release MediaMetadataRetriever failed." + e.getMessage());
        }
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(String str) {
        this.mInternalRetriever.setDataSource(str);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public Bitmap getFrameAtTime(long j) {
        return this.mInternalRetriever.getFrameAtTime(j);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor) {
        this.mInternalRetriever.setDataSource(fileDescriptor);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.mInternalRetriever.setDataSource(fileDescriptor, j, j2);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setDataSource(Context context, Uri uri) {
        this.mInternalRetriever.setDataSource(context, uri);
    }

    @Override // com.oplus.tblplayer.retriever.IMediaMetadataRetriever
    public void setTargetImageFormat(int i) {
    }
}
