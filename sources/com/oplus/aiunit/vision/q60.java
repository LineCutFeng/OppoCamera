package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.t2a;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class q60 extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Function3<Bitmap, rba, Boolean, Unit> $onAlgoStartedCallback;
    final /* synthetic */ o60 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q60(o60 o60, Function3<? super Bitmap, ? super rba, ? super Boolean, Unit> function3) {
        super(2);
        this.this$0 = o60;
        this.$onAlgoStartedCallback = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        boolean z;
        qlc qlc;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        xk4.a(bitmap);
        xpa xpa = this.this$0.c;
        boolean d = d6b.d(xpa);
        boolean z2 = true;
        if (!(xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
            Intrinsics.checkNotNullParameter(qlc, "<this>");
            if (ehc.i(qlc.u(), 2048)) {
                z = true;
                if (!z && !d) {
                    z2 = false;
                }
                this.$onAlgoStartedCallback.invoke(bitmap, rba, Boolean.valueOf(z2));
                o60 o60 = this.this$0;
                o60.getClass();
                z60 z60 = new z60(new m60(60000, z2));
                o60.e = z60;
                t2a.a.a(o60.b, z60, OperatingType.RECORD_AND_EFFECT, new r60(o60), 4);
            }
        }
        z = false;
        if (!z) {
            z2 = false;
        }
        this.$onAlgoStartedCallback.invoke(bitmap, rba, Boolean.valueOf(z2));
        o60 o60 = this.this$0;
        o60.getClass();
        z60 z60 = new z60(new m60(60000, z2));
        o60.e = z60;
        t2a.a.a(o60.b, z60, OperatingType.RECORD_AND_EFFECT, new r60(o60), 4);
    }
}
