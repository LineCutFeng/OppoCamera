package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.result.ocr.OcrCompatResult;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ce implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2753a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ce(Bitmap bitmap, de deVar, Bitmap bitmap2) {
        this.b = bitmap;
        this.d = deVar;
        this.c = bitmap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Integer num;
        Integer num2;
        int i = this.f2753a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Bitmap bitmap2 = (Bitmap) obj3;
                de deVar = (de) obj2;
                Bitmap bitmap3 = (Bitmap) obj;
                Intrinsics.checkNotNullParameter(deVar, "this$0");
                if (bitmap2 != null) {
                    boolean z = true;
                    if (!bitmap2.isRecycled()) {
                        bitmap = bitmap2;
                    } else {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        if (bitmap3 == null || !bitmap3.isRecycled()) {
                            z = false;
                        }
                        if (z) {
                            deVar.getClass();
                            return;
                        }
                        Application application = deVar.d;
                        boolean booleanValue = ((Boolean) deVar.y.getValue()).booleanValue();
                        Intrinsics.checkNotNullParameter(application, "context");
                        LazyKt.lazy(new oc(booleanValue));
                        LazyKt.lazy(new nc(application));
                        Intrinsics.checkNotNullParameter(bitmap2, "overlayBitmap");
                        if (bitmap3 != null) {
                            num = Integer.valueOf(bitmap3.getWidth());
                        } else {
                            num = null;
                        }
                        if (bitmap3 != null) {
                            num2 = Integer.valueOf(bitmap3.getHeight());
                        } else {
                            num2 = null;
                        }
                        pc pcVar = new pc(new mc(bitmap3, bitmap2, num, num2));
                        deVar.j = pcVar;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(deVar, Dispatchers.getMain(), null, new qe(deVar, pcVar, null), 2, null);
                        return;
                    }
                }
                deVar.getClass();
                return;
            default:
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj3;
                OcrCompatResult ocrCompatResult = (OcrCompatResult) obj;
                e32 e32 = (e32) obj2;
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                Intrinsics.checkNotNullParameter(e32, "$bitmapCompressor");
                OCRResult ocrResult = ocrCompatResult.getOcrResult();
                if (ocrResult == null) {
                    ocrResult = new OCRResult();
                }
                xud xud = new xud(ocrResult, ocrCompatResult.getAllText());
                e32.b(xud);
                aVar.a(xud);
                return;
        }
    }

    public /* synthetic */ ce(SuperTextStatic.a aVar, OcrCompatResult ocrCompatResult, e32 e32) {
        this.b = aVar;
        this.c = ocrCompatResult;
        this.d = e32;
    }
}
