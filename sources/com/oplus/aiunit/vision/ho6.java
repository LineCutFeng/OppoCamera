package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ho6 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5154a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ho6(Object obj, int i) {
        this.f5154a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f5154a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                prk prk = ((mo6) obj2).n;
                if (prk != null) {
                    prk.d();
                }
                return null;
            default:
                Intent intent = (Intent) obj;
                int i2 = EditorActivity.p0;
                intent.setAction("android.intent.action.VIEW");
                intent.setData((Uri) obj2);
                return null;
        }
    }
}
