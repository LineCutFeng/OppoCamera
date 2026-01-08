package com.oplus.aiunit.download.core;

import com.oplus.aiunit.download.api.DownloadRequest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/oplus/aiunit/download/api/DownloadRequest;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/oplus/aiunit/download/api/DownloadRequest;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AIDownloadImpl$callQueryInfo$3$1 extends Lambda implements Function1<DownloadRequest, Boolean> {
    public static final AIDownloadImpl$callQueryInfo$3$1 INSTANCE = new AIDownloadImpl$callQueryInfo$3$1();

    public AIDownloadImpl$callQueryInfo$3$1() {
        super(1);
    }

    public final Boolean invoke(DownloadRequest downloadRequest) {
        return Boolean.valueOf(downloadRequest.getCommand() == Command.QUERY);
    }
}
