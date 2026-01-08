package com.oplus.aiunit.vision;

import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class s86 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9795a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ s86(int i, int i2, int i3, int i4) {
        this.f9795a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Locale locale = Locale.ENGLISH;
        int i = this.f9795a;
        Integer valueOf = Integer.valueOf(i);
        int i2 = this.b;
        Integer valueOf2 = Integer.valueOf(i2);
        int i3 = this.c;
        Integer valueOf3 = Integer.valueOf(i3);
        int i4 = this.d;
        return String.format(locale, "[onLayout] [%d, %d - %d, %d], width = %d, height = %d", valueOf, valueOf2, valueOf3, Integer.valueOf(i4), Integer.valueOf(i3 - i), Integer.valueOf(i4 - i2));
    }
}
