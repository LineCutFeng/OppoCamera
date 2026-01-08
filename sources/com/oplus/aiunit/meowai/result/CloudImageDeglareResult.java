package com.oplus.aiunit.meowai.result;

import android.graphics.Bitmap;
import com.baidu.mapauto.auth.net.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/meowai/result/CloudImageDeglareResult;", "", "", "toString", "()Ljava/lang/String;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getImg", "()Landroid/graphics/Bitmap;", "setImg", "(Landroid/graphics/Bitmap;)V", "img", "b", "Ljava/lang/String;", "getJsonStr", "setJsonStr", "(Ljava/lang/String;)V", "jsonStr", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class CloudImageDeglareResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1720a;
    public String b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/result/CloudImageDeglareResult$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Bitmap getImg() {
        return this.f1720a;
    }

    public final String getJsonStr() {
        return this.b;
    }

    public final void setImg(Bitmap bitmap) {
        this.f1720a = bitmap;
    }

    public final void setJsonStr(String str) {
        this.b = str;
    }

    public String toString() {
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder("CloudImageDeglareResult{jsonStr=");
        sb.append(this.b);
        sb.append(", img = ");
        Bitmap bitmap = this.f1720a;
        Bitmap.Config config = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", ");
        Bitmap bitmap2 = this.f1720a;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(", ");
        Bitmap bitmap3 = this.f1720a;
        if (bitmap3 != null) {
            config = bitmap3.getConfig();
        }
        sb.append(config);
        return sb.toString();
    }
}
