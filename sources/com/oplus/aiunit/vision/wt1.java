package com.oplus.aiunit.vision;

import android.content.Context;
import com.cv.imageapi.CvImageQualityAssessment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseQualityScanner.kt */
@SourceDebugExtension({"SMAP\nBaseQualityScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseQualityScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/BaseQualityScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,131:1\n1549#2:132\n1620#2,3:133\n766#2:136\n857#2,2:137\n215#3,2:139\n*S KotlinDebug\n*F\n+ 1 BaseQualityScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/BaseQualityScanner\n*L\n44#1:132\n44#1:133,3\n45#1:136\n45#1:137,2\n65#1:139,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class wt1 extends io<CvImageQualityAssessment> {
    public final Random e = new Random();

    /* compiled from: BaseQualityScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, Float> $scoredMap;
        final /* synthetic */ long $startTime;
        final /* synthetic */ List<qlc> $unScoredItems;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<? extends qlc> list, Map<String, Float> map, long j) {
            super(0);
            this.$unScoredItems = list;
            this.$scoredMap = map;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("rating. unScoredSize=");
            nd5.a(this.$unScoredItems, sb, ", finalScoredSize=");
            q62.b(this.$scoredMap, sb, ", consume=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: BaseQualityScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "releaseTarget.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wt1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.io
    public final CvImageQualityAssessment b(String str) {
        Intrinsics.checkNotNullParameter(str, "modelPath");
        return new CvImageQualityAssessment(str);
    }

    @Override // com.oplus.aiunit.vision.io
    public final void k() {
        kg8.i(f(), b.INSTANCE, 2);
        CvImageQualityAssessment cvImageQualityAssessment = (CvImageQualityAssessment) this.b;
        if (cvImageQualityAssessment != null) {
            cvImageQualityAssessment.release();
        }
        this.b = null;
    }

    public abstract Map l(ArrayList arrayList);

    public abstract void m(HashMap hashMap);

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0110 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Map] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.String, java.lang.Float> n(java.util.List<? extends com.oplus.aiunit.vision.qlc> r17) {
        /*
        // Method dump skipped, instructions count: 414
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wt1.n(java.util.List):java.util.Map");
    }
}
