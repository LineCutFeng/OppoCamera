package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class vci extends Lambda implements Function0<String> {
    public static final vci INSTANCE = new vci();

    public vci() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<loadImageInfoMap> mediaIdMap is null or empty return empty map!";
    }
}
