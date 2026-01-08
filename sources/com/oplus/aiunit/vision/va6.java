package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class va6 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorActivity f11163a;

    public /* synthetic */ va6(EditorActivity editorActivity) {
        this.f11163a = editorActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        int i = EditorActivity.p0;
        ojm k0 = this.f11163a.k0();
        if (k0 == null) {
            return null;
        }
        k0.j = true;
        k0.r();
        return null;
    }
}
