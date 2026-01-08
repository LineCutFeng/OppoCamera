package com.oplus.gallery.framework.taskmanage.p001const;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.aiunit.vision.fo7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: LoadTaskConst.kt */
/* renamed from: com.oplus.gallery.framework.taskmanage.const.LoadTaskConst  reason: invalid package */
/* loaded from: classes9.dex */
public final class LoadTaskConst {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f14258a = fo7.h("debug.gallery.taskload.control.switch", false);
    public static final boolean b = fo7.h("debug.gallery.taskmonitor.switch", false);
    public static final int c = fo7.j("debug.gallery.task.monitor.style", MonitorStyle.LOGCAT.ordinal());
    public static final int d = fo7.j("debug.gallery.task.monitor.mode", MonitorMode.PREPARED.ordinal());

    /* compiled from: LoadTaskConst.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/framework/taskmanage/const/LoadTaskConst$MonitorMode;", "", "(Ljava/lang/String;I)V", "ALL", "PREPARED", DebugCoroutineInfoImplKt.RUNNING, "CANCELED", "COMPLETED", "PRE_RUN", "PRE_COMPLETE", "PRE_RUN_COMPLETE", "COMPLETE_CANCELED", "taskmanageability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.gallery.framework.taskmanage.const.LoadTaskConst$MonitorMode */
    /* loaded from: classes9.dex */
    public static final class MonitorMode extends Enum<MonitorMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MonitorMode[] $VALUES;
        public static final MonitorMode ALL = new MonitorMode("ALL", 0);
        public static final MonitorMode PREPARED = new MonitorMode("PREPARED", 1);
        public static final MonitorMode RUNNING = new MonitorMode(DebugCoroutineInfoImplKt.RUNNING, 2);
        public static final MonitorMode CANCELED = new MonitorMode("CANCELED", 3);
        public static final MonitorMode COMPLETED = new MonitorMode("COMPLETED", 4);
        public static final MonitorMode PRE_RUN = new MonitorMode("PRE_RUN", 5);
        public static final MonitorMode PRE_COMPLETE = new MonitorMode("PRE_COMPLETE", 6);
        public static final MonitorMode PRE_RUN_COMPLETE = new MonitorMode("PRE_RUN_COMPLETE", 7);
        public static final MonitorMode COMPLETE_CANCELED = new MonitorMode("COMPLETE_CANCELED", 8);

        private static final /* synthetic */ MonitorMode[] $values() {
            return new MonitorMode[]{ALL, PREPARED, RUNNING, CANCELED, COMPLETED, PRE_RUN, PRE_COMPLETE, PRE_RUN_COMPLETE, COMPLETE_CANCELED};
        }

        static {
            MonitorMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MonitorMode(String str, int i) {
        }

        public static EnumEntries<MonitorMode> getEntries() {
            return $ENTRIES;
        }

        public static MonitorMode valueOf(String str) {
            return (MonitorMode) Enum.valueOf(MonitorMode.class, str);
        }

        public static MonitorMode[] values() {
            return (MonitorMode[]) $VALUES.clone();
        }
    }

    /* compiled from: LoadTaskConst.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/taskmanage/const/LoadTaskConst$MonitorStyle;", "", "(Ljava/lang/String;I)V", "LOGCAT", "taskmanageability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.gallery.framework.taskmanage.const.LoadTaskConst$MonitorStyle */
    /* loaded from: classes9.dex */
    public static final class MonitorStyle extends Enum<MonitorStyle> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MonitorStyle[] $VALUES;
        public static final MonitorStyle LOGCAT = new MonitorStyle("LOGCAT", 0);

        private static final /* synthetic */ MonitorStyle[] $values() {
            return new MonitorStyle[]{LOGCAT};
        }

        static {
            MonitorStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MonitorStyle(String str, int i) {
        }

        public static EnumEntries<MonitorStyle> getEntries() {
            return $ENTRIES;
        }

        public static MonitorStyle valueOf(String str) {
            return (MonitorStyle) Enum.valueOf(MonitorStyle.class, str);
        }

        public static MonitorStyle[] values() {
            return (MonitorStyle[]) $VALUES.clone();
        }
    }

    /* compiled from: LoadTaskConst.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/taskmanage/const/LoadTaskConst$MonitorTag;", "", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "PREPARED", DebugCoroutineInfoImplKt.RUNNING, "COMPLETE", LanUtils.US.CANCEL, "taskmanageability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.gallery.framework.taskmanage.const.LoadTaskConst$MonitorTag */
    /* loaded from: classes9.dex */
    public static final class MonitorTag extends Enum<MonitorTag> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MonitorTag[] $VALUES;
        private final String tag;
        public static final MonitorTag PREPARED = new MonitorTag("PREPARED", 0, "Prepared");
        public static final MonitorTag RUNNING = new MonitorTag(DebugCoroutineInfoImplKt.RUNNING, 1, "Running");
        public static final MonitorTag COMPLETE = new MonitorTag("COMPLETE", 2, "Completed");
        public static final MonitorTag CANCEL = new MonitorTag(LanUtils.US.CANCEL, 3, "Cancelled");

        private static final /* synthetic */ MonitorTag[] $values() {
            return new MonitorTag[]{PREPARED, RUNNING, COMPLETE, CANCEL};
        }

        static {
            MonitorTag[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MonitorTag(String str, int i, String str2) {
            this.tag = str2;
        }

        public static EnumEntries<MonitorTag> getEntries() {
            return $ENTRIES;
        }

        public static MonitorTag valueOf(String str) {
            return (MonitorTag) Enum.valueOf(MonitorTag.class, str);
        }

        public static MonitorTag[] values() {
            return (MonitorTag[]) $VALUES.clone();
        }

        public final String getTag() {
            return this.tag;
        }
    }
}
