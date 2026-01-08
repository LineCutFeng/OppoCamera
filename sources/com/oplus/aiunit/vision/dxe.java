package com.oplus.aiunit.vision;

import java.io.IOException;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dxe implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3467a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dxe(Object obj, int i) {
        this.f3467a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f3467a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "getPersonAlbum personAlbum is null, path:" + ((fue) obj);
            case 1:
                return "getAssetCustomDictData failed" + ((IOException) obj);
            default:
                return "insertOrUpdateScreenShotLabel,  Insert count: " + ((oz1[]) obj).length;
        }
    }
}
