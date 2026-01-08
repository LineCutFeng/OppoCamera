package com.oplus.gallery.basebiz.transition;

import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rd5;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTransitionMaker.kt */
/* loaded from: classes8.dex */
public final class InvokeFrom {

    /* renamed from: a  reason: collision with root package name */
    public final String f13475a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final EnterPhotoType e;

    /* compiled from: PhotoTransitionMaker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/InvokeFrom$EnterPhotoType;", "", "(Ljava/lang/String;I)V", "FROM_FILE_MANAGER", "OTHER", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class EnterPhotoType extends Enum<EnterPhotoType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnterPhotoType[] $VALUES;
        public static final EnterPhotoType FROM_FILE_MANAGER = new EnterPhotoType("FROM_FILE_MANAGER", 0);
        public static final EnterPhotoType OTHER = new EnterPhotoType("OTHER", 1);

        private static final /* synthetic */ EnterPhotoType[] $values() {
            return new EnterPhotoType[]{FROM_FILE_MANAGER, OTHER};
        }

        static {
            EnterPhotoType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EnterPhotoType(String str, int i) {
        }

        public static EnumEntries<EnterPhotoType> getEntries() {
            return $ENTRIES;
        }

        public static EnterPhotoType valueOf(String str) {
            return (EnterPhotoType) Enum.valueOf(EnterPhotoType.class, str);
        }

        public static EnterPhotoType[] values() {
            return (EnterPhotoType[]) $VALUES.clone();
        }
    }

    public InvokeFrom() {
        this("", false, "", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InvokeFrom)) {
            return false;
        }
        InvokeFrom invokeFrom = (InvokeFrom) obj;
        if (Intrinsics.areEqual(this.f13475a, invokeFrom.f13475a) && Intrinsics.areEqual(this.b, invokeFrom.b) && this.c == invokeFrom.c && this.d == invokeFrom.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rd5.a(this.c, nl.b(this.b, this.f13475a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InvokeFrom(callerPackage=");
        sb.append(this.f13475a);
        sb.append(", parentPage=");
        sb.append(this.b);
        sb.append(", fromExternal=");
        sb.append(this.c);
        sb.append(", fromSelfSplit=");
        return lg2.c(sb, this.d, ')');
    }

    public InvokeFrom(String str, boolean z, String str2, boolean z2) {
        EnterPhotoType enterPhotoType;
        Intrinsics.checkNotNullParameter(str, "callerPackage");
        Intrinsics.checkNotNullParameter(str2, "parentPage");
        this.f13475a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        if (Intrinsics.areEqual(str2, "from_file_manager")) {
            enterPhotoType = EnterPhotoType.FROM_FILE_MANAGER;
        } else {
            enterPhotoType = EnterPhotoType.OTHER;
        }
        this.e = enterPhotoType;
    }
}
