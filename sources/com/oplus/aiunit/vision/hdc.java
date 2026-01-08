package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import com.oua.util.OUAFile;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5028a;

    public /* synthetic */ hdc(int i) {
        this.f5028a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5028a) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return MaterialDynamicColors.lambda$controlHighlight$150((DynamicScheme) obj);
            case 2:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 3:
                return ((QueryResultEntry) obj).mMediaIdEntryList.stream();
            default:
                return OUAFile.Header.a((OUAFile.FileEntry) obj);
        }
    }
}
