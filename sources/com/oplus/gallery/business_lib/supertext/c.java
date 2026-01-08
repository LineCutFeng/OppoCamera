package com.oplus.gallery.business_lib.supertext;

import com.oplus.aiunit.vision.e32;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n4c;
import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.wy5;
import com.oplus.aiunit.vision.xud;
import com.oplus.gallery.business_lib.supertext.SuperTextOcrAbility;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<o90> {
    final /* synthetic */ int $imageAreaInPixel;
    final /* synthetic */ String $path;
    final /* synthetic */ float $rotateDegrees;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, String str, float f, int i) {
        super(0);
        this.this$0 = aVar;
        this.$path = str;
        this.$rotateDegrees = f;
        this.$imageAreaInPixel = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final o90 invoke() {
        Object obj;
        SuperTextOcrAbility superTextOcrAbility = this.this$0.b;
        if (superTextOcrAbility == null) {
            return null;
        }
        String str = this.$path;
        float f = this.$rotateDegrees;
        SuperTextOcrAbility.EngineDeviceType engineDeviceType = SuperTextOcrAbility.EngineDeviceType.GPU;
        SuperTextOcrAbility.EngineDeviceType engineDeviceType2 = SuperTextOcrAbility.EngineDeviceType.CPU;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(engineDeviceType, "engineDetectType");
        Intrinsics.checkNotNullParameter(engineDeviceType2, "engineRecognizeType");
        kg8.e("SuperTextOcrAbility", "ocrPathSync: " + que.b.a(str), null);
        qi8.d("SuperTextOcrAbility.ocrPathSync.RotateAngle");
        long currentTimeMillis = System.currentTimeMillis();
        superTextOcrAbility.b(engineDeviceType, engineDeviceType2);
        try {
            Result.Companion companion = Result.Companion;
            SuperTextStatic superTextStatic = superTextOcrAbility.f13599a;
            superTextStatic.getClass();
            Intrinsics.checkNotNullParameter(str, "path");
            obj = Result.m99constructorimpl(superTextStatic.b(new e32(superTextStatic.f16027a, str, f, superTextStatic.b), true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            n4c.b(r1, new StringBuilder("ocrBitmapSyncWithPath, fail:"), "SuperTextOcrAbility", null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        xud xud = (xud) obj;
        qi8.g();
        wy5.a(currentTimeMillis, new StringBuilder("ocrPathSync rotateAngle cost time = "), " ms", "SuperTextOcrAbility", null);
        if (xud == null) {
            return null;
        }
        int i = this.$imageAreaInPixel;
        o90 o90 = new o90(xud);
        o90.a(i);
        return o90;
    }
}
