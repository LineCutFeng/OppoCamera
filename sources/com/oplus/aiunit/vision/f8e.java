package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nOliveWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator$removeWatermarkTargetPictureNormal$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,729:1\n1#2:730\n*E\n"})
/* loaded from: classes9.dex */
public final class f8e extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Ref.ObjectRef<Bundle> $coverBundle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f8e(Ref.ObjectRef<Bundle> objectRef) {
        super(1);
        this.$coverBundle = objectRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.os.Bundle, T] */
    public final void invoke(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        this.$coverBundle.element = uic.a(FontsContractCompat.Columns.RESULT_CODE, ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8);
        kg8.l("OliveWatermarkOperator", 3, "[removeWatermarkTargetPictureNormal] removeCoverWatermark err = ", th);
    }
}
