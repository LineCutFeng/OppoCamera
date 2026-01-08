package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UriNotifier.kt */
/* loaded from: classes9.dex */
public final class t7n extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $notifyUriParamMap;
    final /* synthetic */ String $table;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7n(String str, Map<String, String> map, Uri uri) {
        super(0);
        this.$table = str;
        this.$notifyUriParamMap = map;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyTableChange:table:" + this.$table + ",params:" + this.$notifyUriParamMap + ' ' + this.$uri;
    }
}
