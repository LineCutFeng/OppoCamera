package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.net.Uri;
import android.util.Size;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* compiled from: MediaItemExt.kt */
@SourceDebugExtension({"SMAP\nMediaItemExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaItemExt.kt\ncom/oplus/gallery/business_lib/model/data/base/item/MediaItemExtKt\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,680:1\n46#2,3:681\n46#2,3:684\n46#2,3:687\n46#2,3:690\n*S KotlinDebug\n*F\n+ 1 MediaItemExt.kt\ncom/oplus/gallery/business_lib/model/data/base/item/MediaItemExtKt\n*L\n356#1:681,3\n357#1:684,3\n367#1:687,3\n368#1:690,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vlc {

    /* compiled from: MediaItemExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isClickedPassGoogleWalletButton:" + this.$it;
        }
    }

    /* compiled from: MediaItemExt.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isOriginalFile> isOriginalFile=" + this.$it;
        }
    }

    public static final lxb A(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc instanceof lxb) {
            return (lxb) qlc;
        }
        if (qlc instanceof co7) {
            qwb l0 = ((co7) qlc).l0();
            if (l0 != null) {
                return A(l0);
            }
        } else if (qlc instanceof a0n) {
            qwb l02 = ((a0n) qlc).l0();
            if (l02 != null) {
                return A(l02);
            }
        } else if (qlc instanceof nik) {
            return ((nik) qlc).g0();
        }
        return null;
    }

    public static final qlc B(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc instanceof co7) {
            return ((co7) qlc).l0();
        }
        if (qlc instanceof a0n) {
            return ((a0n) qlc).l0();
        }
        return qlc;
    }

    public static final wy4 a(int i, qlc qlc, int i2) {
        wy4 wy4;
        boolean z;
        String o;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc.W()) {
            boolean z2 = true;
            if (i <= 0 || i2 <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String o2 = qlc.o();
                if (!(o2 == null || o2.length() == 0)) {
                    z2 = false;
                }
                if (!z2 && (o = qlc.o()) != null) {
                    CropRatio c = c(i, qlc, i2);
                    Iterator<wy4> it = yy4.a.b(o).f12764a.iterator();
                    while (it.hasNext()) {
                        wy4 = it.next();
                        if (Intrinsics.areEqual(wy4.f11904a, c.getTypeName())) {
                            break;
                        }
                    }
                }
            }
        }
        wy4 = null;
        if (wy4 == null) {
            return null;
        }
        Rect rect = wy4.b;
        int i3 = wy4.c;
        int i4 = wy4.d;
        Rect o3 = w52.o(i3, i4, rect);
        Intrinsics.checkNotNullExpressionValue(o3, "enlargeCropRect(...)");
        return new wy4(i3, o3, wy4.f11904a, i4);
    }

    public static final float b(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "it");
        float R = ((float) qlc.R()) / ((float) qlc.y());
        if (qlc.K() == 90 || qlc.K() == 270) {
            return ((float) 1) / R;
        }
        return R;
    }

    public static final CropRatio c(int i, qlc qlc, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc.W()) {
            if (i <= 0 || i2 <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                CropRatio.b bVar = CropRatio.Companion;
                int g = g(qlc);
                bVar.getClass();
                return CropRatio.b.b(i, i2, g);
            }
        }
        return CropRatio.RATIO_1_1;
    }

    public static final int d(qlc qlc) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        int i = 3;
        if (qlc.G() == 3) {
            return h(qlc);
        }
        if (r(qlc)) {
            Intrinsics.checkNotNullParameter(qlc, "<this>");
            if (!r(qlc) || !ehc.i(qlc.i, 256)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return 4;
            }
            if (n(qlc) || q(qlc)) {
                return 2;
            }
            return 1;
        }
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        if (p(qlc)) {
            i = 2;
        } else if (!w(qlc)) {
            i = 1;
        }
        return i;
    }

    public static final Size e(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        int R = qlc.R();
        int y = qlc.y();
        if (90 == qlc.K() || 270 == qlc.K()) {
            R = qlc.y();
            y = qlc.R();
        }
        return new Size(R, y);
    }

    public static final Uri f(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        Uri h = wnc.h(qlc.G(), qlc.w(), String.valueOf(qlc.F()));
        if (h == null) {
            return qlc.e();
        }
        return h;
    }

    public static final int g(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (x(qlc)) {
            return 0;
        }
        return qlc.K();
    }

    public static final int h(qlc qlc) {
        String str;
        Integer num;
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        qlc.c v = qlc.v();
        Integer num2 = null;
        if (v != null) {
            str = ((qlc.b) v).a("7");
        } else {
            str = null;
        }
        if (t0d.g(str)) {
            return 4;
        }
        qlc.c v2 = qlc.v();
        if (v2 != null) {
            num = ((qlc.b) v2).c("2");
        } else {
            num = null;
        }
        if (num != null) {
            if (num.intValue() == 7) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return 2;
            }
        }
        qlc.c v3 = qlc.v();
        if (v3 != null) {
            num2 = ((qlc.b) v3).c("3");
        }
        if (num2 != null && num2.intValue() == 4096) {
            return 8;
        }
        if (num2 != null && num2.intValue() == 8192) {
            return 16;
        }
        return 1;
    }

    public static final boolean i(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc.O(128) == 128) {
            return true;
        }
        return false;
    }

    public static final boolean j(qlc qlc) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (((qlc.u() >> 46) & 3) == 3) {
            z = true;
        } else {
            z = false;
        }
        kg8.c("MediaItemExt", 3, new a(z));
        return z;
    }

    public static final boolean k(qlc.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return t0d.g(((qlc.b) cVar).a("7"));
    }

    public static final boolean l(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc.O(FileUtils.ONE_GB) == FileUtils.ONE_GB) {
            return true;
        }
        return false;
    }

    public static final boolean m(qwb qwb) {
        Intrinsics.checkNotNullParameter(qwb, "<this>");
        if (p(qwb) || w(qwb)) {
            return true;
        }
        return false;
    }

    public static final boolean n(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (!r(qlc) || (!ehc.i(qlc.u(), 128) && !ehc.i(qlc.u(), 256))) {
            return false;
        }
        return true;
    }

    public static final boolean o(qlc qlc) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        Integer num3 = 0;
        if (!r(qlc) || !ehc.i(qlc.Q(), 8192)) {
            return false;
        }
        qlc.c v = qlc.v();
        Integer num4 = null;
        if (v != null) {
            num = ((qlc.b) v).c("14");
        } else {
            num = null;
        }
        if (num == null) {
            kg8.K("MediaItemExt", "getOrLog: isHighRes4kOlive.width is null.", null);
            num = null;
        }
        if (num == null) {
            num = num3;
        }
        int intValue = num.intValue();
        qlc.c v2 = qlc.v();
        if (v2 != null) {
            num2 = ((qlc.b) v2).c(TrackHelper.VALUE_SOURCE_IS_IM);
        } else {
            num2 = null;
        }
        if (num2 == null) {
            kg8.K("MediaItemExt", "getOrLog: isHighRes4kOlive.height is null.", null);
        } else {
            num4 = num2;
        }
        if (num4 != null) {
            num3 = num4;
        }
        int intValue2 = num3.intValue();
        int i = intValue * intValue2;
        if (Math.max(intValue, intValue2) < 3832 || i < 8246464) {
            return false;
        }
        return true;
    }

    public static final boolean p(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        return ehc.i(qlc.Q(), 262144);
    }

    public static final boolean q(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (!r(qlc) || h(qlc) != 2) {
            return false;
        }
        return true;
    }

    public static final boolean r(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc.O(134217728) != 134217728 || !t0d.k(qlc.H())) {
            return false;
        }
        return true;
    }

    public static final boolean s(qlc qlc) {
        boolean z;
        MediaObject mediaObject;
        if (qlc == null) {
            return false;
        }
        qlc B = B(qlc);
        if (B == null || B.g != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        MediaObject A = A(qlc);
        if (A == null) {
            if (!(qlc instanceof nik) || !x(qlc)) {
                mediaObject = null;
            } else {
                mediaObject = (nik) qlc;
            }
            A = mediaObject;
        }
        if (A == null || !Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static final boolean t(qlc qlc) {
        qlc B;
        boolean z = false;
        if (qlc == null || (B = B(qlc)) == null) {
            kg8.K("MediaItemExt", "<isOriginalFile> mediaItem is null, return false.", null);
            return false;
        }
        if (B.D() == 8) {
            z = true;
        }
        kg8.i("MediaItemExt", new b(z), 2);
        return z;
    }

    public static final boolean u(qlc qlc) {
        if (!qlc.X() || !Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean v(com.oplus.aiunit.vision.qlc r13) {
        /*
        // Method dump skipped, instructions count: 268
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vlc.v(com.oplus.aiunit.vision.qlc):boolean");
    }

    public static final boolean w(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (ehc.i(qlc.Q(), 2097152) || ehc.i(qlc.Q(), 536870912)) {
            return true;
        }
        return false;
    }

    public static final boolean x(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        boolean z = false;
        if (qlc.G() == 0) {
            String H = qlc.H();
            if (H == null || StringsKt.isBlank(H)) {
                z = true;
            }
            if (!z) {
                return t0d.n(qlc.H());
            }
            rue rue = z1n.f12811a;
            return z1n.j(qlc.b);
        } else if (qlc.G() == 3) {
            return true;
        } else {
            return false;
        }
    }

    public static final uvb y(qlc qlc) {
        qwb l0;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc instanceof uvb) {
            return (uvb) qlc;
        }
        if (qlc instanceof co7) {
            qwb l02 = ((co7) qlc).l0();
            if (l02 != null) {
                return y(l02);
            }
        } else if ((qlc instanceof a0n) && (l0 = ((a0n) qlc).l0()) != null) {
            return y(l0);
        }
        return null;
    }

    public static final qwb z(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (qlc instanceof co7) {
            qwb l0 = ((co7) qlc).l0();
            if (l0 != null) {
                return z(l0);
            }
            return null;
        } else if (qlc instanceof a0n) {
            qwb l02 = ((a0n) qlc).l0();
            if (l02 != null) {
                return z(l02);
            }
            return null;
        } else if (qlc instanceof qwb) {
            return (qwb) qlc;
        } else {
            return null;
        }
    }
}
