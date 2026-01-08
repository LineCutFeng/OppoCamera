package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ewi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TopActionbarSection.kt */
@SourceDebugExtension({"SMAP\nTopActionbarSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopActionbarSection.kt\ncom/oplus/gallery/videoeditorpage/video/section/TopActionbarSection$oliveFpsList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,598:1\n766#2:599\n857#2,2:600\n*S KotlinDebug\n*F\n+ 1 TopActionbarSection.kt\ncom/oplus/gallery/videoeditorpage/video/section/TopActionbarSection$oliveFpsList$2\n*L\n254#1:599\n254#1:600,2\n*E\n"})
/* loaded from: classes11.dex */
public final class rjm extends Lambda implements Function0<List<? extends ewi.a>> {
    final /* synthetic */ ojm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rjm(ojm ojm) {
        super(0);
        this.this$0 = ojm;
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.ewi$a>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends ewi.a> invoke() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) this.this$0.t.getValue()) {
            if (((ewi.a) obj).c <= 60) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
