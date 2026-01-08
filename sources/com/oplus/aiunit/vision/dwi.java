package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Size;

/* compiled from: ResolutionHelper.java */
/* loaded from: classes11.dex */
public final class dwi {
    public static final Size b;
    public static final Size[] c;

    /* renamed from: a  reason: collision with root package name */
    public Size f3449a;

    /* compiled from: ResolutionHelper.java */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final dwi f3450a = new dwi();
    }

    static {
        Size b2 = ewi.b("480p");
        b = b2;
        c = new Size[]{b2, ewi.b("720p"), ewi.b("1080p"), ewi.b("2K"), ewi.b("4K")};
    }

    public dwi() {
        int i;
        this.f3449a = new Size(0, 0);
        Size size = new Size(0, 0);
        int codecCount = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < codecCount; i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (!codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("video/hevc")) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = codecInfoAt.getCapabilitiesForType("video/hevc").getVideoCapabilities();
                        Size size2 = new Size(videoCapabilities.getSupportedWidths().getUpper().intValue(), videoCapabilities.getSupportedHeights().getUpper().intValue());
                        if (size.getHeight() * size.getWidth() < size2.getHeight() * size2.getWidth()) {
                            size = size2;
                        }
                    }
                }
            }
        }
        int height = size.getHeight() * size.getWidth();
        if (height == 0) {
            kg8.o("ResolutionHelper", "initialize failed! no HEVC decoding support", null);
            return;
        }
        Size[] sizeArr = c;
        int i3 = 0;
        int i4 = 0;
        for (Size size3 : sizeArr) {
            int width = size3.getWidth();
            int height2 = size3.getHeight();
            int i5 = width * height2;
            if (i5 <= height && ((i = i3 * i4) == 0 || i5 >= i)) {
                i4 = height2;
                i3 = width;
            }
        }
        this.f3449a = new Size(i3, i4);
        kg8.e("ResolutionHelper", "initialize success! max supported resolution = " + this.f3449a, null);
    }
}
