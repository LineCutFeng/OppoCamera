package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.extensions.core.util.function.Predicate;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import com.oua.util.OUAFileCipher;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class qum implements Interpolator, Predicate, fel.a, jbe, q6d.f, OUAFileCipher.OuaDataReader, IOTriFunction, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9178a;

    public /* synthetic */ qum(Object obj) {
        this.f9178a = obj;
    }

    @Override // com.oplus.aiunit.vision.q6d.f
    public final void a(SensitiveRegion sensitiveRegion, SensitiveRegion sensitiveRegion2) {
        q6d q6d = (q6d) this.f9178a;
        q6d.g gVar = q6d.G;
        HashSet hashSet = q6d.A;
        if (sensitiveRegion != null) {
            hashSet.remove(sensitiveRegion);
            gVar.b++;
        } else if (sensitiveRegion2 != null) {
            hashSet.add(sensitiveRegion2);
            gVar.f8829a++;
        }
        if (hashSet.isEmpty()) {
            q6d.p0();
        } else {
            q6d.j0(q6d.D, true);
        }
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return UncheckedFilterReader.n((UncheckedFilterReader) this.f9178a, ((Long) obj).longValue());
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Context context = (Context) this.f9178a;
        int i = mwe.f7357a;
        Intrinsics.checkNotNullParameter(context, "$context");
        new a7l.a((Object) context, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.jbe
    public final void f(SizeChangeFrom sizeChangeFrom, int i, int i2) {
        p16.a((m16) this.f9178a, sizeChangeFrom, i, i2);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public final float getInterpolation(float f) {
        return Transition.lambda$getInterpolator$0((String) this.f9178a, f);
    }

    @Override // com.oua.util.OUAFileCipher.OuaDataReader
    public final byte[] read() {
        return OUAFileCipher.b((InputStream) this.f9178a);
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.h((ActivityRule) this.f9178a, (Intent) obj);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(((RandomAccessFile) this.f9178a).read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
    }
}
