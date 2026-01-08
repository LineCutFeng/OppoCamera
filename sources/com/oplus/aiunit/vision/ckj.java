package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchMultiModalResultAlbum.kt */
/* loaded from: classes8.dex */
public final class ckj extends nl7 {
    public static final int[] D;

    static {
        int[] iArr = new int[3];
        for (int i = 0; i < 3; i++) {
            iArr[i] = 0;
        }
        D = iArr;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ckj(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.nl7, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String R = super.R();
        if (R == null) {
            return null;
        }
        Map<DataFilterType$DataFilterProperty, Set<Integer>> j0 = j0();
        Intrinsics.checkNotNullExpressionValue(j0, "getAllFilters(...)");
        return m65.b(R, eu4.a((HashMap) j0));
    }

    @Override // com.oplus.aiunit.vision.nl7, com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.shc
    public final Integer y0() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        String R = R();
        if (R != null) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = m65.k();
            aVar.g = R;
            aVar.i = "media_type";
            aVar.m = new iw4();
            int[] iArr = (int[]) aVar.b().a();
            if (iArr != null) {
                return iArr;
            }
        }
        return D;
    }
}
