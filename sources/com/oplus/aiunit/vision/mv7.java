package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileOperationByMediaStore.kt */
/* loaded from: classes10.dex */
public final class mv7 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<ContentProviderOperation> $ops;
    final /* synthetic */ ContentProviderResult[] $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mv7(ArrayList<ContentProviderOperation> arrayList, ContentProviderResult[] contentProviderResultArr, long j) {
        super(0);
        this.$ops = arrayList;
        this.$result = contentProviderResultArr;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("restoreTrashedFileByMediaStore:size=");
        u4c.b(this.$ops, sb, "->");
        sb.append(this.$result.length);
        sb.append(",cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
