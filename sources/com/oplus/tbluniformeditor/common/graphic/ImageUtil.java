package com.oplus.tbluniformeditor.common.graphic;

import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;

/* loaded from: classes12.dex */
public final class ImageUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16202a = 0;

    /* loaded from: classes12.dex */
    public enum ImageType {
        TYPE_JPG("jpg"),
        TYPE_PNG(NveEffectUtil.FILTER_PNG_SUFFIX),
        TYPE_GIF("gif"),
        TYPE_TIFF("tiff"),
        TYPE_BMP("bmp"),
        TYPE_WEBP("webp"),
        TYPE_ICO("ico"),
        TYPE_UNKNOWN("unknown");
        
        final String mValue;

        ImageType(String str) {
            this.mValue = str;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    static {
        e93.b("ImageUtil");
    }
}
