package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.WindowManager;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.a;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.photoeditor.constant.AiUnitErrorCode;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionErrorType;
import com.platform.account.net.utils.ByteString;
import com.support.appcompat.R$color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: FragmentTransitionParameterHelper.kt */
@SourceDebugExtension({"SMAP\nFragmentTransitionParameterHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentTransitionParameterHelper.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionParameterHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
/* loaded from: classes8.dex */
public class s58 implements kc7, vpi {

    /* renamed from: a  reason: collision with root package name */
    public static c2a f9765a;

    public static FloatBuffer A(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static int B(Context context) {
        int height = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().height();
        jn3.a("DisplayUtil", "realScreenHeight = " + height);
        return height;
    }

    public static int C(Context context) {
        int width = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().width();
        jn3.a("DisplayUtil", "realScreenWidth = " + width);
        return width;
    }

    @JvmStatic
    public static final float D(SlotView slotView, float f) {
        int width;
        if (slotView == null) {
            return f;
        }
        Drawable drawable = slotView.getDrawable();
        if (drawable == null || slotView.getWidth() == (width = drawable.getBounds().width()) || width <= 0) {
            return f;
        }
        return (((float) slotView.getWidth()) / ((float) width)) * f;
    }

    public static void E(String str, String str2) {
        c2a c2a = f9765a;
        if (c2a != null) {
            c2a.i(str, str2);
        }
    }

    @JvmStatic
    public static final boolean F() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    public static final boolean G(cz czVar) {
        Intrinsics.checkNotNullParameter(czVar, "<this>");
        if (czVar.f3050a == ErrorCode.kErrorNone.value()) {
            return true;
        }
        return false;
    }

    public static String H(String str) {
        if (str == null) {
            jn3.a("MD5Util", "md5Hex s is null");
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            if (digest != null && digest.length > 0) {
                return ByteString.of(digest).hex();
            }
            return null;
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static uv0 I(JsonReader jsonReader, y0c y0c, boolean z) {
        float f;
        if (z) {
            f = q9n.c();
        } else {
            f = 1.0f;
        }
        return new uv0(lfb.a(jsonReader, y0c, f, h38.f4899a, false));
    }

    public static yv0 J(a aVar, y0c y0c) {
        return new yv0(lfb.a(aVar, y0c, 1.0f, c7o.f2676a, false));
    }

    public static dw0 K(a aVar, y0c y0c) {
        return new dw0(lfb.a(aVar, y0c, q9n.c(), dhh.f3276a, true));
    }

    @JvmStatic
    public static final void L(Bundle bundle, TriggerViewRectGetter triggerViewRectGetter, float f, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(triggerViewRectGetter, "triggerViewRectGetter");
        bundle.putParcelable("seamless_trigger_view_getter", triggerViewRectGetter);
        bundle.putFloat("seamless_trigger_view_radius", f);
        if (bitmap != null) {
            bundle.putBinder("seamless_trigger_view_drawing_bitmap", new TransBitmapBinder(bitmap));
        }
    }

    public static String M(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes);
    }

    @JvmStatic
    public static final Bitmap v(SlotView slotView, Context context) {
        if (F()) {
            int color = COUIContextUtil.getColor(context, R$color.coui_color_background_with_card_dark);
            if (slotView != null) {
                return zln.e(slotView, color, 2);
            }
        } else if (slotView != null) {
            return zln.e(slotView, 0, 3);
        }
        return null;
    }

    public static void w(String str, String str2) {
        c2a c2a = f9765a;
        if (c2a != null) {
            c2a.e(str, str2);
        }
    }

    public static final AiCompositionErrorType x(cz czVar) {
        int i;
        Intrinsics.checkNotNullParameter(czVar, "<this>");
        if (czVar.f3050a == ErrorCode.KErrorNetworkUnavailable.value() || (i = czVar.f3050a) == ErrorCode.kErrorTimeOut.value() || i == ErrorCode.kErrorNoInternet.value()) {
            return AiCompositionErrorType.ERROR_NETWORK;
        }
        int code = AiUnitErrorCode.SERVER_UNKNOWN_ERROR.getCode();
        int i2 = czVar.b;
        if (i2 == code) {
            return AiCompositionErrorType.ERROR_COMPOSITION_FAIL;
        }
        if (i2 == AiUnitErrorCode.CONTENT_REFUSE.getCode()) {
            return AiCompositionErrorType.ERROR_SENSITIVE_CONTENT;
        }
        if (i2 == AiUnitErrorCode.ERROR_SERVICE_BUSY.getCode()) {
            return AiCompositionErrorType.ERROR_SERVICE_BUSY;
        }
        if (i2 == AiUnitErrorCode.ERROR_REACH_DAY_LIMIT.getCode()) {
            return AiCompositionErrorType.ERROR_REACH_DAY_LIMIT;
        }
        return AiCompositionErrorType.ERROR_COMPOSITION_FAIL;
    }

    public static String y(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                    } else {
                        try {
                            break;
                        } catch (Exception e) {
                            LogUtil.e("BaseHelper", "exceptionInfo：" + e);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        inputStream.close();
                    } catch (Exception e2) {
                        LogUtil.e("BaseHelper", "exceptionInfo：" + e2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                LogUtil.e("BaseHelper", "exceptionInfo：" + e3);
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    LogUtil.e("BaseHelper", "exceptionInfo：" + e4);
                }
            }
        }
        inputStream.close();
        return sb.toString();
    }

    public static String z(String str, boolean z) {
        File file = new File(str);
        String str2 = file.getPath() + ".gz";
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(str2);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
        byte[] bArr = new byte[BmLocated.HALF_LEFT_TOP];
        while (true) {
            int read = fileInputStream.read(bArr, 0, BmLocated.HALF_LEFT_TOP);
            if (read == -1) {
                break;
            }
            gZIPOutputStream.write(bArr, 0, read);
        }
        gZIPOutputStream.close();
        fileInputStream.close();
        fileOutputStream.flush();
        fileOutputStream.close();
        if (z) {
            file.delete();
        }
        return str2;
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void a() {
        kg8.e("HeyCastRemotePlayListener", "onMediaSyncCache", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void b(String str) {
        if3.b("onCustomResult customExtra=", str, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void c() {
        kg8.e("HeyCastRemotePlayListener", "onRemoteMediaPreviousCtrl", null);
    }

    @Override // com.oplus.aiunit.vision.kc7
    public boolean d() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void e() {
        kg8.e("HeyCastRemotePlayListener", "onGetDeviceInfo", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void f() {
        kg8.e("HeyCastRemotePlayListener", "onMediaNext", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void g(String str) {
        if3.b("onRemoteCustomMsg msg=", str, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void i(String str) {
        if3.b("onCurrentPlayer playerName=", str, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void j(int i) {
        sum.a("onGetTriggerType type=", i, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void k() {
        kg8.e("HeyCastRemotePlayListener", "onMediaPrevious", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void l() {
        kg8.e("HeyCastRemotePlayListener", "onMediaRotate", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void m(boolean z) {
        nl.f("onVolumeMuted muted=", z, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void n() {
        kg8.e("HeyCastRemotePlayListener", "onMediaScale", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void o() {
        kg8.e("HeyCastRemotePlayListener", "onQueryResult", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void onPositionUpdate(long j, long j2, long j3) {
        StringBuilder a2 = gq.a("onPositionUpdate duration=", j, " position=");
        a2.append(j2);
        kg8.e("HeyCastRemotePlayListener", lp6.b(a2, " requestId=", j3), null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void onRemoteAppMessage(String str) {
        if3.b("onRemoteAppMessage msg=", str, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void onStop() {
        kg8.e("HeyCastRemotePlayListener", "onPrivacyAllowed", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void p(String str) {
        if3.b("onGetUri playUri=", str, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void r(int i) {
        sum.a("onVolumeChanged volume=", i, "HeyCastRemotePlayListener", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void s() {
        kg8.e("HeyCastRemotePlayListener", "onRemoteMediaNextCtrl", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void t() {
        kg8.e("HeyCastRemotePlayListener", "onMediaTranslate", null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void u(jbh jbh) {
        kg8.e("HeyCastRemotePlayListener", "onRemotePlayState state=" + jbh, null);
    }

    @Override // com.oplus.aiunit.vision.vpi
    public void q() {
    }
}
