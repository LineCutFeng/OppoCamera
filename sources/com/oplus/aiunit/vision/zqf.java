package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhotoDetailsVideoDetailParser.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsVideoDetailParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsVideoDetailParser.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetailsVideoDetailParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,274:1\n1855#2,2:275\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsVideoDetailParser.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetailsVideoDetailParser\n*L\n128#1:275,2\n*E\n"})
/* loaded from: classes7.dex */
public final class zqf {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13102a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: PhotoDetailsVideoDetailParser.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f13103a;
        public final String b;
        public final String c;
        public final String d;

        public /* synthetic */ a(String str, String str2, int i) {
            this(str, (i & 2) != 0 ? null : str2, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13103a, aVar.f13103a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int hashCode = this.f13103a.hashCode() * 31;
            int i3 = 0;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = (hashCode + i) * 31;
            String str2 = this.c;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            String str3 = this.d;
            if (str3 != null) {
                i3 = str3.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PhotoDetailsVideoModelTitleData(videoModelTitle=");
            sb.append(this.f13103a);
            sb.append(", videoLensModelTitle=");
            sb.append(this.b);
            sb.append(", videoFocalLengthTitle=");
            sb.append(this.c);
            sb.append(", videoMaxApertureValueTitle=");
            return q15.a(sb, this.d, ')');
        }

        public a(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "videoModelTitle");
            this.f13103a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }
    }

    /* compiled from: PhotoDetailsVideoDetailParser.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<ArrayList<a>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<a> invoke() {
            ArrayList<a> arrayList = new ArrayList<>();
            arrayList.add(new a("com.oplus.product.model", "com.oplus.lens.model", "com.oplus.lens.focal_length", "com.oplus.lens.max_aperture_value"));
            arrayList.add(new a("com.apple.quicktime.model", "com.apple.quicktime.camera.lens_model", 12));
            arrayList.add(new a("com.xiaomi.product.marketname", null, 14));
            arrayList.add(new a("com.android.marketing_name", null, 14));
            return arrayList;
        }
    }

    public static String a(String str, String str2, String str3) {
        int i = StringsKt__StringsKt.lastIndexOf$default(str, str2, 0, false, 6, (Object) null);
        if (i < 0 || i >= str.length()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (Intrinsics.areEqual(str3, TtmlNode.RUBY_BEFORE)) {
            while (true) {
                i--;
                if (i < 0 || (!Character.isDigit(str.charAt(i)) && !Intrinsics.areEqual(String.valueOf(str.charAt(i)), "."))) {
                    break;
                }
                sb.insert(0, str.charAt(i));
            }
        } else {
            int length = str2.length() + i;
            while (length < str.length() && (Character.isDigit(str.charAt(length)) || Intrinsics.areEqual(String.valueOf(str.charAt(length)), "."))) {
                sb.append(str.charAt(length));
                length++;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
