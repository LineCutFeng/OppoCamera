package com.oplus.aiunit.vision;

import android.util.ArraySet;
import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: ResidenceLabel.java */
@Deprecated
/* loaded from: classes7.dex */
public final class xvi {
    @SerializedName("longitude")

    /* renamed from: a  reason: collision with root package name */
    private double f12292a;
    @SerializedName("latitude")
    private double b;
    @SerializedName("chaos")
    private float c;
    @SerializedName("duration")
    private float d;
    @SerializedName("dayDuration")
    private float e;
    @SerializedName("nightDuration")
    private float f;
    @SerializedName("locationDateNum")
    private int g;
    @SerializedName("appearDateNum")
    private int h;
    @SerializedName("locationSize")
    private int i;
    @SerializedName("sleepProbability")
    private float j;
    @SerializedName(EventType.ResidenceFenceExtra.TYPE_HOME)
    private boolean k;
    @SerializedName(EventType.ResidenceFenceExtra.TYPE_COMPANY)
    private boolean l;
    @SerializedName("stayTime")
    private HashMap<String, ArrayList<Pair<Double, Double>>> m;
    @SerializedName("ssids")
    private ArraySet<String> n;
    @SerializedName("bssids")
    private ArraySet<String> o;
    @SerializedName("appearRatioType")
    private int p;
    @SerializedName("durationType")
    private int q;

    public static ArrayList c(String str) {
        m8j.e("parseResidenceLabels labelResult=".concat(str));
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<JsonElement> it = new JsonParser().parse(str).getAsJsonArray().iterator();
            while (it.hasNext()) {
                xvi xvi = (xvi) new Gson().fromJson(it.next(), (Class<Object>) xvi.class);
                if (xvi != null) {
                    m8j.e("parseResidenceLabels, residenceLabel: " + xvi.toString());
                    arrayList.add(xvi);
                }
            }
        } catch (Exception e) {
            m8j.b("ResidenceLabel", "parseResidenceLabels Exception: " + e.getMessage());
        }
        return arrayList;
    }

    public final double a() {
        return this.b;
    }

    public final double b() {
        return this.f12292a;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        int i = this.p;
        int i2 = this.q;
        if (i == 0 || i2 == 0) {
            str = null;
        } else {
            if (i == 1) {
                str2 = "L";
            } else if (i == 2) {
                str2 = "M";
            } else if (i != 3) {
                str2 = "";
            } else {
                str2 = "H";
            }
            str = str2 + i2;
        }
        sb.append(str);
        sb.append(" Residence, longitude=");
        sb.append(this.f12292a);
        sb.append(" ,latitude=");
        sb.append(this.b);
        sb.append(" ,chaos=");
        sb.append(this.c);
        sb.append(" ,locationSize=");
        sb.append(this.i);
        sb.append(" ,appearDayNum=");
        sb.append(this.h);
        sb.append(" ,dayDuration=");
        sb.append(this.e);
        sb.append(" ,nightDuration=");
        sb.append(this.f);
        sb.append(" ,sleepProbability=");
        sb.append(this.j);
        sb.append(" ,ssids=");
        sb.append(this.n);
        return sb.toString();
    }
}
