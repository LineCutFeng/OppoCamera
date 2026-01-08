package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bxe implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2577a;

    public /* synthetic */ bxe(int i) {
        this.f2577a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f2577a) {
            case 0:
                Uri[] uriArr = hxe.t;
                return "getSubMediaSet personAlbumList is null";
            default:
                List<String> list = q64.f8820a;
                return "getDecodeResult";
        }
    }
}
