package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Transform3DLutGenerator.kt */
/* loaded from: classes8.dex */
public final class vom extends Lambda implements Function0<String> {
    public static final vom INSTANCE = new vom();

    public vom() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<generateTrans3dLUT>: file not exists: /odm/etc/camera/basictone/odt/ODT_Photo";
    }
}
