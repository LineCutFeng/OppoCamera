package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$array;
import com.oplus.aiunit.vision.tdj;

/* compiled from: KinmenAndLianjiangInterceptor.java */
/* loaded from: classes11.dex */
public final class vfb implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11235a;

    public vfb(Context context) {
        this.f11235a = context;
    }

    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        boolean z;
        ix2 ix2 = (ix2) bVar.c;
        Context context = this.f11235a;
        Resources resources = context.getResources();
        String[] stringArray = resources.getStringArray(R$array.fujian_to_match);
        int length = stringArray.length;
        boolean z2 = false;
        int i = 0;
        loop0: while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            String str = stringArray[i];
            if (!TextUtils.isEmpty(ix2.f) && ix2.f.contains(str)) {
                String[] stringArray2 = resources.getStringArray(R$array.kinmen_to_match);
                for (String str2 : stringArray2) {
                    if (!TextUtils.isEmpty(ix2.c) && ix2.c.contains(str2)) {
                        z = true;
                        break loop0;
                    }
                }
                continue;
            }
            i++;
        }
        if (!z) {
            Resources resources2 = context.getResources();
            String[] stringArray3 = resources2.getStringArray(R$array.fujian_to_match);
            int length2 = stringArray3.length;
            int i2 = 0;
            loop2: while (true) {
                if (i2 >= length2) {
                    break;
                }
                String str3 = stringArray3[i2];
                if (!TextUtils.isEmpty(ix2.f) && ix2.f.contains(str3)) {
                    String[] stringArray4 = resources2.getStringArray(R$array.lianjiang_to_match);
                    for (String str4 : stringArray4) {
                        if (!TextUtils.isEmpty(ix2.c) && ix2.c.contains(str4)) {
                            z2 = true;
                            break loop2;
                        }
                    }
                    continue;
                }
                i2++;
            }
            if (!z2) {
                return (String) bVar.a(ix2);
            }
        }
        return ix2.c;
    }
}
