package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gm;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class lm extends Lambda implements Function0<String> {
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ gm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lm(gm gmVar, gm.h hVar) {
        super(0);
        this.this$0 = gmVar;
        this.$decodeOption = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.this$0.f() + ".onDecode." + ((String) CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(this.$decodeOption.f4641a, new String[]{"/"}, false, 0, 6, (Object) null)));
    }
}
