package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.synergy.api.FileInfo;

/* compiled from: FileInfoCovert.java */
/* loaded from: classes9.dex */
public final class yu7 implements uw4<FileInfo, qlc> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12718a;

    public yu7(Context context) {
        this.f12718a = context;
    }

    @Override // com.oplus.aiunit.vision.uw4
    public final Object a(qlc qlc, boolean z) {
        FileInfo fileInfo = new FileInfo();
        if (z) {
            try {
                fileInfo.setFilePreViewBase64(b(qlc));
            } catch (Exception e) {
                mq1.b("[covert] exception : ", e, "FileInfoCovert", null);
            }
        }
        fileInfo.setFileName(a.m(qlc.w()));
        fileInfo.setFileSize(qlc.x());
        fileInfo.setFileUri(qlc.e());
        fileInfo.setFileType(a.b(qlc.w()));
        return fileInfo;
    }

    public final String b(qlc qlc) {
        Bitmap bitmap;
        int c;
        dka dka = (dka) ((GalleryApplication) this.f12718a.getApplicationContext()).a(dka.class);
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
