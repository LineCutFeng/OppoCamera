package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.fue;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class u extends Lambda implements Function0<String> {
    final /* synthetic */ List<fue> $pathList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u(List<fue> list) {
        super(0);
        this.$pathList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "mergePersonPetAlbum: path list: " + this.$pathList + ", enable: true";
    }
}
