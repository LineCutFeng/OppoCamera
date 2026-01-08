package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareTrackHelper.kt */
/* loaded from: classes8.dex */
public final class c9k {

    /* compiled from: ShareTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $chipType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.$chipType = str;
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
            singleTrack.putProperty("type", this.$chipType);
            singleTrack.save();
            t58.c(new StringBuilder("trackFiltersItemClick chipType == "), this.$chipType, "SecurityTrackHelper", 3);
        }
    }

    /* compiled from: ShareTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $error;
        final /* synthetic */ boolean $isCancel;
        final /* synthetic */ boolean $isSuccess;
        final /* synthetic */ pwj $optionData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2, String str, pwj pwj) {
            super(1);
            this.$isSuccess = z;
            this.$isCancel = z2;
            this.$error = str;
            this.$optionData = pwj;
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
            Object obj;
            Object obj2;
            Object obj3;
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            Object obj4 = "0";
            if (this.$isSuccess) {
                str = "1";
            } else if (this.$isCancel) {
                str = obj4;
            } else {
                str = "2 * " + this.$error;
            }
            singleTrack.putProperty("share_result", str);
            if (this.$optionData.f8723a) {
                obj = obj4;
            } else {
                obj = "1";
            }
            singleTrack.putProperty("share_locationstate", obj);
            if (this.$optionData.b) {
                obj2 = obj4;
            } else {
                obj2 = "1";
            }
            singleTrack.putProperty("share_shotstate", obj2);
            if (this.$optionData.c) {
                obj3 = obj4;
            } else {
                obj3 = "1";
            }
            singleTrack.putProperty("transcode_image_state", obj3);
            if (!this.$optionData.d) {
                obj4 = "1";
            }
            singleTrack.putProperty("transcode_video_state", obj4);
            singleTrack.save();
            StringBuilder sb = new StringBuilder("trackSecurityResult isSuccess = ");
            sb.append(this.$isSuccess);
            sb.append(", isCancel = ");
            sb.append(this.$isCancel);
            sb.append(", error = ");
            ydo.a(sb, this.$error, ", result = ", str, ", isLocationOpen = ");
            sb.append(this.$optionData.f8723a);
            sb.append(" , isShotOpen = ");
            sb.append(this.$optionData.b);
            sb.append(" , isImageTranscodeOpen = ");
            sb.append(this.$optionData.c);
            sb.append(" , isVideoTranscodeOpen = ");
            k3c.a(sb, this.$optionData.d, "SecurityTrackHelper", null);
        }
    }

    @JvmStatic
    public static final void a(int i) {
        String str;
        if (i == R$string.base_media_type_image) {
            str = "2";
        } else if (i == R$string.model_camera_video_name) {
            str = "3";
        } else if (i == R$string.model_title_olive) {
            str = "4";
        } else if (i == R$string.main_title_screen_shots) {
            str = TrackHelper.VALUE_SOURCE_QQ_0;
        } else if (i == R$string.base_filters_personal_favorites) {
            str = TrackHelper.VALUE_SOURCE_QQ_1;
        } else if (i == R$string.base_filters_has_edited) {
            str = "7";
        } else {
            str = "1";
        }
        ynm.c(kom.b, "2006018004", "2006018", null, false, new a(str), 12);
    }

    @JvmStatic
    public static final void b(boolean z, boolean z2, String str, pwj pwj) {
        Intrinsics.checkNotNullParameter(pwj, "optionData");
        ynm.c(kom.b, "2006000020", "2006", null, false, new b(z, z2, str, pwj), 12);
    }
}
