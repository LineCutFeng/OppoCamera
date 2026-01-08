package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ParameterizeOperator.kt */
/* loaded from: classes9.dex */
public final class jse extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $isOpenSuccess;
    final /* synthetic */ FileExtendedContainer $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jse(FileExtendedContainer fileExtendedContainer, Ref.BooleanRef booleanRef) {
        super(0);
        this.$this_apply = fileExtendedContainer;
        this.$isOpenSuccess = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[open] extender.tag = " + this.$this_apply.getTag() + ", isOpenSuccess=" + this.$isOpenSuccess.element;
    }
}
