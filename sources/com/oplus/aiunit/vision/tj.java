package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AVPlayerLoader.kt */
/* loaded from: classes8.dex */
public final class tj extends Lambda implements Function0<String> {
    final /* synthetic */ int $rotation;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Ref.ObjectRef<Size> $targetSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tj(int i, Ref.ObjectRef<Size> objectRef, long j) {
        super(0);
        this.$rotation = i;
        this.$targetSize = objectRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<calculateOliveVideoSize> rotation=");
        sb.append(this.$rotation);
        sb.append(" targetSize=");
        sb.append(this.$targetSize.element);
        sb.append(" costTimeMs=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
