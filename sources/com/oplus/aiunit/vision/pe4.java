package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class pe4 extends Lambda implements Function0<String> {
    final /* synthetic */ CollagePrebuildArtifact.a $contentState;
    final /* synthetic */ CollagePrebuildArtifact.a $coverState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pe4(CollagePrebuildArtifact.a aVar, CollagePrebuildArtifact.a aVar2) {
        super(0);
        this.$coverState = aVar;
        this.$contentState = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("extractLivePhoto: coverError = ");
        CollagePrebuildArtifact.a aVar = this.$coverState;
        m84 m84 = null;
        CollagePrebuildArtifact.a.b bVar = aVar instanceof CollagePrebuildArtifact.a.b ? (CollagePrebuildArtifact.a.b) aVar : null;
        sb.append(bVar != null ? bVar.b : null);
        sb.append(", contentError = ");
        CollagePrebuildArtifact.a aVar2 = this.$contentState;
        CollagePrebuildArtifact.a.b bVar2 = aVar2 instanceof CollagePrebuildArtifact.a.b ? (CollagePrebuildArtifact.a.b) aVar2 : null;
        if (bVar2 != null) {
            m84 = bVar2.b;
        }
        sb.append(m84);
        return sb.toString();
    }
}
