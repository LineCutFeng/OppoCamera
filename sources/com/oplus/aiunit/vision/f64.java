package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class f64 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4005a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f64(Object obj, int i) {
        this.f4005a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f4005a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return lda.b("getDecodeThumbnailStream open file success mediaId = ", (String) obj);
            default:
                EditorActivity editorActivity = (EditorActivity) obj;
                editorActivity.R.setVisibility(8);
                editorActivity.S.setVisibility(8);
                return null;
        }
    }
}
