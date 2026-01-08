package com.oplus.gallery.photoeditor.editingvvm.eliminate.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: EliminateState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/EliminateState;", "", "isFailed", "", "(Ljava/lang/String;IZ)V", "()Z", "INITIAL", "MAGIC_ELIMINATE_START", "LAYER_RECOGNIZE_START", "LAYER_RECOGNIZED", "COMPLETING_PROGRESS", "PRE_COMPLETE_RESULT", "FINAL_RESULT", "RESULT_SAVED", "TIMEOUT", "LOCAL_TIMEOUT", "CANCELED", "WAIT_DETECT_INFO", "ERROR_SERVICE_BUSY", "ERROR_NETWORK_UNAVAILABLE", "ERROR_LOW_MEMORY", "ERROR_LOW_POWER", "ERROR_HIGH_TEMPERATURE", "ERROR_PROCESS", "ERROR_OVERLOAD", "ERROR_POWER_SAVE_MODEL", "ERROR_CONTENT_NOT_SUPPORT", "CONTENT_DOUBTFUL", "REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON", "ERROR_REACH_DAY_LIMIT", "ELIMINATE_BAN", "PATH_INVALID", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EliminateState extends Enum<EliminateState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EliminateState[] $VALUES;
    private final boolean isFailed;
    public static final EliminateState INITIAL = new EliminateState("INITIAL", 0, false, 1, null);
    public static final EliminateState MAGIC_ELIMINATE_START = new EliminateState("MAGIC_ELIMINATE_START", 1, false, 1, null);
    public static final EliminateState LAYER_RECOGNIZE_START = new EliminateState("LAYER_RECOGNIZE_START", 2, false, 1, null);
    public static final EliminateState LAYER_RECOGNIZED = new EliminateState("LAYER_RECOGNIZED", 3, false, 1, null);
    public static final EliminateState COMPLETING_PROGRESS = new EliminateState("COMPLETING_PROGRESS", 4, false, 1, null);
    public static final EliminateState PRE_COMPLETE_RESULT = new EliminateState("PRE_COMPLETE_RESULT", 5, false, 1, null);
    public static final EliminateState FINAL_RESULT = new EliminateState("FINAL_RESULT", 6, false, 1, null);
    public static final EliminateState RESULT_SAVED = new EliminateState("RESULT_SAVED", 7, false, 1, null);
    public static final EliminateState TIMEOUT = new EliminateState("TIMEOUT", 8, true);
    public static final EliminateState LOCAL_TIMEOUT = new EliminateState("LOCAL_TIMEOUT", 9, true);
    public static final EliminateState CANCELED = new EliminateState("CANCELED", 10, true);
    public static final EliminateState WAIT_DETECT_INFO = new EliminateState("WAIT_DETECT_INFO", 11, false, 1, null);
    public static final EliminateState ERROR_SERVICE_BUSY = new EliminateState("ERROR_SERVICE_BUSY", 12, true);
    public static final EliminateState ERROR_NETWORK_UNAVAILABLE = new EliminateState("ERROR_NETWORK_UNAVAILABLE", 13, true);
    public static final EliminateState ERROR_LOW_MEMORY = new EliminateState("ERROR_LOW_MEMORY", 14, true);
    public static final EliminateState ERROR_LOW_POWER = new EliminateState("ERROR_LOW_POWER", 15, true);
    public static final EliminateState ERROR_HIGH_TEMPERATURE = new EliminateState("ERROR_HIGH_TEMPERATURE", 16, true);
    public static final EliminateState ERROR_PROCESS = new EliminateState("ERROR_PROCESS", 17, true);
    public static final EliminateState ERROR_OVERLOAD = new EliminateState("ERROR_OVERLOAD", 18, true);
    public static final EliminateState ERROR_POWER_SAVE_MODEL = new EliminateState("ERROR_POWER_SAVE_MODEL", 19, true);
    public static final EliminateState ERROR_CONTENT_NOT_SUPPORT = new EliminateState("ERROR_CONTENT_NOT_SUPPORT", 20, true);
    public static final EliminateState CONTENT_DOUBTFUL = new EliminateState("CONTENT_DOUBTFUL", 21, false, 1, null);
    public static final EliminateState REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON = new EliminateState("REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON", 22, true);
    public static final EliminateState ERROR_REACH_DAY_LIMIT = new EliminateState("ERROR_REACH_DAY_LIMIT", 23, true);
    public static final EliminateState ELIMINATE_BAN = new EliminateState("ELIMINATE_BAN", 24, false, 1, null);
    public static final EliminateState PATH_INVALID = new EliminateState("PATH_INVALID", 25, true);

    private static final /* synthetic */ EliminateState[] $values() {
        return new EliminateState[]{INITIAL, MAGIC_ELIMINATE_START, LAYER_RECOGNIZE_START, LAYER_RECOGNIZED, COMPLETING_PROGRESS, PRE_COMPLETE_RESULT, FINAL_RESULT, RESULT_SAVED, TIMEOUT, LOCAL_TIMEOUT, CANCELED, WAIT_DETECT_INFO, ERROR_SERVICE_BUSY, ERROR_NETWORK_UNAVAILABLE, ERROR_LOW_MEMORY, ERROR_LOW_POWER, ERROR_HIGH_TEMPERATURE, ERROR_PROCESS, ERROR_OVERLOAD, ERROR_POWER_SAVE_MODEL, ERROR_CONTENT_NOT_SUPPORT, CONTENT_DOUBTFUL, REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON, ERROR_REACH_DAY_LIMIT, ELIMINATE_BAN, PATH_INVALID};
    }

    static {
        EliminateState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EliminateState(String str, int i, boolean z) {
        this.isFailed = z;
    }

    public static EnumEntries<EliminateState> getEntries() {
        return $ENTRIES;
    }

    public static EliminateState valueOf(String str) {
        return (EliminateState) Enum.valueOf(EliminateState.class, str);
    }

    public static EliminateState[] values() {
        return (EliminateState[]) $VALUES.clone();
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    public /* synthetic */ EliminateState(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? false : z);
    }
}
