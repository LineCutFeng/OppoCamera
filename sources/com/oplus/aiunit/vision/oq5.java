package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;

/* compiled from: DocumentDataParser.java */
/* loaded from: classes.dex */
public final class oq5 implements oan<DocumentData> {

    /* renamed from: a  reason: collision with root package name */
    public static final oq5 f8165a = new oq5();
    public static final JsonReader.a b = JsonReader.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", MapBundleKey.MapObjKey.OBJ_OFFSET);

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oan
    public final DocumentData a(JsonReader jsonReader, float f) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.c();
        DocumentData.Justification justification2 = justification;
        String str = null;
        String str2 = null;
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
                    i2 = beb.a(jsonReader);
                    break;
                case 8:
                    i3 = beb.a(jsonReader);
                    break;
                case 9:
                    f5 = (float) jsonReader.Q();
                    break;
                case 10:
                    z = jsonReader.s();
                    break;
                default:
                    jsonReader.Y0();
                    jsonReader.a1();
                    break;
            }
        }
        jsonReader.m();
        return new DocumentData(str, str2, f2, justification2, i, f3, f4, i2, i3, f5, z);
    }
}
