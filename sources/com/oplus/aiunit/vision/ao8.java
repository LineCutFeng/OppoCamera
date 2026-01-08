package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class ao8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Set<String>> $filePathSet;
    final /* synthetic */ long $groupId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao8(long j, Ref.ObjectRef<Set<String>> objectRef) {
        super(0);
        this.$groupId = j;
        this.$filePathSet = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildFilePathList,groupId=" + this.$groupId + ", filePathSet.size=" + this.$filePathSet.element.size();
    }
}
