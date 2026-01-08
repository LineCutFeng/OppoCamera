package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* compiled from: AnimSetEntity.kt */
/* loaded from: classes11.dex */
public final class lv0 {

    /* renamed from: a  reason: collision with root package name */
    public final JSONArray f6930a = new JSONArray();

    public final void a(xy0... xy0Arr) {
        Intrinsics.checkNotNullParameter(xy0Arr, "animatorEntities");
        JSONArray jSONArray = new JSONArray();
        for (xy0 xy0 : xy0Arr) {
            jSONArray.put(xy0.f12317a);
        }
        this.f6930a.put(jSONArray);
    }
}
