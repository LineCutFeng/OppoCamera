package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ehb;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tvb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10546a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tvb(Object obj, int i) {
        this.f10546a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f10546a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return zxh.a("[getContentUri] fastUri=", (Uri) obj);
            default:
                return "run,onReload " + ((ehb.b) obj);
        }
    }
}
