package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import okhttp3.Response;

/* compiled from: BitmapResponseConvert.java */
/* loaded from: classes10.dex */
public final class j52 extends vvd<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final s6i f5753a;
    public final fae b;

    public j52(s6i s6i, fae fae) {
        this.f5753a = s6i;
        this.b = fae;
    }

    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        String header = response.header("OCLOUD-HANDLE-BEGIN-TIME");
        String header2 = response.header("OCLOUD-HANDLE-END-TIME");
        if (!(header == null || header2 == null)) {
            this.b.a(Long.parseLong(header), Long.parseLong(header2));
        }
        if (response.body() != null) {
            boolean[] zArr = {false};
            Bitmap decodeStream = BitmapFactory.decodeStream(new ryi(response.body(), new s6i(zArr) { // from class: com.oplus.aiunit.vision.i52
                public final /* synthetic */ boolean[] b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.s6i
                public final void a(long j, long j2, boolean z) {
                    j52 j52 = j52.this;
                    j52.getClass();
                    this.b[0] = z;
                    j52.f5753a.a(j, j2, z);
                }
            }).source().inputStream());
            if (zArr[0]) {
                return decodeStream;
            }
        }
        return null;
    }
}
