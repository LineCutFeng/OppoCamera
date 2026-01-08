package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/RotateOrientation;", "", "angle", "", "(Ljava/lang/String;II)V", "getAngle", "()I", "anticlockwiseRotate", "ROTATE_TOP", "ROTATE_RIGHT", "ROTATE_BOTTOM", "ROTATE_LEFT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RotateOrientation extends Enum<RotateOrientation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RotateOrientation[] $VALUES;
    private final int angle;
    public static final RotateOrientation ROTATE_TOP = new RotateOrientation("ROTATE_TOP", 0, 0);
    public static final RotateOrientation ROTATE_RIGHT = new RotateOrientation("ROTATE_RIGHT", 1, 90);
    public static final RotateOrientation ROTATE_BOTTOM = new RotateOrientation("ROTATE_BOTTOM", 2, 180);
    public static final RotateOrientation ROTATE_LEFT = new RotateOrientation("ROTATE_LEFT", 3, 270);

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15041a;

        static {
            int[] iArr = new int[RotateOrientation.values().length];
            try {
                iArr[RotateOrientation.ROTATE_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotateOrientation.ROTATE_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RotateOrientation.ROTATE_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RotateOrientation.ROTATE_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15041a = iArr;
        }
    }

    private static final /* synthetic */ RotateOrientation[] $values() {
        return new RotateOrientation[]{ROTATE_TOP, ROTATE_RIGHT, ROTATE_BOTTOM, ROTATE_LEFT};
    }

    static {
        RotateOrientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RotateOrientation(String str, int i, int i2) {
        this.angle = i2;
    }

    public static EnumEntries<RotateOrientation> getEntries() {
        return $ENTRIES;
    }

    public static RotateOrientation valueOf(String str) {
        return (RotateOrientation) Enum.valueOf(RotateOrientation.class, str);
    }

    public static RotateOrientation[] values() {
        return (RotateOrientation[]) $VALUES.clone();
    }

    public final RotateOrientation anticlockwiseRotate() {
        int i = a.f15041a[ordinal()];
        if (i == 1) {
            return ROTATE_LEFT;
        }
        if (i == 2) {
            return ROTATE_BOTTOM;
        }
        if (i == 3) {
            return ROTATE_RIGHT;
        }
        if (i == 4) {
            return ROTATE_TOP;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getAngle() {
        return this.angle;
    }
}
