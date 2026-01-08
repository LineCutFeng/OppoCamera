package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleTrackHelper.kt */
/* loaded from: classes8.dex */
public final class dmi {

    /* compiled from: RecycleTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $picCount;
        final /* synthetic */ long $picSize;
        final /* synthetic */ int $videoCount;
        final /* synthetic */ long $videoSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, long j, long j2) {
            super(1);
            this.$picCount = i;
            this.$videoCount = i2;
            this.$picSize = j;
            this.$videoSize = j2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
            singleTrack.putProperty("is_trashed_picture_count", Integer.valueOf(this.$picCount));
            singleTrack.putProperty("is_trashed_video_count", Integer.valueOf(this.$videoCount));
            singleTrack.putProperty("is_trashed_total_count", Integer.valueOf(this.$picCount + this.$videoCount));
            singleTrack.putProperty("is_trashed_picture_size", Long.valueOf(this.$picSize));
            singleTrack.putProperty("is_trashed_video_size", Long.valueOf(this.$videoSize));
            singleTrack.putProperty("is_trashed_total_size", Long.valueOf(this.$picSize + this.$videoSize));
            kg8.e("RecycleTrackHelper", "trackIsTrashedData, picCount = " + this.$picCount + ", videoCount = " + this.$videoCount + ", picSize = " + this.$picSize + ", videoSize = " + this.$videoSize, null);
            singleTrack.save();
        }
    }

    public static Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-match-trashed", 1);
        bundle.putString("android:query-arg-sql-selection", "media_type IN ( ?, ?) AND (is_trashed = ?) ");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"1", "3", "1"});
        bundle.putString("android:query-arg-sql-group-by", "media_type");
        bundle.putInt("android:query-arg-match-pending", 1);
        kg8.K("RecycleTrackHelper", "getIsTrashedCountBundle bundle = " + bundle, null);
        return bundle;
    }

    @JvmStatic
    public static final void b(int i, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "versionName");
        ynm.c(kom.b, "2006008006", "2006008", null, false, new cmi(str, str2, i, i2), 12);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x00a9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x00ab */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c() {
        /*
        // Method dump skipped, instructions count: 265
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dmi.c():void");
    }

    public static void d(int i, int i2, long j, long j2) {
        ynm.c(kom.b, "2006008004", "2006008", null, false, new a(i, i2, j, j2), 12);
    }
}
