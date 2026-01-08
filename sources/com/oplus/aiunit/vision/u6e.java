package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoSupportChecker.kt */
@SourceDebugExtension({"SMAP\nOliveVideoSupportChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoSupportChecker.kt\ncom/oplus/gallery/business_lib/olive/OliveVideoSupportChecker\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,215:1\n29#2:216\n81#3:217\n1#4:218\n46#5,3:219\n46#5,3:222\n46#5,3:225\n46#5,3:228\n46#5,3:231\n46#5,3:234\n46#5,3:237\n46#5,3:240\n*S KotlinDebug\n*F\n+ 1 OliveVideoSupportChecker.kt\ncom/oplus/gallery/business_lib/olive/OliveVideoSupportChecker\n*L\n126#1:216\n126#1:217\n157#1:219,3\n158#1:222,3\n164#1:225,3\n167#1:228,3\n185#1:231,3\n186#1:234,3\n187#1:237,3\n188#1:240,3\n*E\n"})
/* loaded from: classes8.dex */
public final class u6e {

    /* renamed from: a  reason: collision with root package name */
    public static final u6e f10680a = new u6e();

    /* compiled from: OliveVideoSupportChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10681a;
        public final int b;
        public final float c;
        public final String d;

        public a(String str, int i, int i2, float f) {
            Intrinsics.checkNotNullParameter(str, "codecType");
            this.f10681a = i;
            this.b = i2;
            this.c = f;
            this.d = str;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f10681a == (aVar = (a) obj).f10681a && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0 && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f10681a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveVideoDependInfo(width=");
            sb.append(this.f10681a);
            sb.append(", height=");
            sb.append(this.b);
            sb.append(", fps=");
            sb.append(this.c);
            sb.append(", codecType=");
            return q15.a(sb, this.d, ')');
        }
    }

    /* compiled from: OliveVideoSupportChecker.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long f10682a;
        public final long b;

        public b(long j, long j2) {
            this.f10682a = j;
            this.b = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f10682a == bVar.f10682a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Long.hashCode(this.f10682a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveVideoInfo(offset=");
            sb.append(this.f10682a);
            sb.append(", length=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: OliveVideoSupportChecker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[MediaItem.getOliveVideoDependInfo] width or height is invalid, width: " + this.$width + ", height: " + this.$height;
        }
    }

    /* compiled from: OliveVideoSupportChecker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $length;
        final /* synthetic */ long $offset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, long j2) {
            super(0);
            this.$offset = j;
            this.$length = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getOliveVideoInfo] invalid video info, offset: " + this.$offset + ", length: " + this.$length;
        }
    }

    /* compiled from: OliveVideoSupportChecker.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getOliveVideoInfo] failed to decode olive file, return null, exception: " + this.$e;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.u6e$a] */
    public static a a(kb5 kb5, qlc qlc, long j, long j2) {
        Integer num;
        Integer num2;
        Float f;
        String str;
        Uri e2 = qlc.e();
        th = 0;
        if (e2 != null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            ParcelFileDescriptor d2 = oc7.d(context, e2, OpenFileMode.MODE_READ.getMode(), "OliveVideoSupportChecker");
            if (d2 != null) {
                try {
                    Map<Integer, Object> a2 = kb5.a(CollectionsKt.listOf((Object[]) new Integer[]{4, 5, 6, 7, 3}), d2.getFileDescriptor(), new Pair<>(Long.valueOf(j), Long.valueOf(j2)));
                    Object obj = a2.get(4);
                    if (obj == null) {
                        kg8.K("OliveVideoSupportChecker", "getOrLog: failed to get width is null.", th);
                        obj = th;
                    }
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = th;
                    }
                    if (num == null) {
                        return th;
                    }
                    int intValue = num.intValue();
                    Object obj2 = a2.get(5);
                    if (obj2 == null) {
                        kg8.K("OliveVideoSupportChecker", "getOrLog: failed to get height is null.", th);
                        obj2 = th;
                    }
                    if (obj2 instanceof Integer) {
                        num2 = (Integer) obj2;
                    } else {
                        num2 = th;
                    }
                    if (num2 == null) {
                        return th;
                    }
                    int intValue2 = num2.intValue();
                    Object obj3 = a2.get(6);
                    if (obj3 == null) {
                        kg8.K("OliveVideoSupportChecker", "getOrLog: failed to get fps is null.", th);
                        obj3 = th;
                    }
                    if (obj3 instanceof Float) {
                        f = (Float) obj3;
                    } else {
                        f = th;
                    }
                    if (f == null) {
                        return th;
                    }
                    float floatValue = f.floatValue();
                    Object obj4 = a2.get(7);
                    if (obj4 == null) {
                        kg8.K("OliveVideoSupportChecker", "getOrLog: failed to get codecType is null.", th);
                        obj4 = th;
                    }
                    if (obj4 instanceof String) {
                        str = (String) obj4;
                    } else {
                        str = th;
                    }
                    if (str == null) {
                        return th;
                    }
                    return new a(str, intValue, intValue2, floatValue);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        CloseableKt.closeFinally(d2, th);
                    }
                }
            }
        }
        kg8.s("OliveVideoSupportChecker", 3, th, w6e.INSTANCE, 4);
        return th;
    }

    public static a b(qlc qlc) {
        boolean z;
        qlc.c v = qlc.v();
        Float f = null;
        if (v == null) {
            return null;
        }
        qlc.b bVar = (qlc.b) v;
        Integer c2 = bVar.c("4");
        if (c2 == null) {
            kg8.K("OliveVideoSupportChecker", "getOrLog: extra.width is null.", null);
            c2 = null;
        }
        if (c2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(c2);
        int intValue = c2.intValue();
        Integer c3 = bVar.c(TrackHelper.VALUE_SOURCE_QQ_0);
        if (c3 == null) {
            kg8.K("OliveVideoSupportChecker", "getOrLog: extra.height is null.", null);
            c3 = null;
        }
        if (c3 == null) {
            return null;
        }
        Intrinsics.checkNotNull(c3);
        int intValue2 = c3.intValue();
        if (intValue <= 0 || intValue2 <= 0) {
            kg8.c("OliveVideoSupportChecker", 3, new c(intValue, intValue2));
            return null;
        }
        String a2 = bVar.a("7");
        if (a2 == null) {
            kg8.K("OliveVideoSupportChecker", "getOrLog: extra.codecType is null.", null);
            a2 = null;
        }
        if (a2 == null || a2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        Float b2 = bVar.b(TrackHelper.VALUE_SOURCE_QQ_1);
        if (b2 == null) {
            kg8.K("OliveVideoSupportChecker", "getOrLog: extra.fps is null.", null);
        } else {
            f = b2;
        }
        if (f == null) {
            f = Float.valueOf(0.0f);
        }
        Intrinsics.checkNotNull(f);
        return new a(a2, intValue, intValue2, f.floatValue());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007d, code lost:
        if (r0 == null) goto L_0x0089;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.u6e.b c(com.oplus.aiunit.vision.qlc r16) {
        /*
        // Method dump skipped, instructions count: 250
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u6e.c(com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.u6e$b");
    }
}
