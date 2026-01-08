package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;

/* compiled from: JsonWriterHelper.java */
/* loaded from: classes6.dex */
public final class deb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3229a;
    public Uri b = null;
    public ParcelFileDescriptor c = null;
    public JsonWriter d = null;

    public deb(Context context) {
        this.f3229a = null;
        this.f3229a = context;
    }

    public final void a(JsonArray jsonArray) {
        if (this.d == null) {
            bw4.f(5, "JsonWriterHelper", "appendJsonArrayToFile mJsonWriter is null, uri = " + this.b);
            return;
        }
        int size = jsonArray.size();
        bw4.f(3, "JsonWriterHelper", "appendJsonArrayToFile, size = " + size);
        for (int i = 0; i < size; i++) {
            try {
                JsonObject jsonObject = (JsonObject) jsonArray.get(i);
                if (jsonObject != null) {
                    this.d.value(jsonObject.toString());
                } else {
                    bw4.f(5, "JsonWriterHelper", "appendJsonArrayToFile jsonObject is null, i = " + i + ", uri = " + this.b);
                }
            } catch (Exception e) {
                bw4.f(5, "JsonWriterHelper", "appendJsonArrayToFile e = " + e + ", uri = " + this.b);
                return;
            }
        }
        this.d.flush();
    }

    public final void b() {
        JsonWriter jsonWriter = this.d;
        if (jsonWriter != null) {
            try {
                jsonWriter.endArray();
                this.d.flush();
            } catch (Exception e) {
                bw4.c("JsonWriterHelper", "close endArray, e = " + e + ", uri = " + this.b);
            }
        }
        ParcelFileDescriptor parcelFileDescriptor = this.c;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception e2) {
                bw4.c("JsonWriterHelper", "close mPFD Exception, e = " + e2 + ", uri = " + this.b);
            }
        }
        JsonWriter jsonWriter2 = this.d;
        if (jsonWriter2 != null) {
            try {
                jsonWriter2.close();
            } catch (Exception e3) {
                bw4.c("JsonWriterHelper", "close mJsonWriter Exception, e = " + e3 + ", uri = " + this.b);
            }
        }
        this.d = null;
        this.c = null;
    }
}
