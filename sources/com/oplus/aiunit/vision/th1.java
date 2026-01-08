package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.zd6;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class th1 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10351a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ th1(int i, Object obj, Object obj2) {
        this.f10351a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f10351a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                ((uh1) obj4).f10807a.a((String) obj3);
                return null;
            default:
                tc3 tc3 = (tc3) obj4;
                tc3.Z((yyl) obj, (Bitmap) obj2);
                tc3.q((zd6.b) obj3, true);
                return null;
        }
    }
}
