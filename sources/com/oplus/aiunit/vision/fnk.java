package com.oplus.aiunit.vision;

import android.content.Context;
import com.cv.imageapi.CvNearDup;
import com.oplus.aiunit.vision.ld5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimilarFeatureScanner.kt */
@SourceDebugExtension({"SMAP\nSimilarFeatureScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimilarFeatureScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/SimilarFeatureScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1#2:138\n1855#3,2:139\n1549#3:141\n1620#3,3:142\n766#3:145\n857#3,2:146\n*S KotlinDebug\n*F\n+ 1 SimilarFeatureScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/SimilarFeatureScanner\n*L\n60#1:139,2\n70#1:141\n70#1:142,3\n73#1:145\n73#1:146,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fnk extends io<CvNearDup> {
    public final String e = "SimilarFeatureScanner";
    public final cnk f;
    public final dnk g;

    public fnk(Context context) {
        super(context);
        cnk cnk = new cnk(context);
        this.f = cnk;
        this.g = new dnk(context, cnk);
    }

    @Override // com.oplus.aiunit.vision.io
    public final void a() {
        ws8.h(23, Boolean.TRUE);
        u7n.b(null, 23, 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.io
    public final CvNearDup b(String str) {
        Intrinsics.checkNotNullParameter(str, "modelPath");
        return new CvNearDup(str);
    }

    @Override // com.oplus.aiunit.vision.io
    public final rxj c() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.io
    public final b3d d() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.io
    public final String f() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.io
    public final void i(int i, int i2) {
        super.i(i, i2);
        if (i > 0) {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 23;
            aVar.a().a();
        }
    }

    @Override // com.oplus.aiunit.vision.io
    public final void k() {
        CvNearDup cvNearDup = (CvNearDup) this.b;
        if (cvNearDup != null) {
            cvNearDup.release();
        }
        this.b = null;
    }
}
