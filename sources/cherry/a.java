package cherry;

import android.content.Context;
import android.os.Bundle;
import cherry.grapefruit;
import cherry.lime;
import com.oplus.interconnect.service.IInterConnIpcInterface;
import com.oplus.interconnect.share.SealedResult;
import com.oplus.interconnect.share.sdk.data.ResultCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import watermelon.b;
import watermelon.cherry;

/* compiled from: AppIpc.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final b f375a = b.a.a("AppIpc");

    public static byte[] a(Context context, String str, byte[] bArr, Bundle bundle, int i) {
        boolean z;
        watermelon[] watermelonArr = watermelon.f385carambola;
        if ((i & 32) != 0) {
            bundle = new Bundle();
        }
        grapefruit.f377a.getClass();
        IInterConnIpcInterface b = grapefruit.carambola.b.getValue().b(context);
        StringBuilder sb = new StringBuilder("remote request. ");
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        String sb2 = sb.toString();
        b bVar = f375a;
        bVar.getClass();
        bVar.a(sb2, cherry.carambola.f16403carambola);
        if (b != null) {
            bundle.putString("scope", "Share");
            bundle.putBoolean("is-async", false);
            Unit unit = Unit.INSTANCE;
            byte[] request = b.request(str, "", bArr, bundle);
            if (request != null) {
                return request;
            }
        }
        return SealedResult.newBuilder().setResultCode(ResultCode.IPC_ERROR.getValue()).build().toByteArray();
    }

    public static byte[] b(Context context, String str, byte[] bArr, Bundle bundle, Function3 function3) {
        boolean z;
        watermelon[] watermelonArr = watermelon.f385carambola;
        grapefruit.f377a.getClass();
        IInterConnIpcInterface b = grapefruit.carambola.b.getValue().b(context);
        StringBuilder sb = new StringBuilder("remote request ---async---. ");
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",method:");
        sb.append(str);
        String sb2 = sb.toString();
        b bVar = f375a;
        bVar.getClass();
        bVar.a(sb2, cherry.carambola.f16403carambola);
        if (b != null) {
            bundle.putString("scope", "Share");
            bundle.putBoolean("is-async", true);
            bundle.putBinder("call_process_binder", new lime.cherry(new carambola(function3)).asBinder());
            Unit unit = Unit.INSTANCE;
            byte[] request = b.request(str, "", bArr, bundle);
            if (request != null) {
                return request;
            }
        }
        return SealedResult.newBuilder().setResultCode(ResultCode.IPC_ERROR.getValue()).build().toByteArray();
    }
}
