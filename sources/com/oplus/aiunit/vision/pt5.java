package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadResultCheckProcessor.kt */
/* loaded from: classes9.dex */
public final class pt5 extends u5i {
    public final tt7 c;
    public final String d;
    public final String e = "DownloadResultCheckProcessor";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pt5(tt7 tt7, String str, String str2) {
        super(str2, null);
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(str2, "businessName");
        this.c = tt7;
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.u5i
    public final String b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.u5i
    public final c5i d() {
        boolean H = bi8.H();
        tt7 tt7 = this.c;
        String str = this.d;
        if (H) {
            String c = c();
            StringBuilder a2 = yxh.a("onProcess, md5=", str, ", file=");
            a2.append(tt7.j());
            kg8.e(c, a2.toString(), null);
        }
        if (str == null || mhc.k(tt7.f(), str)) {
            return new c5i(ProcessResultCode.SUCCESS);
        }
        if (!tt7.d()) {
            kg8.o(c(), "onProcess, delete failed!", null);
        }
        return new c5i(ProcessResultCode.FAIL);
    }
}
