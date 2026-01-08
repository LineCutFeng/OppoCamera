package com.oplus.gallery.photo_page.viewmodel.details;

import android.os.Bundle;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoInfoLoader.kt */
/* loaded from: classes7.dex */
public final class PhotoInfo {

    /* renamed from: a  reason: collision with root package name */
    public final int f14597a;
    public final String b;
    public final Bundle c;
    public final InfoCompleteness d;

    /* compiled from: PhotoInfoLoader.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/details/PhotoInfo$InfoCompleteness;", "", "(Ljava/lang/String;I)V", "BASIC", "MISSING", "COMPLETION", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class InfoCompleteness extends Enum<InfoCompleteness> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InfoCompleteness[] $VALUES;
        public static final InfoCompleteness BASIC = new InfoCompleteness("BASIC", 0);
        public static final InfoCompleteness MISSING = new InfoCompleteness("MISSING", 1);
        public static final InfoCompleteness COMPLETION = new InfoCompleteness("COMPLETION", 2);

        private static final /* synthetic */ InfoCompleteness[] $values() {
            return new InfoCompleteness[]{BASIC, MISSING, COMPLETION};
        }

        static {
            InfoCompleteness[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private InfoCompleteness(String str, int i) {
        }

        public static EnumEntries<InfoCompleteness> getEntries() {
            return $ENTRIES;
        }

        public static InfoCompleteness valueOf(String str) {
            return (InfoCompleteness) Enum.valueOf(InfoCompleteness.class, str);
        }

        public static InfoCompleteness[] values() {
            return (InfoCompleteness[]) $VALUES.clone();
        }
    }

    public PhotoInfo(int i, String str, Bundle bundle, InfoCompleteness infoCompleteness) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(bundle, "details");
        Intrinsics.checkNotNullParameter(infoCompleteness, "infoCompleteness");
        this.f14597a = i;
        this.b = str;
        this.c = bundle;
        this.d = infoCompleteness;
    }

    public final boolean equals(Object obj) {
        PhotoInfo photoInfo;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof PhotoInfo) && this.f14597a == (photoInfo = (PhotoInfo) obj).f14597a && Intrinsics.areEqual(this.b, photoInfo.b) && Intrinsics.areEqual(this.c, photoInfo.c) && this.d == photoInfo.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = nl.b(this.b, Integer.hashCode(this.f14597a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + b) * 31);
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("[index=");
        sb.append(this.f14597a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", isCompletion=");
        if (this.d == InfoCompleteness.COMPLETION) {
            z = true;
        } else {
            z = false;
        }
        return lg2.c(sb, z, ']');
    }
}
