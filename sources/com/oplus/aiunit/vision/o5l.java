package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SqliteResponseFilter.kt */
@SourceDebugExtension({"SMAP\nSqliteResponseFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SqliteResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/SqliteResponseFilter$filterSemanticIrrelevantOcrResultsForLicencesPlate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n766#2:220\n857#2,2:221\n*S KotlinDebug\n*F\n+ 1 SqliteResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/SqliteResponseFilter$filterSemanticIrrelevantOcrResultsForLicencesPlate$1\n*L\n199#1:220\n199#1:221,2\n*E\n"})
/* loaded from: classes7.dex */
public final class o5l extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $hasValidDigitWord;
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ k5l $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o5l(k5l k5l, bbi bbi, boolean z) {
        super(0);
        this.$response = k5l;
        this.$parseData = bbi;
        this.$hasValidDigitWord = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        bbi bbi = this.$parseData;
        boolean z = this.$hasValidDigitWord;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.$response.d) {
            xt0 xt0 = (xt0) obj;
            f5l f5l = bbi.d;
            nyc a2 = f5l != null ? f5l.a(xt0.f12256a) : null;
            boolean z2 = true;
            boolean z3 = a2 != null && a2.c(PsExtractor.VIDEO_STREAM_MASK) ? a2.b(0.0f, 16) >= 0.1f : z;
            boolean z4 = (a2 != null && a2.c(256)) && a2.b(0.0f, 256) >= 0.25f;
            if (!z3 && !z4) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj);
            }
        }
    }
}
