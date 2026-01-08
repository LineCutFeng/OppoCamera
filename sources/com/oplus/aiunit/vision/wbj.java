package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveInstanceInfo.kt */
/* loaded from: classes11.dex */
public final class wbj extends Lambda implements Function0<String> {
    public static final wbj INSTANCE = new wbj();

    public wbj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getSaveInstanceInfo] timelineKey is empty";
    }
}
