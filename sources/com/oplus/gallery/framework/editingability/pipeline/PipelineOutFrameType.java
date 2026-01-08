package com.oplus.gallery.framework.editingability.pipeline;

import com.oplus.aiunit.vision.bic;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FramePipelineDriverUtil.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/PipelineOutFrameType;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "OUT_FRAME_FOR_SINK_PREVIEW", "OUT_FRAME_FOR_SINK_GET_BITMAP", "OUT_FRAME_FOR_SINK_OUTPUT", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PipelineOutFrameType extends Enum<PipelineOutFrameType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PipelineOutFrameType[] $VALUES;
    private final int value;
    public static final PipelineOutFrameType OUT_FRAME_FOR_SINK_PREVIEW = new PipelineOutFrameType("OUT_FRAME_FOR_SINK_PREVIEW", 0, 0);
    public static final PipelineOutFrameType OUT_FRAME_FOR_SINK_GET_BITMAP = new PipelineOutFrameType("OUT_FRAME_FOR_SINK_GET_BITMAP", 1, 1);
    public static final PipelineOutFrameType OUT_FRAME_FOR_SINK_OUTPUT = new PipelineOutFrameType("OUT_FRAME_FOR_SINK_OUTPUT", 2, 2);
    public static final a Companion = new a();

    /* compiled from: FramePipelineDriverUtil.kt */
    @SourceDebugExtension({"SMAP\nFramePipelineDriverUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePipelineDriverUtil.kt\ncom/oplus/gallery/framework/editingability/pipeline/PipelineOutFrameType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1042:1\n1#2:1043\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static PipelineOutFrameType a(int i) {
            Object obj;
            boolean z;
            Iterator<E> it = PipelineOutFrameType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((PipelineOutFrameType) obj).getValue() == i) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            PipelineOutFrameType pipelineOutFrameType = (PipelineOutFrameType) obj;
            if (pipelineOutFrameType != null) {
                return pipelineOutFrameType;
            }
            throw new IllegalArgumentException(bic.a("Invalid value: ", i));
        }
    }

    private static final /* synthetic */ PipelineOutFrameType[] $values() {
        return new PipelineOutFrameType[]{OUT_FRAME_FOR_SINK_PREVIEW, OUT_FRAME_FOR_SINK_GET_BITMAP, OUT_FRAME_FOR_SINK_OUTPUT};
    }

    static {
        PipelineOutFrameType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PipelineOutFrameType(String str, int i, int i2) {
        this.value = i2;
    }

    @JvmStatic
    public static final PipelineOutFrameType fromValue(int i) {
        Companion.getClass();
        return a.a(i);
    }

    public static EnumEntries<PipelineOutFrameType> getEntries() {
        return $ENTRIES;
    }

    public static PipelineOutFrameType valueOf(String str) {
        return (PipelineOutFrameType) Enum.valueOf(PipelineOutFrameType.class, str);
    }

    public static PipelineOutFrameType[] values() {
        return (PipelineOutFrameType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
