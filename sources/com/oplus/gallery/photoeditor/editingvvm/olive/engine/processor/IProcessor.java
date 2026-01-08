package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor;

import android.graphics.Bitmap;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;

/* compiled from: IProcessor.kt */
/* loaded from: classes10.dex */
public interface IProcessor extends AutoCloseable {

    /* compiled from: IProcessor.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/IProcessor$ProcessorState;", "", "(Ljava/lang/String;I)V", "IDLE", "INITING", "INITED", "RELEASEING", "RELEASED", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class ProcessorState extends Enum<ProcessorState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProcessorState[] $VALUES;
        public static final ProcessorState IDLE = new ProcessorState("IDLE", 0);
        public static final ProcessorState INITING = new ProcessorState("INITING", 1);
        public static final ProcessorState INITED = new ProcessorState("INITED", 2);
        public static final ProcessorState RELEASEING = new ProcessorState("RELEASEING", 3);
        public static final ProcessorState RELEASED = new ProcessorState("RELEASED", 4);

        private static final /* synthetic */ ProcessorState[] $values() {
            return new ProcessorState[]{IDLE, INITING, INITED, RELEASEING, RELEASED};
        }

        static {
            ProcessorState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ProcessorState(String str, int i) {
        }

        public static EnumEntries<ProcessorState> getEntries() {
            return $ENTRIES;
        }

        public static ProcessorState valueOf(String str) {
            return (ProcessorState) Enum.valueOf(ProcessorState.class, str);
        }

        public static ProcessorState[] values() {
            return (ProcessorState[]) $VALUES.clone();
        }
    }

    /* compiled from: IProcessor.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/IProcessor$ProcessorType;", "", "(Ljava/lang/String;I)V", "UP_SCALE", "ENHANCER", "PRO_XDR", "HDR_VIDEO_FRAME_TRANSFORM", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class ProcessorType extends Enum<ProcessorType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProcessorType[] $VALUES;
        public static final ProcessorType UP_SCALE = new ProcessorType("UP_SCALE", 0);
        public static final ProcessorType ENHANCER = new ProcessorType("ENHANCER", 1);
        public static final ProcessorType PRO_XDR = new ProcessorType("PRO_XDR", 2);
        public static final ProcessorType HDR_VIDEO_FRAME_TRANSFORM = new ProcessorType("HDR_VIDEO_FRAME_TRANSFORM", 3);

        private static final /* synthetic */ ProcessorType[] $values() {
            return new ProcessorType[]{UP_SCALE, ENHANCER, PRO_XDR, HDR_VIDEO_FRAME_TRANSFORM};
        }

        static {
            ProcessorType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ProcessorType(String str, int i) {
        }

        public static EnumEntries<ProcessorType> getEntries() {
            return $ENTRIES;
        }

        public static ProcessorType valueOf(String str) {
            return (ProcessorType) Enum.valueOf(ProcessorType.class, str);
        }

        public static ProcessorType[] values() {
            return (ProcessorType[]) $VALUES.clone();
        }
    }

    /* compiled from: IProcessor.kt */
    /* loaded from: classes10.dex */
    public static abstract class a {
    }

    ProcessorType getType();

    boolean init();

    void z6(a aVar, Function3<? super Long, ? super Bitmap, ? super Bundle, Unit> function3);
}
