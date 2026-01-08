package com.oplus.backup.sdk.event;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileConfirmEvent.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/backup/sdk/event/FileConfirmEvent;", "Lcom/oplus/backup/sdk/event/Event;", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "(Landroid/content/Intent;)V", "sentFile", "", "getSentFile", "()Ljava/lang/String;", "Companion", "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FileConfirmEvent extends Event {
    public static final Companion Companion = new Companion(null);
    public static final String EVENT_FILE_CONFIRM_ACTION = "file_confirm_action";
    public static final String EVENT_KEY_SENT_FILE = "sent_file";
    private final String sentFile;

    /* compiled from: FileConfirmEvent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/backup/sdk/event/FileConfirmEvent$Companion;", "", "()V", "EVENT_FILE_CONFIRM_ACTION", "", "EVENT_KEY_SENT_FILE", "isFileConfirmEvent", "", TrackHelper.KEY_ACTION_NAME, "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isFileConfirmEvent(String str) {
            Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
            return Intrinsics.areEqual(str, FileConfirmEvent.EVENT_FILE_CONFIRM_ACTION);
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileConfirmEvent(Intent intent) {
        super(intent);
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        this.sentFile = intent.getStringExtra(EVENT_KEY_SENT_FILE);
    }

    @JvmStatic
    public static final boolean isFileConfirmEvent(String str) {
        return Companion.isFileConfirmEvent(str);
    }

    public final String getSentFile() {
        return this.sentFile;
    }
}
