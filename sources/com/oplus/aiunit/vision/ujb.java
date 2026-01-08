package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LabelSearchResultAssembler.kt */
@SourceDebugExtension({"SMAP\nLabelSearchResultAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelSearchResultAssembler.kt\ncom/oplus/gallery/framework/abilities/search/result/assemble/LabelSearchResultAssembler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,302:1\n215#2,2:303\n215#2,2:305\n215#2,2:308\n1#3:307\n37#4,2:310\n37#4,2:312\n*S KotlinDebug\n*F\n+ 1 LabelSearchResultAssembler.kt\ncom/oplus/gallery/framework/abilities/search/result/assemble/LabelSearchResultAssembler\n*L\n73#1:303,2\n105#1:305,2\n183#1:308,2\n226#1:310,2\n252#1:312,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ujb implements ukj {

    /* renamed from: a  reason: collision with root package name */
    public final qfb f10834a;

    public ujb(qfb qfb) {
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.f10834a = qfb;
    }

    public static void b(gsk gsk, int i, String str) {
        boolean z;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ArrayList j = cjj.j(i, context);
        if (j == null || j.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            gsk.d(8, str, j);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x01e2 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x021c  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.ukj
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.gsk a(com.oplus.aiunit.vision.gsk r22, com.oplus.aiunit.vision.djj r23) {
        /*
        // Method dump skipped, instructions count: 1270
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ujb.a(com.oplus.aiunit.vision.gsk, com.oplus.aiunit.vision.djj):com.oplus.aiunit.vision.gsk");
    }
}
