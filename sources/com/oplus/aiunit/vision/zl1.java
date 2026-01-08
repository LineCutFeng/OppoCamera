package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: BaseAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class zl1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $resultCode;
    final /* synthetic */ Map<String, Object> $resultMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zl1(String str, Map<String, ? extends Object> map) {
        super(0);
        this.$resultCode = str;
        this.$resultMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onReceiveAlbumShowOnTimeLinePageResult :55 on complete, resultCode:" + this.$resultCode + Soundex.SILENT_MARKER + this.$resultMap;
    }
}
