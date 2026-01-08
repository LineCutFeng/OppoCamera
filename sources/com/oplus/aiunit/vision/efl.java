package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: StudyDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class efl extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<String> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public efl(Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$result = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getStudyGalleryIdList gallery id list: " + this.$result.element;
    }
}
