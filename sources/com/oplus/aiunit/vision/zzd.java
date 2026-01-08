package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveFrameFillerChecker.kt */
@SourceDebugExtension({"SMAP\nOliveFrameFillerChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveFrameFillerChecker.kt\ncom/oplus/gallery/business/contentloading/loader/util/OliveFrameFillerChecker\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n18#2,4:248\n50#2,7:252\n18#2,4:271\n50#2,7:275\n46#3,3:259\n46#3,3:262\n46#3,3:265\n29#4:268\n81#5:269\n1#6:270\n*S KotlinDebug\n*F\n+ 1 OliveFrameFillerChecker.kt\ncom/oplus/gallery/business/contentloading/loader/util/OliveFrameFillerChecker\n*L\n134#1:248,4\n134#1:252,7\n222#1:271,4\n222#1:275,7\n154#1:259,3\n155#1:262,3\n156#1:265,3\n212#1:268\n212#1:269\n*E\n"})
/* loaded from: classes8.dex */
public final class zzd {

    /* renamed from: a  reason: collision with root package name */
    public static final zzd f13201a = new zzd();

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Size f13202a;
        public final float b;
        public final Integer c;
        public final boolean d;

        public a(Size size, float f, Integer num, boolean z) {
            Intrinsics.checkNotNullParameter(size, "size");
            this.f13202a = size;
            this.b = f;
            this.c = num;
            this.d = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13202a, aVar.f13202a) && Float.compare(this.b, aVar.b) == 0 && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = ym4.a(this.b, this.f13202a.hashCode() * 31, 31);
            Integer num = this.c;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            return Boolean.hashCode(this.d) + ((a2 + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveVideoInfoBean(size=");
            sb.append(this.f13202a);
            sb.append(", fps=");
            sb.append(this.b);
            sb.append(", hevcProfile=");
            sb.append(this.c);
            sb.append(", isDolby=");
            return lg2.c(sb, this.d, ')');
        }
    }

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFrameFiller] size > 4K";
        }
    }

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFrameFiller] size = 4K";
        }
    }

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFrameFiller] fps >= threshold";
        }
    }

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFrameFiller] HDR & not HLG";
        }
    }

    /* compiled from: OliveFrameFillerChecker.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFrameFiller] cannot parse olive video info";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r14v13, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.oplus.aiunit.vision.qlc r16) {
        /*
        // Method dump skipped, instructions count: 793
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zzd.a(com.oplus.aiunit.vision.qlc):boolean");
    }
}
