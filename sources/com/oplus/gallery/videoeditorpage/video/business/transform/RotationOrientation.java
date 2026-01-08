package com.oplus.gallery.videoeditorpage.video.business.transform;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RotationOrientation.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transform/RotationOrientation;", "", "degree", "", "(Ljava/lang/String;II)V", "getDegree", "()I", "anticlockwiseRotate", "TOP", "RIGHT", "BOTTOM", "LEFT", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class RotationOrientation extends Enum<RotationOrientation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RotationOrientation[] $VALUES;
    private final int degree;
    public static final RotationOrientation TOP = new RotationOrientation("TOP", 0, 0);
    public static final RotationOrientation RIGHT = new RotationOrientation("RIGHT", 1, 90);
    public static final RotationOrientation BOTTOM = new RotationOrientation("BOTTOM", 2, 180);
    public static final RotationOrientation LEFT = new RotationOrientation("LEFT", 3, 270);

    /* compiled from: RotationOrientation.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15839a;

        static {
            int[] iArr = new int[RotationOrientation.values().length];
            try {
                iArr[RotationOrientation.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotationOrientation.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RotationOrientation.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RotationOrientation.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15839a = iArr;
        }
    }

    private static final /* synthetic */ RotationOrientation[] $values() {
        return new RotationOrientation[]{TOP, RIGHT, BOTTOM, LEFT};
    }

    static {
        RotationOrientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RotationOrientation(String str, int i, int i2) {
        this.degree = i2;
    }

    public static EnumEntries<RotationOrientation> getEntries() {
        return $ENTRIES;
    }

    public static RotationOrientation valueOf(String str) {
        return (RotationOrientation) Enum.valueOf(RotationOrientation.class, str);
    }

    public static RotationOrientation[] values() {
        return (RotationOrientation[]) $VALUES.clone();
    }

    public final RotationOrientation anticlockwiseRotate() {
        int i = a.f15839a[ordinal()];
        if (i == 1) {
            return LEFT;
        }
        if (i == 2) {
            return BOTTOM;
        }
        if (i == 3) {
            return RIGHT;
        }
        if (i == 4) {
            return TOP;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getDegree() {
        return this.degree;
    }
}
