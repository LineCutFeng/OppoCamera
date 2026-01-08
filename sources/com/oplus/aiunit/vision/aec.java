package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class aec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1897a;

    public /* synthetic */ aec(int i) {
        this.f1897a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1897a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((List) obj).stream();
            case 2:
                String str = (String) obj;
                return new ArrayList();
            default:
                return Objects.toString((Path) obj);
        }
    }
}
