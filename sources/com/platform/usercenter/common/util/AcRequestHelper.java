package com.platform.usercenter.common.util;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.accountservice.g0;
import com.accountservice.h0;
import com.accountservice.i0;
import com.accountservice.k0;
import com.accountservice.z;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.tools.json.JsonUtil;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AcRequestHelper.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J5\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\b\u001a\u00020\t2\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u0001H\u00120\u0014H\u0002¢\u0006\u0002\u0010\u0016J8\u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001fH\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007JE\u0010\"\u001a\u0004\u0018\u0001H#\"\u0004\b\u0000\u0010#2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H#0%2\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020!H\u0007J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001dH\u0002J`\u0010+\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010,\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00120%2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u0012030\u001fH\u0007Jn\u0010+\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010,\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00120%2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u0012030\u001fH\u0007J \u00104\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010(\u001a\u00020!2\u0006\u0010\n\u001a\u00020\u0004H\u0007J2\u00105\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0007J\u0018\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020:H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/platform/usercenter/common/util/AcRequestHelper;", "", "()V", "FILE_PROVIDER_AUTHORITY", "", "TAG", "clearAuthCache", "", "context", "Landroid/content/Context;", "appId", "clearCache", "", "fileName", "key", "mustEncrypted", "getProviderAuthority", "invokeFileProvider", "R", "run", "Lkotlin/Function1;", "Landroid/content/ContentProviderClient;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "jumpIntent", "contextRef", "Ljava/lang/ref/WeakReference;", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "resultReceiver", "Landroid/os/ResultReceiver;", com.oplus.channel.client.utils.Constants.METHOD_CALLBACK, "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "loadAuthResponse", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "loadCacheToBean", ExifInterface.GPS_DIRECTION_TRUE, "clazz", "Ljava/lang/Class;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;Z)Ljava/lang/Object;", "parseIdToken", "authResponse", "receiverForSending", "actualReceiver", "requestIpc", "needJump", "ipcRequest", "Lcom/platform/usercenter/account/ams/ipc/IpcRequest;", "basicInfoBean", "Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "traceId", "updateChain", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "saveAuthResponse", "saveCache", "cacheObj", "updateSdkConfig", "applicationContext", "resultData", "Landroid/os/Bundle;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcRequestHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final AcRequestHelper f16312a = new AcRequestHelper();

    public static boolean a(Context context, String str, String str2, boolean z, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "fileName");
        try {
            g0 g0Var = new g0(str, str2, z);
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(UriUtils.CONTENT_PREFIX + AcEnvUtil.getPkgName(context) + ".account.ams.AcAccountSDKInitProvider"));
            Boolean invoke = g0Var.invoke((g0) acquireUnstableContentProviderClient);
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            } else {
                AcLogUtil.e("AcRequestHelper", "invokeFileProvider is null");
            }
            Intrinsics.checkNotNull(invoke);
            return invoke.booleanValue();
        } catch (Throwable th) {
            AcLogUtil.e("AcRequestHelper", "clearCache error: " + th);
            return false;
        }
    }

    public static Object a(Context context, String str, String str2, Class cls, boolean z, int i) {
        if ((i & 16) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            h0 h0Var = new h0(str, cls, str2, z);
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(UriUtils.CONTENT_PREFIX + AcEnvUtil.getPkgName(context) + ".account.ams.AcAccountSDKInitProvider"));
            Object invoke = h0Var.invoke((h0) acquireUnstableContentProviderClient);
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            } else {
                AcLogUtil.e("AcRequestHelper", "invokeFileProvider is null");
            }
            return invoke;
        } catch (Throwable th) {
            AcLogUtil.e("AcRequestHelper", "load cache " + str + " error:", th);
            return null;
        }
    }

    @JvmStatic
    public static final <R> void a(boolean z, Context context, IpcRequest ipcRequest, BasicInfoBean basicInfoBean, Class<R> cls, String str, boolean z2, AcCallback<AcApiResponse<R>> acCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ipcRequest, "ipcRequest");
        Intrinsics.checkNotNullParameter(basicInfoBean, "basicInfoBean");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(str, "traceId");
        Intrinsics.checkNotNullParameter(acCallback, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        a(z, context, new WeakReference(context), ipcRequest, basicInfoBean, cls, str, z2, acCallback);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x009b A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:9:0x0070, B:11:0x0078, B:13:0x0084, B:17:0x0097, B:19:0x009b, B:20:0x009e, B:22:0x00ad), top: B:76:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f5 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0150  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <R> void a(boolean r33, android.content.Context r34, java.lang.ref.WeakReference<android.content.Context> r35, com.platform.usercenter.account.ams.ipc.IpcRequest r36, com.platform.usercenter.account.ams.ipc.BasicInfoBean r37, java.lang.Class<R> r38, java.lang.String r39, boolean r40, com.platform.usercenter.account.ams.apis.AcCallback<com.platform.usercenter.account.ams.apis.beans.AcApiResponse<R>> r41) {
        /*
        // Method dump skipped, instructions count: 672
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.usercenter.common.util.AcRequestHelper.a(boolean, android.content.Context, java.lang.ref.WeakReference, com.platform.usercenter.account.ams.ipc.IpcRequest, com.platform.usercenter.account.ams.ipc.BasicInfoBean, java.lang.Class, java.lang.String, boolean, com.platform.usercenter.account.ams.apis.AcCallback):void");
    }

    @JvmStatic
    public static final boolean a(Context context, AuthResponse authResponse, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authResponse, "authResponse");
        Intrinsics.checkNotNullParameter(str, "appId");
        String id = authResponse.getId();
        if (id == null || id.length() == 0) {
            a(authResponse);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authResponse, "cacheObj");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(FileConstants.AUTH_SP_NAME, "fileName");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            i0 i0Var = new i0(booleanRef, FileConstants.AUTH_SP_NAME, objectRef, str, JsonUtil.toJson(authResponse), false);
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(UriUtils.CONTENT_PREFIX + AcEnvUtil.getPkgName(context) + ".account.ams.AcAccountSDKInitProvider"));
            i0Var.invoke((i0) acquireUnstableContentProviderClient);
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            } else {
                AcLogUtil.e("AcRequestHelper", "invokeFileProvider is null");
            }
            AcLogUtil.i("AcRequestHelper", (String) objectRef.element);
        } catch (Throwable th) {
            objectRef.element = "write AuthLocal error";
            AcLogUtil.e("AcRequestHelper", ((String) objectRef.element) + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR, th);
        }
        return booleanRef.element;
    }

    @JvmStatic
    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context, FileConstants.AUTH_SP_NAME, null, false, 8);
        z.a(context).reset();
        k0.b(context).a((Context) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if ((r3 == null || r3.length() == 0) == false) goto L_0x003b;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(com.platform.usercenter.account.ams.ipc.AuthResponse r4) {
        /*
            java.lang.String r0 = "authResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.getIdToken()
            java.lang.String r1 = "."
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.util.List r0 = kotlin.text.StringsKt.G(r0, r1)
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = com.platform.usercenter.common.util.AcBase64Helper.base64Decode(r0)
            java.lang.Class<com.platform.usercenter.account.ams.apis.beans.IdTokenPayload> r2 = com.platform.usercenter.account.ams.apis.beans.IdTokenPayload.class
            java.lang.Object r0 = com.platform.usercenter.common.util.AcJsonUtils.stringToClass(r0, r2)
            com.platform.usercenter.account.ams.apis.beans.IdTokenPayload r0 = (com.platform.usercenter.account.ams.apis.beans.IdTokenPayload) r0
            r2 = 0
            if (r0 == 0) goto L_0x003a
            java.lang.String r3 = r0.ssoid
            if (r3 == 0) goto L_0x0036
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0034
            goto L_0x0036
        L_0x0034:
            r3 = r2
            goto L_0x0037
        L_0x0036:
            r3 = r1
        L_0x0037:
            if (r3 != 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r1 = r2
        L_0x003b:
            if (r0 == 0) goto L_0x0051
            java.lang.String r2 = r0.ssoid
            r4.setId(r2)
            java.lang.String r2 = r0.idc
            r4.setIdc(r2)
            java.lang.String r2 = r0.brand
            r4.setBrand(r2)
            java.lang.String r0 = r0.country
            r4.setCountry(r0)
        L_0x0051:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "parseIdToken "
            r4.<init>(r0)
            r4.append(r1)
            java.lang.String r0 = "!!"
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "AcRequestHelper"
            com.platform.usercenter.common.util.AcLogUtil.i(r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.usercenter.common.util.AcRequestHelper.a(com.platform.usercenter.account.ams.ipc.AuthResponse):boolean");
    }
}
