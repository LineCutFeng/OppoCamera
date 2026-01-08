package com.oplus.backup.sdk.event;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Event.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/backup/sdk/event/Event;", "", "eventIntent", "Landroid/content/Intent;", "(Landroid/content/Intent;)V", "getEventIntent", "()Landroid/content/Intent;", "setEventIntent", "receivePluginID", "", "getReceivePluginID", "()Ljava/lang/String;", "setReceivePluginID", "(Ljava/lang/String;)V", "Companion", "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class Event {
    public static final Companion Companion = new Companion(null);
    public static final String EVENT_MESSAGE_RECEIVED = "event_message_received";
    public static final String EVENT_MESSAGE_SENT = "event_message_sent";
    public static final String EVENT_RESTORE_CMD_SENT = "event_restore_cmd_sent";
    private Intent eventIntent;
    private String receivePluginID;

    /* compiled from: Event.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/backup/sdk/event/Event$Companion;", "", "()V", "EVENT_MESSAGE_RECEIVED", "", "EVENT_MESSAGE_SENT", "EVENT_RESTORE_CMD_SENT", "isEventIntent", "", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", TrackHelper.KEY_ACTION_NAME, "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isEventIntent(String str) {
            return Intrinsics.areEqual(Event.EVENT_MESSAGE_RECEIVED, str) || Intrinsics.areEqual(Event.EVENT_MESSAGE_SENT, str) || Intrinsics.areEqual(Event.EVENT_RESTORE_CMD_SENT, str);
        }

        private Companion() {
        }

        @JvmStatic
        public final boolean isEventIntent(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            return isEventIntent(intent.getAction());
        }
    }

    public Event(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "eventIntent");
        this.eventIntent = intent;
    }

    @JvmStatic
    public static final boolean isEventIntent(Intent intent) {
        return Companion.isEventIntent(intent);
    }

    public final Intent getEventIntent() {
        return this.eventIntent;
    }

    public final String getReceivePluginID() {
        return this.receivePluginID;
    }

    public final void setEventIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<set-?>");
        this.eventIntent = intent;
    }

    public final void setReceivePluginID(String str) {
        this.receivePluginID = str;
    }

    @JvmStatic
    public static final boolean isEventIntent(String str) {
        return Companion.isEventIntent(str);
    }
}
