package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class sya extends Lambda implements Function0<WaterMarkUriParser> {
    public static final sya INSTANCE = new sya();

    public sya() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final WaterMarkUriParser invoke() {
        return new WaterMarkUriParser();
    }
}
