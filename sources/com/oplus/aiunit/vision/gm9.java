package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HEIFFileMimeTypeDetectTask.java */
/* loaded from: classes9.dex */
public final class gm9 implements ecb<List<fue>> {

    /* renamed from: a  reason: collision with root package name */
    public final List<fue> f4650a;

    public gm9(List<fue> list) {
        this.f4650a = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final List<fue> e(fcb fcb) {
        String str;
        ArrayList arrayList = new ArrayList();
        List<fue> list = this.f4650a;
        if (list != null) {
            for (fue fue : list) {
                String str2 = null;
                if (fue != null) {
                    qlc qlc = (qlc) j45.g(fue);
                    if (qlc != null) {
                        str = qlc.H();
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        qlc qlc2 = (qlc) j45.g(fue);
                        if (qlc2 != null) {
                            str2 = qlc2.w();
                        }
                        str2 = w85.j(str2).outMimeType;
                    } else {
                        str2 = str;
                    }
                }
                if (t0d.i(str2)) {
                    arrayList.add(fue);
                }
            }
        }
        return arrayList;
    }
}
