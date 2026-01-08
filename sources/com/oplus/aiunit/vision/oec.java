package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.aiunit.vision.uwe;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.io.ByteOrderMark;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class oec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8013a;

    public /* synthetic */ oec(int i) {
        this.f8013a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8013a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((List) obj).stream();
            case 2:
                Uri[] uriArr = uwe.G;
                return String.valueOf(((uwe.a) obj).b);
            default:
                return Integer.valueOf(((ByteOrderMark) obj).length());
        }
    }
}
