package com.oplus.aiunit.vision;

import android.util.Log;
import com.cvimage.cvinpainting.CvInpaintingJNILib;
import com.oplus.aiunit.vision.na1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: MagicEliminateInitJob.kt */
/* loaded from: classes10.dex */
public final class p2c implements na1.b<Unit> {
    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final Unit b(na1.d dVar) {
        Object obj;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            synchronized (b25.f2193a) {
                a25 a25 = (a25) b25.b.getValue();
                i = 0;
                if (a25.f1758a != -1) {
                    Log.w("CV_INPAINTING", "Inpainting has been init!");
                } else {
                    int[] iArr = a25.b;
                    a25.f1758a = CvInpaintingJNILib.initCvInpaintingFromBuffer(iArr);
                    i = iArr[0];
                }
            }
            obj = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("MagicEliminateInitJob", "[onRun] init CvIpainting error", r4);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return true;
    }
}
