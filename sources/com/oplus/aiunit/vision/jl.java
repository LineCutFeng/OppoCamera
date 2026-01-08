package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AbsDownloadFileFlow.kt */
/* loaded from: classes9.dex */
public final class jl extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<MediaIOFile<us5>> $downloadFiles;
    final /* synthetic */ Ref.ObjectRef<lnl> $result;
    final /* synthetic */ int $source;
    final /* synthetic */ ml this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jl(Ref.ObjectRef<lnl> objectRef, ml mlVar, int i, List<MediaIOFile<us5>> list) {
        super(0);
        this.$result = objectRef;
        this.this$0 = mlVar;
        this.$source = i;
        this.$downloadFiles = list;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.oplus.aiunit.vision.lnl] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$result.element = this.this$0.e(this.$source, TransferPriority.LOW, this.$downloadFiles);
    }
}
