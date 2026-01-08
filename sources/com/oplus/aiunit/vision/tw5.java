package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class tw5 extends Lambda implements Function0<String> {
    final /* synthetic */ long $duration;
    final /* synthetic */ Ref.ObjectRef<OplusEnvironment.StorageType> $storageType;
    final /* synthetic */ Ref.LongRef $totalSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tw5(long j, Ref.LongRef longRef, Ref.ObjectRef<OplusEnvironment.StorageType> objectRef) {
        super(0);
        this.$duration = j;
        this.$totalSize = longRef;
        this.$storageType = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkSpace-getTotalSize duration=" + this.$duration + ", totalSize=" + this.$totalSize.element + ",storageType=" + this.$storageType.element;
    }
}
