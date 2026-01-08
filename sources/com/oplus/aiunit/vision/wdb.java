package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class wdb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11658a;

    public /* synthetic */ wdb(int i) {
        this.f11658a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11658a) {
            case 0:
                Gson gson = ydb.f12510a;
                return "readLargeJson, file not exist";
            default:
                List<String> list = q64.f8820a;
                return "decodeThumbnailForSpecialRatio";
        }
    }
}
