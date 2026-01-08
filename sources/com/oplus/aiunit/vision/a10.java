package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.aidehaze.AiDehazeProcessUnitSDK;

/* compiled from: AiDehazeProcessUnit.java */
/* loaded from: classes11.dex */
public final class a10 extends a<w00, x00, y00> {
    @NonNull
    public final Context b;
    @NonNull
    public final AiDehazeProcessUnitSDK c = new AiDehazeProcessUnitSDK();

    public a10(@NonNull Context context) {
        IPULog.i("AiDehazeProcessUnit", "AiDehazeProcessUnit");
        long currentTimeMillis = System.currentTimeMillis();
        this.b = context;
        IPULog.i("AiDehazeProcessUnit", wr3.a(currentTimeMillis, new StringBuilder("AiDehazeProcessUnit X, spend time: ")));
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    @NonNull
    public final IProcessUnitSDK c() {
        return this.c;
    }

    /* renamed from: g */
    public final int b(w00 w00, Bitmap bitmap) {
        d(w00);
        i(bitmap);
        return this.c.init(this.b);
    }

    /* renamed from: h */
    public final y00 a(x00 x00, ProcessConfig processConfig) {
        super.a(x00, processConfig);
        AiDehazeProcessUnitSDK aiDehazeProcessUnitSDK = this.c;
        aiDehazeProcessUnitSDK.processImage();
        y00 y00 = new y00();
        y00.setResultCode(((Integer) aiDehazeProcessUnitSDK.getProcessResult(z00.f12780a)).intValue());
        y00.setResultBitmap((Bitmap) aiDehazeProcessUnitSDK.getProcessResult(z00.b));
        return y00;
    }

    public final void i(Bitmap bitmap) {
        RequestKey<Bitmap> requestKey = v00.f11048a;
        AiDehazeProcessUnitSDK aiDehazeProcessUnitSDK = this.c;
        aiDehazeProcessUnitSDK.setInitParameter(requestKey, bitmap);
        aiDehazeProcessUnitSDK.setInitParameter(v00.c, Integer.valueOf((bitmap.getWidth() / 2) * 2));
        aiDehazeProcessUnitSDK.setInitParameter(v00.d, Integer.valueOf((bitmap.getHeight() / 2) * 2));
        aiDehazeProcessUnitSDK.setInitParameter(v00.b, 5);
    }
}
