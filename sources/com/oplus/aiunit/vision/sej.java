package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Debug;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanTrackHelper.kt */
/* loaded from: classes9.dex */
public final class sej {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f9878a = 0;

    /* compiled from: ScanTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f9879a;
        public final ArrayList b = new ArrayList();
    }

    /* compiled from: ScanTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        public int f9880a;
        public int b;
        public int c;
        public int d;

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "other");
            return -(((this.c - this.b) * (this.d - this.f9880a)) - ((bVar2.c - bVar2.b) * (bVar2.d - bVar2.f9880a)));
        }
    }

    /* compiled from: ScanTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $labelAllRemoveCount;
        final /* synthetic */ int $labelId;
        final /* synthetic */ String $labelInfo;
        final /* synthetic */ String $labelName;
        final /* synthetic */ int $labelRemoveCount;
        final /* synthetic */ int $labelTotalCount;
        final /* synthetic */ String $language;
        final /* synthetic */ String $mediaType;
        final /* synthetic */ int $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, String str4) {
            super(1);
            this.$mediaType = str;
            this.$version = i;
            this.$labelId = i2;
            this.$labelName = str2;
            this.$language = str3;
            this.$labelTotalCount = i3;
            this.$labelAllRemoveCount = i4;
            this.$labelRemoveCount = i5;
            this.$labelInfo = str4;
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
            singleTrack.putProperty(ProgressHelper.FILE_TYPE, this.$mediaType);
            singleTrack.putProperty("label_sdk_version", Integer.valueOf(this.$version));
            singleTrack.putProperty("label_id", Integer.valueOf(this.$labelId));
            singleTrack.putProperty("label_name", this.$labelName);
            singleTrack.putProperty("label_name_language", this.$language);
            singleTrack.putProperty("label_file_count", Integer.valueOf(this.$labelTotalCount));
            singleTrack.putProperty("label_remove_count", Integer.valueOf(this.$labelAllRemoveCount));
            singleTrack.putProperty("file_count", Integer.valueOf(this.$labelRemoveCount));
            singleTrack.putProperty("file_info", this.$labelInfo);
            singleTrack.save();
        }
    }

    /* compiled from: ScanTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ vej $scanTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vej vej) {
            super(1);
            this.$scanTrackInfo = vej;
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
            singleTrack.putProperty("scene", this.$scanTrackInfo.f11211a);
            singleTrack.putProperty("is_first_scan", String.valueOf(this.$scanTrackInfo.f));
            singleTrack.putProperty("scan_trigger_type", String.valueOf(this.$scanTrackInfo.g));
            singleTrack.putProperty("scan_start_time", String.valueOf(this.$scanTrackInfo.b));
            StringBuilder sb = new StringBuilder();
            vej vej = this.$scanTrackInfo;
            sb.append(vej.c - vej.b);
            sb.append("ms");
            singleTrack.putProperty("scan_cost_time", sb.toString());
            float f = (float) 100;
            singleTrack.putProperty("scan_start_battery", String.valueOf((int) (this.$scanTrackInfo.d * f)));
            singleTrack.putProperty("scan_end_battery", String.valueOf((int) (this.$scanTrackInfo.e * f)));
            singleTrack.putProperty("scan_image_count", String.valueOf(this.$scanTrackInfo.h));
            singleTrack.putProperty("scan_video_count", String.valueOf(this.$scanTrackInfo.i));
            float f2 = (float) 10;
            singleTrack.putProperty("start_temperature", String.valueOf((int) (this.$scanTrackInfo.j * f2)));
            singleTrack.putProperty("end_temperature", String.valueOf((int) (this.$scanTrackInfo.k * f2)));
            singleTrack.putProperty("start_native_heap_size", Long.valueOf(this.$scanTrackInfo.l));
            singleTrack.putProperty("end_native_heap_size", Long.valueOf(this.$scanTrackInfo.m));
            singleTrack.putProperty("reason_type", String.valueOf(this.$scanTrackInfo.n));
            singleTrack.putProperty("is_charging", String.valueOf(this.$scanTrackInfo.o));
            singleTrack.putProperty("is_deep_sleep", String.valueOf(this.$scanTrackInfo.p));
            Map<String, String> map = this.$scanTrackInfo.q;
            if (map != null) {
                singleTrack.putProperty("additional_info", map.toString());
            }
            singleTrack.save();
        }
    }

    static {
        new SimpleDateFormat(TimeUtil.FULL_FORMAT);
    }

    @JvmStatic
    public static final void a(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, String str4) {
        Intrinsics.checkNotNullParameter(str, "mediaType");
        Intrinsics.checkNotNullParameter(str2, "labelName");
        Intrinsics.checkNotNullParameter(str3, "language");
        Intrinsics.checkNotNullParameter(str4, "labelInfo");
        ynm.c(kom.b, "2006007029", "2006007", null, false, new c(str, i, i2, str2, str3, i3, i4, i5, str4), 12);
    }

    @JvmStatic
    public static final void b(vej vej) {
        Intrinsics.checkNotNullParameter(vej, "scanTrackInfo");
        ynm.c(kom.b, "2006012019", "2006012", null, false, new d(vej), 12);
    }

    @JvmStatic
    public static final void c(Context context, String str, int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        float a2 = qz1.a(context);
        float a3 = uul.a();
        long nativeHeapSize = Debug.getNativeHeapSize();
        b(new vej(str, currentTimeMillis, currentTimeMillis, a2, a2, false, i, 0, 0, a3, a3, nativeHeapSize, nativeHeapSize, i2, qz1.c(false), an8.q(), null));
    }

    @JvmStatic
    public static final void d(Context context, int i, String str) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "scene");
        int c2 = an8.c();
        if (!an8.p(context, false)) {
            i2 = 1;
        } else if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_START_LEVEL)) {
            i2 = 4;
        } else {
            i2 = an8.f(0, c2, -1, context, false);
        }
        c(context, str, i, i2);
    }
}
