package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class f9k extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Uri> $shareUris;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9k(ArrayList<Uri> arrayList, String str) {
        super(0);
        this.$shareUris = arrayList;
        this.$type = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("shareUris size: ");
        u4c.b(this.$shareUris, sb, ", type: ");
        sb.append(this.$type);
        return sb.toString();
    }
}
