package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: QueryConditionChecker.kt */
/* loaded from: classes8.dex */
public final class y0d extends Lambda implements Function0<String> {
    final /* synthetic */ Set<co4<?>> $allOf;
    final /* synthetic */ Set<co4<?>> $anyOf;
    final /* synthetic */ Set<co4<?>> $noneOf;

    /* compiled from: QueryConditionChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<co4<?>, String> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final String invoke(co4<?> co4) {
            Intrinsics.checkNotNullParameter(co4, "it");
            return co4.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y0d(Set<? extends co4<?>> set, Set<? extends co4<?>> set2, Set<? extends co4<?>> set3) {
        super(0);
        this.$allOf = set;
        this.$anyOf = set2;
        this.$noneOf = set3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        a aVar = a.INSTANCE;
        String str = CollectionsKt___CollectionsKt.joinToString$default(this.$allOf, " && ", "(", ")", 0, null, aVar, 24, null);
        String str2 = CollectionsKt___CollectionsKt.joinToString$default(this.$anyOf, " || ", "(", ")", 0, null, aVar, 24, null);
        String str3 = CollectionsKt___CollectionsKt.joinToString$default(this.$noneOf, " || ", "(", ")", 0, null, aVar, 24, null);
        return lda.b("[check] Query condition checker is missing, please check query conditions manually: \n\t", str + " && " + str2 + " && !" + str3);
    }
}
