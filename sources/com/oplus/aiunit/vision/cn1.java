package com.oplus.aiunit.vision;

import android.content.ClipData;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: BaseAnimatableValue.java */
/* loaded from: classes.dex */
public abstract class cn1 implements ww0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2905a;
    public Object b;

    public cn1() {
        this.f2905a = 1;
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final List b() {
        return (List) this.b;
    }

    public abstract ClipData c(Object obj);

    public abstract void d();

    public abstract void e();

    @Override // com.oplus.aiunit.vision.ww0
    public final boolean isStatic() {
        if (((List) this.b).isEmpty()) {
            return true;
        }
        if (((List) this.b).size() != 1 || !((ffb) ((List) this.b).get(0)).c()) {
            return false;
        }
        return true;
    }

    public final String toString() {
        switch (this.f2905a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                if (!((List) this.b).isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(((List) this.b).toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public cn1(Object obj, int i) {
        this(Collections.singletonList(new ffb(obj)));
        this.f2905a = i;
        if (i != 2) {
        } else {
            this.b = c(obj);
        }
    }

    public cn1(List list) {
        this.f2905a = 0;
        this.b = list;
    }
}
