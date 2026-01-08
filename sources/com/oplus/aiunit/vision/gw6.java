package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import com.oplus.gallery.videoeditorpage.video.business.trim.a;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class gw6 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f4814a;
    public final /* synthetic */ OperatorType b;

    public /* synthetic */ gw6(a aVar, OperatorType operatorType) {
        this.f4814a = aVar;
        this.b = operatorType;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((i9a) obj).a(this.f4814a.f.t(), this.b);
    }
}
