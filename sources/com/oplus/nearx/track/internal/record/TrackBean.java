package com.oplus.nearx.track.internal.record;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.nearx.track.internal.common.EventNetType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackBean.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\bF\b\b\u0018\u0000 U2\u00020\u0001:\u0001VB£\u0001\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\n\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\b\b\u0002\u0010\"\u001a\u00020\u0011\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\b\b\u0002\u0010$\u001a\u00020\b\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\b¢\u0006\u0004\bS\u0010TJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J©\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\bHÆ\u0001J\t\u0010(\u001a\u00020\u0002HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001J\u0013\u0010+\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\b1\u00102R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00105R\u0017\u0010\u001b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u00106\u001a\u0004\b7\u00108R\"\u0010\u001c\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b>\u0010.R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010,\u001a\u0004\b?\u0010.R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b@\u0010.R\"\u0010 \u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u00100\u001a\u0004\bA\u00102\"\u0004\bB\u0010CR\"\u0010!\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u00106\u001a\u0004\bD\u00108\"\u0004\bE\u0010FR\"\u0010\"\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010G\u001a\u0004\b\"\u0010H\"\u0004\bI\u0010JR\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u00106\u001a\u0004\bK\u00108\"\u0004\bL\u0010FR\"\u0010$\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u00106\u001a\u0004\bM\u00108\"\u0004\bN\u0010FR\"\u0010%\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010,\u001a\u0004\bO\u0010.\"\u0004\bP\u00105R\"\u0010&\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u00106\u001a\u0004\bQ\u00108\"\u0004\bR\u0010F¨\u0006W"}, d2 = {"Lcom/oplus/nearx/track/internal/record/TrackBean;", "", "", "component1", "component2", "", "component3", "component4", "", "component5", "Lcom/oplus/nearx/track/internal/common/EventNetType;", "component6", "component7", "component8", "component9", "component10", "component11", "", "component12", "component13", "component14", "component15", "component16", "event_group", "event_id", ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME, "event_info", "event_time_type", "event_net_type", "event_access", "session_id", "sequence_id", "head_switch", "track_type", "is_realtime", "upload_type", "data_type", "event_sample_intervals", "event_cache_status", "copy", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getEvent_group", "()Ljava/lang/String;", "getEvent_id", "J", "getEvent_time", "()J", "getEvent_info", "setEvent_info", "(Ljava/lang/String;)V", "I", "getEvent_time_type", "()I", "Lcom/oplus/nearx/track/internal/common/EventNetType;", "getEvent_net_type", "()Lcom/oplus/nearx/track/internal/common/EventNetType;", "setEvent_net_type", "(Lcom/oplus/nearx/track/internal/common/EventNetType;)V", "getEvent_access", "getSession_id", "getSequence_id", "getHead_switch", "setHead_switch", "(J)V", "getTrack_type", "setTrack_type", "(I)V", "Z", "()Z", "set_realtime", "(Z)V", "getUpload_type", "setUpload_type", "getData_type", "setData_type", "getEvent_sample_intervals", "setEvent_sample_intervals", "getEvent_cache_status", "setEvent_cache_status", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/oplus/nearx/track/internal/common/EventNetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZIILjava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TrackBean {
    public static final a Companion = new a();
    private int data_type;
    private final String event_access;
    private int event_cache_status;
    private final String event_group;
    private final String event_id;
    private String event_info;
    private EventNetType event_net_type;
    private String event_sample_intervals;
    private final long event_time;
    private final int event_time_type;
    private long head_switch;
    private boolean is_realtime;
    private final String sequence_id;
    private final String session_id;
    private int track_type;
    private int upload_type;

    /* compiled from: TrackBean.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public static String a(String str) {
            Intrinsics.checkParameterIsNotNull(str, "name");
            return "$".concat(str);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public static JSONObject b(TrackBean trackBean) {
            String str;
            Intrinsics.checkParameterIsNotNull(trackBean, "data");
            JSONObject jSONObject = new JSONObject();
            TrackBean.Companion.getClass();
            jSONObject.put(a("event_group"), trackBean.getEvent_group());
            jSONObject.put(a("event_id"), trackBean.getEvent_id());
            jSONObject.put(a(ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME), trackBean.getEvent_time());
            jSONObject.put(a("event_time_type"), trackBean.getEvent_time_type());
            jSONObject.put(a("session_id"), trackBean.getSession_id());
            jSONObject.put(a("sequence_id"), trackBean.getSequence_id());
            String a2 = a("event_info");
            String event_info = trackBean.getEvent_info();
            try {
                Result.Companion companion = Result.Companion;
                str = Result.m99constructorimpl(new JSONObject(event_info));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                str = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m105isFailureimpl(str)) {
                event_info = str;
            }
            jSONObject.put(a2, event_info);
            jSONObject.put("head_switch", trackBean.getHead_switch());
            return jSONObject;
        }

        public static JSONObject c(TrackBean trackBean) {
            Intrinsics.checkParameterIsNotNull(trackBean, "data");
            JSONObject b = b(trackBean);
            b.put("head_switch", trackBean.getHead_switch());
            b.put("track_type", trackBean.getTrack_type());
            b.put("upload_type", trackBean.getUpload_type());
            b.put("data_type", trackBean.getData_type());
            return b;
        }
    }

    public TrackBean(String str, String str2, long j, String str3, int i, EventNetType eventNetType, String str4, String str5, String str6, long j2, int i2, boolean z, int i3, int i4, String str7, int i5) {
        Intrinsics.checkParameterIsNotNull(str, "event_group");
        Intrinsics.checkParameterIsNotNull(str2, "event_id");
        Intrinsics.checkParameterIsNotNull(str3, "event_info");
        Intrinsics.checkParameterIsNotNull(eventNetType, "event_net_type");
        Intrinsics.checkParameterIsNotNull(str4, "event_access");
        Intrinsics.checkParameterIsNotNull(str5, "session_id");
        Intrinsics.checkParameterIsNotNull(str6, "sequence_id");
        Intrinsics.checkParameterIsNotNull(str7, "event_sample_intervals");
        this.event_group = str;
        this.event_id = str2;
        this.event_time = j;
        this.event_info = str3;
        this.event_time_type = i;
        this.event_net_type = eventNetType;
        this.event_access = str4;
        this.session_id = str5;
        this.sequence_id = str6;
        this.head_switch = j2;
        this.track_type = i2;
        this.is_realtime = z;
        this.upload_type = i3;
        this.data_type = i4;
        this.event_sample_intervals = str7;
        this.event_cache_status = i5;
    }

    public final String component1() {
        return this.event_group;
    }

    public final long component10() {
        return this.head_switch;
    }

    public final int component11() {
        return this.track_type;
    }

    public final boolean component12() {
        return this.is_realtime;
    }

    public final int component13() {
        return this.upload_type;
    }

    public final int component14() {
        return this.data_type;
    }

    public final String component15() {
        return this.event_sample_intervals;
    }

    public final int component16() {
        return this.event_cache_status;
    }

    public final String component2() {
        return this.event_id;
    }

    public final long component3() {
        return this.event_time;
    }

    public final String component4() {
        return this.event_info;
    }

    public final int component5() {
        return this.event_time_type;
    }

    public final EventNetType component6() {
        return this.event_net_type;
    }

    public final String component7() {
        return this.event_access;
    }

    public final String component8() {
        return this.session_id;
    }

    public final String component9() {
        return this.sequence_id;
    }

    public final TrackBean copy(String str, String str2, long j, String str3, int i, EventNetType eventNetType, String str4, String str5, String str6, long j2, int i2, boolean z, int i3, int i4, String str7, int i5) {
        Intrinsics.checkParameterIsNotNull(str, "event_group");
        Intrinsics.checkParameterIsNotNull(str2, "event_id");
        Intrinsics.checkParameterIsNotNull(str3, "event_info");
        Intrinsics.checkParameterIsNotNull(eventNetType, "event_net_type");
        Intrinsics.checkParameterIsNotNull(str4, "event_access");
        Intrinsics.checkParameterIsNotNull(str5, "session_id");
        Intrinsics.checkParameterIsNotNull(str6, "sequence_id");
        Intrinsics.checkParameterIsNotNull(str7, "event_sample_intervals");
        return new TrackBean(str, str2, j, str3, i, eventNetType, str4, str5, str6, j2, i2, z, i3, i4, str7, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackBean)) {
            return false;
        }
        TrackBean trackBean = (TrackBean) obj;
        if (!Intrinsics.areEqual(this.event_group, trackBean.event_group) || !Intrinsics.areEqual(this.event_id, trackBean.event_id) || this.event_time != trackBean.event_time || !Intrinsics.areEqual(this.event_info, trackBean.event_info) || this.event_time_type != trackBean.event_time_type || !Intrinsics.areEqual(this.event_net_type, trackBean.event_net_type) || !Intrinsics.areEqual(this.event_access, trackBean.event_access) || !Intrinsics.areEqual(this.session_id, trackBean.session_id) || !Intrinsics.areEqual(this.sequence_id, trackBean.sequence_id) || this.head_switch != trackBean.head_switch || this.track_type != trackBean.track_type || this.is_realtime != trackBean.is_realtime || this.upload_type != trackBean.upload_type || this.data_type != trackBean.data_type || !Intrinsics.areEqual(this.event_sample_intervals, trackBean.event_sample_intervals) || this.event_cache_status != trackBean.event_cache_status) {
            return false;
        }
        return true;
    }

    public final int getData_type() {
        return this.data_type;
    }

    public final String getEvent_access() {
        return this.event_access;
    }

    public final int getEvent_cache_status() {
        return this.event_cache_status;
    }

    public final String getEvent_group() {
        return this.event_group;
    }

    public final String getEvent_id() {
        return this.event_id;
    }

    public final String getEvent_info() {
        return this.event_info;
    }

    public final EventNetType getEvent_net_type() {
        return this.event_net_type;
    }

    public final String getEvent_sample_intervals() {
        return this.event_sample_intervals;
    }

    public final long getEvent_time() {
        return this.event_time;
    }

    public final int getEvent_time_type() {
        return this.event_time_type;
    }

    public final long getHead_switch() {
        return this.head_switch;
    }

    public final String getSequence_id() {
        return this.sequence_id;
    }

    public final String getSession_id() {
        return this.session_id;
    }

    public final int getTrack_type() {
        return this.track_type;
    }

    public final int getUpload_type() {
        return this.upload_type;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.event_group;
        int i8 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i9 = i * 31;
        String str2 = this.event_id;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = u8b.a(this.event_time, (i9 + i2) * 31, 31);
        String str3 = this.event_info;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int a3 = l65.a(this.event_time_type, (a2 + i3) * 31, 31);
        EventNetType eventNetType = this.event_net_type;
        if (eventNetType != null) {
            i4 = eventNetType.hashCode();
        } else {
            i4 = 0;
        }
        int i10 = (a3 + i4) * 31;
        String str4 = this.event_access;
        if (str4 != null) {
            i5 = str4.hashCode();
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        String str5 = this.session_id;
        if (str5 != null) {
            i6 = str5.hashCode();
        } else {
            i6 = 0;
        }
        int i12 = (i11 + i6) * 31;
        String str6 = this.sequence_id;
        if (str6 != null) {
            i7 = str6.hashCode();
        } else {
            i7 = 0;
        }
        int a4 = l65.a(this.track_type, u8b.a(this.head_switch, (i12 + i7) * 31, 31), 31);
        boolean z = this.is_realtime;
        if (z) {
            z = true;
        }
        int i13 = z ? 1 : 0;
        int i14 = z ? 1 : 0;
        int i15 = z ? 1 : 0;
        int a5 = l65.a(this.data_type, l65.a(this.upload_type, (a4 + i13) * 31, 31), 31);
        String str7 = this.event_sample_intervals;
        if (str7 != null) {
            i8 = str7.hashCode();
        }
        return Integer.hashCode(this.event_cache_status) + ((a5 + i8) * 31);
    }

    public final boolean is_realtime() {
        return this.is_realtime;
    }

    public final void setData_type(int i) {
        this.data_type = i;
    }

    public final void setEvent_cache_status(int i) {
        this.event_cache_status = i;
    }

    public final void setEvent_info(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.event_info = str;
    }

    public final void setEvent_net_type(EventNetType eventNetType) {
        Intrinsics.checkParameterIsNotNull(eventNetType, "<set-?>");
        this.event_net_type = eventNetType;
    }

    public final void setEvent_sample_intervals(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.event_sample_intervals = str;
    }

    public final void setHead_switch(long j) {
        this.head_switch = j;
    }

    public final void setTrack_type(int i) {
        this.track_type = i;
    }

    public final void setUpload_type(int i) {
        this.upload_type = i;
    }

    public final void set_realtime(boolean z) {
        this.is_realtime = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrackBean(event_group=");
        sb.append(this.event_group);
        sb.append(", event_id=");
        sb.append(this.event_id);
        sb.append(", event_time=");
        sb.append(this.event_time);
        sb.append(", event_info=");
        sb.append(this.event_info);
        sb.append(", event_time_type=");
        sb.append(this.event_time_type);
        sb.append(", event_net_type=");
        sb.append(this.event_net_type);
        sb.append(", event_access=");
        sb.append(this.event_access);
        sb.append(", session_id=");
        sb.append(this.session_id);
        sb.append(", sequence_id=");
        sb.append(this.sequence_id);
        sb.append(", head_switch=");
        sb.append(this.head_switch);
        sb.append(", track_type=");
        sb.append(this.track_type);
        sb.append(", is_realtime=");
        sb.append(this.is_realtime);
        sb.append(", upload_type=");
        sb.append(this.upload_type);
        sb.append(", data_type=");
        sb.append(this.data_type);
        sb.append(", event_sample_intervals=");
        sb.append(this.event_sample_intervals);
        sb.append(", event_cache_status=");
        return cic.a(sb, this.event_cache_status, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TrackBean(java.lang.String r24, java.lang.String r25, long r26, java.lang.String r28, int r29, com.oplus.nearx.track.internal.common.EventNetType r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, long r34, int r36, boolean r37, int r38, int r39, java.lang.String r40, int r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
        // Method dump skipped, instructions count: 195
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.record.TrackBean.<init>(java.lang.String, java.lang.String, long, java.lang.String, int, com.oplus.nearx.track.internal.common.EventNetType, java.lang.String, java.lang.String, java.lang.String, long, int, boolean, int, int, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
