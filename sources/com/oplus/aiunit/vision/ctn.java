package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterResourceDataHelper.kt */
/* loaded from: classes9.dex */
public final class ctn extends Lambda implements Function0<String> {
    final /* synthetic */ List<ftn> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ctn(List<ftn> list) {
        super(0);
        this.$list = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$list, new StringBuilder("[queryEntityByFilePath] query size: "));
    }
}
