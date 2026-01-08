package com.oplus.aiunit.download.core;

import android.os.HandlerThread;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/os/Looper;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIDownloadImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIDownloadImpl.kt\ncom/oplus/aiunit/download/core/AIDownloadImpl$looper$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,578:1\n1#2:579\n*E\n"})
/* loaded from: classes6.dex */
public final class AIDownloadImpl$looper$2 extends Lambda implements Function0<Looper> {
    public static final AIDownloadImpl$looper$2 INSTANCE = new AIDownloadImpl$looper$2();

    public AIDownloadImpl$looper$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Looper invoke() {
        HandlerThread handlerThread = new HandlerThread("AI_Download_Client");
        handlerThread.start();
        return handlerThread.getLooper();
    }
}
