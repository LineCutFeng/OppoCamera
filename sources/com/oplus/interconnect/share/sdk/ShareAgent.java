package com.oplus.interconnect.share.sdk;

import com.oplus.channel.client.utils.Constants;
import com.oplus.interconnect.share.sdk.data.CardOptions;
import com.oplus.interconnect.share.sdk.data.RejectReason;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;

/* compiled from: ShareAgent.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\rH&J(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/oplus/interconnect/share/sdk/ShareAgent;", "", "registerShareOperationCallback", "", Constants.METHOD_CALLBACK, "Lcom/oplus/interconnect/share/sdk/ShareOperationCallback;", "rejectShare", "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/interconnect/share/sdk/data/TaskResult;", "reason", "Lcom/oplus/interconnect/share/sdk/data/RejectReason;", "resumeShare", "data", "Lcom/oplus/interconnect/share/sdk/data/SharedData;", "share", "options", "Lcom/oplus/interconnect/share/sdk/data/CardOptions;", "isReShare", "", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface ShareAgent {

    /* compiled from: ShareAgent.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ CompletableFuture share$default(ShareAgent shareAgent, SharedData sharedData, CardOptions cardOptions, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                return shareAgent.share(sharedData, cardOptions, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: share");
        }
    }

    void registerShareOperationCallback(ShareOperationCallback shareOperationCallback);

    CompletableFuture<TaskResult> rejectShare(RejectReason rejectReason);

    CompletableFuture<TaskResult> resumeShare(SharedData sharedData);

    CompletableFuture<TaskResult> share(SharedData sharedData, CardOptions cardOptions, boolean z);
}
