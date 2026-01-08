package com.oplus.gallery.videoeditor.utils;

import android.media.MediaCodecInfo;
import android.util.Size;
import com.oplus.aiunit.vision.e3l;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qgn;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.z64;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoSpecStrategy.kt */
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f15600a = new a();

    /* compiled from: VideoSpecStrategy.kt */
    /* renamed from: com.oplus.gallery.videoeditor.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1025a extends Lambda implements Function0<String> {
        final /* synthetic */ String $dumpedCapabilities;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1025a(String str) {
            super(0);
            this.$dumpedCapabilities = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("[processSpecification] capability: {"), this.$dumpedCapabilities, '}');
        }
    }

    /* compiled from: VideoSpecStrategy.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ fin $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fin fin) {
            super(0);
            this.$this_apply = fin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processSpec: reduce final: " + this.$this_apply;
        }
    }

    public static fin b(fin fin, VideoResolutionType videoResolutionType) {
        int i = fin.f4158a;
        int i2 = fin.b;
        double min = Math.min(((double) Math.min(videoResolutionType.getWidth(), videoResolutionType.getHeight())) / ((double) Math.min(i, i2)), ((double) Math.max(videoResolutionType.getWidth(), videoResolutionType.getHeight())) / ((double) Math.max(i, i2)));
        if (min >= 1.0d) {
            return fin;
        }
        kg8.b("VideoSpecificationStrategy", 3, "[resolutionLimit] too large resolution, shrink percent:" + min + " limitType:" + videoResolutionType);
        return fin.a(fin, tgc.a(Double.valueOf(((double) i) * min)), tgc.a(Double.valueOf(((double) i2) * min)), 0.0f, 12);
    }

    public final fin a(String str, fin fin, e3l e3l) {
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(fin, "spec");
        Intrinsics.checkNotNullParameter(e3l, "options");
        fin fin2 = null;
        if (fin.b > 0 && (i = fin.f4158a) > 0) {
            float f = fin.c;
            if (f > 0.0f) {
                qgn qgn = new qgn(str, false, false);
                Intrinsics.checkNotNullParameter(qgn, "options");
                MediaCodecInfo.VideoCapabilities c = z64.c(qgn);
                if (c == null) {
                    str2 = null;
                } else {
                    str2 = "dumpVideoCapabilities: " + qgn + ", supportedWidths: " + c.getSupportedWidths() + " (alignment: " + c.getWidthAlignment() + "), supportedHeights: " + c.getSupportedHeights() + " (alignment: " + c.getHeightAlignment() + "), supportedFrameRates: " + c.getSupportedFrameRates();
                }
                kg8.c("VideoSpecificationStrategy", 3, new C1025a(str2));
                if (z64.e(str, fin)) {
                    return fin;
                }
                VideoResolutionType.b bVar = VideoResolutionType.Companion;
                int i2 = fin.b;
                Size size = new Size(i, i2);
                bVar.getClass();
                VideoResolutionType a2 = VideoResolutionType.b.a(size);
                fin fin3 = new fin(i, i2, f, null);
                while (true) {
                    boolean z = e3l.f3529a;
                    boolean z2 = e3l.b;
                    if (!z && !z2) {
                        break;
                    }
                    if (z) {
                        if (a2.ordinal() <= 0) {
                            break;
                        }
                        a2 = (VideoResolutionType) VideoResolutionType.getEntries().get(a2.ordinal() - 1);
                        fin3 = b(fin.a(fin3, 0, 0, f, 11), a2);
                        if (!z64.e(str, fin3)) {
                            if (!z2 && a2.ordinal() <= 0) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z2) {
                        do {
                            float f2 = fin3.c / ((float) 2);
                            if (((double) f2) <= 28.0d) {
                                break;
                            }
                            fin3 = fin.a(fin3, 0, 0, f2, 11);
                        } while (!z64.e(str, fin3));
                        if (!e3l.f3529a) {
                            break;
                        }
                    }
                }
                fin b2 = b(fin.a(fin, 0, 0, fin3.c, 11), a2);
                if (z64.e(str, b2)) {
                    fin2 = b2;
                }
                kg8.c("VideoSpecificationStrategy", 3, new b(fin2));
                return fin2;
            }
        }
        kg8.l("VideoSpecificationStrategy", 3, "[processSpecification] error: video specification is invalid. specification = " + fin, null);
        return null;
    }
}
