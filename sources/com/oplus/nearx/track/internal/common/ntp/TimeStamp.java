package com.oplus.nearx.track.internal.common.ntp;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: TimeStamp.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0006\u0010\r\u001a\u00020\u000bJ\u0011\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0000H\u0002R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "Ljava/io/Serializable;", "", "", "ntpValue", "", "hashCode", "", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "", "equals", "", "toString", "toDateString", "anotherTimeStamp", "compareTo", "ntpTime", "J", "Ljava/text/DateFormat;", "simpleFormatter", "Ljava/text/DateFormat;", "getTime", "()J", "time", "Ljava/util/Date;", "getDate", "()Ljava/util/Date;", FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, "<init>", "(J)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TimeStamp implements Serializable, Comparable<TimeStamp> {
    public static final a Companion = new a();
    public static final String NTP_DATE_FORMAT = "EEE, MMM dd yyyy HH:mm:ss.SSS";
    protected static final long msb0baseTime = 2085978496000L;
    protected static final long msb1baseTime = -2208988800000L;
    private static final long serialVersionUID = 8139806907588338737L;
    private final long ntpTime;
    private DateFormat simpleFormatter;

    /* compiled from: TimeStamp.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public static long a(long j) {
            long j2;
            long j3;
            long j4 = (j >>> 32) & 4294967295L;
            long round = Math.round((((double) (j & 4294967295L)) * 1000.0d) / ((double) 4294967296L));
            if ((2147483648L & j4) == 0) {
                j3 = j4 * ((long) 1000);
                j2 = TimeStamp.msb0baseTime;
            } else {
                j3 = j4 * ((long) 1000);
                j2 = TimeStamp.msb1baseTime;
            }
            return j3 + j2 + round;
        }
    }

    public TimeStamp(long j) {
        this.ntpTime = j;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (!(obj instanceof TimeStamp) || this.ntpTime != ((TimeStamp) obj).ntpValue()) {
            return false;
        }
        return true;
    }

    public final Date getDate() {
        a aVar = Companion;
        long j = this.ntpTime;
        aVar.getClass();
        return new Date(a.a(j));
    }

    public final long getTime() {
        a aVar = Companion;
        long j = this.ntpTime;
        aVar.getClass();
        return a.a(j);
    }

    @Override // java.lang.Object
    public int hashCode() {
        long j = this.ntpTime;
        return (int) (j ^ (j >>> 32));
    }

    public final long ntpValue() {
        return this.ntpTime;
    }

    public final String toDateString() {
        if (this.simpleFormatter == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(NTP_DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            this.simpleFormatter = simpleDateFormat;
            Unit unit = Unit.INSTANCE;
        }
        Date date = getDate();
        DateFormat dateFormat = this.simpleFormatter;
        if (dateFormat == null) {
            Intrinsics.throwNpe();
        }
        String format = dateFormat.format(date);
        Intrinsics.checkExpressionValueIsNotNull(format, "simpleFormatter!!.format(ntpDate)");
        return format;
    }

    @Override // java.lang.Object
    public String toString() {
        a aVar = Companion;
        long j = this.ntpTime;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        String hexString = Long.toHexString((j >>> 32) & 4294967295L);
        for (int length = hexString.length(); length <= 7; length++) {
            sb.append('0');
        }
        sb.append(hexString);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        String hexString2 = Long.toHexString(j & 4294967295L);
        for (int length2 = hexString2.length(); length2 <= 7; length2++) {
            sb.append('0');
        }
        sb.append(hexString2);
        String sb2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(sb2, "buf.toString()");
        return sb2;
    }

    public int compareTo(TimeStamp timeStamp) {
        Intrinsics.checkParameterIsNotNull(timeStamp, "anotherTimeStamp");
        int i = (this.ntpTime > timeStamp.ntpTime ? 1 : (this.ntpTime == timeStamp.ntpTime ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i == 0 ? 0 : 1;
    }
}
