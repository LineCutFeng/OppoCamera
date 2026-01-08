package com.oplus.gallery.frameextractor_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.oplus.aiunit.vision.zr2;
import java.io.FileDescriptor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoFrameExtractor.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J*\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/VideoFrameExtractor;", "Lcom/oplus/gallery/frameextractor_lib/FrameExtractor;", "()V", "metadataExtractor", "Lcom/oplus/gallery/frameextractor_lib/IMetadataExtractor;", "retriever", "Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;", "extractFrames", "Landroid/graphics/Bitmap;", "timeUs", "", "option", "", "width", "height", "extractMetadata", "", "keyCode", "release", "", "setDataSource", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "fd", "Ljava/io/FileDescriptor;", "path", "Companion", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class VideoFrameExtractor implements FrameExtractor {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "VideoFrameExtractor";
    private IMediaMetadataRetriever retriever = new MediaMetadataRetrieverWrapper();
    private IMetadataExtractor metadataExtractor = new MetadataExtractor(this.retriever);

    /* compiled from: VideoFrameExtractor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/VideoFrameExtractor$Companion;", "", "()V", "TAG", "", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public Bitmap extractFrames(long j, int i, int i2, int i3) {
        try {
            Log.d(TAG, "extractFrames, timeUs:" + j + ", width:" + i + ", height:" + i2 + ", option:" + i3);
            return this.retriever.getScaledFrameAtTime(j, i3, i, i2);
        } catch (Exception e) {
            Log.e(TAG, "extractFrames, error=" + e);
            return null;
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public String extractMetadata(int i) {
        zr2.c("extractMetadata, keyCode:", i, TAG);
        return this.metadataExtractor.extractMetadata(i);
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public void release() {
        Log.d(TAG, "release");
        this.retriever.release();
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public void setDataSource(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        Log.d(TAG, "setDataSource, path");
        this.retriever.setDataSource(str);
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public void setDataSource(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        Log.d(TAG, "setDataSource, fd");
        this.retriever.setDataSource(fileDescriptor);
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public Bitmap extractFrames(long j, int i) {
        try {
            Log.d(TAG, "extractFrames, timeUs:" + j);
            return this.retriever.getFrameAtTime(j, i);
        } catch (Exception e) {
            Log.e(TAG, "extractFrames, error=" + e);
            return null;
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.FrameExtractor
    public void setDataSource(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Log.d(TAG, "setDataSource, uri:" + uri);
        this.retriever.setDataSource(context, uri);
    }
}
