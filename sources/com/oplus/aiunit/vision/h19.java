package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.client.platform.opensdk.pay.PayResponse;
import com.oplus.aiunit.vision.zh2;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GifDrawableBytesTranscoder.java */
/* loaded from: classes5.dex */
public final class h19 implements dyi, tna {
    public static StringBuilder d(String str) {
        return wdo.a(str);
    }

    public static void e(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j2, f(j2, j)));
    }

    public static long f(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static final int g(float f) {
        if (Float.isNaN(f)) {
            return 0;
        }
        return (int) ((float) Math.ceil((double) f));
    }

    public static final int h(float f) {
        if (Float.isNaN(f)) {
            return 0;
        }
        return (int) ((float) Math.floor((double) f));
    }

    public static final boolean i(po1 po1) {
        if (po1 == null || !po1.e()) {
            return true;
        }
        return false;
    }

    public static final int j(double d) {
        if (Double.isNaN(d)) {
            return 0;
        }
        return MathKt.roundToInt(Math.floor(d));
    }

    public static final int k(float f) {
        if (Float.isNaN(f)) {
            return 0;
        }
        return MathKt.roundToInt((float) Math.floor((double) f));
    }

    public static final String l(int i) {
        if (i == 0) {
            return "NOT_IMPLEMENTED";
        }
        if (i == 1) {
            return "SUCCESS";
        }
        if (i == 2) {
            return "EVENT_NOT_AVAILABLE";
        }
        if (i == 4) {
            return "PID_REGISTER_LIMITED";
        }
        if (i == 8) {
            return "OS_VERSION_NOT_SUPPORT";
        }
        if (i == 16) {
            return "INVALID_PARAMETERS";
        }
        if (i == 32) {
            return "SERVER_INTERNAL_ERROR";
        }
        if (i == 64) {
            return "UNSUPPORTED_PARAMETERS";
        }
        if (i == 128) {
            return "BINDER_TRANSACTION_ERROR";
        }
        if (i == 256) {
            return "PERMISSION_NOT_GRANT";
        }
        if (i == 512) {
            return "CLIENT_ILLEGAL_API_CALL";
        }
        if (i == 1024) {
            return "CLIENT_INSUFFICIENT_PERMISSIONS";
        }
        switch (i) {
            case 501:
                return "TIMEOUT";
            case 502:
                return "INTERRUPTED";
            case 503:
                return "CANCELED";
            case 504:
                return "NOT_AVAILABLE";
            case 505:
                return IndexProtocol.INDEX_STATE_NOT_SUPPORTED;
            case 506:
                return "NOT_REGISTERED";
            case 507:
                return "REMOTE_EXCEPTION";
            default:
                switch (i) {
                    case 5001:
                        return "CAPABILITY_NOT_AVAILABLE";
                    case 5002:
                        return "CAPABILITY_NOT_REGISTERED";
                    case 5003:
                        return "CAPABILITY_NOT_SUBSCRIBED";
                    case PayResponse.ERROR_USER_NOT_EXISTS:
                        return "CAPABILITY_REGISTERED_REPEAT";
                    case PayResponse.ERROR_AUTH_FAILED:
                        return "FENCE_NOT_AVAILABLE";
                    case PayResponse.ERROR_MERCHANT_ORDERID_REPEAT:
                        return "FENCE_NOT_REGISTERED";
                    case 5007:
                        return "FENCE_REGISTRATIONS_LIMIT";
                    case 5008:
                        return "FENCE_REGISTERED_REPEAT";
                    default:
                        return Intrinsics.stringPlus("unknown status code: ", Integer.valueOf(i));
                }
        }
    }

    public static final Uri m(Context context, String str, File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "authority");
        Intrinsics.checkNotNullParameter("com.oplus.aiunit", "toPackage");
        Uri uriForFile = FileProvider.getUriForFile(context, str, file);
        context.grantUriPermission("com.oplus.aiunit", uriForFile, 3);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(context, a…ITE_URI_PERMISSION)\n    }");
        return uriForFile;
    }

    @Override // com.oplus.aiunit.vision.dyi
    @Nullable
    public zwi a(@NonNull zwi zwi, @NonNull uie uie) {
        zh2.b bVar;
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = ((GifDrawable) zwi.get()).f1270a.f1271a.f1272a.getData().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = zh2.f12997a;
        if (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) {
            bVar = null;
        } else {
            bVar = new zh2.b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        }
        if (bVar != null && bVar.f12999a == 0 && bVar.b == bVar.c.length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            ByteBuffer byteBuffer = (ByteBuffer) asReadOnlyBuffer2.position(0);
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new ji2(bArr);
    }

    @Override // com.oplus.aiunit.vision.tna
    public List b(String str) {
        Intrinsics.checkNotNullParameter(str, "currentType");
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.aiunit.vision.tna
    public void c(jt1 jt1, jt1 jt12) {
        Intrinsics.checkNotNullParameter(jt1, "trigger");
        Intrinsics.checkNotNullParameter(jt12, "follower");
    }
}
