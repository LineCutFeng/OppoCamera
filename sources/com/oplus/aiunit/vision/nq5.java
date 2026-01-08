package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.anim.model.DocumentData;
import com.oplus.anim.parser.moshi.JsonReader;

/* compiled from: DocumentDataParser.java */
/* loaded from: classes7.dex */
public final class nq5 implements nan<DocumentData> {

    /* renamed from: a  reason: collision with root package name */
    public static final nq5 f7717a = new nq5();
    public static final JsonReader.a b = JsonReader.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", MapBundleKey.MapObjKey.OBJ_OFFSET, "ps", "sz");

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final DocumentData b(JsonReader jsonReader, float f) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.c();
        DocumentData.Justification justification2 = justification;
        String str = null;
        String str2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        while (jsonReader.n()) {
            switch (jsonReader.U0(b)) {
                case 0:
                    str = jsonReader.n0();
                    break;
                case 1:
                    str2 = jsonReader.n0();
                    break;
                case 2:
                    f2 = (float) jsonReader.Q();
                    break;
                case 3:
                    int X = jsonReader.X();
                    justification2 = DocumentData.Justification.CENTER;
                    if (X <= justification2.ordinal() && X >= 0) {
                        justification2 = DocumentData.Justification.values()[X];
                        break;
                    }
                    break;
                case 4:
                    i = jsonReader.X();
                    break;
                case 5:
                    f3 = (float) jsonReader.Q();
                    break;
                case 6:
                    f4 = (float) jsonReader.Q();
                    break;
                case 7:
                    i2 = ceb.a(jsonReader);
                    break;
                case 8:
                    i3 = ceb.a(jsonReader);
                    break;
                case 9:
                    f5 = (float) jsonReader.Q();
                    break;
                case 10:
                    z = jsonReader.s();
                    break;
                case 11:
                    jsonReader.a();
                    PointF pointF3 = new PointF(((float) jsonReader.Q()) * f, ((float) jsonReader.Q()) * f);
                    jsonReader.k();
                    pointF = pointF3;
                    break;
                case 12:
                    jsonReader.a();
                    PointF pointF4 = new PointF(((float) jsonReader.Q()) * f, ((float) jsonReader.Q()) * f);
                    jsonReader.k();
                    pointF2 = pointF4;
                    break;
                default:
                    jsonReader.Y0();
                    jsonReader.a1();
                    break;
            }
        }
        jsonReader.m();
        return new DocumentData(str, str2, f2, justification2, i, f3, f4, i2, i3, f5, z, pointF, pointF2);
    }
}
