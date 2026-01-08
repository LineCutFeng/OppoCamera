package com.oplus.gallery.videoeditorpage.memories.util;

import android.content.Context;
import android.net.Uri;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.jkn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zt4;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: VideoEditorTrackerHelper.kt */
@SourceDebugExtension({"SMAP\nVideoEditorTrackerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditorTrackerHelper.kt\ncom/oplus/gallery/videoeditorpage/memories/util/VideoEditorTrackerHelper\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,495:1\n29#2:496\n1#3:497\n1549#4:498\n1620#4,3:499\n1549#4:509\n1620#4,3:510\n1549#4:513\n1620#4,3:514\n1549#4:517\n1620#4,3:518\n1549#4:521\n1620#4,3:522\n1549#4:525\n1620#4,3:526\n1549#4:529\n1620#4,3:530\n1549#4:533\n1620#4,3:534\n526#5:502\n511#5,6:503\n*S KotlinDebug\n*F\n+ 1 VideoEditorTrackerHelper.kt\ncom/oplus/gallery/videoeditorpage/memories/util/VideoEditorTrackerHelper\n*L\n246#1:496\n413#1:498\n413#1:499,3\n415#1:509\n415#1:510,3\n416#1:513\n416#1:514,3\n417#1:517\n417#1:518,3\n418#1:521\n418#1:522,3\n419#1:525\n419#1:526,3\n420#1:529\n420#1:530,3\n421#1:533\n421#1:534,3\n414#1:502\n414#1:503,6\n*E\n"})
/* loaded from: classes11.dex */
public final class VideoEditorTrackerHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final VideoEditorTrackerHelper f15689a = new VideoEditorTrackerHelper();
    public static final StringBuilder b = new StringBuilder();
    public static final StringBuilder c = new StringBuilder();
    public static final Lazy d = LazyKt.lazy(d.INSTANCE);

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/memories/util/VideoEditorTrackerHelper$MenuLevelType;", "", "(Ljava/lang/String;I)V", "FIRST_LEVEL", "SECONDARY_LEVEL", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class MenuLevelType extends Enum<MenuLevelType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MenuLevelType[] $VALUES;
        public static final MenuLevelType FIRST_LEVEL = new MenuLevelType("FIRST_LEVEL", 0);
        public static final MenuLevelType SECONDARY_LEVEL = new MenuLevelType("SECONDARY_LEVEL", 1);

        private static final /* synthetic */ MenuLevelType[] $values() {
            return new MenuLevelType[]{FIRST_LEVEL, SECONDARY_LEVEL};
        }

        static {
            MenuLevelType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MenuLevelType(String str, int i) {
        }

        public static EnumEntries<MenuLevelType> getEntries() {
            return $ENTRIES;
        }

        public static MenuLevelType valueOf(String str) {
            return (MenuLevelType) Enum.valueOf(MenuLevelType.class, str);
        }

        public static MenuLevelType[] values() {
            return (MenuLevelType[]) $VALUES.clone();
        }
    }

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/memories/util/VideoEditorTrackerHelper$SourceType;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "IMAGE", "VIDEO", "OLIVE", "UNKNOWN", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class SourceType extends Enum<SourceType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SourceType[] $VALUES;
        private final int code;
        public static final SourceType IMAGE = new SourceType("IMAGE", 0, 0);
        public static final SourceType VIDEO = new SourceType("VIDEO", 1, 1);
        public static final SourceType OLIVE = new SourceType("OLIVE", 2, 2);
        public static final SourceType UNKNOWN = new SourceType("UNKNOWN", 3, 3);

        private static final /* synthetic */ SourceType[] $values() {
            return new SourceType[]{IMAGE, VIDEO, OLIVE, UNKNOWN};
        }

        static {
            SourceType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SourceType(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<SourceType> getEntries() {
            return $ENTRIES;
        }

        public static SourceType valueOf(String str) {
            return (SourceType) Enum.valueOf(SourceType.class, str);
        }

        public static SourceType[] values() {
            return (SourceType[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f15690a;
        public long b;
        public final String c;
        public long d;
        public final String e;
        public final String f;
        public final String g;
        public final String h;

        public a(long j, long j2, String str, long j3, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(str, "sourceResolution");
            Intrinsics.checkNotNullParameter(str2, "sourceMimeType");
            Intrinsics.checkNotNullParameter(str3, "sourceHdrType");
            Intrinsics.checkNotNullParameter(str4, "sourceType");
            Intrinsics.checkNotNullParameter(str5, "sourceFps");
            this.f15690a = j;
            this.b = j2;
            this.c = str;
            this.d = j3;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = str5;
        }

        public static a a(a aVar) {
            long j = aVar.f15690a;
            long j2 = aVar.b;
            String str = aVar.c;
            long j3 = aVar.d;
            String str2 = aVar.e;
            String str3 = aVar.f;
            String str4 = aVar.g;
            String str5 = aVar.h;
            Intrinsics.checkNotNullParameter(str, "sourceResolution");
            Intrinsics.checkNotNullParameter(str2, "sourceMimeType");
            Intrinsics.checkNotNullParameter(str3, "sourceHdrType");
            Intrinsics.checkNotNullParameter(str4, "sourceType");
            Intrinsics.checkNotNullParameter(str5, "sourceFps");
            return new a(j, j2, str, j3, str2, str3, str4, str5);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15690a == aVar.f15690a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.h.hashCode() + nl.b(this.g, nl.b(this.f, nl.b(this.e, u8b.a(this.d, nl.b(this.c, u8b.a(this.b, Long.hashCode(this.f15690a) * 31, 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TrackVideoData(originSourceSize=");
            sb.append(this.f15690a);
            sb.append(", sourceSize=");
            sb.append(this.b);
            sb.append(", sourceResolution=");
            sb.append(this.c);
            sb.append(", sourceDuration=");
            sb.append(this.d);
            sb.append(", sourceMimeType=");
            sb.append(this.e);
            sb.append(", sourceHdrType=");
            sb.append(this.f);
            sb.append(", sourceType=");
            sb.append(this.g);
            sb.append(", sourceFps=");
            return q15.a(sb, this.h, ')');
        }
    }

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15691a;

        static {
            int[] iArr = new int[MenuLevelType.values().length];
            try {
                iArr[MenuLevelType.FIRST_LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MenuLevelType.SECONDARY_LEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15691a = iArr;
        }
    }

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $firstLevelExceptionId;
        final /* synthetic */ String $secondLevelExceptionId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2) {
            super(0);
            this.$firstLevelExceptionId = str;
            this.$secondLevelExceptionId = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[appendExceptionData] firstLevelExceptionId: " + this.$firstLevelExceptionId + ", secondLevelExceptionId: " + this.$secondLevelExceptionId;
        }
    }

    /* compiled from: VideoEditorTrackerHelper.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<HashMap<String, ArrayList<a>>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, ArrayList<a>> invoke() {
            return new HashMap<>();
        }
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "firstLevelExceptionId");
        Intrinsics.checkNotNullParameter(str2, "secondLevelExceptionId");
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder sb = c;
            if (sb.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb.append(",");
            }
            sb.append(str + Soundex.SILENT_MARKER + str2);
            kg8.c("VideoEditorTrackerHelper", 3, new c(str, str2));
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void b(String str, MenuLevelType menuLevelType) {
        Intrinsics.checkNotNullParameter(str, "videoMenuTypeValue");
        Intrinsics.checkNotNullParameter(menuLevelType, "menuLevelType");
        try {
            Result.Companion companion = Result.Companion;
            int i = b.f15691a[menuLevelType.ordinal()];
            boolean z = true;
            StringBuilder sb = b;
            if (i == 1) {
                if (sb.length() <= 0) {
                    z = false;
                }
                if (z) {
                    sb.append(",");
                }
            } else if (i == 2) {
                sb.append("-");
            }
            sb.append(str);
            Result.m99constructorimpl(sb);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x00a9: IGET  (r8v1 int A[REMOVE]) = (r26v0 com.oplus.aiunit.vision.o7h) com.oplus.aiunit.vision.rqk.g int), ('*' char), (wrap: int : 0x00b3: IGET  (r8v3 int A[REMOVE]) = (r26v0 com.oplus.aiunit.vision.o7h) com.oplus.aiunit.vision.rqk.h int)] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x011c A[Catch: all -> 0x014b, TryCatch #0 {all -> 0x014b, blocks: (B:3:0x000b, B:6:0x0011, B:8:0x0021, B:10:0x0025, B:12:0x002b, B:14:0x0046, B:15:0x004c, B:17:0x0052, B:18:0x0058, B:20:0x005f, B:22:0x0074, B:24:0x0078, B:25:0x0085, B:28:0x0095, B:31:0x009e, B:32:0x00a2, B:34:0x00ce, B:38:0x00db, B:40:0x00e1, B:43:0x00e7, B:46:0x00f0, B:47:0x00f3, B:48:0x00f6, B:49:0x00f8, B:52:0x0104, B:54:0x011c, B:56:0x012a, B:58:0x0130, B:59:0x0146), top: B:66:0x000b }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0130 A[Catch: all -> 0x014b, TryCatch #0 {all -> 0x014b, blocks: (B:3:0x000b, B:6:0x0011, B:8:0x0021, B:10:0x0025, B:12:0x002b, B:14:0x0046, B:15:0x004c, B:17:0x0052, B:18:0x0058, B:20:0x005f, B:22:0x0074, B:24:0x0078, B:25:0x0085, B:28:0x0095, B:31:0x009e, B:32:0x00a2, B:34:0x00ce, B:38:0x00db, B:40:0x00e1, B:43:0x00e7, B:46:0x00f0, B:47:0x00f3, B:48:0x00f6, B:49:0x00f8, B:52:0x0104, B:54:0x011c, B:56:0x012a, B:58:0x0130, B:59:0x0146), top: B:66:0x000b }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(com.oplus.aiunit.vision.qlc r25, com.oplus.aiunit.vision.o7h r26) {
        /*
        // Method dump skipped, instructions count: 380
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper.c(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.o7h):void");
    }

    public static String d(qlc qlc) {
        boolean z;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            if (qlc == null) {
                return "0";
            }
            if (qlc.G() == 3) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Uri f = vlc.f(qlc);
                if (f != null) {
                    str = f.toString();
                } else {
                    str = null;
                }
                return String.valueOf(jkn.c(context, str, qlc));
            }
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            if (vlc.p(qlc)) {
                z = true;
            } else if (vlc.w(qlc)) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                return "7";
            }
            if (!z) {
                return "1";
            }
            return TrackHelper.VALUE_SOURCE_QQ_1;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.l("VideoEditorTrackerHelper", 3, "[getHDRType], mediaItem:" + qlc + ", exception: " + c2.getMessage(), null);
            }
            return "0";
        }
    }

    public static HashMap e() {
        return (HashMap) d.getValue();
    }

    @JvmStatic
    public static final void f() {
        StringsKt__StringBuilderJVMKt.clear(b);
        StringsKt__StringBuilderJVMKt.clear(c);
        f15689a.getClass();
        e().clear();
    }
}
