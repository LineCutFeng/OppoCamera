package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingDeviceListDialog.kt */
/* loaded from: classes9.dex */
public final class dbf extends Lambda implements Function0<Boolean> {
    public static final dbf INSTANCE = new dbf();

    public dbf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_tablet", false, 6));
    }
}
