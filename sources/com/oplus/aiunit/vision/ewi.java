package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResolutionUtil.kt */
@SourceDebugExtension({"SMAP\nResolutionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolutionUtil.kt\ncom/oplus/gallery/videoeditorpage/utlis/ResolutionUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Size.kt\nandroidx/core/util/SizeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n1789#2,2:433\n1791#2:437\n37#3:435\n49#3:436\n1#4:438\n*S KotlinDebug\n*F\n+ 1 ResolutionUtil.kt\ncom/oplus/gallery/videoeditorpage/utlis/ResolutionUtil\n*L\n338#1:433,2\n338#1:437\n338#1:435\n338#1:436\n*E\n"})
/* loaded from: classes11.dex */
public final class ewi {
    public static final int[] b;

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3872a = {"480p", "720p", "1080p", "2K", "4K"};
    public static final int[] c = {24, 30, 50, 60, 90, 120};

    /* compiled from: ResolutionUtil.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f3873a;
        public final String b;
        public final int c;
        public final int d;

        public a(int i, String str, int i2, int i3) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.f3873a = i;
            this.b = str;
            this.c = i2;
            this.d = i3;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f3873a == (aVar = (a) obj).f3873a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, nl.b(this.b, Integer.hashCode(this.f3873a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FpsInfo(position=");
            sb.append(this.f3873a);
            sb.append(", text=");
            sb.append(this.b);
            sb.append(", quality=");
            sb.append(this.c);
            sb.append(", descriptionId=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: ResolutionUtil.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f3874a;
        public final String b;
        public final String c;
        public final int d;

        public b(int i, int i2, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, IMediaFormat.KEY_QUALITY);
            this.f3874a = i;
            this.b = str;
            this.c = str2;
            this.d = i2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f3874a == (bVar = (b) obj).f3874a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + nl.b(this.c, nl.b(this.b, Integer.hashCode(this.f3874a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ResolutionInfo(position=");
            sb.append(this.f3874a);
            sb.append(", text=");
            sb.append(this.b);
            sb.append(", quality=");
            sb.append(this.c);
            sb.append(", descriptionId=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: ResolutionUtil.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $ratioValue;
        final /* synthetic */ Size $videoSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, Size size) {
            super(0);
            this.$ratioValue = f;
            this.$videoSize = size;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getResolutionSize] ratioValue: " + this.$ratioValue + ", videoSize: " + this.$videoSize;
        }
    }

    /* compiled from: ResolutionUtil.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Size $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Size size) {
            super(0);
            this.$it = size;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getResolutionSize] ratioOption is null, originalSize: " + this.$it;
        }
    }

    static {
        int i = R$string.videoeditor_save_video_tips_resolution_480p;
        int i2 = R$string.videoeditor_save_video_tips_resolution_720p;
        int i3 = R$string.videoeditor_save_video_tips_resolution_1080p;
        int i4 = R$string.videoeditor_save_video_tips_resolution_2k;
        b = new int[]{i, i2, i3, i4, i4};
    }

    @JvmStatic
    public static final Size a(Size size, Size size2) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(size2, "resolutionSize");
        if (f(size, size2)) {
            return e(((float) size.getWidth()) / ((float) size.getHeight()), size2);
        }
        return size;
    }

    @JvmStatic
    public static final Size b(String str) {
        Intrinsics.checkNotNullParameter(str, "resolutionLevel");
        int hashCode = str.hashCode();
        if (hashCode != 1625) {
            if (hashCode != 1687) {
                if (hashCode != 1604548) {
                    if (hashCode != 1688155) {
                        if (hashCode == 46737913 && str.equals("1080p")) {
                            return new Size(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080);
                        }
                    } else if (str.equals("720p")) {
                        return new Size(VideoUtils.VIDEO_RESOLUTION_1280, 720);
                    }
                } else if (str.equals("480p")) {
                    return new Size(854, 480);
                }
            } else if (str.equals("4K")) {
                return new Size(3840, 2160);
            }
        } else if (str.equals("2K")) {
            return new Size(2560, VideoUtils.VIDEO_RESOLUTION_1440);
        }
        return new Size(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080);
    }

    @JvmStatic
    public static final String c(Size size, boolean z) {
        Intrinsics.checkNotNullParameter(size, "size");
        if (g(size, b("4K"), z)) {
            return "8K";
        }
        String str = "2K";
        if (g(size, b(str), z)) {
            return "4K";
        }
        if (!g(size, b("1080p"), z)) {
            str = "720p";
            if (g(size, b(str), z)) {
                return "1080p";
            }
            if (!g(size, b("480p"), z)) {
                return "480p";
            }
        }
        return str;
    }

    @JvmStatic
    public static final Size d(Size size, dfi dfi, String str) {
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "resolutionLevel");
        if (dfi != null) {
            f = dfi.b;
        } else {
            if (size != null) {
                kg8.c("ResolutionUtil", 3, new d(size));
                if (size.getHeight() == 0 || size.getWidth() == 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    size = null;
                }
                if (size != null) {
                    f = ((float) size.getWidth()) / ((float) size.getHeight());
                }
            }
            f = 1.0f;
        }
        Size e = e(f, b(str));
        kg8.c("ResolutionUtil", 3, new c(f, e));
        return e;
    }

    @JvmStatic
    public static final Size e(float f, Size size) {
        Size size2;
        Intrinsics.checkNotNullParameter(size, "resolutionSize");
        if (f > 1.0f) {
            size2 = new Size(Math.max(size.getWidth(), size.getHeight()), Math.min(size.getWidth(), size.getHeight()));
        } else {
            size2 = new Size(Math.min(size.getWidth(), size.getHeight()), Math.max(size.getWidth(), size.getHeight()));
        }
        Size d2 = atk.d(f, size2);
        return new Size((((d2.getWidth() - 4) / 4) + 1) * 4, (((d2.getHeight() - 2) / 2) + 1) * 2);
    }

    @JvmStatic
    public static final boolean f(Size size, Size size2) {
        Intrinsics.checkNotNullParameter(size, "source");
        Intrinsics.checkNotNullParameter(size2, "limit");
        return g(size, size2, false);
    }

    @JvmStatic
    public static final boolean g(Size size, Size size2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(size, "source");
        Intrinsics.checkNotNullParameter(size2, "limit");
        int width = size2.getWidth();
        int i2 = 32;
        if (z) {
            i = 32;
        } else {
            i = 0;
        }
        int i3 = width + i;
        int height = size2.getHeight();
        if (!z) {
            i2 = 0;
        }
        int i4 = height + i2;
        if (Math.max(size.getWidth(), size.getHeight()) > Math.max(i3, i4) || Math.min(size.getWidth(), size.getHeight()) > Math.min(i3, i4)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final fin h() {
        Size size;
        float f;
        Intrinsics.checkNotNullParameter("video/hevc", "mimeType");
        Pair b2 = z64.b(new qgn("video/hevc", false, 6));
        if (b2 == null) {
            return null;
        }
        int intValue = ((Number) b2.component1()).intValue();
        int intValue2 = ((Number) b2.component2()).intValue();
        VideoResolutionType.b bVar = VideoResolutionType.Companion;
        Size size2 = new Size(intValue, intValue2);
        bVar.getClass();
        int ordinal = VideoResolutionType.b.a(size2).ordinal();
        VideoResolutionType videoResolutionType = VideoResolutionType.R_4K;
        if (ordinal > videoResolutionType.ordinal()) {
            size = l2a.b(videoResolutionType);
        } else {
            size = new Size(intValue, intValue2);
        }
        boolean e = bq4.e("feature_is_support_120fps_encode_platform", false, 6);
        float a2 = z64.a(new qgn("video/hevc", false, 6), size);
        if (e) {
            f = 120.0f;
        } else {
            f = 60.0f;
        }
        fin fin = new fin(size.getWidth(), size.getHeight(), w90.b(a2, 30.0f, f), null);
        kg8.c("ResolutionUtil", 3, new jwi(fin));
        return fin;
    }
}
