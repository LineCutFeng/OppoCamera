package com.oplus.aiunit.vision;

import android.net.Uri;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.sf5;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class o4b implements n2l.a, sf5.a, MediaStoreScannerHelper.c, OnApplyWindowInsetsListener, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7885a;

    public /* synthetic */ o4b(Object obj) {
        this.f7885a = obj;
    }

    public final void a() {
        wf5 wf5 = (wf5) this.f7885a;
        Intrinsics.checkNotNullParameter(wf5, "this$0");
        Function1<? super if5, Unit> function1 = wf5.k;
        if (function1 != null) {
            function1.invoke(null);
        }
        gxc.m(wf5, null, null, null, false, 15);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        p4b.a((IntegratePermissionManager) this.f7885a);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return FileUtils.h((File) this.f7885a);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        Function2 function2 = (Function2) this.f7885a;
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        if (function2 != null) {
            function2.invoke(view, windowInsetsCompat);
        }
        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: android.net.Uri */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.c
    public final void onScanCompleted(String str, Uri uri) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f7885a;
        Intrinsics.checkNotNullParameter(objectRef, "$mediaUri");
        objectRef.element = uri;
    }
}
