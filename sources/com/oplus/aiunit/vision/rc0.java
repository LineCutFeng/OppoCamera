package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class rc0 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $bucketId;
    final /* synthetic */ Ref.ObjectRef<String> $bucketPath;
    final /* synthetic */ OperationType $operationType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rc0(OperationType operationType, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$operationType = operationType;
        this.$bucketId = intRef;
        this.$bucketPath = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getBucketIdAndPath:root is null " + this.$operationType + ' ' + this.$bucketId.element + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$bucketPath.element;
    }
}
