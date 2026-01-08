package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreExtensionTask.kt */
/* loaded from: classes10.dex */
public final class zyi extends Lambda implements Function0<String> {
    public static final zyi INSTANCE = new zyi();

    public zyi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[restoreExtendData] extensionFile or target file not exist";
    }
}
