package com.oplus.aiunit.vision;

import com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class fq1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4235a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fq1(int i, Object obj, Object obj2) {
        this.f4235a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4235a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                BaseInterfaceLayerProvider.m67runOnCardThread$lambda6((Function1) obj2, obj);
                return;
            default:
                ts6.invokeSuspend$lambda$0((EditorStickerUIController) obj2, (List) obj);
                return;
        }
    }
}
