package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: SimplePickerItem.java */
/* loaded from: classes11.dex */
public class rqk {
    @SerializedName("srcFilePath")

    /* renamed from: a  reason: collision with root package name */
    public String f9582a;
    @SerializedName("path")
    public String b;
    @SerializedName("fileSystemPath")
    public String c;
    @SerializedName("mediaType")
    public int d;
    @SerializedName("needConvert")
    public boolean e = false;
    @SerializedName("duration")
    public long f;
    @SerializedName("width")
    public int g;
    @SerializedName("height")
    public int h;
    @SerializedName("fileSize")
    public long i;
    @SerializedName("codecType")
    public String j;
    @SerializedName("mediaHdrType")
    public int k;

    public String toString() {
        StringBuilder sb = new StringBuilder("SimplePickerItem{realUri='");
        sb.append(this.b);
        sb.append("', realUri='");
        sb.append(this.b);
        sb.append("', fileSystemPath='");
        sb.append(this.c);
        sb.append("', mediaType=");
        sb.append(this.d);
        sb.append(", mediaHdrType=");
        sb.append(this.k);
        sb.append(", needConvert=");
        sb.append(this.e);
        sb.append(", duration=");
        sb.append(this.f);
        sb.append(", width=");
        sb.append(this.g);
        sb.append(", height=");
        sb.append(this.h);
        sb.append(", fileSize=");
        sb.append(this.i);
        sb.append(", codecType=");
        return q15.a(sb, this.j, '}');
    }
}
