package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.net.HttpHeaders;
import com.heytap.trace.TraceLevel;
import com.heytap.trace.TraceSegment;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.phoneclonepage.br.ai.MemorySetBRComponent;
import com.oplus.tblplayer.Constants;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Request;
import org.apache.commons.io.IOUtils;

/* compiled from: BRErrorCode.kt */
/* loaded from: classes9.dex */
public final class cj1 {
    public static void a(TraceSegment traceSegment, Call call) {
        TraceLevel traceLevel;
        Long l;
        Long l2;
        Long l3;
        String str;
        String str2;
        String str3;
        boolean z;
        Intrinsics.checkNotNullParameter(traceSegment, "traceSegment");
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        qam d = vw4.d(call);
        Request request = call.request();
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        nui a2 = fke.a(request);
        if (a2 == null || (traceLevel = a2.f) == null) {
            traceLevel = TraceLevel.DEFAULT;
        }
        if (traceLevel != TraceLevel.DEFAULT) {
            Long l4 = null;
            if (d != null) {
                l = Long.valueOf(d.b);
            } else {
                l = null;
            }
            traceSegment.addAttachment("dnsEndTime", String.valueOf(l));
            if (d != null) {
                l2 = Long.valueOf(d.f8893a);
            } else {
                l2 = null;
            }
            traceSegment.addAttachment("dnsStartTime", String.valueOf(l2));
            long j = 0;
            if (d != null) {
                long j2 = d.c;
                if (j2 == 0) {
                    j = d.g;
                } else {
                    j = j2;
                }
            }
            traceSegment.addAttachment("networkRequestStartTime", String.valueOf(j));
            if (d != null) {
                l3 = Long.valueOf(d.e);
            } else {
                l3 = null;
            }
            traceSegment.addAttachment("sslStartTime", String.valueOf(l3));
            if (d != null) {
                l4 = Long.valueOf(d.f);
            }
            traceSegment.addAttachment("sslEndTime", String.valueOf(l4));
            String str4 = call.request().headers().get(HttpHeaders.HOST);
            HttpUrl url = call.request().url();
            boolean z2 = false;
            if (new Regex("^((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})(\\.((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})){3}$").matches(url.host())) {
                if (str4 == null || str4.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = true;
                }
            }
            int i = skm.f9971a[traceLevel.ordinal()];
            if (i == 1) {
                Intrinsics.checkNotNullParameter(url, MapBundleKey.MapObjKey.OBJ_URL);
                String str5 = "";
                if (url.port() == -1 || url.port() == HttpUrl.Companion.defaultPort(url.scheme())) {
                    str = str5;
                } else {
                    str = EventType.EventAssociationExtra.JOINT + url.port();
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.US, "%s://%s%s", Arrays.copyOf(new Object[]{url.scheme(), url.host(), str}, 3));
                Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
                traceSegment.setMethodName(format);
                Intrinsics.checkNotNullParameter(url, MapBundleKey.MapObjKey.OBJ_URL);
                int i2 = StringsKt__StringsKt.indexOf$default(url.toString(), (char) IOUtils.DIR_SEPARATOR_UNIX, url.scheme().length() + 3, false, 4, (Object) null);
                if (i2 > 0) {
                    String httpUrl = url.toString();
                    if (httpUrl != null) {
                        str5 = httpUrl.substring(i2);
                        Intrinsics.checkNotNullExpressionValue(str5, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                if (z2 && str4 != null) {
                    str5 = new Regex(url.host()).replace(str5, str4);
                }
                traceSegment.addAttachment("uri", url.host() + str5);
            } else if (i == 2) {
                if (!z2 || str4 == null) {
                    str2 = c(url.toString());
                } else {
                    str2 = new Regex(url.host()).replace(c(url.toString()), str4);
                }
                traceSegment.setMethodName(str2);
            } else if (i == 3) {
                if (!z2 || str4 == null) {
                    str3 = url.toString();
                } else {
                    str3 = new Regex(url.host()).replace(url.toString(), str4);
                }
                traceSegment.setMethodName(str3);
            }
        }
    }

    @JvmStatic
    public static final int b(int i, int i2, int i3, boolean z) {
        if (i3 == 0) {
            return 1;
        }
        if (z) {
            return 3;
        }
        if (i == 0 || i2 != i) {
            return 2;
        }
        return 1;
    }

    public static String c(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) str, Constants.STRING_VALUE_UNSET, 0, false, 6, (Object) null);
        if (i < 0) {
            return str;
        }
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @JvmStatic
    public static final int d(i4a i4a, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(i4a, "component");
        if (i4a instanceof rwh) {
            return i | 1;
        }
        if (i4a instanceof g3k) {
            return i | 2;
        }
        if (i4a instanceof tn0) {
            return i | 4;
        }
        if (i4a instanceof xke) {
            return i | 8;
        }
        if (i4a instanceof gj0) {
            return i | 16;
        }
        if (i4a instanceof x1o) {
            return i | 32;
        }
        if (i4a instanceof MemorySetBRComponent) {
            return i | 64;
        }
        if (i4a instanceof ghb) {
            return i | 128;
        }
        if (i4a instanceof ym7) {
            return i | 256;
        }
        if (i4a instanceof zsd) {
            return i | 512;
        }
        if (i4a instanceof h4h) {
            return i | 1024;
        }
        if (i4a instanceof swj) {
            return i | 2048;
        }
        if (i4a instanceof tt2) {
            return i | 4096;
        }
        if (i4a instanceof m9l) {
            return i | 8192;
        }
        if (i4a instanceof u16) {
            return i | 16384;
        }
        if (i4a instanceof sg0) {
            i2 = 32768;
        } else if (i4a instanceof jwm) {
            i2 = 65536;
        } else if (i4a instanceof q3f) {
            i2 = 131072;
        } else if (i4a instanceof q1f) {
            i2 = 262144;
        } else if (i4a instanceof j03) {
            i2 = 524288;
        } else if (i4a instanceof rel) {
            i2 = 1048576;
        } else if (!(i4a instanceof hv9)) {
            return i;
        } else {
            i2 = 2097152;
        }
        return i | i2;
    }
}
