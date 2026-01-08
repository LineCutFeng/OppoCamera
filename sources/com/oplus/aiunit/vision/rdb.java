package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;

/* compiled from: JsonReaderHelper.java */
/* loaded from: classes6.dex */
public final class rdb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9382a;
    public Uri b = null;
    public ParcelFileDescriptor c = null;
    public JsonReader d = null;

    public rdb(Context context) {
        this.f9382a = null;
        this.f9382a = context;
    }

    public final void a() {
        JsonReader jsonReader = this.d;
        if (jsonReader != null) {
            try {
                jsonReader.endArray();
            } catch (Exception e) {
                bw4.c("JsonReaderHelper", "close endArray, e = " + e + ", uri = " + this.b);
            }
        }
        ParcelFileDescriptor parcelFileDescriptor = this.c;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception e2) {
                bw4.c("JsonReaderHelper", "close mPFD Exception, e = " + e2 + ", uri = " + this.b);
            }
        }
        JsonReader jsonReader2 = this.d;
        if (jsonReader2 != null) {
            try {
                jsonReader2.close();
            } catch (Exception e3) {
                bw4.c("JsonReaderHelper", "close mJsonWriter Exception, e = " + e3 + ", uri = " + this.b);
            }
        }
        this.d = null;
        this.c = null;
    }

    public final boolean b() {
        JsonReader jsonReader = this.d;
        if (jsonReader != null) {
            try {
                return jsonReader.hasNext();
            } catch (Exception e) {
                bw4.c("JsonReaderHelper", "hasNext e = " + e + ", uri = " + this.b);
                return false;
            }
        } else {
            bw4.c("JsonReaderHelper", "hasNext mJsonReader is null, uri = " + this.b);
            return false;
        }
    }

    public final boolean c(Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        bw4.b("JsonReaderHelper", "open uri = " + uri);
        if (uri == null) {
            bw4.c("JsonReaderHelper", "open uri is null!");
            return false;
        }
        Context context = this.f9382a;
        if (context == null) {
            return false;
        }
        this.b = uri;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            this.c = openFileDescriptor;
        } catch (Exception e) {
            bw4.c("JsonReaderHelper", "open, exception uri = " + uri + ", e = " + e);
            e.printStackTrace();
        }
        if (openFileDescriptor != null) {
            JsonReader jsonReader = new JsonReader(new FileReader(openFileDescriptor.getFileDescriptor()));
            this.d = jsonReader;
            jsonReader.setLenient(true);
            this.d.beginArray();
            return true;
        }
        bw4.c("JsonReaderHelper", "open, mPFD is null, uri = " + uri);
        a();
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.gson.JsonObject d() {
        /*
            r5 = this;
            com.google.gson.stream.JsonReader r0 = r5.d
            java.lang.String r1 = "JsonReaderHelper"
            r2 = 0
            if (r0 != 0) goto L_0x001c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "readNextJsonObjectString mJsonReader is null, uri = "
            r0.<init>(r3)
            android.net.Uri r5 = r5.b
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.oplus.aiunit.vision.bw4.c(r1, r5)
        L_0x001a:
            r5 = r2
            goto L_0x003e
        L_0x001c:
            java.lang.String r5 = r0.nextString()     // Catch: Exception -> 0x0021
            goto L_0x003e
        L_0x0021:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "readNextJsonObjectString e = "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", uri = "
            r3.append(r0)
            android.net.Uri r5 = r5.b
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            com.oplus.aiunit.vision.bw4.c(r1, r5)
            goto L_0x001a
        L_0x003e:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x0055
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: JsonSyntaxException -> 0x0050
            r0.<init>()     // Catch: JsonSyntaxException -> 0x0050
            com.google.gson.JsonElement r5 = r0.parse(r5)     // Catch: JsonSyntaxException -> 0x0050
            com.google.gson.JsonObject r5 = (com.google.gson.JsonObject) r5     // Catch: JsonSyntaxException -> 0x0050
            return r5
        L_0x0050:
            java.lang.String r5 = "JsonSyntaxException JsonParser().parse(jsonObjectString) error"
            com.oplus.aiunit.vision.bw4.c(r1, r5)
        L_0x0055:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rdb.d():com.google.gson.JsonObject");
    }
}
