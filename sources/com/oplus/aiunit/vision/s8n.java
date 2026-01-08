package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.nd6;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class s8n implements n2l.a, AsyncLayoutInflater.OnInflateFinishedListener, nd6.a, IOTriFunction, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9801a;

    public /* synthetic */ s8n(Object obj) {
        this.f9801a = obj;
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(((InputStream) this.f9801a).read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        t8n t8n = (t8n) this.f9801a;
        Intrinsics.checkNotNullParameter(t8n, "this$0");
        new a7l.a((Object) t8n.e, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return UncheckedBufferedReader.Builder.b((UncheckedBufferedReader.Builder) this.f9801a);
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        i2e.a((OliveSection) this.f9801a);
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        huf.a((PhotoFunctionalSection) this.f9801a, view, i, viewGroup);
    }
}
