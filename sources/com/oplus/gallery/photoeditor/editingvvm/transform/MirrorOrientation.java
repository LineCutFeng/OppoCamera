package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/MirrorOrientation;", "", "isHorizontalMirror", "", "(Ljava/lang/String;IZ)V", "()Z", "horizontalMirror", "MIRROR_NONE", "MIRROR_HORIZONTAL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MirrorOrientation extends Enum<MirrorOrientation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MirrorOrientation[] $VALUES;
    private final boolean isHorizontalMirror;
    public static final MirrorOrientation MIRROR_NONE = new MirrorOrientation("MIRROR_NONE", 0, false);
    public static final MirrorOrientation MIRROR_HORIZONTAL = new MirrorOrientation("MIRROR_HORIZONTAL", 1, true);

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15040a;

        static {
            int[] iArr = new int[MirrorOrientation.values().length];
            try {
                iArr[MirrorOrientation.MIRROR_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MirrorOrientation.MIRROR_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15040a = iArr;
        }
    }

    private static final /* synthetic */ MirrorOrientation[] $values() {
        return new MirrorOrientation[]{MIRROR_NONE, MIRROR_HORIZONTAL};
    }

    static {
        MirrorOrientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MirrorOrientation(String str, int i, boolean z) {
        this.isHorizontalMirror = z;
    }

    public static EnumEntries<MirrorOrientation> getEntries() {
        return $ENTRIES;
    }

    public static MirrorOrientation valueOf(String str) {
        return (MirrorOrientation) Enum.valueOf(MirrorOrientation.class, str);
    }

    public static MirrorOrientation[] values() {
        return (MirrorOrientation[]) $VALUES.clone();
    }

    public final MirrorOrientation horizontalMirror() {
        int i = a.f15040a[ordinal()];
        if (i == 1) {
            return MIRROR_HORIZONTAL;
        }
        if (i == 2) {
            return MIRROR_NONE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isHorizontalMirror() {
        return this.isHorizontalMirror;
    }
}
