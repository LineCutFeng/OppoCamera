package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReleaseCShotHelper.kt */
@SourceDebugExtension({"SMAP\nReleaseCShotHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ExportCShotTask$dumpTaskArgs$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1087:1\n37#2,2:1088\n*S KotlinDebug\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ExportCShotTask$dumpTaskArgs$1\n*L\n1018#1:1088,2\n*E\n"})
/* loaded from: classes8.dex */
public final class th7 extends Lambda implements Function0<String> {
    final /* synthetic */ vh7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public th7(vh7 vh7) {
        super(0);
        this.this$0 = vh7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.this$0.c());
        sb.append("[#run] dump task args\n releaseCShotData: ");
        sb.append(this.this$0.f11262a);
        sb.append(",\n getDestinationFolder: ");
        sb.append(this.this$0.b());
        sb.append(",\n selectedIds: ");
        sb.append(this.this$0.c);
        sb.append(",\n selectFiles: ");
        String arrays = Arrays.toString(this.this$0.c.toArray(new cq1[0]));
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append("\n isFavorite: ");
        return lg2.c(sb, this.this$0.d, '\n');
    }
}
