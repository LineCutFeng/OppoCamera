package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPlaceholderRule;
import androidx.window.extensions.core.util.function.Predicate;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oua.util.OUAFileCipher;
import java.io.ByteArrayOutputStream;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f67 implements Predicate, jbe, bkl, OUAFileCipher.Writer, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4008a;

    public /* synthetic */ f67(Object obj) {
        this.f4008a = obj;
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return ((UncheckedFilterReader) this.f4008a).lambda$read$4((char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.aiunit.vision.jbe
    public final void f(SizeChangeFrom sizeChangeFrom, int i, int i2) {
        q16.a((m16) this.f4008a, sizeChangeFrom, i, i2);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.f4008a).toString();
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateSplitPlaceholderRule$lambda$8((SplitPlaceholderRule) this.f4008a, (Activity) obj);
    }

    @Override // com.oua.util.OUAFileCipher.Writer
    public final void write(byte[] bArr) {
        ((ByteArrayOutputStream) this.f4008a).write(bArr);
    }
}
