package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class lll implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6829a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lll(Object obj, int i) {
        this.f6829a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f6829a;
        Object obj = this.b;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder("prepareUpdateDirPaths, dirPath: continue ");
                return q62.a(que.b, (String) obj, sb);
            default:
                EditorBaseUIController.I((EditorBaseUIController) obj);
                return null;
        }
    }
}
