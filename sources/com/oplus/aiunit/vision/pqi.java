package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenameAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class pqi {

    /* renamed from: a  reason: collision with root package name */
    public prk f8616a;
    public a b;

    /* compiled from: RenameAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f8617a;
        public final String b;
        public final List<Integer> c;

        public a(String str, String str2, List<Integer> list) {
            Intrinsics.checkNotNullParameter(str, SmartOpenProvider.COLUMN_ALBUM_NAME);
            Intrinsics.checkNotNullParameter(str2, "folderPath");
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            this.f8617a = str;
            this.b = str2;
            this.c = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f8617a, aVar.f8617a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + nl.b(this.b, this.f8617a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlbumRenameParameters(albumName=");
            sb.append(this.f8617a);
            sb.append(", folderPath=");
            sb.append(this.b);
            sb.append(", bucketIds=");
            return irl.a(sb, this.c, ')');
        }
    }

    /* compiled from: RenameAlbumHelper.kt */
    @SourceDebugExtension({"SMAP\nRenameAlbumHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenameAlbumHelper.kt\ncom/oplus/gallery/business_lib/menuoperation/helper/RenameAlbumHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b {
        @JvmStatic
        public static boolean a(List list, String str, String str2, long j) {
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            Intrinsics.checkNotNullParameter(str, "folderPath");
            return b(list, str, str2, j, null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00d7, code lost:
            if (r0.intValue() != 1) goto L_0x0109;
         */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00a2  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00da  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x010c  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x011a A[SYNTHETIC] */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static boolean b(java.util.List r16, java.lang.String r17, java.lang.String r18, long r19, java.util.LinkedHashMap r21) {
            /*
            // Method dump skipped, instructions count: 302
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pqi.b.b(java.util.List, java.lang.String, java.lang.String, long, java.util.LinkedHashMap):boolean");
        }
    }
}
