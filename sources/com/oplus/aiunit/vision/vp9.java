package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.jni.uhdr.UHdrConverter;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageDrawable.kt */
/* loaded from: classes10.dex */
public final class vp9 {

    /* compiled from: HdrImageDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "convertToGainmap failed";
        }
    }

    @RequiresApi(34)
    public static final Gainmap a(up9 up9, Bitmap bitmap) {
        byte[] bArr;
        Gainmap localHdrToUltraHdr;
        Intrinsics.checkNotNullParameter(up9, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "source");
        Object metadata = up9.b.getMetadata();
        if (metadata instanceof byte[]) {
            bArr = (byte[]) metadata;
        } else {
            bArr = null;
        }
        if (bArr != null && (localHdrToUltraHdr = UHdrConverter.INSTANCE.localHdrToUltraHdr(bArr, up9.f10921a, bitmap)) != null) {
            return localHdrToUltraHdr;
        }
        kg8.s(up9.c, 3, null, a.INSTANCE, 4);
        return null;
    }

    public static final boolean b(rba rba) {
        Intrinsics.checkNotNullParameter(rba, "<this>");
        if (rba.f().isRecycled() || rba.getMetadata().size() <= 0) {
            return false;
        }
        return true;
    }

    @RequiresApi(34)
    public static final Gainmap c(Bitmap bitmap, Bitmap bitmap2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "lHdrMask");
        Intrinsics.checkNotNullParameter(bitmap2, "source");
        return UHdrConverter.INSTANCE.localHdrToUltraHdr(bArr, bitmap, bitmap2);
    }

    public static final up9 d(Gainmap gainmap) {
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        if (!h01.c()) {
            return null;
        }
        Bitmap gainmapContents = gainmap.getGainmapContents();
        Intrinsics.checkNotNullExpressionValue(gainmapContents, "getGainmapContents(...)");
        return new up9(gainmapContents, new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.e(gainmap)));
    }
}
