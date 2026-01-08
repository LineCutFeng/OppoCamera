package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionRequestBuilder.kt */
@SourceDebugExtension({"SMAP\nCaptionRequestBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionRequestBuilder.kt\ncom/oplus/andes/photos/kit/search/request/CaptionRequestBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n1855#2:257\n1549#2:258\n1620#2,3:259\n1855#2,2:263\n1856#2:265\n1747#2,3:266\n1#3:262\n*S KotlinDebug\n*F\n+ 1 CaptionRequestBuilder.kt\ncom/oplus/andes/photos/kit/search/request/CaptionRequestBuilder\n*L\n86#1:257\n89#1:258\n89#1:259,3\n98#1:263,2\n86#1:265\n224#1:266,3\n*E\n"})
/* loaded from: classes7.dex */
public final class o13 implements zja<bbi, n13> {

    /* compiled from: CaptionRequestBuilder.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f7863a;
        public final int b;
        public final int c;
        public final String d;

        public a(String str, int i, int i2, String str2) {
            Intrinsics.checkNotNullParameter(str, "term");
            this.f7863a = str;
            this.b = i;
            this.c = i2;
            this.d = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7863a, aVar.f7863a) && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.c, l65.a(this.b, this.f7863a.hashCode() * 31, 31), 31);
            String str = this.d;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FilteredTerm(term=");
            sb.append(this.f7863a);
            sb.append(", index=");
            sb.append(this.b);
            sb.append(", termType=");
            sb.append(this.c);
            sb.append(", wordClass=");
            return vdo.a(sb, this.d, ")");
        }
    }

    public static String a(String str) {
        Intrinsics.checkNotNullParameter(str, "term");
        StringBuilder sb = new StringBuilder("scan_caption.caption_content0 LIKE '%");
        sb.append(str);
        sb.append("%'");
        return " SELECT local_media.media_id,local_media._id,local_media.media_type,local_media.datetaken FROM scan_caption INNER JOIN local_media ON scan_caption.local_media_table_id = local_media._id WHERE " + ((Object) sb) + " AND (local_media.is_trashed = 0 ) AND (local_media.invalid IN (0,4))";
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x03f1  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0144  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.n13> b(com.oplus.aiunit.vision.bbi r32) {
        /*
        // Method dump skipped, instructions count: 1073
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o13.b(com.oplus.aiunit.vision.bbi):java.util.List");
    }
}
