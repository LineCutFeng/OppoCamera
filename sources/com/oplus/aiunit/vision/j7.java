package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$executeVerifying$10\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2043:1\n1726#2,3:2044\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$executeVerifying$10\n*L\n1188#1:2044,3\n*E\n"})
/* loaded from: classes10.dex */
public final class j7 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<w15, List<w15>> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j7(Map<w15, List<w15>> map) {
        super(0);
        this.$result = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        boolean z;
        StringBuilder sb = new StringBuilder("executeVerifying: after verifying, result size = ");
        q62.b(this.$result, sb, " , isEmpty = ");
        boolean z2 = true;
        if (!this.$result.isEmpty() && !this.$result.values().isEmpty()) {
            Collection<List<w15>> values = this.$result.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator<T> it = values.iterator();
                while (it.hasNext()) {
                    if (!((List) it.next()).isEmpty()) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                z2 = false;
            }
        }
        sb.append(z2);
        return sb.toString();
    }
}
