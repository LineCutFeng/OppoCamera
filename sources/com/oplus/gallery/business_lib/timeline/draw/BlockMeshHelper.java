package com.oplus.gallery.business_lib.timeline.draw;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlockMeshHelper.kt */
@SourceDebugExtension({"SMAP\nBlockMeshHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockMeshHelper.kt\ncom/oplus/gallery/business_lib/timeline/draw/BlockMeshHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,262:1\n13404#2,3:263\n*S KotlinDebug\n*F\n+ 1 BlockMeshHelper.kt\ncom/oplus/gallery/business_lib/timeline/draw/BlockMeshHelper\n*L\n200#1:263,3\n*E\n"})
/* loaded from: classes8.dex */
public final class BlockMeshHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final short[] f13643a = {0, 1, 3, 3, 1, 2};
    public static final short[] b;
    public static final float[] c;

    /* compiled from: BlockMeshHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/draw/BlockMeshHelper$SlotRotation;", "", "degree", "", "offset", "(Ljava/lang/String;III)V", "getDegree", "()I", "getOffset", "DEGREE_0", "DEGREE_90", "DEGREE_180", "DEGREE_270", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class SlotRotation extends Enum<SlotRotation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SlotRotation[] $VALUES;
        private final int degree;
        private final int offset;
        public static final SlotRotation DEGREE_0 = new SlotRotation("DEGREE_0", 0, 0, 0);
        public static final SlotRotation DEGREE_90 = new SlotRotation("DEGREE_90", 1, 90, 2);
        public static final SlotRotation DEGREE_180 = new SlotRotation("DEGREE_180", 2, 180, 4);
        public static final SlotRotation DEGREE_270 = new SlotRotation("DEGREE_270", 3, 270, 6);

        private static final /* synthetic */ SlotRotation[] $values() {
            return new SlotRotation[]{DEGREE_0, DEGREE_90, DEGREE_180, DEGREE_270};
        }

        static {
            SlotRotation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SlotRotation(String str, int i, int i2, int i3) {
            this.degree = i2;
            this.offset = i3;
        }

        public static EnumEntries<SlotRotation> getEntries() {
            return $ENTRIES;
        }

        public static SlotRotation valueOf(String str) {
            return (SlotRotation) Enum.valueOf(SlotRotation.class, str);
        }

        public static SlotRotation[] values() {
            return (SlotRotation[]) $VALUES.clone();
        }

        public final int getDegree() {
            return this.degree;
        }

        public final int getOffset() {
            return this.offset;
        }
    }

    static {
        short[] sArr = new short[4824];
        for (int i = 0; i < 4824; i++) {
            sArr[i] = (short) (((i / 6) * 4) + f13643a[i % 6]);
        }
        b = sArr;
        c = new float[8];
    }
}
