package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelAlbumFunctionHelper.kt */
/* loaded from: classes8.dex */
public final class xvm extends Lambda implements Function0<String> {
    final /* synthetic */ String $name;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xvm(String str) {
        super(0);
        this.$name = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "renameTravelAlbumName, result:true, new name:" + this.$name;
    }
}
