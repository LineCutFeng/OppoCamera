package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* compiled from: ComparisonCompactor.java */
/* loaded from: classes4.dex */
public final class zm4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f13054a;
    public int b;
    public int c;

    public zm4(String str, String str2) {
        this.f13054a = str;
    }

    public final String a(String str) {
        String str2;
        String str3 = "[" + str.substring(this.b, (str.length() - this.c) + 1) + "]";
        int i = this.b;
        String str4 = this.f13054a;
        String str5 = BaseDrawConfig.ELLIPSIS;
        if (i > 0) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (this.b > 20) {
                str2 = str5;
            } else {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(str4.substring(Math.max(0, this.b - 20), this.b));
            sb.append(sb2.toString());
            sb.append(str3);
            str3 = sb.toString();
        }
        if (this.c <= 0) {
            return str3;
        }
        StringBuilder a2 = wdo.a(str3);
        int min = Math.min((str4.length() - this.c) + 1 + 20, str4.length());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str4.substring((str4.length() - this.c) + 1, min));
        if ((str4.length() - this.c) + 1 >= str4.length() - 20) {
            str5 = "";
        }
        sb3.append(str5);
        a2.append(sb3.toString());
        return a2.toString();
    }
}
