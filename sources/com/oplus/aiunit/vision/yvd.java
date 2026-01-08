package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.tdj;
import java.util.List;

/* compiled from: OldDeviceDisputingInterceptor.java */
/* loaded from: classes11.dex */
public final class yvd extends zm5 {
    @Override // com.oplus.aiunit.vision.zm5
    public final boolean c(ix2 ix2, String str) {
        if (super.c(ix2, str) || zm5.d(str, ix2.g)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.zm5
    public final String f(tdj.b bVar) {
        yl4 yl4;
        boolean z;
        gho gho = this.f13055a;
        if (gho != null) {
            yl4 = (yl4) gho.b;
        } else {
            yl4 = null;
        }
        ix2 ix2 = (ix2) bVar.c;
        if (yl4 != null) {
            if (TextUtils.isEmpty(ix2.g) || !TextUtils.isEmpty(ix2.f) || !TextUtils.isEmpty(ix2.e) || !TextUtils.isEmpty(ix2.d) || !TextUtils.isEmpty(ix2.c)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                List<String> b = yl4.b();
                if (!zm5.e(b)) {
                    for (String str : b) {
                        if (zm5.d(str, ix2.g)) {
                            return "";
                        }
                    }
                }
                return super.f(bVar);
            }
        }
        m0c.f("OldDeviceDisputingInterceptor", new xvd(0));
        return super.f(bVar);
    }
}
