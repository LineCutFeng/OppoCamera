package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class t4e extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Function3<Long, Bitmap, rba, Unit> $resultBlock;
    final /* synthetic */ long $timeMs;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Long, ? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t4e(Function3<? super Long, ? super Bitmap, ? super rba, Unit> function3, long j) {
        super(2);
        this.$resultBlock = function3;
        this.$timeMs = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        this.$resultBlock.invoke(Long.valueOf(this.$timeMs), bitmap, rba);
    }
}
