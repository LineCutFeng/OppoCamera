package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: UploadProxy.kt */
/* loaded from: classes7.dex */
public final class t6n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10232a;
    public final CoroutineScope b;
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public qlc d;
    public final WeakReference<Function1<Integer, qlc>> e;
    public final a f;

    /* compiled from: UploadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ t6n b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t6n t6n) {
            super(null);
            this.b = t6n;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            t6n t6n = this.b;
            Job unused = BuildersKt__Builders_commonKt.launch$default(t6n.b, null, null, new u6n(t6n, null), 3, null);
        }
    }

    public t6n(Context context, Function1<? super Integer, ? extends qlc> function1, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.f10232a = context;
        this.b = coroutineScope;
        this.e = new WeakReference<>(function1);
        a aVar = new a(this);
        this.f = aVar;
        Uri uri = jt8.c;
        Intrinsics.checkNotNullExpressionValue(uri, "getCloudContentUri(...)");
        et4.a(context, uri, false, aVar);
    }
}
