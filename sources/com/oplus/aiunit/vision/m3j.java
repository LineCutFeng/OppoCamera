package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.google.gson.annotations.SerializedName;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.List;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class m3j {
    @SerializedName("seriesId")

    /* renamed from: a  reason: collision with root package name */
    private String f7027a;
    @SerializedName("seriesName")
    private String b = "";
    @SerializedName("areaCode")
    private String c = "";
    @SerializedName("onlineTime")
    private String d = "";
    @SerializedName("offlineTime")
    private String e = "";
    @SerializedName(MapController.POPUP_LAYER_TAG)
    private e3j f;
    @SerializedName("button")
    private o3j g;
    @SerializedName("blessings")
    private t1j h;
    @SerializedName("cornerMark")
    private uzi i;
    @SerializedName(TtmlNode.TAG_STYLE)
    private List<n3j> j;

    public final String a() {
        return this.c;
    }

    public final t1j b() {
        return this.h;
    }

    public final o3j c() {
        return this.g;
    }

    public final uzi d() {
        return this.i;
    }

    public final String e() {
        return this.e;
    }

    public final String f() {
        return this.d;
    }

    public final e3j g() {
        return this.f;
    }

    public final String h() {
        return this.f7027a;
    }

    public final String i() {
        return this.b;
    }

    public final List<n3j> j() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkSeriesMetadata(seriesId=");
        sb.append(this.f7027a);
        sb.append(", seriesName=");
        sb.append(this.b);
        sb.append(", areaCode=");
        sb.append(this.c);
        sb.append(", onlineTime=");
        sb.append(this.d);
        sb.append(", offlineTime=");
        sb.append(this.e);
        sb.append(", popup=");
        sb.append(this.f);
        sb.append(", button=");
        sb.append(this.g);
        sb.append(", blessings=");
        sb.append(this.h);
        sb.append(", cornerMark=");
        sb.append(this.i);
        sb.append(", style=");
        return irl.a(sb, this.j, ')');
    }
}
