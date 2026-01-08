package com.oplus.aiunit.vision;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class hoc implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5157a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ hoc(Serializable serializable, int i) {
        this.f5157a = i;
        this.b = serializable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        int i2 = this.f5157a;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                return "[executeIncrementSync] ids: " + Arrays.toString((long[]) serializable);
            case 1:
                ArrayList arrayList = (ArrayList) serializable;
                StringBuilder sb = new StringBuilder("[getResultEntriesFromCursorExtras] resultEntries.size = ");
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                sb.append(i);
                return sb.toString();
            default:
                return "[initTravelLocatePref.onPreferenceChanged] travel locate newValue: " + ((Boolean) serializable).toString();
        }
    }
}
