package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class nu3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ List<String> $filePathList;
    final /* synthetic */ String $opPath;

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $filePathList;
        final /* synthetic */ int $imageCount;
        final /* synthetic */ String $opPath;
        final /* synthetic */ long $startTime;
        final /* synthetic */ int $videoCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, List<String> list, int i, int i2, long j) {
            super(0);
            this.$opPath = str;
            this.$filePathList = list;
            this.$imageCount = i;
            this.$videoCount = i2;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("trackDeletionCloudStatus, opPath=");
            sb.append(this.$opPath);
            sb.append(",totalCount=");
            nd5.a(this.$filePathList, sb, ",imageCount=");
            sb.append(this.$imageCount);
            sb.append(",videoCount=");
            sb.append(this.$videoCount);
            sb.append(",costTime=");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nu3(List<String> list, String str) {
        super(1);
        this.$filePathList = list;
        this.$opPath = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        List<String> list = this.$filePathList;
        if (list == null || list.isEmpty()) {
            kg8.o("CloudSyncTrackHelper", "trackDeletionCloudStatus, filePathList is null!", null);
        } else if (!au3.d().g(false, false)) {
            kg8.e("CloudSyncTrackHelper", "trackDeletionCloudStatus, isAlbumSyncEnable=false", null);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
            List<String> list2 = this.$filePathList;
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            new iu3(list2, intRef, intRef2).a();
            Pair pair = new Pair(Integer.valueOf(intRef.element), Integer.valueOf(intRef2.element));
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            kg8.i("CloudSyncTrackHelper", new a(this.$opPath, this.$filePathList, intValue, intValue2, currentTimeMillis), 2);
            singleTrack.putProperty(OpMergeEffect.EFFECT_NAME, this.$opPath);
            singleTrack.putProperty("tc", Integer.valueOf(this.$filePathList.size()));
            singleTrack.putProperty("cic", Integer.valueOf(intValue));
            singleTrack.putProperty("cvc", Integer.valueOf(intValue2));
            singleTrack.save();
        }
    }
}
