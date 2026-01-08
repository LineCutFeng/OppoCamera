package com.oplus.dmp.sdk.aiask;

import com.oplus.aiunit.vision.xj2;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AIAskState.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0005\u0006B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/PrepareState;", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "Lcom/oplus/dmp/sdk/aiask/PrepareState$PrepareStateEnum;", "state", "(Lcom/oplus/dmp/sdk/aiask/PrepareState$PrepareStateEnum;)V", "Companion", "PrepareStateEnum", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIAskState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/PrepareState\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,558:1\n37#2,2:559\n8541#3,2:561\n8801#3,4:563\n*S KotlinDebug\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/PrepareState\n*L\n95#1:559,2\n95#1:561,2\n95#1:563,4\n*E\n"})
/* loaded from: classes5.dex */
public final class PrepareState extends AIAskState<PrepareStateEnum, PrepareState> {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "PrepareState";
    private static final Map<Integer, PrepareStateEnum> prepareStateMap;

    /* compiled from: AIAskState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/PrepareState$Companion;", "", "()V", "TAG", "", "prepareStateMap", "", "", "Lcom/oplus/dmp/sdk/aiask/PrepareState$PrepareStateEnum;", "getPrepareStateMap", "()Ljava/util/Map;", "fromInt", "code", "inPrepareState", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIAskState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/PrepareState$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,558:1\n1747#2,3:559\n*S KotlinDebug\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/PrepareState$Companion\n*L\n106#1:559,3\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PrepareStateEnum fromInt(int i) {
            if (getPrepareStateMap().containsKey(Integer.valueOf(i))) {
                return getPrepareStateMap().get(Integer.valueOf(i));
            }
            Logger.w(PrepareState.TAG, xj2.b(i, " not ready prepareState"), new Object[0]);
            return null;
        }

        public final Map<Integer, PrepareStateEnum> getPrepareStateMap() {
            return PrepareState.prepareStateMap;
        }

        public final boolean inPrepareState(int i) {
            boolean z;
            EnumEntries<PrepareStateEnum> entries = PrepareStateEnum.getEntries();
            if ((entries instanceof Collection) && entries.isEmpty()) {
                return false;
            }
            for (PrepareStateEnum prepareStateEnum : entries) {
                if (prepareStateEnum.getCode() == i) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    /* compiled from: AIAskState.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/PrepareState$PrepareStateEnum;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "setCode", "(I)V", "STATE_NOT_AGREE_AI_ASK", "STATE_NOT_AGREE_AI_UNIT", "STATE_NO_MODEL", "STATE_MODEL_DOWNLOADING", "STATE_NOT_INSTALL", "STATE_INSTALLING", "STATE_NO_PERMISSION", "STATE_NO_INDEX", "STATE_INDEXING", "STATE_REQUIRE_LOGIN", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class PrepareStateEnum extends Enum<PrepareStateEnum> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PrepareStateEnum[] $VALUES;
        private int code;
        public static final PrepareStateEnum STATE_NOT_AGREE_AI_ASK = new PrepareStateEnum("STATE_NOT_AGREE_AI_ASK", 0, -11);
        public static final PrepareStateEnum STATE_NOT_AGREE_AI_UNIT = new PrepareStateEnum("STATE_NOT_AGREE_AI_UNIT", 1, 952);
        public static final PrepareStateEnum STATE_NO_MODEL = new PrepareStateEnum("STATE_NO_MODEL", 2, 951);
        public static final PrepareStateEnum STATE_MODEL_DOWNLOADING = new PrepareStateEnum("STATE_MODEL_DOWNLOADING", 3, 953);
        public static final PrepareStateEnum STATE_NOT_INSTALL = new PrepareStateEnum("STATE_NOT_INSTALL", 4, 961);
        public static final PrepareStateEnum STATE_INSTALLING = new PrepareStateEnum("STATE_INSTALLING", 5, 962);
        public static final PrepareStateEnum STATE_NO_PERMISSION = new PrepareStateEnum("STATE_NO_PERMISSION", 6, -7);
        public static final PrepareStateEnum STATE_NO_INDEX = new PrepareStateEnum("STATE_NO_INDEX", 7, -2);
        public static final PrepareStateEnum STATE_INDEXING = new PrepareStateEnum("STATE_INDEXING", 8, -8);
        public static final PrepareStateEnum STATE_REQUIRE_LOGIN = new PrepareStateEnum("STATE_REQUIRE_LOGIN", 9, 956);

        private static final /* synthetic */ PrepareStateEnum[] $values() {
            return new PrepareStateEnum[]{STATE_NOT_AGREE_AI_ASK, STATE_NOT_AGREE_AI_UNIT, STATE_NO_MODEL, STATE_MODEL_DOWNLOADING, STATE_NOT_INSTALL, STATE_INSTALLING, STATE_NO_PERMISSION, STATE_NO_INDEX, STATE_INDEXING, STATE_REQUIRE_LOGIN};
        }

        static {
            PrepareStateEnum[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PrepareStateEnum(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<PrepareStateEnum> getEntries() {
            return $ENTRIES;
        }

        public static PrepareStateEnum valueOf(String str) {
            return (PrepareStateEnum) Enum.valueOf(PrepareStateEnum.class, str);
        }

        public static PrepareStateEnum[] values() {
            return (PrepareStateEnum[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }

        public final void setCode(int i) {
            this.code = i;
        }
    }

    static {
        Object[] array = PrepareStateEnum.getEntries().toArray(new PrepareStateEnum[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(array.length), 16));
        for (Object obj : array) {
            linkedHashMap.put(Integer.valueOf(((PrepareStateEnum) obj).getCode()), obj);
        }
        prepareStateMap = linkedHashMap;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PrepareState(PrepareStateEnum prepareStateEnum) {
        super(prepareStateEnum, null, 2, null);
        Intrinsics.checkNotNullParameter(prepareStateEnum, "state");
    }
}
