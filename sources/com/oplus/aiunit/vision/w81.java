package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class w81 extends Lambda implements Function0<String> {
    final /* synthetic */ CollagePrebuildArtifact $artifact;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w81(CollagePrebuildArtifact collagePrebuildArtifact) {
        super(0);
        this.$artifact = collagePrebuildArtifact;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[replace] artifact's data source = " + this.$artifact.f13856a;
    }
}
