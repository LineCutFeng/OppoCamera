package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;

/* compiled from: SynergyFileInfoCovert.java */
/* loaded from: classes9.dex */
public final class bol implements uw4<SynergyFileInfo, qlc> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2457a;

    public bol(Context context) {
        this.f2457a = context;
    }

    @Override // com.oplus.aiunit.vision.uw4
    public final Object a(qlc qlc, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        SynergyFileInfo synergyFileInfo = new SynergyFileInfo();
        if (z) {
            try {
                synergyFileInfo.setFilePreViewBase64(b(qlc));
            } catch (Exception e) {
                mq1.b("[covert] exception : ", e, "SynergyFileInfoCovert", null);
            }
        }
        synergyFileInfo.setFileName(a.m(qlc.w()));
        synergyFileInfo.setFileSize(qlc.x());
        synergyFileInfo.setFileUri(qlc.e());
        synergyFileInfo.setFileType(a.b(qlc.w()));
        StringBuilder sb = new StringBuilder("[covert] info = ");
        sb.append(synergyFileInfo.toString());
        sb.append("; time = ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "SynergyFileInfoCovert", null);
        return synergyFileInfo;
    }

    public final String b(qlc qlc) {
        Bitmap bitmap;
        int c;
        dka dka = (dka) ((GalleryApplication) this.f2457a.getApplicationContext()).a(dka.class);
        sxi b = txi.b(qlc);
        rxi rxi = new rxi(m6m.d(96), -1, -1, j93.f5809a, yu2.f.b, j2l.a.b);
        if (!(dka == null || b == null)) {
            try {
                pxa<Bitmap> I = dka.I(b, rxi, null, null);
                if (I != null) {
                    bitmap = I.f8733a;
                    if (bitmap == null && (c = oya.c(bitmap.getWidth(), bitmap.getHeight(), 96, 96, false)) != 0) {
                        return Base64.encodeToString(w52.d(bitmap, Bitmap.CompressFormat.JPEG, 100 / c), 0);
                    }
                    return null;
                }
            } finally {
                dka.close();
            }
        }
        bitmap = null;
        if (bitmap == null) {
            return null;
        }
        return Base64.encodeToString(w52.d(bitmap, Bitmap.CompressFormat.JPEG, 100 / c), 0);
    }
}
