package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4088a;

    public /* synthetic */ fdc(int i) {
        this.f4088a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4088a) {
            case 0:
                return MaterialDynamicColors.lambda$primaryFixed$104((DynamicScheme) obj);
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                return ((QueryResultEntry) obj).mMediaIdEntryList.stream();
            case 3:
                Bitmap.Config config = (Bitmap.Config) obj;
                Bitmap.Config[] configArr = wsk.e;
                return new TreeMap();
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
