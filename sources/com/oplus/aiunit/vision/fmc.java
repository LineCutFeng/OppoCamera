package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaPlayerFactory.kt */
@SourceDebugExtension({"SMAP\nMediaPlayerFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPlayerFactory.kt\ncom/oplus/gallery/business_lib/player/MediaPlayerFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,202:1\n1#2:203\n17#3,6:204\n*S KotlinDebug\n*F\n+ 1 MediaPlayerFactory.kt\ncom/oplus/gallery/business_lib/player/MediaPlayerFactory\n*L\n145#1:204,6\n*E\n"})
/* loaded from: classes8.dex */
public final class fmc {

    /* compiled from: MediaPlayerFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qwb $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qwb qwb) {
            super(0);
            this.$mediaItem = qwb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[createVideoSource-LocalImage] id = "), ((uvb) this.$mediaItem).f, ", it's not LocalImage , return null");
        }
    }

    /* compiled from: MediaPlayerFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ qwb $mediaItem;
        final /* synthetic */ Pair<Long, Long> $rangeInfo;
        final /* synthetic */ String $systemPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qwb qwb, String str, Pair<Long, Long> pair) {
            super(0);
            this.$mediaItem = qwb;
            this.$systemPath = str;
            this.$rangeInfo = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createVideoSource-LocalImage] id = ");
            sb.append(((uvb) this.$mediaItem).f);
            sb.append(", systemPath.isNullOrEmpty = ");
            String str = this.$systemPath;
            sb.append(str == null || str.length() == 0);
            sb.append(", rangeInfo = ");
            sb.append(this.$rangeInfo);
            sb.append("  , return null");
            return sb.toString();
        }
    }

    /* compiled from: MediaPlayerFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qwb $mediaItem;
        final /* synthetic */ String $systemPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qwb qwb, String str) {
            super(0);
            this.$mediaItem = qwb;
            this.$systemPath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createVideoSource-LocalVideo] id = ");
            sb.append(((lxb) this.$mediaItem).f);
            sb.append(", systemPath.isNullOrEmpty = ");
            String str = this.$systemPath;
            return c21.b(sb, str == null || str.length() == 0, " , return null");
        }
    }

    /* compiled from: MediaPlayerFactory.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qwb $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qwb qwb) {
            super(0);
            this.$mediaItem = qwb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createVideoSource] id = " + this.$mediaItem.z() + ", it's not LocalImage or LocalVideo , return null";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00df  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.standard_lib.codec.player.AVPlayer a(android.content.Context r7, com.oplus.aiunit.vision.qwb r8, com.oplus.gallery.standard_lib.codec.player.AVPlayer.a r9) {
        /*
        // Method dump skipped, instructions count: 227
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fmc.a(android.content.Context, com.oplus.aiunit.vision.qwb, com.oplus.gallery.standard_lib.codec.player.AVPlayer$a):com.oplus.gallery.standard_lib.codec.player.AVPlayer");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:172:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:174:0x0191 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:170:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:144:0x0268 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r18v33 */
    /* JADX WARN: Type inference failed for: r18v34 */
    /* JADX WARN: Type inference failed for: r18v35 */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x021c, code lost:
        if (r0 != 0) goto L_0x021e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x012e, code lost:
        if (r6.length == 4) goto L_0x0130;
     */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0226 A[Catch: Exception -> 0x0234, TRY_LEAVE, TryCatch #7 {Exception -> 0x0234, blocks: (B:110:0x020f, B:111:0x0213, B:115:0x021e, B:118:0x0226), top: B:174:0x0191 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0290  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0299  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02ae  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.standard_lib.codec.player.AVPlayer.e b(android.content.Context r23, com.oplus.aiunit.vision.qwb r24, com.oplus.gallery.standard_lib.codec.player.AVPlayer.a r25) {
        /*
        // Method dump skipped, instructions count: 712
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fmc.b(android.content.Context, com.oplus.aiunit.vision.qwb, com.oplus.gallery.standard_lib.codec.player.AVPlayer$a):com.oplus.gallery.standard_lib.codec.player.AVPlayer$e");
    }
}
