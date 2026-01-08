package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.o8m;
import com.oplus.gallery.business_lib.model.data.local.set.LocalAlbumSet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rub implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9632a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rub(Object obj, int i) {
        this.f9632a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9632a) {
            case 0:
                LocalAlbumSet localAlbumSet = (LocalAlbumSet) this.b;
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                localAlbumSet.p = false;
                localAlbumSet.W(null);
                return null;
            default:
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                int i = o8m.c.h;
                ((qja) this.b).b();
                return null;
        }
    }
}
