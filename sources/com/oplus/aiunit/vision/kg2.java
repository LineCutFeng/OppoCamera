package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* compiled from: BufferExt.kt */
@SourceDebugExtension({"SMAP\nBufferExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferExt.kt\ncom/oplus/gallery/foundation/util/ext/BufferExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n13330#2,2:65\n13344#2,2:67\n13309#2,2:69\n13309#2,2:71\n*S KotlinDebug\n*F\n+ 1 BufferExt.kt\ncom/oplus/gallery/foundation/util/ext/BufferExtKt\n*L\n29#1:65,2\n38#1:67,2\n55#1:69,2\n63#1:71,2\n*E\n"})
/* loaded from: classes9.dex */
public final class kg2 {
    public static BalanceHashCompleteness a(String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(str, "jsonString");
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            long optLong = jSONObject.optLong("_id");
            long optLong2 = jSONObject.optLong("eventTime");
            long optLong3 = jSONObject.optLong("createNum");
            long optLong4 = jSONObject.optLong("uploadNum");
            String optString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(optString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            obj = Result.m99constructorimpl(new BalanceHashCompleteness(optLong, optLong2, optLong3, optLong4, optString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (BalanceHashCompleteness) obj;
    }

    public static BalanceCompleteness b(String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(str, "jsonString");
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            long optLong = jSONObject.optLong("_id");
            long optLong2 = jSONObject.optLong("eventTime");
            long optLong3 = jSONObject.optLong("createNum");
            long optLong4 = jSONObject.optLong("uploadNum");
            String optString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(optString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            obj = Result.m99constructorimpl(new BalanceCompleteness(optLong, optLong2, optLong3, optLong4, optString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (BalanceCompleteness) obj;
    }

    public static BalanceRealtimeCompleteness c(String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(str, "jsonString");
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            long optLong = jSONObject.optLong("_id");
            long optLong2 = jSONObject.optLong("eventTime");
            long optLong3 = jSONObject.optLong("createNum");
            long optLong4 = jSONObject.optLong("uploadNum");
            String optString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(optString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            obj = Result.m99constructorimpl(new BalanceRealtimeCompleteness(optLong, optLong2, optLong3, optLong4, optString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (BalanceRealtimeCompleteness) obj;
    }

    public static final String d(TemplateFragment templateFragment, @StringRes int i, Object... objArr) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String str2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (templateFragment != null) {
                str = templateFragment.getString(i, Arrays.copyOf(objArr, objArr.length));
            } else {
                str = null;
            }
            obj = Result.m99constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("FragmentExt", "getStringSafe: ", r3);
        }
        if (!Result.m105isFailureimpl(obj)) {
            str2 = obj;
        }
        String str3 = str2;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public static final void e(ByteBuffer byteBuffer, float[] fArr) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(fArr, "array");
        for (float f : fArr) {
            byteBuffer.putFloat(f);
        }
    }

    public static final void f(ByteBuffer byteBuffer, int[][] iArr) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(iArr, "array");
        for (int[] iArr2 : iArr) {
            g(iArr2, byteBuffer);
        }
    }

    public static final void g(int[] iArr, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(iArr, "array");
        for (int i : iArr) {
            byteBuffer.putInt(i);
        }
    }

    public static String h(List list) {
        boolean z;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((h4a) it.next()).toString());
            stringBuffer.append(",");
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append("}");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkExpressionValueIsNotNull(stringBuffer2, "buffer.toString()");
        return stringBuffer2;
    }
}
