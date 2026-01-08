package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.net.HttpHeaders;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.log.uploader.IHttpDelegate;
import com.oplus.log.uploader.ResponseWrapper;
import com.platform.usercenter.network.header.HeaderConstant;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* compiled from: LocaleNoteNameHelper.kt */
/* loaded from: classes8.dex */
public class vxb implements s7a, IHttpDelegate {
    public static StringBuilder a() {
        StringBuilder a2 = wdo.a("(");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) e());
        sb.append(" IN ( SELECT ");
        sb.append((CharSequence) i());
        sb.append(" FROM senior_media WHERE senior_score >= 3.0 AND senior_result IS NULL GROUP BY similar_group_id HAVING senior_score =  MAX (senior_score))");
        a2.append((CharSequence) sb);
        a2.append(" OR ");
        a2.append((CharSequence) e());
        a2.append(" IN ( SELECT ");
        a2.append((CharSequence) i());
        a2.append(" FROM senior_media WHERE senior_result = 1 GROUP BY similar_group_id HAVING senior_score =  MAX (senior_score)))");
        return a2;
    }

    public static final String b(Throwable th) {
        String str;
        Intrinsics.checkNotNullParameter(th, "$this$detail");
        JSONObject jSONObject = new JSONObject();
        jSONObject.accumulate("name", th.getClass().getName());
        jSONObject.accumulate("message", th.getMessage());
        Throwable cause = th.getCause();
        String str2 = null;
        if (cause != null) {
            str = cause.getClass().getName();
        } else {
            str = null;
        }
        jSONObject.accumulate("cause_name", str);
        Throwable cause2 = th.getCause();
        if (cause2 != null) {
            str2 = cause2.getMessage();
        }
        jSONObject.accumulate("cause_message", str2);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "oj.toString()");
        return jSONObject2;
    }

    public static StringBuilder c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(str);
        sb.append(str3);
        sb.append("'");
        sb.append(str2);
        sb.append("')");
        return sb;
    }

    @JvmStatic
    public static final StringBuilder d(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) c("day", String.valueOf(i), " >= "));
        sb.append(" AND ");
        sb.append((CharSequence) c("day", String.valueOf(i2), " <= "));
        return sb;
    }

    public static StringBuilder e() {
        return wdo.a("local_media._data");
    }

    public static StringBuilder f() {
        StringBuilder a2 = wdo.a(" FROM local_media LEFT JOIN senior_media ON ");
        a2.append((CharSequence) i());
        a2.append(" = ");
        a2.append((CharSequence) e());
        return a2;
    }

    @JvmStatic
    public static final String g(int i, String str) {
        int i2;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String g = OplusEnvironment.g();
        int i3 = 0;
        if (g == null) {
            i2 = 0;
        } else {
            i2 = g.toLowerCase(Locale.US).hashCode();
        }
        if (i == i2) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return h(resources);
        }
        String e = OplusEnvironment.e();
        if (e != null) {
            i3 = e.toLowerCase(Locale.US).hashCode();
        }
        if (i == i3) {
            Resources resources2 = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            return h(resources2);
        }
        Resources resources3 = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
        if (i == MediaSetUtils.b) {
            str = resources3.getString(R$string.model_folder_imported);
        }
        return str;
    }

    @JvmStatic
    public static final String h(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "res");
        String string = resources.getString(R$string.model_root_folder);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static StringBuilder i() {
        return wdo.a("senior_media._data");
    }

    public static StringBuilder j() {
        StringBuilder a2 = wdo.a(" FROM senior_media INNER JOIN local_media ON ");
        a2.append((CharSequence) i());
        a2.append(" = ");
        a2.append((CharSequence) e());
        return a2;
    }

    public static final String k(String str) {
        Intrinsics.checkNotNullParameter(str, "$this$jsonReplace");
        String str2 = StringsKt__StringsJVMKt.replace$default(str, EventType.EventAssociationExtra.JOINT, "=", false, 4, (Object) null);
        if (str2 != null) {
            return StringsKt__StringsJVMKt.replace$default(str2, ",", Constants.DataMigration.SPLIT_TAG, false, 4, (Object) null);
        }
        return null;
    }

    public static FloatBuffer l(float[] fArr) {
        ByteOrder nativeOrder = ByteOrder.nativeOrder();
        Intrinsics.checkNotNullExpressionValue(nativeOrder, "nativeOrder()");
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(nativeOrder, "order");
        FloatBuffer put = ByteBuffer.allocateDirect(fArr.length * 4).order(nativeOrder).asFloatBuffer().put(fArr);
        put.position(0);
        Intrinsics.checkNotNullExpressionValue(put, "buffer\n        .order(or…    position(0)\n        }");
        return put;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0105 A[Catch: JSONException -> 0x010a, TRY_LEAVE, TryCatch #1 {JSONException -> 0x010a, blocks: (B:27:0x00fe, B:30:0x0105), top: B:40:0x00fe }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0132  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.log.uploader.IHttpDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto checkUpload(java.lang.String r9) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxb.checkUpload(java.lang.String):com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto");
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        int i;
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.getCount() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (cursor.getCount() <= 0) {
            return arrayList;
        }
        int columnIndex = cursor.getColumnIndex("album_id");
        int columnIndex2 = cursor.getColumnIndex("ordered_position");
        int columnIndex3 = cursor.getColumnIndex("ordered_sub_position");
        while (cursor.moveToNext()) {
            int i2 = -1;
            if (columnIndex != -1) {
                int i3 = cursor.getInt(columnIndex);
                if (columnIndex2 == -1) {
                    i = 0;
                } else {
                    i = cursor.getInt(columnIndex2);
                }
                if (columnIndex3 != -1) {
                    i2 = cursor.getInt(columnIndex2);
                }
                a aVar = new a(i3, 0, "", "");
                aVar.j = i;
                aVar.k = i2;
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.log.uploader.IHttpDelegate
    public ResponseWrapper uploadCode(String str) {
        Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
        try {
            URLConnection openConnection = new URL(str).openConnection();
            if (openConnection != null) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
                httpURLConnection.connect();
                return new ResponseWrapper(httpURLConnection.getResponseCode());
            }
            throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f0  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.log.uploader.IHttpDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.log.uploader.ResponseWrapper uploadFile(java.lang.String r7, java.io.File r8) {
        /*
        // Method dump skipped, instructions count: 244
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxb.uploadFile(java.lang.String, java.io.File):com.oplus.log.uploader.ResponseWrapper");
    }
}
