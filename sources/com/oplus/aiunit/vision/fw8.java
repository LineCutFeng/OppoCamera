package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class fw8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4306a;

    public /* synthetic */ fw8(int i) {
        this.f4306a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4306a) {
            case 0:
                Object obj = hw8.c;
                return "[getAllLocationByCity] Query top location failed";
            case 1:
                return "run error:";
            case 2:
                List<String> list = q64.f8820a;
                return "getDecodeThumbnailParcelFileDescriptor open file from mediaId failed.";
            default:
                return "deleteDirtyData";
        }
    }
}
