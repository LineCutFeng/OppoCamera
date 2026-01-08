package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.qyc;
import com.oplus.gallery.cobox.codec.metadata.HDRScheme;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MetadataAccessor.kt */
/* loaded from: classes8.dex */
public final class oua {

    /* renamed from: a  reason: collision with root package name */
    public qyc f8228a;

    public oua(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        this.f8228a = qyc;
    }

    public final int a() {
        Integer num;
        Object a2 = this.f8228a.a("image-compression-quality");
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 100;
    }

    public final HDRScheme b() {
        HDRScheme hDRScheme;
        Object a2 = this.f8228a.a("hdr-scheme");
        if (a2 instanceof HDRScheme) {
            hDRScheme = (HDRScheme) a2;
        } else {
            hDRScheme = null;
        }
        if (hDRScheme == null) {
            return HDRScheme.HDR_NONE;
        }
        return hDRScheme;
    }

    public final int c() {
        Integer num;
        Object a2 = this.f8228a.a("height");
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int d() {
        String str;
        int i;
        Object a2 = this.f8228a.a(ExifInterface.TAG_ORIENTATION);
        if (a2 instanceof String) {
            str = (String) a2;
        } else {
            str = null;
        }
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 1;
        }
        if (i != 1) {
            if (i == 3) {
                return 180;
            }
            if (i == 6) {
                return 90;
            }
            if (i == 8) {
                return 270;
            }
        }
        return 0;
    }

    public final int e() {
        Integer num;
        Object a2 = this.f8228a.a("width");
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public /* synthetic */ oua() {
        this(qyc.a.f9213a);
    }
}
