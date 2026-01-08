package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;

/* compiled from: BaseAnimatableValue.java */
/* loaded from: classes7.dex */
public abstract class bn1 implements uw0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2435a;
    public final Object b;

    public bn1() {
        this.f2435a = 1;
        this.b = new ArrayDeque(20);
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final List b() {
        return (List) this.b;
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final boolean isStatic() {
        Object obj = this.b;
        if (((List) obj).isEmpty()) {
            return true;
        }
        if (((List) obj).size() != 1 || !((efb) ((List) obj).get(0)).c()) {
            return false;
        }
        return true;
    }

    public final String toString() {
        switch (this.f2435a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public bn1(Context context) {
        this.f2435a = 2;
        this.b = context.getContentResolver();
    }

    public bn1(List list) {
        this.f2435a = 0;
        this.b = list;
    }
}
