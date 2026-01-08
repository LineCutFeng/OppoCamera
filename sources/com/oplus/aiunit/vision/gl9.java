package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class gl9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<List<w15>> $faceInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gl9(Ref.ObjectRef<List<w15>> objectRef) {
        super(0);
        this.$faceInfoList = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$faceInfoList.element, new StringBuilder("deltaScan faceInfoList.size: "));
    }
}
