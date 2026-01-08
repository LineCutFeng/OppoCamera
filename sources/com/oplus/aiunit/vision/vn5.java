package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpQuery.kt */
/* loaded from: classes9.dex */
public final class vn5 extends Lambda implements Function0<String> {
    public static final vn5 INSTANCE = new vn5();

    public vn5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "querySearchInfoForDmp, cursor or columnNames is null";
    }
}
