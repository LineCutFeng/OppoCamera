package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g1b;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IniFileParser.kt */
/* loaded from: classes9.dex */
public final class h1b extends Lambda implements Function0<String> {
    final /* synthetic */ g1b.a this$0;

    /* compiled from: IniFileParser.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<String, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return "|";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1b(g1b.a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("sections:");
        Set<String> keySet = this.this$0.f4373a.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(keySet, null, null, null, 0, null, a.INSTANCE, 31, null));
        return sb.toString();
    }
}
