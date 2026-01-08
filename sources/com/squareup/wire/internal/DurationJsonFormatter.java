package com.squareup.wire.internal;

import com.oplus.aiunit.vision.gg8;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.internal.http2.Http2Connection;
import org.apache.commons.io.FilenameUtils;

/* compiled from: DurationJsonFormatter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/squareup/wire/internal/DurationJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "()V", "fromString", "value", "", "toStringOrNumber", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class DurationJsonFormatter implements JsonFormatter<Duration> {
    public static final DurationJsonFormatter INSTANCE = new DurationJsonFormatter();

    private DurationJsonFormatter() {
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    public Duration fromString(String str) {
        int i;
        Intrinsics.checkNotNullParameter(str, "value");
        int i2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, 's', 0, false, 6, (Object) null);
        if (i2 == str.length() - 1) {
            int i3 = StringsKt__StringsKt.indexOf$default(str, (char) FilenameUtils.EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
            if (i3 == -1) {
                String substring = str.substring(0, i2);
                Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                Duration ofSeconds = Duration.ofSeconds(Long.parseLong(substring));
                Intrinsics.checkNotNullExpressionValue(ofSeconds, "Duration.ofSeconds(seconds)");
                return ofSeconds;
            }
            String substring2 = str.substring(0, i3);
            Intrinsics.checkNotNullExpressionValue(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long parseLong = Long.parseLong(substring2);
            int i4 = i3 + 1;
            String substring3 = str.substring(i4, i2);
            Intrinsics.checkNotNullExpressionValue(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long parseLong2 = Long.parseLong(substring3);
            if (StringsKt__StringsJVMKt.startsWith$default(str, "-", false, 2, null)) {
                parseLong2 = -parseLong2;
            }
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                if (i6 < 9) {
                    parseLong2 *= (long) 10;
                    i6++;
                }
            }
            for (i = 9; i < i5; i++) {
                parseLong2 /= (long) 10;
            }
            Duration ofSeconds2 = Duration.ofSeconds(parseLong, parseLong2);
            Intrinsics.checkNotNullExpressionValue(ofSeconds2, "Duration.ofSeconds(seconds, nanos)");
            return ofSeconds2;
        }
        throw new NumberFormatException();
    }

    public String toStringOrNumber(Duration duration) {
        String str;
        Intrinsics.checkNotNullParameter(duration, "value");
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        if (seconds < 0) {
            if (seconds == Long.MIN_VALUE) {
                str = "-922337203685477580";
                seconds = 8;
            } else {
                seconds = -seconds;
                str = "-";
            }
            if (nano != 0) {
                seconds--;
                nano = Http2Connection.DEGRADED_PONG_TIMEOUT_NS - nano;
            }
        } else {
            str = "";
        }
        if (nano == 0) {
            return gg8.b(new Object[]{str, Long.valueOf(seconds)}, 2, "%s%ds", "java.lang.String.format(this, *args)");
        }
        if (nano % 1000000 == 0) {
            return gg8.b(new Object[]{str, Long.valueOf(seconds), Long.valueOf(((long) nano) / 1000000)}, 3, "%s%d.%03ds", "java.lang.String.format(this, *args)");
        }
        if (nano % 1000 == 0) {
            return gg8.b(new Object[]{str, Long.valueOf(seconds), Long.valueOf(((long) nano) / 1000)}, 3, "%s%d.%06ds", "java.lang.String.format(this, *args)");
        }
        return gg8.b(new Object[]{str, Long.valueOf(seconds), Long.valueOf(((long) nano) / 1)}, 3, "%s%d.%09ds", "java.lang.String.format(this, *args)");
    }
}
