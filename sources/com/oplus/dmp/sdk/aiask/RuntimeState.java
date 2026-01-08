package com.oplus.dmp.sdk.aiask;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AIAskState.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0005\u0006B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/RuntimeState;", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "Lcom/oplus/dmp/sdk/aiask/RuntimeState$RuntimeStateEnum;", "state", "(Lcom/oplus/dmp/sdk/aiask/RuntimeState$RuntimeStateEnum;)V", "Companion", "RuntimeStateEnum", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIAskState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/RuntimeState\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,558:1\n37#2,2:559\n8541#3,2:561\n8801#3,4:563\n*S KotlinDebug\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/RuntimeState\n*L\n546#1:559,2\n546#1:561,2\n546#1:563,4\n*E\n"})
/* loaded from: classes5.dex */
public final class RuntimeState extends AIAskState<RuntimeStateEnum, RuntimeState> {
    public static final Companion Companion = new Companion(null);
    private static final Map<Integer, RuntimeStateEnum> runtimeMap;

    /* compiled from: AIAskState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/RuntimeState$Companion;", "", "()V", "runtimeMap", "", "", "Lcom/oplus/dmp/sdk/aiask/RuntimeState$RuntimeStateEnum;", "getRuntimeMap", "()Ljava/util/Map;", "fromInt", "code", "inRuntimeState", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIAskState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/RuntimeState$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,558:1\n1747#2,3:559\n*S KotlinDebug\n*F\n+ 1 AIAskState.kt\ncom/oplus/dmp/sdk/aiask/RuntimeState$Companion\n*L\n550#1:559,3\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RuntimeStateEnum fromInt(int i) {
            return getRuntimeMap().get(Integer.valueOf(i));
        }

        public final Map<Integer, RuntimeStateEnum> getRuntimeMap() {
            return RuntimeState.runtimeMap;
        }

        public final boolean inRuntimeState(int i) {
            boolean z;
            EnumEntries<RuntimeStateEnum> entries = RuntimeStateEnum.getEntries();
            if ((entries instanceof Collection) && entries.isEmpty()) {
                return false;
            }
            for (RuntimeStateEnum runtimeStateEnum : entries) {
                if (runtimeStateEnum.getCode() == i) {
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
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/RuntimeState$RuntimeStateEnum;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "setCode", "(I)V", "STATE_RETRIEVE", "STATE_RERANKER", "STATE_LLM_ANSWER", "STATE_FAKE_STAGE_1", "STATE_FAKE_STAGE_2", "STATE_FAKE_STAGE_3", "STATE_FAKE_STAGE_4", "STATE_LOADING", "STATE_FINISH", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class RuntimeStateEnum extends Enum<RuntimeStateEnum> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RuntimeStateEnum[] $VALUES;
        private int code;
        public static final RuntimeStateEnum STATE_RETRIEVE = new RuntimeStateEnum("STATE_RETRIEVE", 0, 1000010);
        public static final RuntimeStateEnum STATE_RERANKER = new RuntimeStateEnum("STATE_RERANKER", 1, 1000020);
        public static final RuntimeStateEnum STATE_LLM_ANSWER = new RuntimeStateEnum("STATE_LLM_ANSWER", 2, 1000030);
        @Deprecated(message = "第一个假状态文字，和等待状态一样，且当前速度比较快，可以移除第一个假状态")
        public static final RuntimeStateEnum STATE_FAKE_STAGE_1 = new RuntimeStateEnum("STATE_FAKE_STAGE_1", 3, 1000031);
        public static final RuntimeStateEnum STATE_FAKE_STAGE_2 = new RuntimeStateEnum("STATE_FAKE_STAGE_2", 4, 1000032);
        public static final RuntimeStateEnum STATE_FAKE_STAGE_3 = new RuntimeStateEnum("STATE_FAKE_STAGE_3", 5, 1000033);
        public static final RuntimeStateEnum STATE_FAKE_STAGE_4 = new RuntimeStateEnum("STATE_FAKE_STAGE_4", 6, 1000034);
        public static final RuntimeStateEnum STATE_LOADING = new RuntimeStateEnum("STATE_LOADING", 7, 1000050);
        public static final RuntimeStateEnum STATE_FINISH = new RuntimeStateEnum("STATE_FINISH", 8, 1000060);

        private static final /* synthetic */ RuntimeStateEnum[] $values() {
            return new RuntimeStateEnum[]{STATE_RETRIEVE, STATE_RERANKER, STATE_LLM_ANSWER, STATE_FAKE_STAGE_1, STATE_FAKE_STAGE_2, STATE_FAKE_STAGE_3, STATE_FAKE_STAGE_4, STATE_LOADING, STATE_FINISH};
        }

        static {
            RuntimeStateEnum[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RuntimeStateEnum(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<RuntimeStateEnum> getEntries() {
            return $ENTRIES;
        }

        public static RuntimeStateEnum valueOf(String str) {
            return (RuntimeStateEnum) Enum.valueOf(RuntimeStateEnum.class, str);
        }

        public static RuntimeStateEnum[] values() {
            return (RuntimeStateEnum[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }

        public final void setCode(int i) {
            this.code = i;
        }
    }

    static {
        Object[] array = RuntimeStateEnum.getEntries().toArray(new RuntimeStateEnum[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(array.length), 16));
        for (Object obj : array) {
            linkedHashMap.put(Integer.valueOf(((RuntimeStateEnum) obj).getCode()), obj);
        }
        runtimeMap = linkedHashMap;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeState(RuntimeStateEnum runtimeStateEnum) {
        super(runtimeStateEnum, null, 2, null);
        Intrinsics.checkNotNullParameter(runtimeStateEnum, "state");
    }
}
