package com.oplus.gallery.frameextractor_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.FileDescriptor;
import kotlin.Metadata;

/* compiled from: FrameExtractor.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J0\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000bH&¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/FrameExtractor;", "", "extractFrames", "Landroid/graphics/Bitmap;", "timeUs", "", "option", "", "width", "height", "extractMetadata", "", "keyCode", "release", "", "setDataSource", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "fd", "Ljava/io/FileDescriptor;", "path", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public interface FrameExtractor {

    /* compiled from: FrameExtractor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Bitmap extractFrames$default(FrameExtractor frameExtractor, long j, int i, int i2, int i3, int i4, Object obj) {
            int i5;
            int i6;
            if (obj == null) {
                if ((i4 & 2) != 0) {
                    i5 = 0;
                } else {
                    i5 = i;
                }
                if ((i4 & 4) != 0) {
                    i6 = 0;
                } else {
                    i6 = i2;
                }
                if ((i4 & 8) != 0) {
                    i3 = 2;
                }
                return frameExtractor.extractFrames(j, i5, i6, i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extractFrames");
        }
    }

    Bitmap extractFrames(long j, int i);

    Bitmap extractFrames(long j, int i, int i2, int i3);

    String extractMetadata(int i);

    void release();

    void setDataSource(Context context, Uri uri);

    void setDataSource(FileDescriptor fileDescriptor);

    void setDataSource(String str);
}
