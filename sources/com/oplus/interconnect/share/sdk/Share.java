package com.oplus.interconnect.share.sdk;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.fgo;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.data.Action;
import com.oplus.interconnect.share.sdk.data.ShareEvent;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.DebugKt;

/* compiled from: Share.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/oplus/interconnect/share/sdk/Share;", "", "getSharedData", "Lcom/oplus/interconnect/share/sdk/data/SharedData;", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "isTapShareAvailable", "", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/interconnect/share/sdk/data/TaskResult;", NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/interconnect/share/sdk/data/ShareEvent;", DebugKt.DEBUG_PROPERTY_VALUE_ON, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK, "Lcom/oplus/interconnect/share/sdk/ShareEventCallback;", "Companion", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface Share {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: Share.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/interconnect/share/sdk/Share$Companion;", "", "()V", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/oplus/interconnect/share/sdk/Share;", "context", "Landroid/content/Context;", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        public final Share create(Context context) {
            return new fgo(context.getApplicationContext());
        }
    }

    @JvmStatic
    static Share create(Context context) {
        return Companion.create(context);
    }

    SharedData getSharedData(Intent intent);

    boolean isTapShareAvailable();

    CompletableFuture<TaskResult> off(ShareEvent shareEvent);

    CompletableFuture<TaskResult> on(ShareEvent shareEvent, ShareEventCallback shareEventCallback);
}
