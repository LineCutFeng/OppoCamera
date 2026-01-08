package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaStoreDataVisitor.kt */
/* loaded from: classes9.dex */
public final class jnc extends Lambda implements Function0<String> {
    final /* synthetic */ List<a> $deleteData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jnc(List<a> list) {
        super(0);
        this.$deleteData = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$deleteData, new StringBuilder("syncDownloadDelete, deleteData="));
    }
}
