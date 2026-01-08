package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class w7h extends Lambda implements Function0<String> {
    public static final w7h INSTANCE = new w7h();

    public w7h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[convertToFileProviderUriMap] packageName is null, getUriFromFile failed!";
    }
}
