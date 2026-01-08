package com.oplus.aiunit.vision;

import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import java.io.FileDescriptor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoInfoUtils.kt */
@SourceDebugExtension({"SMAP\nVideoInfoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoInfoUtils.kt\ncom/oplus/gallery/business_lib/model/data/base/utils/VideoInfoUtils\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,103:1\n46#2,3:104\n46#2,3:107\n46#2,3:110\n46#2,3:113\n*S KotlinDebug\n*F\n+ 1 VideoInfoUtils.kt\ncom/oplus/gallery/business_lib/model/data/base/utils/VideoInfoUtils\n*L\n64#1:104,3\n65#1:107,3\n66#1:110,3\n67#1:113,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ggn {

    /* compiled from: VideoInfoUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[getVideoSpecification] retrieve video size got error: "));
        }
    }

    @JvmStatic
    public static final fin a(FileDescriptor fileDescriptor, Pair<Long, Long> pair) {
        int i;
        int i2;
        long j;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        try {
            Result.Companion companion = Result.Companion;
            IMediaMetadataRetriever create = IMediaMetadataRetriever.Companion.create(IMediaMetadataRetriever.MediaMetadataRetrieverVendor.TBL);
            create.setDataSource(fileDescriptor, pair.getFirst().longValue(), pair.getSecond().longValue());
            if (Unit.INSTANCE == null) {
                create.setDataSource(fileDescriptor);
            }
            String extractMetadata = create.extractMetadata(18);
            int i3 = 0;
            if (extractMetadata != null) {
                i = Integer.parseInt(extractMetadata);
            } else {
                i = 0;
            }
            String extractMetadata2 = create.extractMetadata(19);
            if (extractMetadata2 != null) {
                i2 = Integer.parseInt(extractMetadata2);
            } else {
                i2 = 0;
            }
            String extractMetadata3 = create.extractMetadata(20);
            if (extractMetadata3 != null) {
                j = Long.parseLong(extractMetadata3);
            } else {
                j = 0;
            }
            String extractMetadata4 = create.extractMetadata(24);
            if (extractMetadata4 != null) {
                i3 = Integer.parseInt(extractMetadata4);
            }
            float fps = create.getFps();
            if (i3 == 90 || i3 == 270) {
                fin fin = new fin(i2, i, fps, Long.valueOf(j));
                AutoCloseableKt.closeFinally(create, null);
                return fin;
            }
            fin fin2 = new fin(i, i2, fps, Long.valueOf(j));
            AutoCloseableKt.closeFinally(create, null);
            return fin2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s("VideoInfoUtils", 5, null, new a(c), 4);
            }
            return null;
        }
    }
}
