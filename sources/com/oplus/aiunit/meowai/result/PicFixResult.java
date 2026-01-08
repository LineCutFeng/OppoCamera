package com.oplus.aiunit.meowai.result;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b@\u0010AJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0004\"\u0004\b$\u0010%R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010\u0004\"\u0004\b)\u0010%R*\u0010/\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR0\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010;\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010\"\u001a\u0004\b9\u0010\u0004\"\u0004\b:\u0010%R\"\u0010?\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0007\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010\u000b¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/meowai/result/PicFixResult;", "", "", "toString", "()Ljava/lang/String;", "", a.b, "I", "getCode", "()I", "setCode", "(I)V", "code", "b", "getSpecificCode", "setSpecificCode", "specificCode", "Landroid/graphics/Bitmap;", "c", "Landroid/graphics/Bitmap;", "getImg", "()Landroid/graphics/Bitmap;", "setImg", "(Landroid/graphics/Bitmap;)V", "img", "", "d", "Ljava/util/List;", "getSteps", "()Ljava/util/List;", "setSteps", "(Ljava/util/List;)V", "steps", "e", "Ljava/lang/String;", "getThinking", "setThinking", "(Ljava/lang/String;)V", "thinking", "f", "getMsg", "setMsg", NotificationCompat.CATEGORY_MESSAGE, "Lcom/oplus/aiunit/meowai/result/ImageOnDeviceOps;", "g", "getDeviceOpsList", "setDeviceOpsList", "deviceOpsList", "Lkotlin/Pair;", "h", "Lkotlin/Pair;", "getUseLimit", "()Lkotlin/Pair;", "setUseLimit", "(Lkotlin/Pair;)V", "useLimit", "i", "getJsonStr", "setJsonStr", "jsonStr", "j", "getRefuseCode", "setRefuseCode", "refuseCode", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class PicFixResult {
    public static final Companion Companion = new Companion(null);
    public Bitmap c;
    public List d;
    public String f;
    public List g;
    public Pair h;
    public String i;
    public int j;

    /* renamed from: a  reason: collision with root package name */
    public int f1726a = -1;
    public int b = -1;
    public String e = "";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/result/PicFixResult$Companion;", "", "", "jsonStr", "Lcom/oplus/aiunit/meowai/result/PicFixResult;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/PicFixResult;", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Type inference failed for: r10v4, types: [T, java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.meowai.result.PicFixResult fromJson(java.lang.String r22) {
            /*
            // Method dump skipped, instructions count: 466
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.meowai.result.PicFixResult.Companion.fromJson(java.lang.String):com.oplus.aiunit.meowai.result.PicFixResult");
        }
    }

    @JvmStatic
    public static final PicFixResult fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int getCode() {
        return this.f1726a;
    }

    public final List<ImageOnDeviceOps> getDeviceOpsList() {
        return this.g;
    }

    public final Bitmap getImg() {
        return this.c;
    }

    public final String getJsonStr() {
        return this.i;
    }

    public final String getMsg() {
        return this.f;
    }

    public final int getRefuseCode() {
        return this.j;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final List<Integer> getSteps() {
        return this.d;
    }

    public final String getThinking() {
        return this.e;
    }

    public final Pair<Integer, Integer> getUseLimit() {
        return this.h;
    }

    public final void setCode(int i) {
        this.f1726a = i;
    }

    public final void setDeviceOpsList(List<ImageOnDeviceOps> list) {
        this.g = list;
    }

    public final void setImg(Bitmap bitmap) {
        this.c = bitmap;
    }

    public final void setJsonStr(String str) {
        this.i = str;
    }

    public final void setMsg(String str) {
        this.f = str;
    }

    public final void setRefuseCode(int i) {
        this.j = i;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public final void setSteps(List<Integer> list) {
        this.d = list;
    }

    public final void setThinking(String str) {
        this.e = str;
    }

    public final void setUseLimit(Pair<Integer, Integer> pair) {
        this.h = pair;
    }

    public String toString() {
        Integer num;
        Integer num2;
        Bitmap.Config config;
        StringBuilder sb = new StringBuilder("PicFixResult: code: ");
        sb.append(this.f1726a);
        sb.append(", specificCode: ");
        sb.append(this.b);
        sb.append(", msg: ");
        sb.append(this.f);
        sb.append(", useLimit: ");
        sb.append(this.h);
        sb.append(" steps: ");
        sb.append(this.d);
        sb.append(", thinking: ");
        sb.append(this.e);
        sb.append(", deviceOpsList: ");
        sb.append(this.g);
        sb.append(", img = ");
        Bitmap bitmap = this.c;
        String str = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        Bitmap bitmap3 = this.c;
        if (!(bitmap3 == null || (config = bitmap3.getConfig()) == null)) {
            str = config.name();
        }
        sb.append(str);
        return sb.toString();
    }
}
