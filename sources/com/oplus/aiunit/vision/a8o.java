package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipDataDiffResponser.kt */
@SourceDebugExtension({"SMAP\nXqipDataDiffResponser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipDataDiffResponser.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipDataDiffResponser\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n215#2:115\n216#2:119\n1855#3:116\n1856#3:118\n1#4:117\n*S KotlinDebug\n*F\n+ 1 XqipDataDiffResponser.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipDataDiffResponser\n*L\n58#1:115\n58#1:119\n61#1:116\n61#1:118\n*E\n"})
/* loaded from: classes9.dex */
public final class a8o {

    /* renamed from: a  reason: collision with root package name */
    public final z1a f1830a;
    public final com.oplus.gallery.framework.abilities.data.model.a<qlc> b;

    /* compiled from: XqipDataDiffResponser.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ HashSet<String> $yearMonthDateSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HashSet<String> hashSet) {
            super(0);
            this.$yearMonthDateSet = hashSet;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLocalMediaChanged collect yearMonthDateSet=" + this.$yearMonthDateSet;
        }
    }

    public a8o(z1a z1a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f1830a = z1a;
        Bundle bundle = new Bundle();
        bundle.putString("path_str", t1l.k1.toString());
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 3);
        bundle.putBoolean("is_positive_order", false);
        Unit unit = Unit.INSTANCE;
        this.b = y45.c(bundle, "/Local/TimelineAlbum");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0098 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x00a5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, ? extends java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> r12) {
        /*
        // Method dump skipped, instructions count: 281
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a8o.a(java.util.Map):void");
    }
}
