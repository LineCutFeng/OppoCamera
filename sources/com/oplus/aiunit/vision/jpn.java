package com.oplus.aiunit.vision;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: WatermarkCameraSettingOperator.kt */
/* loaded from: classes10.dex */
public final class jpn extends Lambda implements Function1<File, Unit> {
    final /* synthetic */ Ref.ObjectRef<String> $bitmapName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jpn(Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$bitmapName = objectRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(File file) {
        invoke(file);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public final void invoke(File file) {
        Intrinsics.checkNotNullParameter(file, "targetFile");
        this.$bitmapName.element = file.getName();
    }
}
