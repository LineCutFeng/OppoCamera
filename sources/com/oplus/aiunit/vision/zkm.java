package com.oplus.aiunit.vision;

import com.heytap.trace.TraceSegment;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TraceUploadManager.kt */
/* loaded from: classes6.dex */
public final class zkm {

    /* renamed from: a  reason: collision with root package name */
    public final String f13042a = "AppTrace";
    public final Lazy b;
    public final o3k c;

    public zkm(wkm wkm) {
        Intrinsics.checkNotNullParameter(wkm, "settingsStore");
        this.c = wkm;
        Lazy lazy = LazyKt.lazy(xkm.INSTANCE);
        this.b = lazy;
        ((ThreadPoolExecutor) lazy.getValue()).setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
    }

    public static void a(DataOutputStream dataOutputStream) {
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void c(DataOutputStream dataOutputStream, TraceSegment traceSegment) {
        String str;
        if (!(traceSegment.getTraceId() == null || traceSegment.getMethodName() == null || traceSegment.getAppPackage() == null || traceSegment.getStatus() == null)) {
            dataOutputStream.writeByte(33);
            dataOutputStream.writeUTF(traceSegment.getTraceId());
            dataOutputStream.writeUTF(traceSegment.getMethodName());
            dataOutputStream.writeUTF(traceSegment.getAppPackage());
            dataOutputStream.writeUTF(traceSegment.getLevel());
            dataOutputStream.writeLong(traceSegment.getStartTime());
            dataOutputStream.writeInt((int) (traceSegment.getEndTime() - traceSegment.getStartTime()));
            StringBuilder sb = new StringBuilder("appVersion=");
            sb.append(traceSegment.getAppVersion());
            sb.append("&model=");
            sb.append(traceSegment.getModel());
            sb.append("&brand=");
            sb.append(traceSegment.getBrand());
            Map<String, String> attachment = traceSegment.getAttachment();
            if (attachment != null) {
                for (Map.Entry<String, String> entry : attachment.entrySet()) {
                    sb.append(BuildHeader.CONNECT_CHAR);
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                }
            }
            dataOutputStream.writeUTF(sb.toString());
            String str2 = "";
            if (traceSegment.getServerIp() == null) {
                str = str2;
            } else {
                str = traceSegment.getServerIp();
            }
            dataOutputStream.writeUTF(str);
            dataOutputStream.writeUTF(traceSegment.getStatus());
            if (traceSegment.getErrorMsg() != null) {
                str2 = traceSegment.getErrorMsg();
            }
            dataOutputStream.writeUTF(str2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x015c, code lost:
        if (kotlin.text.StringsKt__StringsKt.contains$default(r0, "connect", false, 2, (java.lang.Object) null) != false) goto L_0x0168;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.heytap.trace.TraceSegment r12, java.util.ArrayList r13) {
        /*
        // Method dump skipped, instructions count: 384
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zkm.b(com.heytap.trace.TraceSegment, java.util.ArrayList):void");
    }
}
