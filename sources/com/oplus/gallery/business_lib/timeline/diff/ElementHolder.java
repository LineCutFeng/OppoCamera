package com.oplus.gallery.business_lib.timeline.diff;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.oplus.aiunit.vision.okh;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: ElementHolder.kt */
/* loaded from: classes8.dex */
public class ElementHolder {
    public boolean c;
    public ValueAnimator j;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f13625a = new Rect();
    public float b = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;
    public float f = 1.0f;
    public DiffAnimateState g = DiffAnimateState.NONE;
    public final okh h = new okh();
    public final okh i = new okh();

    /* compiled from: ElementHolder.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/diff/ElementHolder$DiffAnimateState;", "", "(Ljava/lang/String;I)V", "NONE", "INSERT", "REMOVE", "MOVE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class DiffAnimateState extends Enum<DiffAnimateState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DiffAnimateState[] $VALUES;
        public static final DiffAnimateState NONE = new DiffAnimateState("NONE", 0);
        public static final DiffAnimateState INSERT = new DiffAnimateState("INSERT", 1);
        public static final DiffAnimateState REMOVE = new DiffAnimateState("REMOVE", 2);
        public static final DiffAnimateState MOVE = new DiffAnimateState("MOVE", 3);

        private static final /* synthetic */ DiffAnimateState[] $values() {
            return new DiffAnimateState[]{NONE, INSERT, REMOVE, MOVE};
        }

        static {
            DiffAnimateState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DiffAnimateState(String str, int i) {
        }

        public static EnumEntries<DiffAnimateState> getEntries() {
            return $ENTRIES;
        }

        public static DiffAnimateState valueOf(String str) {
            return (DiffAnimateState) Enum.valueOf(DiffAnimateState.class, str);
        }

        public static DiffAnimateState[] values() {
            return (DiffAnimateState[]) $VALUES.clone();
        }
    }

    public final boolean a(IntRange intRange) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(intRange, "range");
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i = this.h.f8096a;
        if (first > i || i > last) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            int first2 = intRange.getFirst();
            int last2 = intRange.getLast();
            int i2 = this.i.f8096a;
            if (first2 > i2 || i2 > last2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    public final void b(DiffAnimateState diffAnimateState) {
        Intrinsics.checkNotNullParameter(diffAnimateState, "<set-?>");
        this.g = diffAnimateState;
    }

    public final String toString() {
        return "rect" + this.f13625a + ", alpha[" + this.b + "], state[" + this.g + "], startIndex=" + this.h.f8096a + ", endIndex=" + this.i.f8096a;
    }
}
