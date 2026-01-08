package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ICompletionAbility.kt */
/* loaded from: classes7.dex */
public final class r95 implements f7a {

    /* renamed from: a  reason: collision with root package name */
    public final List<Pair<String, String>> f9337a = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("春天", "3,5"), TuplesKt.to("春季", "3,5"), TuplesKt.to("夏天", "6,8"), TuplesKt.to("夏季", "6,8"), TuplesKt.to("秋天", "9,11"), TuplesKt.to("秋季", "9,11"), TuplesKt.to("冬天", "12,2"), TuplesKt.to("冬季", "12,2")});

    @Override // com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        ArrayList b = vk4.b(str, AIAskManager.KEY_QUERY);
        b.add(new y9i(str, 16711680, str, str));
        Iterator<Pair<String, String>> it = this.f9337a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<String, String> next = it.next();
            String first = next.getFirst();
            String second = next.getSecond();
            if (StringsKt__StringsJVMKt.startsWith$default(first, str, false, 2, null)) {
                b.add(new y9i(first, 7, second, str));
                break;
            }
        }
        return b;
    }
}
