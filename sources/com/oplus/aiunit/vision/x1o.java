package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WidgetBRComponent.kt */
/* loaded from: classes9.dex */
public final class x1o implements i4a {
    public static String e(String str) {
        boolean z;
        int length;
        int length2;
        int length3;
        try {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return "data is null";
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("widget_display_list");
            JSONArray jSONArray2 = jSONObject.getJSONArray("widget_set");
            JSONArray jSONArray3 = new JSONArray();
            JSONArray jSONArray4 = new JSONArray();
            if (jSONArray2 != null && jSONArray2.length() > 0 && (length3 = jSONArray2.length() - 1) >= 0) {
                int i = 0;
                while (true) {
                    jSONArray3.put(jSONArray2.getJSONObject(i));
                    if (i == length3) {
                        break;
                    }
                    i++;
                }
            }
            if (jSONArray != null && jSONArray.length() > 0 && (length2 = jSONArray.length() - 1) >= 0) {
                int i2 = 0;
                while (true) {
                    jSONArray3.put(jSONArray.getJSONObject(i2));
                    if (i2 == length2) {
                        break;
                    }
                    i2++;
                }
            }
            if (jSONArray3.length() > 0 && (length = jSONArray3.length() - 1) >= 0) {
                for (int i3 = 0; i3 < 100; i3++) {
                    JSONObject jSONObject2 = jSONArray3.getJSONObject(i3);
                    if (jSONObject2.has("last_display_data")) {
                        jSONObject2.remove("last_display_data");
                    }
                    if (jSONObject2.has("_data")) {
                        jSONObject2.remove("_data");
                    }
                    jSONArray4.put(jSONObject2);
                    if (i3 == length) {
                        break;
                    }
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("track_widget_array", jSONArray4);
            return jSONObject3.toString();
        } catch (JSONException e) {
            kg8.l("WidgetBRComponent", 3, "e.message::" + e.getMessage(), null);
            return "cause is fail";
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        String d = e01.o().d();
        if (d == null) {
            return "io_exception";
        }
        StringBuilder a2 = wdo.a(str);
        a2.append(tt7.c);
        a2.append("/Gallery/Widget/widget.json");
        boolean o = ehc.o(abstractPlugin.getFileDescriptor(a2.toString()), d);
        v8n.f11143a.C(0, "WidgetBRComponent", e(d), o);
        if (o) {
            return "success";
        }
        return "io_exception";
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x007c A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0080 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(android.content.Context r3, com.oplus.backup.sdk.component.plugin.AbstractPlugin r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.String r2 = "WidgetBRComponent"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            java.lang.String r3 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            java.lang.String r5 = com.oplus.aiunit.vision.tt7.c
            java.lang.String r0 = "/Gallery/Widget/widget.json"
            java.lang.String r3 = com.oplus.aiunit.vision.vdo.a(r3, r5, r0)
            r5 = 1
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x004c
            java.io.FileDescriptor r3 = r4.getFileDescriptor(r3)     // Catch: all -> 0x004c
            java.lang.String r3 = com.oplus.aiunit.vision.ehc.j(r3)     // Catch: all -> 0x004c
            com.oplus.gallery.business_lib.api.IWidgetDM r4 = com.oplus.aiunit.vision.e01.o()     // Catch: all -> 0x004c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x004c
            boolean r4 = r4.n(r3)     // Catch: all -> 0x004c
            com.oplus.aiunit.vision.v8n r1 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x004a
            java.lang.String r3 = e(r3)     // Catch: all -> 0x004a
            r1.C(r5, r2, r3, r4)     // Catch: all -> 0x004a
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x004a
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x004a
            goto L_0x0058
        L_0x004a:
            r3 = move-exception
            goto L_0x004e
        L_0x004c:
            r3 = move-exception
            r4 = r0
        L_0x004e:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x0058:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x0079
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "restore, error: "
            r4.<init>(r1)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 3
            com.oplus.aiunit.vision.kg8.G(r4, r2, r3)
            com.oplus.aiunit.vision.v8n r3 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r4 = "cause is fail"
            r3.C(r5, r2, r4, r0)
            goto L_0x007a
        L_0x0079:
            r0 = r4
        L_0x007a:
            if (r0 == 0) goto L_0x0080
            java.lang.String r2 = "success"
            goto L_0x0082
        L_0x0080:
            java.lang.String r2 = "io_exception"
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x1o.b(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
