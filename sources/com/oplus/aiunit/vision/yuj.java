package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionTrackHelper.kt */
@SourceDebugExtension({"SMAP\nSelectionTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTrackHelper.kt\ncom/oplus/gallery/business_lib/selectionpage/SelectionTrackHelper$trackSelectionPage$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1855#2,2:176\n1#3:178\n*S KotlinDebug\n*F\n+ 1 SelectionTrackHelper.kt\ncom/oplus/gallery/business_lib/selectionpage/SelectionTrackHelper$trackSelectionPage$1\n*L\n103#1:176,2\n*E\n"})
/* loaded from: classes8.dex */
public final class yuj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Integer $hdrTranscodeStatus;
    final /* synthetic */ Integer $heifTranscodeStatus;
    final /* synthetic */ List<fue> $items;
    final /* synthetic */ String $operateResult;
    final /* synthetic */ SelectInputData $selectInputData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yuj(Activity activity, SelectInputData selectInputData, List<fue> list, String str, Integer num, Integer num2) {
        super(1);
        this.$activity = activity;
        this.$selectInputData = selectInputData;
        this.$items = list;
        this.$operateResult = str;
        this.$heifTranscodeStatus = num;
        this.$hdrTranscodeStatus = num2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        Activity activity = this.$activity;
        String fromWhere = this.$selectInputData.getFromWhere();
        if (activity == null) {
            str = null;
        } else if (Intrinsics.areEqual(fromWhere, "from_gallery")) {
            str = activity.getPackageName();
        } else {
            str = tt.b(activity);
        }
        String string = this.$selectInputData.getModelBundle().getString("path_str");
        int i = this.$selectInputData.getModelBundle().getInt(RequestParamConstant.RSP_KEY_MODE);
        String modelType = this.$selectInputData.getModelType();
        if (Intrinsics.areEqual(string, t1l.j0.toString())) {
            z = true;
        } else {
            z = Intrinsics.areEqual(string, t1l.l0.toString());
        }
        String str2 = "photo_only";
        if (!z) {
            str2 = "video_only";
            if (!Intrinsics.areEqual(string, t1l.k0.toString())) {
                if (i != 1) {
                    if (i != 2) {
                        if (!Intrinsics.areEqual(modelType, "/Memories/MemoriesAlbum")) {
                            str2 = "all_types";
                        }
                    }
                }
            }
        }
        String str3 = !this.$selectInputData.getSelectMulti() ? "single" : "multiple";
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (fue fue : this.$items) {
            qlc h = fwb.h(fue);
            if (h != null) {
                int G = h.G();
                if (G == 1) {
                    i2++;
                } else if (G == 3) {
                    i3++;
                }
                if (h.O(4) == 4) {
                    i5++;
                }
                if (h.O(131072) == 131072) {
                    i4++;
                }
                wt5 u0 = e01.c().u0(h.z());
                if (u0 != null && !u0.e) {
                    i6++;
                }
            }
        }
        singleTrack.putProperty("name", voe.f(this.$activity, str));
        singleTrack.putProperty("select_page", "all_photo");
        singleTrack.putProperty("select_type", str2);
        singleTrack.putProperty("select_mode", str3);
        singleTrack.putProperty("oper_result", this.$operateResult);
        singleTrack.putProperty("photo_count", Integer.valueOf(i2));
        singleTrack.putProperty("video_count", Integer.valueOf(i3));
        singleTrack.putProperty("HDR_video_count", Integer.valueOf(i4));
        singleTrack.putProperty("heif_count", Integer.valueOf(i5));
        singleTrack.putProperty("compressed_photo_count", Integer.valueOf(i6));
        Integer num = this.$heifTranscodeStatus;
        if (num != null) {
            singleTrack.putProperty("photo_transfer", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.$hdrTranscodeStatus;
        if (num2 != null) {
            singleTrack.putProperty("hdr_transfer", Integer.valueOf(num2.intValue()));
        }
        singleTrack.save();
    }
}
