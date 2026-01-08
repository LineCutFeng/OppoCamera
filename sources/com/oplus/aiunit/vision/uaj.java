package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveExtendDataTask.kt */
/* loaded from: classes10.dex */
public final class uaj extends Lambda implements Function0<String> {
    public static final uaj INSTANCE = new uaj();

    public uaj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeExtendData] skip commit editor , cause editor is null";
    }
}
