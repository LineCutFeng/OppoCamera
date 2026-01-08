package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ia9 extends Lambda implements Function0<String> {
    public static final ia9 INSTANCE = new ia9();

    public ia9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseFaceListData] faceList is null. something wrong in GroupPhotoFileOperator.";
    }
}
