package com.oplus.gallery.photo_page.viewmodel.dataloading;

import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rue;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.xxk;
import com.oplus.aiunit.vision.yvk;
import com.oplus.aiunit.vision.z1n;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PhotoItemViewData.kt */
@SourceDebugExtension({"SMAP\nPhotoItemViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoItemViewData.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoItemViewData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n1#2:859\n*E\n"})
/* loaded from: classes7.dex */
public final class PhotoItemViewData {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f14564a;
    public final int b;
    public final String c;
    public final int d;
    public final long e;
    public final String f;
    public final Lazy g = LazyKt.lazy(new a(this));
    public final String h;
    public final int i;
    public final boolean j;
    public final ExtraMap k;
    public final Bundle l;
    public final qlc.c m;
    public final yvk n;
    public final xxk o;

    /* compiled from: PhotoItemViewData.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoItemViewData$ContentQuality;", "", "(Ljava/lang/String;I)V", "LOW", "MEDIUM", "HIGH", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class ContentQuality extends Enum<ContentQuality> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ContentQuality[] $VALUES;
        public static final ContentQuality LOW = new ContentQuality("LOW", 0);
        public static final ContentQuality MEDIUM = new ContentQuality("MEDIUM", 1);
        public static final ContentQuality HIGH = new ContentQuality("HIGH", 2);

        private static final /* synthetic */ ContentQuality[] $values() {
            return new ContentQuality[]{LOW, MEDIUM, HIGH};
        }

        static {
            ContentQuality[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ContentQuality(String str, int i) {
        }

        public static EnumEntries<ContentQuality> getEntries() {
            return $ENTRIES;
        }

        public static ContentQuality valueOf(String str) {
            return (ContentQuality) Enum.valueOf(ContentQuality.class, str);
        }

        public static ContentQuality[] values() {
            return (ContentQuality[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoItemViewData.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Uri> {
        final /* synthetic */ PhotoItemViewData this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData) {
            super(0);
            this.this$0 = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Uri invoke() {
            return this.this$0.f14564a.e();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x021d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoItemViewData(com.oplus.aiunit.vision.qlc r19, int r20) {
        /*
        // Method dump skipped, instructions count: 660
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData.<init>(com.oplus.aiunit.vision.qlc, int):void");
    }

    public static boolean o(long j, long j2) {
        if (j == j2 || (j & 384) == (j2 & 384)) {
            return false;
        }
        return true;
    }

    public static boolean p(long j, long j2) {
        if (j == j2 || (j & 1659174912) == (j2 & 1659174912)) {
            return false;
        }
        return true;
    }

    public final ContentQuality a() {
        Bundle bundle = this.l;
        boolean z = bundle.getBoolean("result_key_is_fast_capture_temporary_quick", false);
        boolean z2 = bundle.getBoolean("result_key_is_fast_capture_temporary_tmp", false);
        if (z) {
            return ContentQuality.MEDIUM;
        }
        if (z2) {
            return ContentQuality.LOW;
        }
        return ContentQuality.HIGH;
    }

    public final long b() {
        return this.l.getLong("key_ext_tag_flags");
    }

    public final int c() {
        int int$default = ExtraMap.getInt$default(this.k, "height", 0, 2, null);
        if (int$default > 0 || !m()) {
            return int$default;
        }
        return d().getHeight();
    }

    public final Size d() {
        qlc qlc;
        qlc B;
        fue b = fue.b(this.c);
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(b, "path");
        MediaObject f = b.f();
        if (f instanceof qlc) {
            qlc = (qlc) f;
        } else {
            qlc = null;
        }
        if (qlc == null || (B = vlc.B(qlc)) == null) {
            return new Size(-1, -1);
        }
        return new Size(B.Q, B.R);
    }

    public final int e() {
        return ExtraMap.getInt$default(this.k, "thumbRotation", 0, 2, null);
    }

    public final boolean equals(Object obj) {
        PhotoItemViewData photoItemViewData;
        String str;
        double[] dArr;
        boolean z;
        boolean z2 = obj instanceof PhotoItemViewData;
        if (!z2) {
            return false;
        }
        PhotoItemViewData photoItemViewData2 = (PhotoItemViewData) obj;
        if (!Intrinsics.areEqual(this.c, photoItemViewData2.c) || this.b != photoItemViewData2.b || this.i != photoItemViewData2.i) {
            return false;
        }
        double[] dArr2 = null;
        if (!Intrinsics.areEqual((Object) null, (Object) null) || this.d != photoItemViewData2.d || p(f(), photoItemViewData2.f()) || o(b(), photoItemViewData2.b()) || !Intrinsics.areEqual(this.h, photoItemViewData2.h)) {
            return false;
        }
        if (z2) {
            photoItemViewData = photoItemViewData2;
        } else {
            photoItemViewData = null;
        }
        if (photoItemViewData != null) {
            str = photoItemViewData.f;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(this.f, str)) {
            return false;
        }
        ExtraMap extraMap = this.k;
        Object obj2 = extraMap.get((Object) "fileSize");
        ExtraMap extraMap2 = photoItemViewData2.k;
        if (!Intrinsics.areEqual(obj2, extraMap2.get((Object) "fileSize")) || !Intrinsics.areEqual(extraMap.get((Object) "dateModifiedInSec"), extraMap2.get((Object) "dateModifiedInSec")) || !Intrinsics.areEqual(extraMap.get((Object) "isFavorite"), extraMap2.get((Object) "isFavorite")) || !Intrinsics.areEqual(extraMap.get((Object) "isYuvFormat"), extraMap2.get((Object) "isYuvFormat")) || !Intrinsics.areEqual(extraMap.get((Object) "mediaIconType"), extraMap2.get((Object) "mediaIconType")) || !Intrinsics.areEqual(extraMap.get((Object) "thumbRotation"), extraMap2.get((Object) "thumbRotation"))) {
            return false;
        }
        Object obj3 = extraMap.get((Object) "latLong");
        if (obj3 instanceof double[]) {
            dArr = (double[]) obj3;
        } else {
            dArr = null;
        }
        if (dArr != null) {
            Object obj4 = extraMap2.get((Object) "latLong");
            if (obj4 instanceof double[]) {
                dArr2 = (double[]) obj4;
            }
            if (Arrays.equals(dArr, dArr2)) {
                z = true;
                if (!z && Intrinsics.areEqual(this.o, photoItemViewData2.o)) {
                    return true;
                }
            }
        }
        z = false;
        return !z ? false : false;
    }

    public final long f() {
        return this.l.getLong("key_tag_flags");
    }

    public final int g() {
        int int$default = ExtraMap.getInt$default(this.k, "width", 0, 2, null);
        if (int$default > 0 || !m()) {
            return int$default;
        }
        return d().getWidth();
    }

    public final boolean h(PhotoItemViewData photoItemViewData) {
        boolean z;
        boolean z2;
        boolean z3;
        if (photoItemViewData == null) {
            return false;
        }
        String str = this.c;
        String str2 = photoItemViewData.c;
        if (Intrinsics.areEqual(str, str2) && m() && photoItemViewData.m()) {
            return true;
        }
        if (!Intrinsics.areEqual(str, str2) || this.d != photoItemViewData.d || !Intrinsics.areEqual(this.f, photoItemViewData.f) || p(f(), photoItemViewData.f()) || o(b(), photoItemViewData.b())) {
            return false;
        }
        ExtraMap extraMap = this.k;
        Object obj = extraMap.get((Object) "thumbRotation");
        ExtraMap extraMap2 = photoItemViewData.k;
        if (!Intrinsics.areEqual(obj, extraMap2.get((Object) "thumbRotation")) || !Intrinsics.areEqual(extraMap.get((Object) "isYuvFormat"), extraMap2.get((Object) "isYuvFormat")) || !Intrinsics.areEqual(extraMap.get((Object) "fileSize"), extraMap2.get((Object) "fileSize"))) {
            return false;
        }
        yvk yvk = this.n;
        if (yvk == null || Math.max(yvk.f12739a, yvk.b) < 3840) {
            z = false;
        } else {
            z = true;
        }
        yvk yvk2 = photoItemViewData.n;
        if (yvk2 == null || Math.max(yvk2.f12739a, yvk2.b) < 3840) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z == z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || !Intrinsics.areEqual(this.o, photoItemViewData.o)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        double[] dArr;
        int i8 = this.i;
        int i9 = 0;
        int a2 = l65.a(this.d, (((Integer.hashCode(i8) + l65.a(this.b, nl.b(this.c, i8 * 31, 31), 31)) * 31) + 0) * 31, 31);
        String str = this.h;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i10 = (a2 + i) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        ExtraMap extraMap = this.k;
        Object obj = extraMap.get((Object) "fileSize");
        if (obj != null) {
            i3 = obj.hashCode();
        } else {
            i3 = 0;
        }
        int i12 = (i11 + i3) * 31;
        Object obj2 = extraMap.get((Object) "dateModifiedInSec");
        if (obj2 != null) {
            i4 = obj2.hashCode();
        } else {
            i4 = 0;
        }
        int i13 = (i12 + i4) * 31;
        Object obj3 = extraMap.get((Object) "isFavorite");
        if (obj3 != null) {
            i5 = obj3.hashCode();
        } else {
            i5 = 0;
        }
        int i14 = (i13 + i5) * 31;
        Object obj4 = extraMap.get((Object) "isYuvFormat");
        if (obj4 != null) {
            i6 = obj4.hashCode();
        } else {
            i6 = 0;
        }
        int i15 = (i14 + i6) * 31;
        Object obj5 = extraMap.get((Object) "mediaIconType");
        if (obj5 != null) {
            i7 = obj5.hashCode();
        } else {
            i7 = 0;
        }
        int i16 = (i15 + i7) * 31;
        Object obj6 = extraMap.get((Object) "thumbRotation");
        if (obj6 != null) {
            i9 = obj6.hashCode();
        }
        int i17 = i16 + i9;
        Object obj7 = extraMap.get((Object) "latLong");
        if (obj7 instanceof double[]) {
            dArr = (double[]) obj7;
        } else {
            dArr = null;
        }
        if (dArr != null) {
            return (i17 * 31) + ArraysKt.toTypedArray(dArr).hashCode();
        }
        return i17;
    }

    public final boolean i() {
        qlc qlc = this.f14564a;
        if (vlc.p(qlc) || vlc.w(qlc)) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (!n()) {
            return false;
        }
        qlc qlc = this.f14564a;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (ehc.i(qlc.u(), 512)) {
            return true;
        }
        if (!qlc.Y() || qlc.O(131072) != 131072) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        boolean z = false;
        int i = this.i;
        if (i == 0) {
            String str = this.h;
            if (str == null || StringsKt.isBlank(str)) {
                z = true;
            }
            if (!z) {
                return t0d.j(str);
            }
            rue rue = z1n.f12811a;
            return z1n.i(fue.b(this.c));
        } else if (i == 1) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean l() {
        if ((this.f14564a.Q() & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) != 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        qlc qlc;
        qlc B;
        fue b = fue.b(this.c);
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(b, "path");
        MediaObject f = b.f();
        if (f instanceof qlc) {
            qlc = (qlc) f;
        } else {
            qlc = null;
        }
        if (qlc == null || (B = vlc.B(qlc)) == null || !vlc.s(B)) {
            return false;
        }
        return true;
    }

    public final boolean n() {
        boolean z = false;
        int i = this.i;
        if (i == 0) {
            String str = this.h;
            if (str == null || StringsKt.isBlank(str)) {
                z = true;
            }
            if (!z) {
                return t0d.n(str);
            }
            rue rue = z1n.f12811a;
            return z1n.j(fue.b(this.c));
        } else if (i == 3) {
            return true;
        } else {
            return false;
        }
    }

    public final String toString() {
        String str = "PhotoItemViewData(position=" + this.b + ", id=" + this.c + ", mediaId=" + this.d + ", version=" + this.e + ", mimeType=" + this.h + ", mediaType=" + this.i + ", width=" + g() + ", height=" + c() + ", fileSize=" + ExtraMap.getLong$default(this.k, "fileSize", 0, 2, null) + ", tagFlags=" + f() + ", extTagFlags=" + b() + ')';
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
