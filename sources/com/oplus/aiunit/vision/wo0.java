package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import java.util.Set;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wo0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11792a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo0(Object obj, int i) {
        this.f11792a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f11792a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                int i2 = AllAlbumSetViewModel.S;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (o9e) function1.invoke(obj);
            case 1:
                Function1 function12 = (Function1) obj2;
                String[] strArr = chi.d;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return (Set) function12.invoke(obj);
            default:
                return ((MaterialDynamicColors) obj2).lambda$onBackground$14((DynamicScheme) obj);
        }
    }
}
